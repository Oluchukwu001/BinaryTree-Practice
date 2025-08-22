

public class BinarySearchTree {
    private class Node{
        private int value;
        private Node left;
        private Node right;
        private int height;

        public Node(int value){
            this.value=value;
        }
    }
    private Node root;
    public int height(){
        return height(root);
    }

    private int height(Node node){
        if(node==null){
            return -1;
        }
        return node.height;
    }

    public boolean isBalanced(){
      return isBalanced(root);
    }

    private boolean isBalanced(Node node) {
        if(node==null){
            return true;
        }
        return Math.abs(height(node.left)-height(node.right))<=1 && isBalanced(node.left)&& isBalanced(node.right);
    }
//    INSERT VALUE
    public void  insert(int value){
        root=insert(root,value);
    }

    private Node insert(Node node, int value) {
        if(node==null){
          Node node1=new Node(value);
          return node1;
        }
        if(value<node.value){
            node.left=insert(node.left,value);
        }
        if(value>node.value){
         node.right=  insert(node.right,value);
        }
        node.height=Math.max(height(node.left),height(node.right))+1;
        return rotate(node);
    }

    private Node rotate(Node node) {
        if(height(node.left)-height(node.right)>1){
            if(height(node.left.left)-height(node.right.right)>0){
                return rightRotate(node);
            }
            if(height(node.left.left)-height(node.right.right)<0){
                node.left=leftRotate(node.left);
                return rightRotate(node);
            }

        }
        if(height(node.left)-height(node.right)<-1){
            if(height(node.right.left)-height(node.right.right)<0){
                return leftRotate(node);
            }
            if(height(node.right.left)-height(node.right.right)>0){
                node.right=rightRotate(node.right);
                return leftRotate(node);
            }

        }
        return node;
    }

    public Node rightRotate(Node parent){
        Node child=parent.left;
        Node grand=child.right;

        child.right=parent;
        parent.left=grand;
        parent.height=Math.max(height(parent.left),height(parent.right))+1;
        child.height=Math.max(height(child.left),height(child.right))+1;
        return child;
    }
    public Node leftRotate(Node child){
        Node parent=child.right;
        Node grand=parent.left;


        parent.left=child;
        child.right=grand;
        parent.height=Math.max(height(parent.left),height(parent.right))+1;
        child.height=Math.max(height(child.left),height(child.right))+1;
        return parent;
    }

    public void display(){
        display(root," ");
    }

    private void display(Node node, String space) {
        if(node==null){
            return;
        }
        System.out.println(space+node.value);
        display(node.left,"the left of "+node.value+" : ");
        display(node.right,"the right of "+node.value+" : ");
    }

    public void populate(int[]number){
        for (int j : number) {
            insert(j);
        }
    }

    public void populateSorted(int[]number){
        populateSorted(number,0,number.length);
    }

    private void populateSorted(int[] number, int start, int end) {
        if(start>=end){
            return;
        }
        int mid=(start+end)/2;
        insert(number[mid]);
        populateSorted(number,start,mid);
        populateSorted(number,mid+1,end);
    }

    public void inOrder(){
        inOrder(root);
    }

    private void inOrder(Node node) {
        if(node==null){
            return;
        }
        inOrder(node.left);
        System.out.print(node.value+" ");
        inOrder(node.right);
    }

}
