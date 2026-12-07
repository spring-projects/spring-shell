/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core.command.annotation.support;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Set;

import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.MethodIntrospector;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.shell.core.ConsoleInputProvider;
import org.springframework.shell.core.SystemShellRunner;
import org.springframework.shell.core.command.*;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.EnableCommand;
import org.springframework.util.ReflectionUtils;

import static org.springframework.shell.core.utils.Utils.isProfileActive;

/**
 * {@link ImportBeanDefinitionRegistrar} for {@link EnableCommand @EnableCommands}.
 *
 * @author Janne Valkealahti
 * @author Mahmoud Ben Hassine
 * @author David Pilar
 */
public final class EnableCommandRegistrar implements ImportBeanDefinitionRegistrar, EnvironmentAware {

	private Environment environment;

	@Override
	public void setEnvironment(Environment environment) {
		this.environment = environment;
	}

	@Override
	public void registerBeanDefinitions(AnnotationMetadata metadata, BeanDefinitionRegistry registry) {
		EnableCommand shellAnnotation = metadata.getAnnotations().get(EnableCommand.class).synthesize();
		// register built-in commands
		registry.registerBeanDefinition("help", new RootBeanDefinition(Help.class));
		registry.registerBeanDefinition("clear", new RootBeanDefinition(Clear.class));
		registry.registerBeanDefinition("version", new RootBeanDefinition(Version.class));
		registry.registerBeanDefinition("script", new RootBeanDefinition(Script.class));

		// register user defined commands
		Class<?>[] candidateClasses = shellAnnotation.value();
		for (Class<?> candidateClass : candidateClasses) {
			registerCommands(candidateClass, registry);
			registerAnnotatedMethods(candidateClass, registry);
		}

		// register command registry
		if (!registry.containsBeanDefinition("commandRegistry")) {
			RootBeanDefinition beanDefinition = new RootBeanDefinition(CommandRegistry.class);
			registry.registerBeanDefinition("commandRegistry", beanDefinition);
		}

		// register command parser
		if (!registry.containsBeanDefinition("commandParser")) {
			BeanDefinitionBuilder beanDefinitionBuilder = BeanDefinitionBuilder
				.genericBeanDefinition(DefaultCommandParser.class)
				.addConstructorArgReference("commandRegistry");
			registry.registerBeanDefinition("commandParser", beanDefinitionBuilder.getBeanDefinition());
		}

		// register shell runner (default to interactive if none is defined)
		if (!registry.containsBeanDefinition("shellRunner")) {
			boolean debugModeValue = System.getProperty("spring.shell.debug.enabled", "false").equalsIgnoreCase("true");
			BeanDefinitionBuilder beanDefinitionBuilder = BeanDefinitionBuilder
				.genericBeanDefinition(SystemShellRunner.class)
				.addConstructorArgValue(new ConsoleInputProvider())
				.addConstructorArgReference("commandParser")
				.addConstructorArgReference("commandRegistry")
				.addPropertyValue("debugMode", debugModeValue);
			registry.registerBeanDefinition("shellRunner", beanDefinitionBuilder.getBeanDefinition());
		}
	}

	private void registerCommands(Class<?> candidateClass, BeanDefinitionRegistry registry) {
		Arrays.stream(candidateClass.getDeclaredMethods())
			.filter(method -> method.getReturnType().equals(org.springframework.shell.core.command.Command.class))
			.forEach(method -> {
				RootBeanDefinition beanDefinition = new RootBeanDefinition(
						org.springframework.shell.core.command.Command.class);
				registry.registerBeanDefinition(method.getName(), beanDefinition);
			});
	}

	private void registerAnnotatedMethods(Class<?> candidateClass, BeanDefinitionRegistry registry) {
		ReflectionUtils.MethodFilter filter = method -> AnnotatedElementUtils.hasAnnotation(method, Command.class)
				&& isProfileActive(method, this.environment);
		Set<Method> methods = MethodIntrospector.selectMethods(candidateClass, filter);
		for (Method method : methods) {
			BeanDefinitionBuilder beanDefinitionBuilder = BeanDefinitionBuilder
				.genericBeanDefinition(CommandFactoryBean.class);
			beanDefinitionBuilder.addConstructorArgValue(method);
			registry.registerBeanDefinition(method.getName(), beanDefinitionBuilder.getBeanDefinition());
		}
	}

}
