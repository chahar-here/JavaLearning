package arrays;

import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
//        int size;
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the size of Array: ");
//        size = sc.nextInt();
//
//        int arr[] = new int[size];
//
//        // Taking Input for array
//        for(int count=1; count<=size; count++){
//            int index = count-1;
//            System.out.println("Enter the value of Index: " + index);
//            arr[index] = sc.nextInt();
//        }
//
//        // Printing the array
//        System.out.print("Here is your array: ");
//        for(int index=0; index<=size-1; index++){
//            System.out.print(arr[index] + " ");
//        }
//        System.out.println();
//
//        // Sum of the array
//        int sum = 0;
//        for(int num: arr){
//            sum = sum + num;
//        }
//        System.out.println("Here is your sum of array: " + sum);
//
//        // Multiplication of the array
//        int multiply = 1;
//        for(int num: arr){
//            multiply = multiply * num;
//        }
//        System.out.println("Here is your product of array: " + sum);

        // Minimum value of an array
//        int arr[] = {100,2,50,10,40,15,20};
//        // Min value of Integer
//        System.out.println(Integer.MAX_VALUE);
//        int mini = Integer.MAX_VALUE;
//        int max = Integer.MIN_VALUE;
//        for(int num: arr){
//            if(num < mini){
//                mini = num;
//            }
//            if(num > max){
//                max = num;
//            }
//        }
//        System.out.println("Minimum value of array is: " + mini);
//        System.out.println("Maximum value of array is: " + max);

        // MultiDimensional array[2D]

        //Defining 2D array of 2 rows and 3 cols
        int arr[][] = new int[2][3];

        // Initializing a 2D array
        int arrr[][] = {
                {1,2,3},
                {10,20,30},
                {100,200,300}
        };
        // accessing elements using for each loop
//        for(int[] temp: arrr){
//            for(int num: temp){
//                System.out.println(num);
//            }
//        }

        // using for loop + // sum of all elements of 2D Array
        int rowSize = arrr.length;
        int colSize = arrr[0].length;
        int sum = 0;
        for(int row=0; row<rowSize; row++){
            for(int col=0; col<colSize; col++){
                System.out.print(arrr[row][col] + " ");
                sum += arrr[row][col];
            }
            System.out.println();
        }
        System.out.println("Sum of all element of 2D array: "+sum);

        // sum of all elements of 2D Array
        
    }
}
