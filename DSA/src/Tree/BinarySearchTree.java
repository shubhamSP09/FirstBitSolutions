package Tree;

public class BinarySearchTree {
    Node root;

    public void add(int data) {
        Node temp = new Node(data);

        if(root == null) {
            root = temp;
            return;
        }

        Node itr = root;

        while (true) {
            if(data == itr.data) {
                return;
            }
            if(data < itr.getData()){
                if(itr.getLeft() == null){
                    itr.setLeft(temp);
                    return;
                }

                itr = itr.getLeft();
            } else if(data > itr.getData()){
                if(itr.getRight() == null){
                    itr.setRight(temp);
                    return;
                }
                itr = itr.getRight();
            }
        }
    }

    public void inorder() {
        if(root == null) {
            return;
        } else {
            inorder(root);
        }
    }
    public void inorder(Node p) {
        if(p != root) {
            inorder(p.left);
            System.out.println(p.data);
            inorder(p.right);
        }
    }
    public void preorder() {
        if(root == null) {
            return;
        } else {
            inorder(root);
        }
    }

    public void preorder(Node p) {
        if(p != null) {
            System.out.println(p.data);
            inorder(p.left);
            inorder(p.right);
        }
    }

    public void postorder() {
        if(root == null) {
            return;
        } else {
            inorder(root);
        }
    }

    public void postorder(Node p) {
        if(p != null) {
            inorder(p.left);
            inorder(p.right);
            System.out.println(p.data);
        }
    }
}
