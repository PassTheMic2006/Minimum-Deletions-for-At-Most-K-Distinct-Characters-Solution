import java.util.Arrays;

// Slightly Expanded on For Letters (Upper Case and Lower Case) and Digits (From 0 to 9)

class Solution {
    public int minDeletion(String s, int k) {
        int[] frequency = new int[62]; // Includes 26 Upper & Lower Case Letters + 10 Digits
        int count = 0;

        for (int i = 0; i < s.length(); i++) { // Frequency Table For Characters in String
            int index = mapChar(s.charAt(i)); // 

            if (index == -1) {
                throw new IllegalArgumentException("Characters Not Accepted"); // For Nonalphabetical or Numerical Symbols and Characters
            }

            if (frequency[index] == 0) { // If Frequency is Zero, A Unique Character is Found
                count++;
            }
            frequency[index] += 1; // Increase Frequency
        }

        if (count <= k) { // If Amount of Present Characters <= Count, Nothing Left To Do
            return 0;
        }

        Arrays.sort(frequency); // Sort From Min. to Max.
        int delete = 0; // Minimum Deletions Made

        for (int i = 0; i < frequency.length && count > k; i++) { // Iterate Until Array is Complete
            if (frequency[i] != 0) {
                delete += frequency[i]; // Add Frequency of To Be Deleted Characters
                count--; // One Unique Frequency is Removed
            }
        }
        return delete; // Return Deleted Amount of Frequencies
    }

    private int mapChar(char c) { // Character Map For What is Allowed/Accepted
        if (c >= 'a' && c <= 'z') {
            return c - 'a';
        }
        if (c >= 'A' && c <= 'Z') {
            return 26 + (c - 'A');
        }
        if (c >= '0' && c <= '9') {
            return 52 + (c - '0');
        }
        return -1; // Character is Not an Upper Case or Lower Case Letter, or Isn't a Digit
    }
}