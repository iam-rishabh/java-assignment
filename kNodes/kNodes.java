/*
Initialisation of the class Node
*/

class Node {
    
    int data;
    Node left;
    Node right;
    
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}


/*
public class containing 2 functions.
collectKNodes is the helper function responsible for recursive calls
forming the recursive DFS call stack

getKNodes is the main function responsible for retuning ArrayList of nodes
*/
public class kNodes {
    public static void collectKNodes(Node root, int k, java.util.List<Integer> result) {
        if (root == null) return;
        // base condition to add the element to list
        if (k == 0) {
            result.add(root.data);
            return;
        }
        // recursion call
        collectKNodes(root.left, k - 1, result);
        collectKNodes(root.right, k - 1, result);
    }

    public static java.util.List<Integer> getKNodes(Node root, int k) {
        java.util.List<Integer> res = new java.util.ArrayList<>();
        collectKNodes(root, k, res);
        return res;
    }


    /*
    main function -> code execution point.
    the tree is being instantiated using Nodes class.
    values passed as parameters.

    function getkNodes passed with k = 2 and the root of the binary tree.
    final print statement using list iteration using for each loop.
    */
    public static void main(String[] args) {
        Node root = new Node(5);
        root.left = new Node(8);
        root.right = new Node(4);
        root.left.left = new Node(2);
        root.left.right = new Node(3);
        root.right.left = new Node(9);
        root.right.right = new Node(15);

        int k = 2;
        // Get nodes at distance k
        java.util.List<Integer> result = getKNodes(root, k);
        
        //print result
        System.out.print("Nodes at distance "+ k + ": ");
        for (int val : result) {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}