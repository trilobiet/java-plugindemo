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
		 *    ...
		 *    		
		 * 1: text to handle 
		 *    "Lorem ipsum dolor sit amet consectetur adipiscing... ". 
		 */
		
		if (args.length != 2) {
			
			showHelp();
		}
		else if (args.length == 2 ) {
			
			String strategyName = args[0];
			String text = args[1];
			
			FormattingStrategy strategy = FormattingStrategy.forName(strategyName);
			
			TextFormatter tf = new TextFormatter(strategy);
			String output = tf.formatText(text);
			
			System.out.println("Strategy " + strategyName + ":\n\n" + output);
		}
	}
	
	/**
	 * Displays the help message for the application, including usage instructions
	 * and a list of available formatting strategies.
	 */
	public static void showHelp() {
		
		System.out.println("""
			Arguments:

			   <app> [strategy name] [text]
			   <app>

			Transforms the provided text using the specified formatting strategy.
			Running without arguments displays this help message.

			Example:

			   <app> AllCapsStrategy "Lorem ipsum dolor sit amet, consectetur adipiscing elit"

			Strategy names found:
			"""
		);		
		FormattingStrategy.list().forEach(s -> System.out.println("   - " + s));
	}

}

