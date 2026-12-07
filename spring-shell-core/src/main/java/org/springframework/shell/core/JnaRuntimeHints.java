/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */
package org.springframework.shell.core;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jspecify.annotations.Nullable;
import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.ProxyHints;
import org.springframework.aot.hint.ReflectionHints;
import org.springframework.aot.hint.ResourceHints;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.aot.hint.TypeHint;
import org.springframework.aot.hint.TypeReference;

/**
 * @author Piotr Olaszewski
 * @author Mahmoud Ben Hassine
 */
public class JnaRuntimeHints implements RuntimeHintsRegistrar {

	@Override
	public void registerHints(RuntimeHints hints, @Nullable ClassLoader classLoader) {
		ResourceHints resource = hints.resources();
		ProxyHints proxy = hints.proxies();
		ReflectionHints reflection = hints.reflection();
		// should go graalvm-reachability-metadata
		registerResources(resource);
		// should go graalvm-reachability-metadata
		registerProxies(proxy, "com.sun.jna.Library", "com.sun.jna.Callback");
		// should go graalvm-reachability-metadata
		registerForMostReflection(reflection, "com.sun.jna.CallbackReference", "com.sun.jna.Native",
				"com.sun.jna.NativeLong", "com.sun.jna.Pointer", "com.sun.jna.Structure",
				"com.sun.jna.ptr.IntByReference", "com.sun.jna.ptr.PointerByReference", "com.sun.jna.Klass",
				"com.sun.jna.Structure$FFIType", "com.sun.jna.Structure$FFIType$size_t");
	}

	private void registerResources(ResourceHints resource) {
		resource.registerPattern("com/sun/jna/win32-x86-64/jnidispatch.dll");
		resource.registerPattern("com/sun/jna/linux-x86-64/libjnidispatch.so");
	}

	private void registerProxies(ProxyHints proxy, String... classNames) {
		typeReferences(classNames)
			.forEach(tr -> proxy.registerJdkProxy(jdkProxyHint -> jdkProxyHint.proxiedInterfaces(tr)));
	}

	private void registerForMostReflection(ReflectionHints reflection, String... classNames) {
		reflection.registerTypes(typeReferences(classNames),
				TypeHint.builtWith(MemberCategory.ACCESS_DECLARED_FIELDS, MemberCategory.ACCESS_PUBLIC_FIELDS,
						MemberCategory.INVOKE_PUBLIC_CONSTRUCTORS, MemberCategory.INVOKE_PUBLIC_METHODS));
	}

	private List<TypeReference> typeReferences(String... classNames) {
		return Stream.of(classNames).map(TypeReference::of).collect(Collectors.toList());
	}

}
