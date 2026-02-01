package dsa;

class TreeNode{
    int data;
    TreeNode left;
    TreeNode right;

    public TreeNode(int data){
        this.data = data;
    }

}
class BinaryTree {

    TreeNode root;
    public void insert(int data){
        root = insertRec(root,data);
    }

    public TreeNode insertRec(TreeNode root, int data) {
        if(root==null) {
            root = new TreeNode(data);
        } else if(root.data>data) {
            root.left = insertRec(root.left,data);
        }
        else {
            root.right = insertRec(root.right,data);
        }
        return root;
    }
    public void inorder() {
       inorderRec(root);
    }
    public void preorder() {
        preorderRec(root);
    }
    public void postorder() {
        postorderRec(root);
    }
    public void inorderRec(TreeNode root) {
        if(root!=null) {
            inorderRec(root.left);
            System.out.print(root.data+" ");
            inorderRec(root.right);
        }
    }
    public void preorderRec(TreeNode root) {
        if(root!=null) {
            System.out.print(root.data+" ");
            inorderRec(root.left);
            inorderRec(root.right);
        }
    }
    public void postorderRec(TreeNode root) {
        if(root!=null) {

            inorderRec(root.left);
            inorderRec(root.right);
            System.out.print(root.data+" ");
        }
    }
}

public class BinarySearchTreeExample {

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.insert(8);
        tree.insert(7);
        tree.insert(12);
        tree.insert(15);
        tree.insert(2);
        tree.insert(5);
        System.out.println("Inorder ");
        tree.inorder();
        System.out.println();
        System.out.println("Preorder ");
        tree.preorder();
        System.out.println();
        System.out.println("Postorder ");
        tree.postorder();


    }
}
