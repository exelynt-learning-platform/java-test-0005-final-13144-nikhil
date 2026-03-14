package com.Test;

public class JavaTest0005 {

	public static void printPattern() {
		int num = 1;
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(num++ +" ");	
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		printPattern();
	}
}
