import java.util.*;
class Twitter {
    private static int time = 0;
    private static class Tweet {
        int id;
        int time;
        Tweet next;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }
    private Map<Integer, Tweet> tweets = new HashMap<>();
    private Map<Integer, Set<Integer>> following = new HashMap<>();
    public Twitter() {
    }
    public void postTweet(int userId, int tweetId) {
        Tweet tweet = new Tweet(tweetId, time++);
        tweet.next = tweets.get(userId);
        tweets.put(userId, tweet);
    }
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.time - a.time);
        if (tweets.get(userId) != null) {
            pq.offer(tweets.get(userId));
        }
        if (following.get(userId) != null) {
            for (int followee : following.get(userId)) {
                if (tweets.get(followee) != null) {
                    pq.offer(tweets.get(followee));
                }
            }
        }
        while (!pq.isEmpty() && res.size() < 10) {
            Tweet curr = pq.poll();
            res.add(curr.id);
            if (curr.next != null) {
                pq.offer(curr.next);
            }
        }
        return res;
    }
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        if (following.get(followerId) != null) {
            following.get(followerId).remove(followeeId);
        }
    }
}