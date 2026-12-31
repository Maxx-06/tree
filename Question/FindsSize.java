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

    public static int find_size_by_preorder(Node root){

        if(root == null) return 0;
        return 1 + find_size_by_preorder(root.left) + find_size_by_preorder(root.right);

    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        //build treee from array
        Node root = Node.buildTree(arr);

        // preorder traversla : recursion code
        Node.preOrder(root);

        // size of tree without recursion
        System.out.println("\nSize: " + Size(root));

        // size of tree using recursion 
        System.err.println("Size using recursion: "+ find_size_by_preorder(root));
    }
}