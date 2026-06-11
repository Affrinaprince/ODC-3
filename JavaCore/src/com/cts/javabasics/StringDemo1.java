package com.cts.javabasics;

public class StringDemo1 {

	public static void main(String[] args) {
		String s1 = "Welcome";
		String s2 = "Welcome";
		String s3 = new String("Welcome");
		System.out.println("s1 == s2 = " + (s1==s2));
		System.out.println("s1 == s3 = " + (s1==s3));
		System.out.println("s1 equals s2 " + (s1.equals(s2)));
		System.out.println("s1 equals s3 " + (s2.equals(s3)));
	}

}
