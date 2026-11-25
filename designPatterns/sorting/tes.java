package sorting;

import java.util.*;
import java.io.*;

public class tes {

    static final int MOD = 1000000007;
    
    public static int countSecuredStrings(String s, String t) {
        int m = t.length();
        int n = s.length();
        
        // dp_eq[j] = number of subsequences that are exactly matching t[0...j-1]
        long[] dp_eq = new long[m + 1];
        dp_eq[0] = 1;  // empty subsequence (matches empty prefix)
        
        // dp_g = number of subsequences already determined to be lexicographically greater than t
        long dp_g = 0;
        
        // Process each character in s
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            
            // New arrays for the next state
            long[] new_dp_eq = new long[m + 1];
            long new_dp_g = dp_g; // Skip option: all previously greater subsequences are carried forward
            
            // Also carry forward the equal state (skip s[i])
            for (int j = 0; j <= m; j++) {
                new_dp_eq[j] = (new_dp_eq[j] + dp_eq[j]) % MOD;
            }
            
            // "Take" option: extend each subsequence with current character c
            // Extend from the equal state
            for (int j = 0; j <= m; j++) {
                long ways = dp_eq[j];
                if (ways == 0) continue;
                
                if (j < m) {
                    // Compare the current character with the next character in t
                    if (c == t.charAt(j)) {
                        // Continue matching t
                        new_dp_eq[j + 1] = (new_dp_eq[j + 1] + ways) % MOD;
                    } else if (c > t.charAt(j)) {
                        // First divergence: subsequence becomes greater than t
                        new_dp_g = (new_dp_g + ways) % MOD;
                    }
                    // If c < t.charAt(j), the subsequence becomes lexicographically smaller: discard
                } else {
                    // j == m means the subsequence so far is exactly t.
                    // Appending any letter makes it longer, so lexicographically greater.
                    new_dp_g = (new_dp_g + ways) % MOD;
                }
            }
            
            // Extend from already greater subsequences.
            // Appending any character keeps them in the greater state.
            new_dp_g = (new_dp_g + dp_g) % MOD;
            
            // Update dp arrays for the next iteration
            dp_eq = new_dp_eq;
            dp_g = new_dp_g;
        }
        
        // dp_g holds the count of subsequences lexicographically greater than t.
        return (int) dp_g;
    }
    
    // Sample main method for testing
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        // Read input strings
        String s = in.nextLine().trim();
        String t = in.nextLine().trim();
        
        // Compute and output the result
        System.out.println(countSecuredStrings(s, t));
        
        in.close();
    }
}
