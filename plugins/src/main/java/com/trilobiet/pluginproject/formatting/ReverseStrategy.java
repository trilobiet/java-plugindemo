package com.trilobiet.pluginproject.formatting;

import com.trilobiet.pluginproject.FormattingStrategy;

public final class ReverseStrategy implements FormattingStrategy {

	@Override
	public String format(String s) {
		
		return new StringBuilder(s).reverse().toString();
	}

}
