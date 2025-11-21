//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

//    Problem Statement:
//    Task:
//    Objective
//    Build a program that generates a numeric grid and performs selective analysis based
//    on user input.
//            Requirements
//    Part 1: Grid Generation
//    1. Get a number input from the user (N)
//    2. Create an NxN grid comprising of random even numbers between 2 and 20
//            (including those two numbers)
//            3. Display the grid in the exact format shown in step 1.
//            4. Ask the user to select a number between 2 and 20 (X)
//            5. Now redraw the grid with the above number (X) selected and highlighted in the
//    format shown in Step 2.
//            6. Also print the number of times the given number (X) has occurred the grid
//    (NxN)
//            7. Handle the edge cases and incorrect entries( Eg: “foo” and out-of-range entries)
//    8. The program should be able to run in a terminal and be able to get input from
//    the user and respond to those input.
//    9. The exact output of the grid should match the outputs given below.

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size (for N❌N array): ");
        int n=sc.nextInt();
        System.out.println("\nGenerated 2D array:");
        int[][] arr=task(n);
        System.out.print("Enter a number to highlight (even number 2-20): ");
        int search=sc.nextInt();
        System.out.println();
        solution(arr,search);
    }
    public static int[][] task(int n){
        int [][] arr=new int [n][n];
        int range=(19-2)+1; //(max-min)+1
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int data=(int)((Math.random()*range)+2);
                arr[i][j]= data%2==0?data:data+1;
            }
        }
        for(int i=0;i<n;i++){
            if(i==0) {
                int tempj = 0;
                for (int p = 0; p < n; p++) {
                    if(p==0) System.out.print("    ");

                    if(tempj<10) System.out.print("  " + i + "" + (tempj++)+" ");
                    else  System.out.print("  " + (tempj++)+" ");

                }
                System.out.println();
                for (int q = 0; q < n; q++) {
                    if (q == 0) System.out.print("    ");
                    System.out.print("+----");
                }
                System.out.println("+");
            }

            for(int j=0;j<n;j++){


                    if(j==0)
                        if(i<10) System.out.print(j+""+i+" ");
                        else System.out.print(i+" ");
                    if(arr[i][j]/10==0 )System.out.print(" |  "+(arr[i][j]));
                    else System.out.print(" | "+(arr[i][j]));

            }
                System.out.println(" |");
                for (int q = 0; q < n; q++) {
                    if (q == 0) System.out.print("    ");
                    System.out.print("+----");
                }
                System.out.println("+");

        }return arr;
    }
    public static void solution(int[][]arr,int target){
        int count=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(i==0) {
                int tempj = 0;
                for (int p = 0; p < n; p++) {
                    if(p==0) System.out.print("    ");
                    System.out.print("  " + i + "" + (tempj++)+" ");

                }
                System.out.println();
                for (int q = 0; q < n; q++) {
                    if (q == 0) System.out.print("    ");
                    System.out.print("+----");
                }
                System.out.println("+");
            }

            for(int j=0;j<n;j++){


                if(j==0 )
                    if(i<10) System.out.print(j+""+i+"  ");
                    else System.out.print(i+"  ");
                if(arr[i][j]/10==0 ){
                    if(arr[i][j]==target) {
                        count++;
                        System.out.print("| ["+(arr[i][j])+"]");
                    }
                    else System.out.print("|  "+(arr[i][j])+" ");
                }
                else {
                    if(arr[i][j]==target) {
                        count++;
                        System.out.print("|["+(arr[i][j])+"]");
                    }
                    else System.out.print("| "+(arr[i][j])+" ");
                }
//                System.out.print("|"+(arr[i][j]));

            }
            System.out.println("|");
            for (int q = 0; q < n; q++) {
                if (q == 0) System.out.print("    ");
                System.out.print("+----");
            }
            System.out.println("+");

        }
        System.out.println("Number "+target+" appeared "+count+" time(s)");
    }
}