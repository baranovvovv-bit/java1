import java.util.LinkedList;

public class Cache<T> {
    private final int maxSize;
    private final LinkedList<T> items;

    public Cache(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Размер кэша должен быть положительным числом");
        }
        this.maxSize = n;
        this.items = new LinkedList<>();
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }

        items.addLast(item);

        if (items.size() > maxSize) {
            items.removeFirst();
        }
    }


    public boolean remove(T item) {
        return items.remove(item);
    }


    public boolean existS(T item) {
        return items.contains(item);
    }


    public T getFirst() {
        return items.isEmpty() ? null : items.getFirst();
    }


    public T getLast() {
        return items.isEmpty() ? null : items.getLast();
    }


    public T getItemByIndex(int i) {
        if (i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }


    public int size() {
        return items.size();
    }

    @Override
    public String toString() {
        return items.toString();
    }
}
