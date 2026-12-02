package practive;

import java.util.*;

class TreeNode {
    int data;
    TreeNode parent;
    List<TreeNode> children = new ArrayList<>();

    TreeNode(int data) { this.data = data; }

    TreeNode addChild(int childData) {
        TreeNode child = new TreeNode(childData);
        child.parent = this;
        children.add(child);
        return child;
    }

    TreeNode getParent() {
        return parent;
    }

    TreeNode getFirstChild() {
        return children.isEmpty() ? null : children.get(0);
    }

    TreeNode getNextSibling() {
        if (parent == null) return null;
        List<TreeNode> sib = parent.children;
        int i = sib.indexOf(this);
        return (i + 1 < sib.size()) ? sib.get(i + 1) : null;
    }
}


public class asembletree {
    static void main(String[] args) {
        int[] arr = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4};
        TreeNode root = new TreeNode(1);
        TreeNode n2 = root.addChild(2);
        TreeNode n3 = root.addChild(3);
        TreeNode n4 = root.addChild(4);
        n2.addChild(5);
        n2.addChild(6);

        System.out.println(n2.getParent().data);       // 1
        System.out.println(root.getFirstChild().data); // 2
        System.out.println(n2.getNextSibling().data);  // 3
        System.out.println(n4.getNextSibling());       // null
        System.out.println(n3.getFirstChild());
    }
}
