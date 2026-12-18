/* WordStats.java  --  S3.23 Part C (Day 57).  YOURS TO FINISH.
 *
 * Part C is the opposite of Part A: here you SHOULD use Java's own
 * HashSet and HashMap (java.util).  Every word is already lower case.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class WordStats {

    /** Each different word once.  {"to","be","or","not","to","be"} -> {be, not, or, to} */
    public static HashSet<String> distinctWords(String[] words) {
        HashSet<String> result = new HashSet<String>();
        for (String w : words) {
            result.add(w);
        }
        return result;
    }

    /** How many times each word appears.  {"to","be","to"} -> {to=2, be=1} */
    public static HashMap<String, Integer> countWords(String[] words) {
        HashMap<String, Integer> counts = new HashMap<String, Integer>();
        for (String w : words) {
            counts.put(w, counts.getOrDefault(w, 0) + 1);
        }
        return counts;
    }

    /** The word that appears most often.  If two or more tie, the one that comes
     * FIRST alphabetically (use compareTo).  An empty array gives null. */
    public static String mostCommon(String[] words) {
        if (words == null || words.length == 0) {
            return null;
        }
        HashMap<String, Integer> counts = countWords(words);
        String bestWord = null;
        int bestCount = 0;

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            if (count > bestCount || (count == bestCount && word.compareTo(bestWord) < 0)) {
                bestWord = word;
                bestCount = count;
            }
        }
        return bestWord;
    }

    /** The words that appear in BOTH arrays, each once.
     * Neither array may change. */
    public static HashSet<String> sharedWords(String[] a, String[] b) {
        HashSet<String> setA = distinctWords(a);
        HashSet<String> shared = new HashSet<String>();
        for (String w : b) {
            if (setA.contains(w)) {
                shared.add(w);
            }
        }
        return shared;
    }
}
