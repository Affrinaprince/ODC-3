package com.cts.javabasics;
import java.util.*;
public class AarrayDemo1 {

	public static void main(String[] args) {
		int a[];
		a= new int[10];
		Scanner sc = new Scanner(System.in);
		Date dt = new Date();
		System.out.println("Enter 10 elements");
		for(int i=0;i<10;i++) {
			a[i]= sc.nextInt();
		}
		for(int x:a) {
			System.out.println(x);
		}
		System.out.println(dt);
	}

}
