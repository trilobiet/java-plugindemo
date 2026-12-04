package com.trilobiet.pluginproject.formatting;

import com.trilobiet.pluginproject.FormattingStrategy;

public final class AllCapsStrategy implements FormattingStrategy {

	@Override
	public String format(String s) {
		
		return s.toUpperCase();
	}
}
