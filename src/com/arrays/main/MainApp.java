package com.arrays.main;

import com.arrays.FirstMissingPositive;
import com.arrays.LengthOfLastWord;

public class MainApp {

	public static void main(String[] args) {

		System.out.println("DSA Practice – Jan 2026");

		System.out.println("Length Of Last Word: " + LengthOfLastWord.lengthOfLastWord("Hello World"));

		int[] nums = { 3, 4, -1, 1 };
		System.out.println("First Missing Positive: " + FirstMissingPositive.firstMissingPositive(nums));
	}
}
