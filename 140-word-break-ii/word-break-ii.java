import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String word : wordDict) {
            if (word.length() > maxLen) {
                maxLen = word.length();
            }
        }
        int n = s.length();
        boolean[] canBreak = new boolean[n + 1];
        canBreak[0] = true;
        for (int i = 1; i <= n; i++) {
            int startIdx = Math.max(0, i - maxLen);
            for (int j = startIdx; j < i; j++) {
                if (canBreak[j] && dict.contains(s.substring(j, i))) {
                    canBreak[i] = true;
                    break;
                }
            }
        }

        if (!canBreak[n]) {
            return new ArrayList<>();
        }

        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, maxLen, memo);
    }
    private List<String> dfs(String s, int start, Set<String> dict,
                             int maxLen, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }
        List<String> sentences = new ArrayList<>();
        if (start == s.length()) {
            sentences.add("");
            return sentences;
        }
        int endLimit = Math.min(s.length(), start + maxLen);
        for (int end = start + 1; end <= endLimit; end++) {
            String word = s.substring(start, end);
            if (!dict.contains(word)) {
                continue;
            }
            List<String> suffixes = dfs(s, end, dict, maxLen, memo);
            for (String suffix : suffixes) {
                if (suffix.isEmpty()) {
                    sentences.add(word);
                } else {
                    sentences.add(word + " " + suffix);
                }
            }
        }
        memo.put(start, sentences);
        return sentences;
    }
}