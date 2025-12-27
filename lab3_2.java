import java.util.*;


class Order {
    private String date;         
    private List<String> products; 
    private String status;          

    public Order(String date, List<String> products, String status) {
        this.date = date;
        this.products = products;
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public List<String> getProducts() {
        return products;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "date='" + date + '\'' +
                ", products=" + products +
                ", status='" + status + '\'' +
                '}';
    }
}

class HashTable<K, V> {

    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry<K, V>>[] table;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    @SuppressWarnings("unchecked")
    public HashTable() {
        table = new LinkedList[DEFAULT_CAPACITY];
        size = 0;
    }

    private int hash(K key) {
        return Math.abs(key.hashCode() % table.length);
    }

    public void put(K key, V value) {
        int index = hash(key);

        if (table[index] == null) {
            table[index] = new LinkedList<>();
        }

        for (Entry<K, V> entry : table[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        table[index].add(new Entry<>(key, value));
        size++;
    }


    public V get(K key) {
        int index = hash(key);
        if (table[index] != null) {
            for (Entry<K, V> entry : table[index]) {
                if (entry.key.equals(key)) {
                    return entry.value;
                }
            }
        }
        return null;
    }


    public boolean remove(K key) {
        int index = hash(key);
        if (table[index] != null) {
            Iterator<Entry<K, V>> it = table[index].iterator();
            while (it.hasNext()) {
                Entry<K, V> entry = it.next();
                if (entry.key.equals(key)) {
                    it.remove();
                    size--;
                    return true;
                }
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}


public class lab3_2 {
    public static void main(String[] args) {
        HashTable<Integer, Order> orders = new HashTable<>();


        Order order1 = new Order("2025-10-23", Arrays.asList("Телефон", "Чехол"), "Ожидает оплаты");
        Order order2 = new Order("2025-10-22", Arrays.asList("Ноутбук"), "Отправлен");
        Order order3 = new Order("2025-10-20", Arrays.asList("Наушники", "Пауэрбанк"), "Доставлен");


        orders.put(1001, order1);
        orders.put(1002, order2);
        orders.put(1003, order3);


        System.out.println("Поиск заказа №1002:");
        System.out.println(orders.get(1002));

        Order o = orders.get(1001);
        if (o != null) {
            o.setStatus("Оплачен");
        }

        System.out.println("После изменения статуса:");
        System.out.println(orders.get(1001));

        orders.remove(1003);
        System.out.println("Текущее количество заказов: " + orders.size());
        System.out.println("Пуста ли таблица? " + orders.isEmpty());
    }
}
