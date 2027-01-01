package Question;

public class Height {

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
        System.err.println("Height of Tree: " + height(root,-1));
        System.err.println("Height of Tree part 2: " + height2(root));
        // basically for node who dont have any child we will consider its level 0 instead of 1
    }
}
