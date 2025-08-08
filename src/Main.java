//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.LinkedList;

/**
 * Collection
 * LinkedList
 */

public class Main {

    public static void main(String[] args) {
        LinkedList<Character> list = new LinkedList<>();
        list.add('T');
        list.add(0, 'A');
        list.remove(0);
        list.remove(new Character( 'T'));
        for (Character c : list) {
        }

        BST tree = new BST();
        tree.add(10);
        tree.add(5);
        tree.add(3);
        tree.add(12);
        tree.add(7);
        tree.print();

    }
}