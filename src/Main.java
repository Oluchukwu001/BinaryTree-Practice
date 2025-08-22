
public class Main {
    public static void main(String[] args) {
        BinarySearchTree tree=new BinarySearchTree();
//        int[]num={1,2,3,4,5,6,7,8,9,10};
//        tree.populateSorted(num);
//        tree.display();
//        System.out.println(tree.isBalanced());
//        tree.inOrder();
        for (int i = 0; i < 1000; i++) {
            tree.insert(i);
        }
        System.out.println(tree.height());
    }
}