//1. Identify the index of a given value

import java.util.Scanner;
import java.util.Arrays;
//1.Identify the index of a value
public class ArrayPractice {
    public static void main(String[] args) {
        int[] myArray = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};

        System.out.println("       INDEX IDENTIFIER         ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Identify the index of this value: ");
        int target = sc.nextInt();
        boolean seen = false;         //Condition for if number is seen or not
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == target) {
                System.out.println(i);
                seen =true;
                break;
            }
        }
        if (!seen) {
            System.out.println("The number is not in the array");
        }
//2. Swap two values in an array
        System.out.println("         SWAPPING VALUES               ");
        System.out.println("First number to swap: ");
        int firstNum = sc.nextInt();
        System.out.println("Second number to swap: ");
        int secondNum = sc.nextInt();

        boolean swapped = false;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == firstNum) {
                for (int j = 0; j < myArray.length; j++) {
                    if (myArray[j] == secondNum) {  //Create a store variable for the second number so you can interchange
                        int storeSwap = myArray[i];
                        myArray[i] = myArray[j];
                        myArray[j] = storeSwap;
                        swapped = true;
                        break;

                    }
                }
            break;
            }

        }
        if (swapped) System.out.println("Swapped array: " + Arrays.toString(myArray));
        else System.out.println("Number not found for swap");

        //3.Sort an array in ascending or descending order
        System.out.println("      ASCENDING ORDER & DESCENDING ORDER            ");
        int[] originalArray = Arrays.copyOf(myArray, myArray.length);
        Arrays.sort(myArray);
        System.out.println("Ascending order: " + Arrays.toString(myArray));


        for (int i = 0; i < myArray.length / 2; i++) {
            int storedSafe = myArray[i];
            myArray[i] = myArray[myArray.length -1 -i];   //Loop through and store each value in the opposite order
            myArray[myArray.length - 1-i] = storedSafe;

        }

        System.out.println("Descending order: " + Arrays.toString(myArray));



        //4.Linear Search
        System.out.println("      LINEAR SEARCH       ");
        System.out.println("Look for the index of this number: ");
        int linearNumber = sc.nextInt();
        int indexOfNumber = -1;
        for (int i =0; i<originalArray.length; i++) {  //Loop through numbers sequentially
            if (originalArray[i] == linearNumber) {
                indexOfNumber = i;
                break;

            }
        }
        if (indexOfNumber == -1) {
            System.out.println("Linear Search did not find item");
        }else {
            System.out.println("Linear Search has found the index: " + indexOfNumber);
        }
                //5. Binary search

        System.out.println("     BINARY SEARCH       ");
        Arrays.sort(myArray); //Sort in ascending order so the middle can be used to find the number
        System.out.println("Look for the index of this number: ");
        int binaryNumber = sc.nextInt();
        int leftSide = 0;
        int rightSide = myArray.length -1;
        int indexCurrent = -1;

        while (leftSide <= rightSide) {
            int middle = (leftSide +rightSide)/2; //Find the middle for a starting point
            if (myArray[middle] == binaryNumber) {
                indexCurrent = middle;
                break;
            }else if (myArray[middle] < binaryNumber) { //Loop through till the number is found
                leftSide = middle + 1;
            }else {
                rightSide = middle -1;
            }
        }

        if (indexCurrent == -1){
            System.out.println("Number is not in the array after a binary search");
        }else{
            System.out.println("Binary Search (ascending order) found the number at index: " + indexCurrent);
        }


        sc.close();

    }
}


