import java.util.*;
public class height {
  static class node{
    int data;
    node left;
    node right;
    
    public node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
  }
  static class binary {
    static int idx = -1;

    public node build(int[] nodes) {
        idx++;
        if (nodes[idx] == -1) {
            return null;
        }
        node newNode = new node(nodes[idx]);
        newNode.left = build(nodes);
        newNode.right = build(nodes);
        return newNode;
    }

    public int height(node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }
  }
}
