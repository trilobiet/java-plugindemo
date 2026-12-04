package com.trilobiet.pluginproject.formatting;

import com.trilobiet.pluginproject.FormattingStrategy;

public final class UnderlineStrategy implements FormattingStrategy {

	@Override
	public String format(String s) {

		return s.toUpperCase() + "\n" + "=".repeat(s.length());
	}
}
