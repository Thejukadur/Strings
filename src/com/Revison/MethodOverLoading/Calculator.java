package com.Revison.MethodOverLoading;

public class Calculator {
	public void calculate(int a, int b) {
		System.out.println("Sum of two inmtegers is " + (a + b));
	}
	public void calculate(double a, double b) {
		System.out.println("Sum of two double values are" + (a + b));
	}
	
	public void calculate(int a, int b, int c) {
		System.out.println("Sum of two inmtegers is " + (a + b + c));
	}

}
