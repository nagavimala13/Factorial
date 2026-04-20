package com.fact;

public class Fact {
	public static int getFact(int number) {
		if(number == 0 || number == 1) {
			return 1;
		}else {
			return number * getFact(number-1);
		}
	}
}
