public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование MyHashMap ===\n");

        MyHashMap<String, Integer> map = new MyHashMap<>();

        // === ТЕСТ PUT ===
        System.out.println("1. Тест PUT:");
        map.put("Apple", 100);
        map.put("Banana", 200);
        map.put("Orange", 150);
        map.put("Apple", 300);

        System.out.println("После добавления: " + map);
        System.out.println("Размер: " + map.size());

        // === ТЕСТ GET ===
        System.out.println("\n2. Тест GET:");
        System.out.println("Apple -> " + map.get("Apple"));
        System.out.println("Banana -> " + map.get("Banana"));
        System.out.println("Grape -> " + map.get("Grape"));

        // === ТЕСТ REMOVE ===
        System.out.println("\n3. Тест REMOVE:");
        System.out.println("Удаляем Banana: " + map.remove("Banana"));
        System.out.println("После удаления: " + map);
        System.out.println("Размер: " + map.size());

        System.out.println("Удаляем несуществующий Grape: " + map.remove("Grape"));


        // === ТЕСТ ОСТАЛЬНЫХ МЕТОДОВ ===
        System.out.println("\n4. Тест дополнительных методов:");
        System.out.println("containsKey(\"Apple\"): " + map.containsKey("Apple"));
        System.out.println("containsKey(\"Grape\"): " + map.containsKey("Grape"));
        System.out.println("isEmpty(): " + map.isEmpty());

        System.out.println("Ключи: " + map.keySet());
        System.out.println("Значения: " + map.values());
        System.out.println("Entry set: " + map.entrySet());

        map.clear();
        System.out.println("После clear(): размер = " + map.size() + ", содержимое: " + map);
    }
}