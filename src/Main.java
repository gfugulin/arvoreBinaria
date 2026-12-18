public final class Main {
    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        for (int value : new int[] {8, 3, 10, 1, 6, 14, 4, 7}) tree.insert(value);
        System.out.println("In order: " + tree.inOrder());
        System.out.println("Contains 6: " + tree.contains(6));
        tree.remove(3);
        System.out.println("After removing 3: " + tree.inOrder());
    }
}
