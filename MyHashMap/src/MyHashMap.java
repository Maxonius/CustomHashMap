import java.util.*;

public class MyHashMap<K, V> {

    // Начальный размер массива
    private static final int INITIAL_CAPACITY = 16;

    // Коэффициент загрузки
    private static final double LOAD_FACTOR = 0.75;

    // Массив корзин
    private Node<K, V>[] buckets;

    // Количество элементов в мапе
    private int size;

    // Текущий порог для ресайза
    private int threshold;

    /**
     * Внутренний класс узла
     */
    private static class Node<K, V> {
        final int hash;
        final K key;
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }

    /**
     * Конструктор по умолчанию
     */
    public MyHashMap() {
        this.buckets = new Node[INITIAL_CAPACITY];
        this.threshold = (int) (INITIAL_CAPACITY * LOAD_FACTOR);
        this.size = 0;
    }

    /**
     * Конструктор с указанием начальной ёмкости
     */
    public MyHashMap(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Начальная ёмкость должна быть > 0");
        }
        this.buckets = new Node[initialCapacity];
        this.threshold = (int) (initialCapacity * LOAD_FACTOR);
        this.size = 0;
    }

    /**
     * Вычисление хеша ключа
     */
    private int hash(K key) {
        return key == null ? 0 : key.hashCode() ^ (key.hashCode() >>> 16);
    }

    /**
     * Получение индекса корзины по хешу
     */
    private int getBucketIndex(int hash) {
        return hash & (buckets.length - 1); // Эквивалентно hash % buckets.length
    }

    /**
     * Добавление или обновление значения по ключу
     */
    public V put(K key, V value) {
        if (size >= threshold) {
            resize();
        }

        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> currentNode = buckets[index];

        if (currentNode == null) {
            buckets[index] = new Node<>(hash, key, value, null);
            size++;
            return null;
        }

        Node<K, V> previousNode = null;
        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {
                V oldValue = currentNode.value;
                currentNode.value = value;
                return oldValue;
            }
            previousNode = currentNode;
            currentNode = currentNode.next;
        }

        previousNode.next = new Node<>(hash, key, value, null);
        size++;
        return null;
    }

    /**
     * Получение значения по ключу
     */
    public V get(K key) {
        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> currentNode = buckets[index];

        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {
                return currentNode.value;
            }
            currentNode = currentNode.next;
        }

        return null;
    }

    /**
     * Проверка наличия ключа
     */
    public boolean containsKey(K key) {
        return get(key) != null || (key == null && get(key) == null && getNode(key) != null);
    }

    /**
     * Вспомогательный метод для поиска узла по ключу
     */
    private Node<K, V> getNode(K key) {
        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> currentNode = buckets[index];

        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {
                return currentNode;
            }
            currentNode = currentNode.next;
        }
        return null;
    }

    /**
     * Удаление элемента по ключу
     */
    public V remove(K key) {
        int hash = hash(key);
        int index = getBucketIndex(hash);
        Node<K, V> currentNode = buckets[index];
        Node<K, V> previousNode = null;

        while (currentNode != null) {
            if (currentNode.hash == hash &&
                    (currentNode.key == key || (key != null && key.equals(currentNode.key)))) {

                V removedValue = currentNode.value;

                if (previousNode == null) {
                    buckets[index] = currentNode.next;
                }
                else {
                    previousNode.next = currentNode.next;
                }

                size--;
                return removedValue;
            }

            previousNode = currentNode;
            currentNode = currentNode.next;
        }

        return null;
    }

    /**
     * Увеличение размера массива
     */
    private void resize() {
        Node<K, V>[] oldBuckets = buckets;
        int newCapacity = oldBuckets.length * 2;
        Node<K, V>[] newBuckets = new Node[newCapacity];

        for (Node<K, V> node : oldBuckets) {
            while (node != null) {
                Node<K, V> nextNode = node.next;

                int newIndex = node.hash & (newCapacity - 1);

                node.next = newBuckets[newIndex];
                newBuckets[newIndex] = node;

                node = nextNode;
            }
        }

        buckets = newBuckets;
        threshold = (int) (newCapacity * LOAD_FACTOR);
    }

    /**
     * Количество элементов в мапе
     */
    public int size() {
        return size;
    }

    /**
     * Проверка на пустоту
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Очистка мапы
     */
    public void clear() {
        Arrays.fill(buckets, null);
        size = 0;
    }

    /**
     * Получение всех ключей
     */
    public Set<K> keySet() {
        Set<K> keys = new HashSet<>();
        for (Node<K, V> node : buckets) {
            while (node != null) {
                keys.add(node.key);
                node = node.next;
            }
        }
        return keys;
    }

    /**
     * Получение всех значений
     */
    public Collection<V> values() {
        List<V> values = new ArrayList<>();
        for (Node<K, V> node : buckets) {
            while (node != null) {
                values.add(node.value);
                node = node.next;
            }
        }
        return values;
    }

    /**
     * Получение всех пар ключ-значение
     */
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> entries = new HashSet<>();
        for (Node<K, V> node : buckets) {
            while (node != null) {
                entries.add(new AbstractMap.SimpleEntry<>(node.key, node.value));
                node = node.next;
            }
        }
        return entries;
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "{}";
        }

        StringBuilder sb = new StringBuilder("{");
        boolean first = true;

        for (Node<K, V> node : buckets) {
            while (node != null) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(node.key).append("=").append(node.value);
                first = false;
                node = node.next;
            }
        }

        sb.append("}");
        return sb.toString();
    }
}