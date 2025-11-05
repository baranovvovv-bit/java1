public class TestCache {
    public static void main(String[] args) {

        System.out.println("=== Тестирование Cache<Integer> ===");
        Cache<Integer> intCache = new Cache<>(3);


        System.out.println("\n1. Добавление элементов:");
        intCache.add(10);
        intCache.add(20);
        intCache.add(30);
        System.out.println("Кэш после добавления 10, 20, 30: " + intCache);


        intCache.add(40);
        System.out.println("Кэш после добавления 40: " + intCache);


        System.out.println("\n2. Проверка существования элементов:");
        System.out.println("existS(20): " + intCache.existS(20));
        System.out.println("existS(10): " + intCache.existS(10));

        System.out.println("\n3. Получение первого и последнего элементов:");
        System.out.println("getFirst(): " + intCache.getFirst());
        System.out.println("getLast(): " + intCache.getLast());


        System.out.println("\n4. Получение элементов по индексу:");
        for (int i = 0; i < 4; i++) {
            System.out.println("getItemByIndex(" + i + "): " + intCache.getItemByIndex(i));
        }


        System.out.println("\n5. Удаление элементов:");
        System.out.println("remove(20): " + intCache.remove(20));
        System.out.println("Кэш после удаления 20: " + intCache);
        System.out.println("remove(100): " + intCache.remove(100));

        System.out.println("\n\n=== Тестирование Cache<String> ===");
        Cache<String> stringCache = new Cache<>(2);

        stringCache.add("Hello");
        stringCache.add("World");
        stringCache.add("Java");

        System.out.println("Строковый кэш: " + stringCache);
        System.out.println("getFirst(): " + stringCache.getFirst());
        System.out.println("getLast(): " + stringCache.getLast());


        System.out.println("\n\n=== Тестирование пустого кэша ===");
        Cache<Double> emptyCache = new Cache<>(2);
        System.out.println("getFirst() пустого кэша: " + emptyCache.getFirst());
        System.out.println("getLast() пустого кэша: " + emptyCache.getLast());
        System.out.println("getItemByIndex(0) пустого кэша: " + emptyCache.getItemByIndex(0));
    }
}
