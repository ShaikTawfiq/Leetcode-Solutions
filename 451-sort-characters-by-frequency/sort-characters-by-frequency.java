import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public String frequencySort(String s) {
        int n = s.length();
        Map<Character, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        List<Character>[] buckets = new List[n + 1];
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            char ch = entry.getKey();
            int freq = entry.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(ch);
        }

        StringBuilder result = new StringBuilder(n);
        for (int f = n; f >= 1; f--) {
            if (buckets[f] != null) {
                for (char ch : buckets[f]) {
                    for (int count = 0; count < f; count++) {
                        result.append(ch);
                    }
                }
            }
        }

        return result.toString();
    }
}