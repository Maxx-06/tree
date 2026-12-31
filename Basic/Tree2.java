package Basic;

import java.util.*;

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
}

public class Tree2 {

    public static Node buildTree(int[] arr) {

        if (arr.length == 0 || arr[0] == -1) return null;

        Node root = new Node(arr[0]);

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int i = 1;

        while (!q.isEmpty() && i < arr.length) {

            Node curr = q.poll();

            // Left child
            if (arr[i] != -1) {
                curr.left = new Node(arr[i]);
                q.add(curr.left);
            }
            i++;

            // Right child
            if (i < arr.length && arr[i] != -1) {
                curr.right = new Node(arr[i]);
                q.add(curr.right);
            }
            i++;
        }

        return root;
    }


     public static void preOrder(Node root){
        if(root == null) return;
        System.err.print(root.val+" ");
        preOrder(root.left);
        preOrder(root.right);
       
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, -1, 7};

        Node root = buildTree(arr);
        preOrder(root);
        System.err.println("size : "+findSize(root));
    }

    public static int findSize(Node root){
        if (root == null) return 0;
        int count = 0;
        Node temp = root;
        Stack<Node> s = new Stack<>();
        s.push(temp);
        while(!s.isEmpty()){
            Node c = s.pop();
            count++;
            if(c.left != null){
                s.push(c.left);
            }

            if(c.right != null){
                s.push(c.right);
            }
        }
        return count;
    }
}