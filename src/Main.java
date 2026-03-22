public class Main {
    public static void main(String[] args) {
        BinaryTree binaryTree1 = new BinaryTree();
        binaryTree1.INORDINE(binaryTree1.root);
        System.out.println();
        binaryTree1.PREORDINE(binaryTree1.root);
        System.out.println();
        binaryTree1.POSTORDINE(binaryTree1.root);

        System.out.println();
        Node gasit = binaryTree1.cautaIt(binaryTree1.root, 5);

        if (gasit != null)
            System.out.println("Nodul a fost găsit: " + gasit.key);
        else
            System.out.println("Nodul NU există în arbore.");

        Node min = binaryTree1.minim(binaryTree1.root);
        Node max = binaryTree1.maxim(binaryTree1.root);

        System.out.println("Minimul din arbore: " + min.key);
        System.out.println("Maximul din arbore: " + max.key);

        Node succ = binaryTree1.succesor(gasit);
        if (succ != null)
            System.out.println("Succesor: " + succ.key);
        else
            System.out.println("Nodul nu are succesor.");
    }
}