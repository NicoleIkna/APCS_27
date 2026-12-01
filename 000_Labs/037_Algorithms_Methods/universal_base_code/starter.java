/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] arr1 = new int[100];
		for(int m = 0; m<arr1.length; m++){
			arr1[m] = (int) (Math.random()*100 + 1);
		}

		toStringArray(arr1);
		
		
		System.out.println("The maximum of 100 random numbers is: " + getArrayMax(arr1));
		System.out.println("The minimum of 100 random numbers is: " + getArrayMin(arr1));
		System.out.println("The average of 100 random numbers is: " + getArrayAverage(arr1));
	}
	
	
	public static void toStringArray(int[] arr1){
		for(int i = 0; i<arr1.length; i++){
			System.out.println(arr1[i]);
		}
	}

	public static int getArrayAverage(int[] arr1){
		int sum = 0;
		for(int j = 0; j<arr1.length-1; j++){
			sum += arr1[j];
		}
		int avg = (int) (sum / arr1.length);
		return avg;
	}
	
	public static int getArrayMax(int[] arr1){
		int max = arr1[0];
		for(int n = 0; n<arr1.length; n++){
			if(arr1[n]>max){
				max = arr1[n];
			}
		}
		return max;
	}

	public static int getArrayMin(int[] arr1){
		int min = arr1[0];
		for(int k = 99; k<arr1.length-1; k--){
			if(arr1[k]<min){
				min = arr1[k];
			}
		}
		return min;
	}
	

}
