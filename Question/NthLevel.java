    // print element of nth level of tree 
package Question;

public class NthLevel {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        Node root = Node.buildTree(arr);

        // System.out.println("Preorder : ");
        // Node.preOrder(root);

        /*                  [1]
                         /       \
                       [2]        [3]
                     /   \      /    \
                   [4]    [5]  [6]    [7]
        */
       print_nth_level(root, 2);
    //    this level printing program can be modified to act as level order traversal 
    //  for example find height of tree = height (root)
    //  then loop 0 -> height
    //  within that loop call print_nth_level with root & i (level)
    // Assuming height and level are based 0 index accoding to number of edge count in tree
    }

    public static void print_nth_level(Node root, int level){

        if(root == null || level < 0) return;
        if(level == 0) {
            System.out.print(root.val + " ");
            return;
        }
        print_nth_level(root.left, level - 1);
        print_nth_level(root.right, level - 1);
    }
}
