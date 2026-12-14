public class AnagramSorter {

    public static void main(String[] args) {
        String[] words = {"spa", "owl", "good", "asp", "sap", "low"};

        //sorts alphabetically
        for (int i = 0; i < words.length - 1; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].compareToIgnoreCase(words[j]) > 0) {
                    String temp = words[i];
                    words[i] = words[j];
                    words[j] = temp;
                }
            }
        }

        //prints anagrams that have other anagrams in array
        for (int i = 0; i < words.length; i++) {
            boolean hasMatch = false;
            for (int j = 0; j < words.length; j++) {
                if (i != j && isAnagram(words[i], words[j])) {
                    hasMatch = true;
                    break;
                }
            }
            if (hasMatch) {
                System.out.print(words[i] + " ");
            }
        }
    }

    //checks letters
    public static boolean isAnagram(String a, String b) {
        a = a.toLowerCase();
        b = b.toLowerCase();

        if (a.length() != b.length()) return false;

        int[] letterCounts = new int[26];

        for (int i = 0; i < a.length(); i++) {
            letterCounts[a.charAt(i) - 'a']++;
            letterCounts[b.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (letterCounts[i] != 0) return false;
        }
        return true;
    }
}