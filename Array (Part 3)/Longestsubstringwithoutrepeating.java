public class Longestsubstringwithoutrepeating {
    //Brute force of Longest Substring Without Repeating
// Given a string s having lowercase characters, find the length of the longest substring without repeating characters.
    public int lengthOfLongestSubstring(String s) {
        if (s.length() == 0) {
            return 0;
        }
        if (s.length() == 1) {
            return 1;
        }
        int max = Integer.MIN_VALUE;
        StringBuilder sb = new StringBuilder();
        int count = 1;
        sb.append(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            for (int j = 0; j < sb.length(); j++) {
                if (sb.charAt(j) != s.charAt(i)) {
                    if (j == sb.length() - 1) {
                        sb.append(s.charAt(i));
                        count = sb.length();
                        break;
                    }
                } else {
                    sb.delete(0, j + 1);
                    sb.append(s.charAt(i));
                    count = sb.length();
                    break;
                }
            }
            if (count > max) {
                max = count;
            }
        }
        return max;

    }

}
