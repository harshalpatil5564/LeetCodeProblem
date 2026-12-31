// Problem: CASH
// Platform: codechef
// Language: Java​
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/1to2stars/LP1TO202/problems/CASH?tab=statement
// Solved on: 2026-12-31T18:21:52.964Z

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
                        int N = sc.nextInt();
                        long K = sc.nextLong();
                        int arr[] = new int[N];
                        long sum = 0;
                        for (int i = 0; i < N; i++) {
                                arr[i] = sc.nextInt();
                                sum = sum + arr[i];

                        }
                        System.out.println(sum % K);

                }


        }
}