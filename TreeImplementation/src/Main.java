import java.util.ArrayList;
import java.util.List;

class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        left=null;
        right=null;
    }
}

class BSTTree{
    public Node root;

    public void addData(int data){
        if(root==null){
            root=new Node(data);
        }
        else{
            addDataRecusrsive(root,data);
        }
    }

    public Node addDataRecusrsive(Node root,int data){
        if(root==null){
            return new Node(data);
        }
        if(root.data>=data){
            root.left=addDataRecusrsive(root.left,data);
        }
        else{
            root.right=addDataRecusrsive(root.right,data);
        }
        return root;
    }

    public void Inorder(){
        InorderRecursive(root);
    }
    public void InorderRecursive(Node root){
        if(root==null){
            return;
        }
        InorderRecursive(root.left);
        System.out.print(root.data+" | ");
        InorderRecursive(root.right);
    }
    public void Preorder(){
        PreorderRecursive(root);
    }
    public void PreorderRecursive(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+ " | ");
        PreorderRecursive(root.left);
        PreorderRecursive(root.right);
    }

    public void Postorder(){
        PostorderRecursive(root);
    }
    public void PostorderRecursive(Node root){
        if(root==null){
            return;
        }

        PostorderRecursive(root.left);
        PostorderRecursive(root.right);
        System.out.print(root.data+ " | ");
    }

    public boolean find(int data){
        return findRecursive(root,data);
    }

    public boolean findRecursive(Node root,int data){
        if(root==null){
            return false;
        }
        if(root.data==data){
            return true;
        }
        else if(root.data<=data){
            return findRecursive(root.right,data);
        }
        else{
            return findRecursive(root.left,data);
        }
    }

    public Node delete(int data){
        return  deleteRecursive(root,data);
    }

    public Node deleteRecursive(Node root,int data){
        if(root==null){
            return null;
        }
        if(root.data>data){
            root.left=deleteRecursive(root.left,data);
        }
        else if(root.data<data){

            root.right=deleteRecursive(root.right,data);
        }
        else{
            if(root.left==null && root.right==null){
                return null;
            }
            if(root.right==null){
                return root.left;
            }
            if(root.left==null){
                return root.right;
            }
            Node Successor=findSuccessor(root.right);
            root.data=Successor.data;
            root.right=deleteRecursive(root.right,Successor.data);
        }
        return root;
    }
    Node findSuccessor(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }

}
public class Main {
    public static void main(String[] args) {

        BSTTree bst=new BSTTree();
        bst.addData(50);
        bst.addData(40);
        bst.addData(30);
        bst.addData(55);
        bst.addData(60);
        bst.addData(85);
        bst.addData(100);
        bst.addData(20);
        bst.addData(90);
        bst.addData(105);
        bst.addData(103);
        bst.addData(102);


        bst.Inorder();
        System.out.println();
        bst.Preorder();
        System.out.println();
        bst.Postorder();
        System.out.println();

        System.out.println(bst.find(85));
        System.out.println(bst.find(5));

        System.out.println(bst.delete(100));
        bst.Inorder();
        System.out.println();

    }
}