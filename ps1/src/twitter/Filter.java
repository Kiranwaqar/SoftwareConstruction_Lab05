package twitter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Filter consists of methods that filter a list of tweets for those matching a
 * condition.
 *
 * DO NOT change the method signatures and specifications of these methods, but
 * you should implement their method bodies, and you may add new public or
 * private methods or classes if you like.
 */
public class Filter {

    /**
     * Find tweets written by a particular user.
     */
    public static List<Tweet> writtenBy(List<Tweet> tweets, String username) {
        List<Tweet> result = new ArrayList<>();
        for (Tweet t : tweets) {
            if (t.getAuthor().equalsIgnoreCase(username)) { // case-insensitive match
                result.add(t);
            }
        }
        return result;
    }

    /**
     * Find tweets that were sent during a particular timespan.
     */
    public static List<Tweet> inTimespan(List<Tweet> tweets, Timespan timespan) {
        List<Tweet> result = new ArrayList<>();
        Instant start = timespan.getStart();
        Instant end = timespan.getEnd();

        for (Tweet t : tweets) {
            Instant timestamp = t.getTimestamp();
            if ((timestamp.equals(start) || timestamp.isAfter(start)) &&
                    (timestamp.equals(end) || timestamp.isBefore(end))) {
                result.add(t);
            }
        }

        return result;
    }

    /**
     * Find tweets that contain certain words.
     */
    public static List<Tweet> containing(List<Tweet> tweets, List<String> words) {
        List<Tweet> result = new ArrayList<>();

        // Convert words to lowercase for case-insensitive comparison
        Set<String> lowerWords = new HashSet<>();
        for (String w : words) {
            lowerWords.add(w.toLowerCase());
        }

        for (Tweet t : tweets) {
            String text = t.getText().toLowerCase();
            for (String word : lowerWords) {
                // split tweet into words and check if any matches
                for (String tweetWord : text.split("\\s+")) {
                    if (tweetWord.equals(word) || tweetWord.contains(word)) {
                        result.add(t);
                        // stop checking further once one word matches
                        word = null;
                        break;
                    }
                }
                if (word == null) break;
            }
        }

        return result;
    }
}
