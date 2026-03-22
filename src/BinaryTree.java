public class BinaryTree {
    Node root =null;
    public BinaryTree(){
        insert(new Node(7));
        insert(new Node(1));
        insert(new Node(5));
    }
    public void insert(Node z){
        Node y=null;
        Node x=root;
        while(x!=null){
        y=x;
        if(z.key<x.key)
            x=x.leftChild;
        else
            x=x.rightChild;
        }
        z.parent=y;
        if(y==null)root=z;
        else if(z.key<y.key)y.leftChild=z;
        else y.rightChild=z;
    }
    public void INORDINE(Node x){
        if(x!=null){
            INORDINE(x.leftChild);
            System.out.print(x.key+" ");
            INORDINE(x.rightChild);
        }
    }
    public void PREORDINE(Node x) {
        if (x != null) {
            System.out.print(x.key+" ");
            PREORDINE(x.leftChild);
            PREORDINE(x.rightChild);
        }
    }
    public void POSTORDINE(Node x){
        if(x!=null){
            POSTORDINE(x.leftChild);
            POSTORDINE(x.rightChild);
            System.out.print(x.key+" ");
        }
    }
    public Node cautaIt(Node x, int k){
        while(x!=null && k!=x.key){
            if(k<x.key)
                x=x.leftChild;
            else
                x=x.rightChild;
        }
        return x;
    }
    public Node minim(Node x){
        while(x.leftChild!=null){
            x=x.leftChild;
        }
        return x;
    }
    public Node maxim(Node x){
        while(x.rightChild!=null){
            x=x.rightChild;
        }
        return x;
    }


    public Node succesor(Node x){
        if(x.rightChild!=null) return minim(x.rightChild);
        Node y=x.parent;
        while(y!=null && x==y.rightChild){
            x=y;
            y=y.parent;
        }
        return y;
    }

    public Node stergere(Node z) {
        Node y;
        Node x;
        if (z.leftChild == null || z.rightChild == null)
            y = z;
        else
            y = succesor(z);


        if (y.leftChild != null)
            x = y.leftChild;
        else
            x = y.rightChild;


        if (x != null)
            x.parent = y.parent;

        if (y.parent == null)
            root = x;
        else if (y == y.parent.leftChild)
            y.parent.leftChild = x;
        else
            y.parent.rightChild = x;


        if (y != z) {
            z.key = y.key;
        }

        return y;
    }
}
