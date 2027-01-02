// https://takeuforward.org/practice/dsa/count-vowels-consonants-and-spaces-in-a-string
import java.util.Arrays;
public class countVowelsConsonantsSpaces {

    public int[] countVowelsConsonantsSpaces(String str) {
        int vowel = 0;
        int space = 0;
        int consonent = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            char lower = Character.toLowerCase(ch);
            if (ch == ' ') {
                space++;
            } else if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                vowel++;
            } else if (lower >= 'a' && lower <= 'z') {
                consonent++;
            } else {
            }
        }

        int[] arr = new int[3];
        arr[0] = vowel;
        arr[1] = consonent;
        arr[2] = space;
        return arr;
    }

    public static void main(String[] args) {
        countVowelsConsonantsSpaces sol = new countVowelsConsonantsSpaces();
        System.out.println(Arrays.toString(sol.countVowelsConsonantsSpaces("Take u forward is Awesome")));
        System.out.println(Arrays.toString(sol.countVowelsConsonantsSpaces("India won the cricket match")));
        System.out.println(Arrays.toString(sol.countVowelsConsonantsSpaces("A E I O U")));
    }

}
