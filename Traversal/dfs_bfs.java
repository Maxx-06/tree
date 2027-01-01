package Traversal;

import java.util.*;


public class dfs_bfs {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };

        Node root = Node.buildTree(arr);
        // preOrder(root);
        // inOrder(root);
        // postOrder(root);
        levelOrder(root);
    }


    // LEVEL ORDER TRAVERSAL [bfs]
    public static void levelOrder(Node root){
        Queue<Node> que = new LinkedList<>();
        que.offer(root);
        while( ! que.isEmpty()){
            
            // i will pop one element at a time than print
            // its value than add its child in queue 
            // continue the loop again 
            
            Node temp = que.poll();
            System.out.print(temp.val + " ");

            if(temp.left != null){
                que.offer(temp.left);
            }

            if(temp.right != null){
                que.offer(temp.right);
            }
        }
    }

    // PREORDER TRAVERSAL
    public static void preOrder(Node root) {

        if (root == null) {
            return;
        }
        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // INORDER TRAVERSAL
    public static void inOrder(Node root) {

        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);
    }

    // POSTORDER TRAVERSAL
    public static void postOrder(Node root) {

        if (root == null) {
            return;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");
    }


}
