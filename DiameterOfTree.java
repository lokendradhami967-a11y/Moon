

public class DiameterOfTree {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
        
    }

    static class binaryTree{
            static int idx = -1;

    public static Node buildTree(int nodes[]){
        idx++;
        if(nodes[idx] == -1){
            return null;
        }

        Node newNode  = new Node(nodes[idx]);
        newNode.left=buildTree(nodes);
        newNode.right = buildTree(nodes);
        return newNode;


    }
}
public static int calDiameter(Node root){
    if(root == null){
        return 0;

    }
    int leftDi = calDiameter(root.left);
    int rightDi = calDiameter(root.right);
    int dia = calDiameter(root.left) + calDiameter(root.right) +1;
    int myHeight = Math.max(Math.max(leftDi, leftDi),dia);
    return myHeight;
   
} 

static  class trrInfo{
    int dia;
    int hei;

        public trrInfo(int dia,int hei) {
            this.dia = dia;
            this.hei = hei;
            
        }
    
    }
public static trrInfo calDiameter2(Node root){

    if(root  == null){
        return new trrInfo(0, 0) ;

    }

    trrInfo left = calDiameter2(root.left);
    trrInfo right = calDiameter2(root.right);

    int myHeight = Math.max(left.hei, right.hei)+1;

    int dim1 = left.dia;
    int dim2 = right.dia;
    int dim3 = left.hei + right.hei + 1;
    int myDia = Math.max(Math.max(dim1, dim2), dim3);
    trrInfo myDInfo = new trrInfo(myDia, myHeight);
    return  myDInfo;
   

}

    public static void main(String[] args) {
     int nodes [] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};

     binaryTree tree = new  binaryTree();
     Node root = tree.buildTree(nodes);
    //  System.out.println(calDiameter(root));
    System.out.println(calDiameter2(root).dia);
        
    }
}
