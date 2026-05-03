import java.util.Random;

public class Main {
    public static void main(String[] args) {
        testHashTable();
        System.out.println("--------------------");
        testBST();
    }

    private static void testHashTable() {
        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>(100);

        Random random = new Random();

        for (int i = 0; i < 10000; i++) {
            int id = random.nextInt(100000);
            String name = "Name" + random.nextInt(100000);

            MyTestingClass key = new MyTestingClass(id, name);
            Student student = new Student("Student" + i, 18 + random.nextInt(10));

            table.put(key, student);
        }

        System.out.println("HashTable size: " + table.getSize());
        table.printBuckets();
    }

    private static void testBST() {
        BST<Integer, String> tree = new BST<>();

        tree.put(5, "Five");
        tree.put(3, "Three");
        tree.put(7, "Seven");
        tree.put(1, "One");
        tree.put(4, "Four");

        System.out.println("BST size: " + tree.size());

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}