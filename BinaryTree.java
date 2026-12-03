package exp9;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class TreeNode<T> {
    T data;
    TreeNode<T> left;
    TreeNode<T> right;

    public TreeNode(T data) {
        this.data = data;
        left = null;
        right = null;
    }
}

public class BinaryTree<T> {
    TreeNode<T> root;

    public void breadthFirstSearch() {
        if (root == null)
            return;

        Queue<TreeNode<T>> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode<T> current = queue.poll();

            System.out.print(current.data + " ");

            if (current.left != null)
                queue.add(current.left);

            if (current.right != null)
                queue.add(current.right);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree<Integer> tree = new BinaryTree<>();

        System.out.print("Enter root: ");
        tree.root = new TreeNode<>(sc.nextInt());

        System.out.print("Enter left child: ");
        tree.root.left = new TreeNode<>(sc.nextInt());

        System.out.print("Enter right child: ");
        tree.root.right = new TreeNode<>(sc.nextInt());

        System.out.print("Level Order = ");
        tree.breadthFirstSearch();

     


            System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name:Vijaya Sankar.V "); 
        System.out.println("Reg.no:2117250020510"); 
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}

