package Question;
import java.util.Stack;

public class FindsSize {

    public static int Size(Node root) {
        if (root == null) return 0;

        int count = 0;
        Stack<Node> s = new Stack<>();
        s.push(root);

        while (!s.isEmpty()) {
            Node c = s.pop();
            count++;

            if (c.left != null) s.push(c.left);
            if (c.right != null) s.push(c.right);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        Node root = Node.buildTree(arr);

        Node.preOrder(root);

        System.out.println("\nSize: " + Size(root));
    }
}