import java.util.LinkedList;

public class HashTableChaining {
    static class Entry {
        String key;
        int value;
        Entry(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final LinkedList<Entry>[] buckets;

    @SuppressWarnings("unchecked")
    public HashTableChaining(int capacity) {
        buckets = new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) buckets[i] = new LinkedList<>();
    }

    private int index(String key) {
        return Math.floorMod(key.hashCode(), buckets.length);
    }

    public void put(String key, int value) {
        LinkedList<Entry> bucket = buckets[index(key)];
        for (Entry e : bucket) {
            if (e.key.equals(key)) {
                e.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public Integer get(String key) {
        for (Entry e : buckets[index(key)]) {
            if (e.key.equals(key)) return e.value;
        }
        return null;
    }

    public boolean remove(String key) {
        return buckets[index(key)].removeIf(e -> e.key.equals(key));
    }

    public static void main(String[] args) {
        HashTableChaining map = new HashTableChaining(7);
        map.put("Java", 1995);
        map.put("Scala", 2004);
        map.put("Kotlin", 2011);
        System.out.println("Java -> " + map.get("Java"));
        System.out.println("Kotlin -> " + map.get("Kotlin"));
        map.remove("Scala");
        System.out.println("Scala after remove -> " + map.get("Scala"));
    }
}
