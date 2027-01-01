// Problem: MAX_DIFF
// Platform: codechef
// Language: import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here

	}
}
// Verdict: Accepted
// URL: https://www.codechef.com/practice/course/1to2stars/LP1TO201/problems/MAX_DIFF?tab=Help
// Solved on: 2027-01-01T17:44:10.602Z

import java.util.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner scanner = new Scanner(System.in);
        
        // Check if there are any test cases to process
        if (scanner.hasNextInt()) {
            int t = scanner.nextInt();
            
            while (t-- > 0) {
                int n = scanner.nextInt();
                int s = scanner.nextInt();
                
                // If the sum is less than or equal to n, 
                // we can set T1 = 0 and T2 = S, giving a max difference of S.
                if (s <= n) {
                    System.out.println(s);
                } else {
                    // Otherwise, one of the values must be capped at n.
                    // T2 = n and T1 = s - n, giving a difference of 2*n - s.
                    System.out.println(2 * n - s);
                }
            }
        }
        
        scanner.close();
    }
}