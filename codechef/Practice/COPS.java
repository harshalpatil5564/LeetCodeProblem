// Problem: COPS
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/1to2stars/LP1TO202/problems/COPS?tab=statement
// Solved on: 2026-12-31T17:32:49.249Z

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
        public static void main(String[] args) throws java.lang.Exception
        {
                // your code goes here
                Scanner sc = new Scanner(System.in);
                int t = sc.nextInt();

                while (t--> 0) {
                        int M = sc.nextInt();
                        int x = sc.nextInt();
                        int y = sc.nextInt();
                        int count = 0;
                        int A1 = 0;
                        int A2 = 0;
                        int arr[] = new int[M];
                        int arr1[] = new int[101];
                        for (int i = 0; i < M; i++) {
                                arr[i] = sc.nextInt();
                        }
                        for (int i = 0; i < M; i++) {
                                A1 = arr[i] + (x * y);
                                A2 = arr[i] - (x * y);
                                if (A2 < 0) {
                                        A2 = 1;
                                }

                                if (A1 > 100) {
                                        A1 = 100;
                                }


                                for (int h = A2; h < A1; h++) {
                                        arr1[h] = 1;
                                }
                        }
                        for (int k = 1; k <= 100; k++) {
                                if (arr1[k] == 0) {
                                        count++;
                                }

                        }
                        System.out.println(count);

                }


        }
}