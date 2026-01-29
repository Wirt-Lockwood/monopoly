package Monopoly.DS;

public class MyTree<T> {

    private TreeNode<T> root;

    public MyTree(T rootData) {
        this.root = new TreeNode<>(rootData);
    }

    public TreeNode<T> getRoot() {
        return root;
    }


    public void addChild(TreeNode<T> parent, T childData) {
        parent.addChild(new TreeNode<>(childData));
    }


    public void removeChild(TreeNode<T> parent, TreeNode<T> child) {
        parent.removeChild(child);
    }


    public void traverse(TreeNode<T> node) {
        if (node == null) return;

        System.out.println(node.getData());

        for (TreeNode<T> child : node.getChildren()) {
            traverse(child);
        }
    }
    public TreeNode<T> findNode(TreeNode<T> node, T targetData) {
        if (node == null) return null;

        if (node.getData().equals(targetData)) {
            return node;
        }

        for (TreeNode<T> child : node.getChildren()) {
            TreeNode<T> result = findNode(child, targetData);
            if (result != null) {
                return result;
            }
        }

        return null;
    }
}
