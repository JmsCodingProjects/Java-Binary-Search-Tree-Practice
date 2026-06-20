public class BSTNode<E> {
    E info;
    BSTNode<E> left, right;
    public BSTNode(E val){
        info = val;
        left = null; right = null;
    }

    @Override
    public String toString() {
        return "BSTNode(" + info + ')';
    }
}
