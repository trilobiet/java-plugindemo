package com.trilobiet.pluginproject;

/**
 * Formats text with the supplied {@link FormattingStrategy}
 */
public class TextFormatter {
	
	private final FormattingStrategy strategy;

	/**
	 * Creates a new {@code TextFormatter} with the specified formatting strategy.
	 *
	 * @param strategy the formatting strategy to be used
	 */
	public TextFormatter(FormattingStrategy strategy) {

		this.strategy = strategy;
	}
	
	/**
	 * Formats the given text using the configured strategy
	 *
	 * @param text the input text to format
	 * @return the formatted text
	 */
	public String formatText(String text) {
		
		return strategy.format(text);
	}
}
