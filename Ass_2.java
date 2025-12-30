package com.index;

import java.util.List;

public class Ass_2 {

	public static void main(String[] args) {
		int[] numbers = {10,15,20,25,30,35,40};
		System.out.println("Even numbers in an array");
		for(int n : numbers) {
			if(n%2 == 0) {
				System.out.print(n+" ");
			}
		}
		System.out.println("\n\nNumbers divisible by 5");
		for(int num : numbers) {
			if(num%5 == 0) {
				System.out.print(num+" " );
			}
		}
		List<Integer> list =List.of(3,8,15,11,20,31);
		System.out.println("\n\nNumbers greater than 15");
		for(int n : list) {
			if(n>15) {
				System.out.println(n);
			}
		}
		System.out.println("\n\nOdd numbers in the list");
		int index = 0;
        while (index < list.size()) { 
            if (list.get(index) % 2 != 0) {   
                System.out.print(list.get(index) + " ");
            }
            index++;
        }
    

	}

}
