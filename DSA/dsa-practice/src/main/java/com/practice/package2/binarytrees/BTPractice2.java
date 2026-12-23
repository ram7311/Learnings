package com.practice.package2.binarytrees;

import java.util.*;
// DFS
public class BTPractice2 {
    public static int diameter = 0;
    public static int counter = 0;
    public static void main(String[] args) {
        // calculate the height of the given node. height means distance b/w given node to leaf,
        // height approach max of left,right
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);


        System.out.println( height(root) );
        invertBinaryTree(root   );
        System.out.println(root.left.value);
        System.out.println(maxDepth(root));

        Node root2 = new Node(1);
        root2.left = new Node(2);
        root2.left.left = new Node(3);
        root2.left.right = new Node(4);
        root2.right = new Node(5);
        root2.right.right = new Node(6);

        //flatten(root2);
        flattenWithoutQueue(root2);

        while(root2 != null){
            System.out.println("output --> "+root2.value);
            root2 = root2.right;
        }

        Node root3 = new Node(5);
        root3.left = new Node(3);
        root3.left.left = new Node(2);
        root3.left.left.left = new Node(1);
        root3.left.right = new Node(4);
        root3.right = new Node(6);

        System.out.println( kthSmallest(root3,3) );

    }
    static int height(Node node){
        if(node == null)
            return 0;

       int leftHeight = height(node.left);
       int rightHeight = height(node.right);

       int dia = leftHeight+rightHeight+1;
       diameter = Math.max(diameter,dia); // find the maximum of every height

       return Math.max(leftHeight,rightHeight)+1;
    }

    // LC 226
    static Node invertBinaryTree(Node node){
        if(node == null)
            return null;

        Node left = invertBinaryTree(node.left);
        Node right = invertBinaryTree(node.right);

        node.left = right;
        node.right = left;

        return node;
    }
    // LC 104
    //Given the root of a binary tree, return its maximum depth.
    //A binary tree's maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.
    // Input: root = [3,9,20,null,null,15,7]
    // Output: 3
    static int maxDepth(Node node){
        if(node == null)
            return 0;

        int left = maxDepth(node.left);
        int right = maxDepth(node.right);

       return Math.max(left,right)+1;

    }

    // LC 114 Flatten binary tree to LL
    // Given the root of a binary tree, flatten the tree into a "linked list":
    //
    //The "linked list" should use the same TreeNode class where the right child pointer points to the next node in the list and the left child pointer is always null.
    //The "linked list" should be in the same order as a pre-order traversal of the binary tree.
    //Input: root = [1,2,5,3,4,null,6]
    //Output: [1,null,2,null,3,null,4,null,5,null,6]
    static void flatten(Node root2){
        Queue<Node> queue = new LinkedList<>();
        flattenBT(root2,queue);
        Node prev = queue.poll();
        Node newRoot = prev;
        while(!queue.isEmpty()){
            Node current = queue.poll();
            prev.right = current;
            prev.left = null;
            prev = current;
        }
        while(newRoot != null){
            System.out.println("output --> "+newRoot.value);
            newRoot = newRoot.right;
        }
    }
    static Node flattenBT(Node node, Queue<Node> queue){
        if(node == null)
            return null;

        queue.offer(node);
        flattenBT(node.left,queue);
        flattenBT(node.right,queue);

        return node;

    }

    // LC 414 Flatten binary tree to LL without using Queue to make space complexity O(1)
    // approach : take left tree rightMost element connect its right to current node right

    static void flattenWithoutQueue(Node root){
        if(root == null){
            return;
        }
        Node current = root;
        while(current != null) {
            if (current.left != null) {
                Node temp = current.left;
                while (temp.right != null) {
                    temp = temp.right;
                }
                temp.right = current.right;
                current.right = current.left;
            }
            current.left = null;
            current = current.right;
        }
    }

    // LC 236 Lowest Common Ancestor of a BT
    //Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.
    //According to the definition of LCA on Wikipedia: “The lowest common ancestor is defined between two nodes p and q as the lowest node in T that has both p and q as descendants (where we allow a node to be a descendant of itself).”
    //Input: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
    //Output: 3
    //Explanation: The LCA of nodes 5 and 1 is 3.
    // approach: if node == p or q then return node. if left & right != null then return node
    static Node lowestCommonAncestor(Node root, Node p, Node q) {
        if(root == null)
            return null;

        if(root == p || root == q){
            return root;
        }

        Node left = lowestCommonAncestor(root.left,p,q);
        Node right = lowestCommonAncestor(root.right,p,q);

        if(left != null && right != null){
            return root;
        }

        return left == null ? right:left;
    }

    // LC 230 Kth Smallest element in BST
    // approach: do inorder traversal, maintain counter check counter == k then return the node.
    static int kthSmallest(Node root, int k) {
        return helper(root,k).value;

    }

    static Node helper(Node root, int k) {
        if(root == null)
            return null;

        Node left = helper(root.left,k);
        if(left != null){
            return left;
        }
        counter++;
        if(counter == k){
            return root;
        }
         return helper(root.right,k);
    }
/*
LC 105
    Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
    Output: [3,9,20,null,null,15,7]

    */
    static Node buildTree(int[] preorder, int[] inorder) {
        if(preorder.length == 0){
            return null;
        }

        int root = preorder[0];// 3
        int index = 0;
        for (int i = 0; i < inorder.length; i++) {
            if(inorder[i] == root){
                index = i;
            }
        }
        Node node = new Node(root);

        node.left = buildTree(Arrays.copyOfRange(preorder, 1, index + 1), Arrays.copyOfRange(inorder, 0, index));
        node.right = buildTree(Arrays.copyOfRange(preorder, index + 1, preorder.length), Arrays.copyOfRange(inorder, index + 1, inorder.length));

        return node;
    }

    /*
LC 297
Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.

Clarification: The input/output format is the same as how LeetCode serializes a binary tree. You do not necessarily need to follow this format, so please be creative and come up with different approaches yourself.

Input: root = [1,2,3,null,null,4,5]
Output: [1,2,3,null,null,4,5]
Approach: do preorder traversal store them in list, convert this list into String return it. take the String then deserialize it.
    */
    static String serialize(Node root) {
        List<String> list = new ArrayList<>();
        serializeHelper(root,list);
        return String.join(",",list);
    }
    static void serializeHelper(Node root, List<String> list){

        if(root == null){
            list.add("null");
            return;
        }
        list.add(String.valueOf(root.value));

        serializeHelper(root.left,list);
        serializeHelper(root.right,list);
    }

    /*
LC 112
Given the root of a binary tree and an integer targetSum, return true if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum.
A leaf is a node with no children.

Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
Output: true
Explanation: The root-to-leaf path with the target sum is shown.

    */
    public boolean hasPathSum(Node root, int targetSum) {
        if(root == null){
            return false;
        }
        if(root.left == null && root.right ==null && root.value == targetSum){
            return true;
        }
        boolean left = hasPathSum(root.left,targetSum- root.value);
        boolean right = hasPathSum(root.right,targetSum- root.value);

        return left || right;
    }
    static boolean contains(Node root, int x){
        if(root == null)
            return false;
        if(root.value == x){
            return true;
        }

       boolean left = contains(root.left,x);
        boolean right = contains(root.right,x);

        return left || right;

    }

    static int count(Node root, int x){
        return countHelper(root,x,0);
    }

    static int countHelper(Node root, int x,int counter){
        if(root == null)
            return 0;

        if(root.value == x ){
            counter++;
        }

        counter = countHelper(root.left,x,counter);
        counter = countHelper(root.right,x,counter);

        return counter;

    }
}













