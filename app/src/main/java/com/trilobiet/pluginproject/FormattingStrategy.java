package com.trilobiet.pluginproject;

import java.util.ServiceLoader;

public interface FormattingStrategy {
	
	default String getName() {
		
		return this.getClass().getSimpleName();
	}
	
	String format(String s);

	/**
	 * Static factory method looks up strategy by name (if found on class path)
	 * 
	 * @param name
	 * @return corresponding PrintStrategy
	 */
	public static FormattingStrategy getFor(String name) {
		
		ClassLoader pluginClassLoader = StrategyClassLoader.getInstance(FormattingStrategy.class.getClassLoader());		
		
		ServiceLoader<FormattingStrategy> strategies =
			ServiceLoader.load(FormattingStrategy.class, pluginClassLoader);		

		// Pick the first matching strategy (by name)
		return strategies.stream().map(ServiceLoader.Provider::get)
			.filter(s -> s.getName().equals(name))
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException(String.format("Strategy %s not found", name)));
	}
	
}
