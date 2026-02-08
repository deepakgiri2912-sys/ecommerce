public class TraverseAndSort {

    //26. Inorder traversal
    static void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    //27. 27. Height of binary tree
    static int height(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    //28. Check balanced tree
    static boolean isBalanced(TreeNode root) {
        return check(root) != -1;
    }

    static int check(TreeNode node) {
        if (node == null) return 0;
        int l = check(node.left);
        int r = check(node.right);
        if (l == -1 || r == -1 || Math.abs(l - r) > 1) return -1;
        return 1 + Math.max(l, r);
    }
//29. Lowest Common Ancestor
static TreeNode lca(TreeNode root, int p, int q) {
    if (root == null || root.val == p || root.val == q)
        return root;
    TreeNode left = lca(root.left, p, q);
    TreeNode right = lca(root.right, p, q);
    return left == null ? right : right == null ? left : root;
}

//30. Print leaf nodes
static void printLeaves(TreeNode root) {
    if (root == null) return;
    if (root.left == null && root.right == null)
        System.out.print(root.val + " ");
    printLeaves(root.left);
    printLeaves(root.right);
}


}
