/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package twitter;

import static org.junit.Assert.*;
import java.time.Instant;
import java.util.*;
import org.junit.Test;

import org.junit.Test;

public class ExtractTest {

    private static final Instant d1 = Instant.parse("2016-02-17T10:00:00Z");
    private static final Instant d2 = Instant.parse("2016-02-17T11:00:00Z");
    private static final Instant d3 = Instant.parse("2016-02-17T12:00:00Z");

    private static final Tweet tweet1 = new Tweet(1, "alyssa", "is it reasonable to talk about rivest so much?", d1);
    private static final Tweet tweet2 = new Tweet(2, "bbitdiddle", "rivest talk in 30 minutes #hype", d2);
    private static final Tweet tweet3 = new Tweet(3, "charlie", "mentioning @Alice and @bob here!", d3);
    private static final Tweet tweet4 = new Tweet(4, "dave", "email me at test@mit.edu @carol", d2);

    @Test(expected = AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // ensure assertions are on (-ea)
    }

    // ---------- TESTS FOR getTimespan() ----------

    @Test
    public void testGetTimespanTwoTweets() {
        Timespan span = Extract.getTimespan(Arrays.asList(tweet1, tweet2));
        assertEquals("expected start", d1, span.getStart());
        assertEquals("expected end", d2, span.getEnd());
    }

    @Test
    public void testGetTimespanUnorderedTweets() {
        Timespan span = Extract.getTimespan(Arrays.asList(tweet2, tweet1));
        assertEquals("expected start", d1, span.getStart());
        assertEquals("expected end", d2, span.getEnd());
    }

    @Test
    public void testGetTimespanSingleTweet() {
        Timespan span = Extract.getTimespan(Arrays.asList(tweet3));
        assertEquals("same start and end", d3, span.getStart());
        assertEquals("same start and end", d3, span.getEnd());
    }

    // ---------- TESTS FOR getMentionedUsers() ----------

    @Test
    public void testGetMentionedUsersNoMention() {
        Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet1, tweet2));
        assertTrue("expected empty set", mentioned.isEmpty());
    }

    @Test
    public void testGetMentionedUsersSingleTweet() {
        Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet3));
        assertEquals("expected 2 mentioned users", new HashSet<>(Arrays.asList("alice", "bob")), mentioned);
    }

    @Test
    public void testGetMentionedUsersCaseInsensitive() {
        Tweet t = new Tweet(5, "user", "@Alice @ALICE @alice", d1);
        Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(t));
        assertEquals("case insensitive", new HashSet<>(Arrays.asList("alice")), mentioned);
    }

    @Test
    public void testGetMentionedUsersWithEmailIgnored() {
        Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(tweet4));
        assertEquals("expected only carol", new HashSet<>(Arrays.asList("carol")), mentioned);
    }

    @Test
    public void testGetMentionedUsersMultipleTweets() {
        Tweet t1 = new Tweet(6, "x", "@Alice", d1);
        Tweet t2 = new Tweet(7, "y", "@bob @alice", d2);
        Set<String> mentioned = Extract.getMentionedUsers(Arrays.asList(t1, t2));
        assertEquals("expected alice and bob", new HashSet<>(Arrays.asList("alice", "bob")), mentioned);
    }
}
