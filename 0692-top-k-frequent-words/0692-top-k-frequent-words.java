class WordCount {
    String word;
    int count;
    public WordCount(String word) {
        this.word = word;
        this.count = 0;
    }

    @Override
    public String toString() {
        return word + ":" + count;
    }
}
class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        
        Map<String, WordCount> wordsCount = new HashMap<>();

        for (String word: words) {
            WordCount wordC = wordsCount.getOrDefault(word, new WordCount(word));
            wordC.count += 1;
            wordsCount.put(word, wordC);
        }
        
        PriorityQueue<WordCount> minHeap = new PriorityQueue<>((a, b) -> {
            if (a.count == b.count) {
                return b.word.compareTo(a.word);
            }
            return Integer.compare(a.count, b.count);
        });

        for (WordCount wc: wordsCount.values()) {
            minHeap.add(wc);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        System.out.println(minHeap);

        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().word);
        }
        Collections.reverse(result);
        return result;
    }
}