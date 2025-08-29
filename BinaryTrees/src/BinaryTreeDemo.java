import java.util.Scanner;

class BinaryTreeNode<T> {
    T data;
    BinaryTreeNode<T> left;
    BinaryTreeNode<T> right;
    BinaryTreeNode(T data) {
        this.data = data;
    }
}

class BinaryTreeOperations {
    static Scanner scanner = new Scanner(System.in);
    static BinaryTreeNode<Integer> createTree() {
        System.out.print("Enter the data of parent node or press -1 to exit: ");
        int data = scanner.nextInt();
        if (data == -1) {
            return null;
        }
        BinaryTreeNode<Integer> node = new BinaryTreeNode<>(data);
        System.out.print("Enter the data of left Node for " + data + " : ");
        node.left = createTree();
        System.out.print("Enter the data of right  Node for " + data + " : ");
        node.right = createTree();
        return node;
    }

    static void print(BinaryTreeNode<Integer> root) {
        if (root == null) {
            return;
        }
        System.out.println(root.data);
        print(root.left);
        print(root.right);
    }
}

public class BinaryTreeDemo {
    public static void main(String[] args) {
        // BinaryTreeNode root = new BinaryTreeNode(10);
        // BinaryTreeNode left = new BinaryTreeNode(20);
        // root.left = left;
        // BinaryTreeNode right = new BinaryTreeNode(20);
        // root.right = right;
        BinaryTreeNode<Integer> root = BinaryTreeOperations.createTree();
        BinaryTreeOperations.print(root);
        BinaryTreeOperations.scanner.close();
    }
}
