package com.arrays.strings;

public class LengthOfLastWord {

	public static int lengthOfLastWord(String s) {
		int len = 0, i = s.length() - 1;

		while (i >= 0 && s.charAt(i) == ' ')
			i--;
		while (i >= 0 && s.charAt(i) != ' ') {
			len++;
			i--;
		}
		return len;
	}
}
