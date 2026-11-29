
public class MaximumNumberOfVowelsInASubstringOfGivenLength {

    public int maxVowels(String s, int k) {
        char[] chars = s.toCharArray();
        int[] vowels = new int[128];
        vowels['a']++;
        vowels['e']++;
        vowels['i']++;
        vowels['o']++;
        vowels['u']++;
        int max = 0;
        for (int i = 0; i < k; i++) {
            if (vowels[chars[i]] == 1) {
                max++;
            }
        }

        int count = max;
        int slow = 0;
        for (int fast = k; fast < chars.length; fast++) {
            if (vowels[chars[fast]] == 1) {
                count++;
            }
            if (vowels[chars[slow]] == 1) {
                count--;
            }
            if (count == k) {
                return k;
            } else {
                if (max < count) {
                    max = count;
                }
            }
            slow++;
        }
        return max;
    }
}
