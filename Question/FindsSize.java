package Question;
import java.util.Stack;

public class FindsSize {

    // this is code of preorder using stack and also find size
    public static int Size(Node root) {
        if (root == null) return 0;

        int count = 0;
        Stack<Node> s = new Stack<>();
        s.push(root);

        while (!s.isEmpty()) {
            Node c = s.pop();
            System.err.print(c.val + " ");
            count++;

            if (c.right != null) s.push(c.right);
            if (c.left != null) s.push(c.left);
        }

        return count;
    }

    // this code using recursion to find size 
    public static int find_size_by_preorder(Node root){

        if(root == null) return 0;
        // System.err.println(root.val);
        return 1 + find_size_by_preorder(root.left) + find_size_by_preorder(root.right);

    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        //build treee from array
        Node root = Node.buildTree(arr);

        // preorder traversla : recursion code
        System.out.println("====================================");
        System.err.println("tree traversal using recursion : ");
        Node.preOrder(root);
        System.out.println("\n====================================");
        System.out.println("====================================");
        
        System.err.println("tree traversal without recursion with size: ");
        // size of tree without recursion
        System.out.println("\nSize: " + Size(root));
        System.out.println("====================================");

        // size of tree using recursion 
        System.err.println("Size using recursion: "+ find_size_by_preorder(root));
    }
}