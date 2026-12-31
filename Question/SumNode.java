package Question;

public class SumNode {

    public static int sum(Node root){

        if(root == null) 
            return 0;

        return root.val + sum(root.left) + sum(root.right);
    }

    public static int max(Node root){
        
        if(root == null) return 0;
        
        int m = Math.max(max(root.left) , max(root.right));
        return Math.max(root.val, m); 

    }

    public static int height(Node root , int h){
        if(root == null) return h;
        h++;
        
        int r = Math.max(height(root.left, h), height(root.right, h));
        return r;
    }

    public static int height2(Node root){

        if(root == null) return -1;

        int leftTree = height2(root.left);
        int rightTree = height2(root.right);

        return 1 + Math.max(leftTree, rightTree);
    }
    public static void main(String[] args) {
         int[] arr = {1, 2, 3, 4, 5};

        //build treee from array
        Node root = Node.buildTree(arr);
        System.err.println("Sum of all Node : " + sum(root));
        System.err.println("Max node : " + max(root));
        System.err.println("Height of Tree: " + height(root,-1));
        System.err.println("Height of Tree part 2: " + height2(root));
    }
}
