import java.util.LinkedHashMap;
import java.util.Map;

public class LruCache {
    static class Cache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        Cache(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;
        }
    }

    public static void main(String[] args) {
        Cache<Integer, String> cache = new Cache<>(3);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        cache.get(1); // 1 becomes most recently used
        cache.put(4, "D"); // evicts 2
        System.out.println("LRU Cache contents (oldest -> newest): " + cache);
    }
}
