public class BST {

    private Node root;

    public void add(int item) {
        if (root == null) {
            root = new Node(item);
            return;
        }
        addNext(item, root);
    }

    public void print() {
        printNext(root);
    }

    private void printNext(Node current) {
        if (current.left != null) {
            printNext(current.left);
        }

        System.out.println(current.item);

        if (current.right != null) {
            printNext(current.right);
        }
    }

    private void addNext(int item, Node current) {

        if (item < current.item) {
            if (current.left == null) {
                current.left = new Node(item);
                return;
            }
            addNext(item, current.left);
        } else {
            if (current.right == null) {
                current.right = new Node(item);
                return;
            }
            addNext(item, current.right);
        }
    }

    private static class Node {

        private int item;
        private Node left;
        private Node right;

        Node(int item) {
            this.item = item;
        }

        Node() {}

    }



}
