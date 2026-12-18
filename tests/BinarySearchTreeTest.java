import java.util.List;
import java.util.Random;
import java.util.TreeSet;

public final class BinarySearchTreeTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        BinarySearchTree t = new BinarySearchTree();
        check(t.isEmpty() && !t.remove(1) && !t.contains(1), "empty tree");
        for (int x : new int[] {8, 3, 10, 1, 6, 14, 4, 7, 13}) check(t.insert(x), "insert");
        check(!t.insert(6) && t.size() == 9, "duplicates");
        check(t.inOrder().equals(List.of(1, 3, 4, 6, 7, 8, 10, 13, 14)), "traversal");
        check(t.remove(1), "leaf");
        check(t.remove(14), "one child");
        check(t.remove(3), "two children");
        check(t.remove(8), "root with two children");
        check(t.inOrder().equals(List.of(4, 6, 7, 10, 13)), "removal order");
        check(t.size() == 5 && !t.remove(8), "removal size");
        BinarySearchTree single = new BinarySearchTree();
        single.insert(Integer.MIN_VALUE);
        single.insert(Integer.MAX_VALUE);
        check(single.remove(Integer.MIN_VALUE) && single.contains(Integer.MAX_VALUE), "root with one child");
        check(single.remove(Integer.MAX_VALUE) && single.isEmpty(), "last root");
        Random random = new Random(12345);
        TreeSet<Integer> reference = new TreeSet<>();
        BinarySearchTree actual = new BinarySearchTree();
        for (int i = 0; i < 5000; i++) {
            int value = random.nextInt(201) - 100;
            switch (random.nextInt(3)) {
                case 0 -> check(actual.insert(value) == reference.add(value), "random insert");
                case 1 -> check(actual.remove(value) == reference.remove(value), "random remove");
                default -> check(actual.contains(value) == reference.contains(value), "random contains");
            }
            check(actual.size() == reference.size(), "random size");
            check(actual.inOrder().equals(List.copyOf(reference)), "random ordering");
        }
        System.out.println("All binary search tree tests passed.");
    }
}
