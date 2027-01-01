package Question;

public class Min {
    public static void main(String[] args) {
          int[] arr = {1, 2, 3, 4, 5};

        //build treee from array
        Node root = Node.buildTree(arr);
        Node.preOrder(root);
        System.err.println("Min of Tree : " + min(root));
    }

    public static int min(Node root){

        if(root == null) return Integer.MAX_VALUE;

        int m = Math.min( min(root.left), min(root.right) );

        return Math.min(root.val, m);
        
    }
}
