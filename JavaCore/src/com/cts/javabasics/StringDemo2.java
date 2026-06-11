package com.cts.javabasics;
import java.util.StringTokenizer;

public class StringDemo2 {

	public static void main(String[] args) {
		String s1 ="apple";
		String s2 = "  Apple  ";
		System.out.println("S1 "+ s1.length());
		System.out.println("S2 " + s2.length());
		s2 = s2.trim();
		System.out.println("s2 " +s2.length());
		System.out.println("s1 equals s2 " + s1.equals(s2));
		System.out.println("s1 equalsignorecase s2 " + s1.equalsIgnoreCase(s2));
		// String Buffer
		StringBuffer sb =new StringBuffer("Hello");
		sb.append("Everyone");
		System.out.println(sb.substring(2));
		System.out.println(sb.substring(2,5));
		System.out.println(sb.charAt(6));
		System.out.println(sb.indexOf("l"));
		System.out.println(sb.indexOf("e",2));
		System.out.println(s1.contains("Everyone"));
		System.out.println(sb.toString());
		System.out.println(sb.replace(1,3,"java"));
		System.out.println(sb.reverse());
		System.out.println(sb.capacity());
		//String Builder: same methods are also applicable 
		String str = "Hello Everyone how are you";
		StringTokenizer st = new StringTokenizer(str," ");
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken());
		}
		
	}

}
