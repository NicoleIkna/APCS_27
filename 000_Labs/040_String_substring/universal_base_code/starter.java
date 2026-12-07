/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		BaseClass test = new BaseClass();
		
		System.out.println("Enter a word:");
		String s = sc.nextLine();
		System.out.println("Letter by letter: ");
		
		int y = 0;
		int m = 1;
		
		for(int i = 0; i<s.length(); i++){
		String x = s.substring(y,m);
		System.out.println(i + " " + x);
		y++;
		m++;
		}


		
	}
}
