package com.trilobiet.pluginproject;

import java.util.List;
import java.util.ServiceLoader;

/**
 * Strategy interface for formatting text.
 */
public interface FormattingStrategy {
	
	/**
	 * Returns the name of this instance.
	 * By default, it returns the simple class name of the implementing class.
	 *
	 * @return the name of the implementing class (without package)
	 */
	default String getName() {
		
		return this.getClass().getSimpleName();
	}
	
	/**
	 * Formats the input string according to this strategy's rules.
	 *
	 * @param s the input string to format
	 * @return the formatted string
	 */
	String format(String s);

	
	/**
	 * Retrieves a formatting strategy by its name.
	 *
	 * @param name the name of the formatting strategy to retrieve
	 * @return the formatting strategy with the specified name
	 * @throws IllegalArgumentException if no strategy with the specified name is found
	 */
	public static FormattingStrategy forName(String name) {
		
		ClassLoader strategyClassLoader = StrategyClassLoader.getInstance();		
		
		ServiceLoader<FormattingStrategy> strategies =
			ServiceLoader.load(FormattingStrategy.class, strategyClassLoader);		

		// Pick the first matching strategy (by name)
		return strategies.stream().map(ServiceLoader.Provider::get)
			.filter(s -> s.getName().equals(name))
			.findFirst()
			.orElseThrow(() -> new IllegalArgumentException(String.format("Strategy %s not found", name)));
	}

	
	/**
	 * Retrieves a list of names of available formatting strategies.
	 *
	 * @return a list of names of the formatting strategies
	 */

	public static List<String> list() {
		
		ClassLoader pluginClassLoader = StrategyClassLoader.getInstance();		
		
		ServiceLoader<FormattingStrategy> strategies =
			ServiceLoader.load(FormattingStrategy.class, pluginClassLoader);		

		// Pick the first matching strategy (by name)
		return strategies.stream()
			.map(ServiceLoader.Provider::get)
			.map(FormattingStrategy::getName).toList();
	}

}

