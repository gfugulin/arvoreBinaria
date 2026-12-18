import java.util.ArrayList;
import java.util.List;

/** An unbalanced binary search tree containing distinct integers. */
public final class BinarySearchTree {
    private static final class Node {
        int value;
        Node left;
        Node right;
        Node(int value) { this.value = value; }
    }

    private Node root;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public boolean contains(int value) {
        Node node = root;
        while (node != null) {
            if (value == node.value) return true;
            node = value < node.value ? node.left : node.right;
        }
        return false;
    }

    public boolean insert(int value) {
        if (root == null) {
            root = new Node(value);
            size++;
            return true;
        }
        Node node = root;
        while (true) {
            if (value == node.value) return false;
            if (value < node.value) {
                if (node.left == null) { node.left = new Node(value); break; }
                node = node.left;
            } else {
                if (node.right == null) { node.right = new Node(value); break; }
                node = node.right;
            }
        }
        size++;
        return true;
    }

    public boolean remove(int value) {
        Node parent = null;
        Node node = root;
        while (node != null && node.value != value) {
            parent = node;
            node = value < node.value ? node.left : node.right;
        }
        if (node == null) return false;
        if (node.left != null && node.right != null) {
            Node successorParent = node;
            Node successor = node.right;
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }
            node.value = successor.value;
            parent = successorParent;
            node = successor;
        }
        Node child = node.left != null ? node.left : node.right;
        if (parent == null) root = child;
        else if (parent.left == node) parent.left = child;
        else parent.right = child;
        size--;
        return true;
    }

    public List<Integer> inOrder() {
        List<Integer> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private static void inOrder(Node node, List<Integer> result) {
        if (node == null) return;
        inOrder(node.left, result);
        result.add(node.value);
        inOrder(node.right, result);
    }
}
