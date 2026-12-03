public class quesOfTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left =  null;
            this.right = null;
        }

    }
    static class binaryTree{
        static int idx = -1;
        public static Node  buildTree(int [] nodes ){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }
            Node newNode = new  Node(nodes[idx]);

            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;


        }

    
    }
    public static int countNode( Node root){
        if(root == null){
            return 0;
        }
        int countLeft = countNode(root.left);
        int countRight = countNode(root.right);

        return countLeft + countRight + 1;
    }

    // sum of all node
    public  static  int sumOfNode(Node root){
        if(root == null){
            return 0;
        }
        int leftSum = sumOfNode(root.left);
        int rightSum = sumOfNode(root.right);
        return  leftSum + rightSum + root.data;

    }

    // height 
    public static int calHeight(Node root){
        if(root == null){
            return 0;

        }
        int leftNode = calHeight(root.left);
        int rightNode = calHeight(root.right);
        int myHeight = Math.max(leftNode, leftNode)+1;
        return myHeight;
    }
    
    public static void main(String[] args) {
            int nodes [] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
            binaryTree tree = new binaryTree();
            Node root = tree.buildTree(nodes);

            // System.out.print(countNode(root));
            // System.out.println(sumOfNode(root));
            System.out.println(calHeight(root));

        
    }
}
