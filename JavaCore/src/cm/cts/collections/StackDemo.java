package cm.cts.collections;

import java.util.Stack;


public class StackDemo {

	public static void main(String[] args) {
		Stack<String> st = new Stack<>();
		st.push("A");
		st.push("B");
		System.out.println(st);
		System.out.println(st.search("A"));

	}

}
