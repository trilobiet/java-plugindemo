package com.trilobiet.pluginproject;

/**
 * Formats a text with the supplied FormattingStrategy
 */
public class TextFormatter {
	
	private final FormattingStrategy strategy;

	public TextFormatter(FormattingStrategy strategy) {

		this.strategy = strategy;
	}
	
	public String formatText(String text) {
		
		return strategy.format(text);
	}
}
