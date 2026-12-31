package Basic;
// this is a basic tree implementation
class Tree01 {

    public static class Node{
    int val;
    Node left;
    Node right;

    public Node(int a){
        this.val = a;
        this.left = null;
        this.right = null;
    }
}
    public static void main(String[] args) {
        Node root = new Node(9);
        root.left = new Node(8);
        root.right = new Node(7);
        root.left.left = new Node(6);
        root.left.right = new Node(5);
        root.right.left = new Node(4);
        root.right.right = new Node(3);

        // tree traversal code using recursion 
        // 1. preorder
        System.err.println("PreOver");
        preOrder(root);


        System.err.println("\nInorder");
        // 2. inorder
        inOrder(root);

        System.err.println("\nPostorder");
        // 3. preorder
        postOrder(root);
    }

    public static void preOrder(Node root){
        if(root == null) return;
        System.err.print(root.val+" ");
        preOrder(root.left);
        preOrder(root.right);
       
    }

    public static void inOrder(Node root){
        if(root == null) return;
        inOrder(root.left);
        System.err.print(root.val+" ");
        inOrder(root.right);
       
    }

    public static void postOrder(Node root){
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.err.print(root.val+" ");
       
    }
}


