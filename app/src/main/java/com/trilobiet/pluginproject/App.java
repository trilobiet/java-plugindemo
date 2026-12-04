package com.trilobiet.pluginproject;

public class App {
	
	public static void main(String[] args) throws Exception {

		/*
		 * Arguments:
		 * 
		 * 0: strategy name
		 *    AllCapsStrategy
		 *    ReverseStrategy
		 *    UnderlineStrategy
		 *    		
		 * 1: text to handle 
		 *    "Lorem ipsum dolor sit amet consectetur adipiscing... ". 
		 */

		String strategyName = args[0];
		String text = args[1];

		print(strategyName, text);
	}

	
	public static void print(String strategyName, String text) {
	
		FormattingStrategy strategy = FormattingStrategy.getFor(strategyName);
		String output = strategy.format(text);
		
		System.out.println("Strategy " + strategyName + ":\n\n" + output);
	}

}

