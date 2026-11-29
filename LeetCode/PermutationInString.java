
import java.util.Arrays;

class PermutationInString {

    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length()) {
            return false;
        }
        int[] auxS1 = getFrequencies(s1, s1.length());
        int[] auxS2 = getFrequencies(s2, s1.length());
        if (Arrays.equals(auxS1, auxS2)) {
            return true;
        }
        int slow = 0;
        for (int fast = s1.length(); fast < s2.length(); fast++) {
            auxS2[(int) s2.charAt(slow) - (int) 'a']--;
            auxS2[(int) s2.charAt(fast) - (int) 'a']++;
            if (Arrays.equals(auxS1, auxS2)) {
                return true;
            }
            slow++;
        }
        return false;
    }

    private int[] getFrequencies(String word, int limit) {
        int[] frequencies = new int[26];
        for (int i = 0; i < limit; i++) {
            frequencies[(int) word.charAt(i) - (int) 'a']++;
        }
        return frequencies;
    }
}
