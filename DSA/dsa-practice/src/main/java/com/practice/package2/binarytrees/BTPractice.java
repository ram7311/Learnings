package com.practice.package2.binarytrees;

import java.util.*;
// BFS
public class BTPractice {
    public static void main(String[] args) {
        Node root = new Node(10);
        root.left = new Node(12);
        root.right = new Node(5);
        root.left.left = new Node(19);
        root.left.right = new Node(15);
        root.right.left = new Node(30);
        root.right.right = new Node(17);

        //preorderTraversal(root);
        //System.out.println(levelOrderTraversal(root));
        //System.out.println(averageOfLevels(root));
        //System.out.println(nextSuccessorNode(root, 12).value);
        //System.out.println(zigzagLevelOrderTraversal(root));
        //System.out.println(levelOrderTraversalReverse(root));

        Node2 root2 = new Node2(1);

        root2.left = new Node2(2);
        root2.right = new Node2(3);
        root2.left.left = new Node2(4);
        root2.left.right = new Node2(5);
        root2.right.left = new Node2(6);
        root2.right.right = new Node2(7);
        System.out.println(connect(root2).left.next.value);// 2 next connected to 3


        Node root3 = new Node(1);

        root3.left = new Node(2);
        root3.right = new Node(3);
        root3.left.right = new Node(5);

        System.out.println(rightSideView(root3));

        Node root4 = new Node(1);
        root4.left = new Node(2);
        root4.right = new Node(2);
        root4.left.left = new Node(3);
        root4.left.right = new Node(4);
        root4.right.left = new Node(4);
        root4.right.right = new Node(3);

        System.out.println("isSymmetricTree: "+isSymmetricTree(root4));
    }

    static void preorderTraversal(Node root) {
        if (root == null) {
            return;
        }
        System.out.println(root.value + " ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }

    static void inorderTraversal(Node root) {
        if (root == null) {
            return;
        }

        inorderTraversal(root.left);
        System.out.print(root.value + " ");
        inorderTraversal(root.right);
    }

    static void postorderTraversal(Node root) {
        if (root == null) {
            return;
        }

        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.value + " ");
    }
/*
    Given the root of a binary tree, return the level order traversal of its nodes’ values.
                10
              /    \
            12      5
           /  \    /  \
         19   15  30  17

    output: [[10], [12, 5], [19, 15, 30, 17]]
*/

    static List<List<Integer>> levelOrderTraversal(Node root) {
        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                level.add(current.value);

                if (current.left != null) {
                    queue.offer(current.left);
                }
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
            result.add(level);
        }
        return result;
    }
/*
    Given the root of a binary tree, return average of each Level.
                10
              /    \
            12      5
           /  \    /  \
         19   15  30  17

    Output: [10.0, 8.5, 20.25]
*/


    static List<Double> averageOfLevels(Node root) {
        List<Double> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            int sum = 0;
            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                sum += current.value;
                if (current.left != null) {
                    queue.offer(current.left);
                }
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
            result.add((double) sum / size);
        }
        return result;
    }

/*
    Given the root of a binary tree, return next successor node means right node on same level.
                10
              /    \
            12      5
           /  \    /  \
         19   15  30  17

    Input: 12
    Output: 5
*/


    static Node nextSuccessorNode(Node root, int key) {
        if (root == null) {
            return null;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {// we don't need for loop because not storing elements
            Node current = queue.poll();
            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
            if (current.value == key) {
                break;
            }
        }
        return queue.peek();
    }

/*
LC 103
Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e., from left to right, then right to left for the next level and alternate between).
                10
              /    \
            12      5
           /  \    /  \
         19   15  30  17
Input: root = [10,12,5,19,15,30,17]
Output: [[10],[5,12],[19,15,30,17]]
*/
static List<List<Integer>> zigzagLevelOrderTraversal(Node root) {
    List<List<Integer>> result = new ArrayList<>();

    if (root == null) {
        return result;
    }

    Deque<Node> deque = new LinkedList<>();

    deque.offer(root);
    boolean normalOrder = false;
    while (!deque.isEmpty()) {
        int size = deque.size();
        List<Integer> level = new ArrayList<>();

        normalOrder = !normalOrder; // toggle its same like normalOrder?false:true;
        for (int i = 0; i < size; i++) {
            if (normalOrder) {
                Node current = deque.pollFirst();
                level.add(current.value);

                if (current.left != null) {
                    deque.addLast(current.left);
                }
                if (current.right != null) {
                    deque.addLast(current.right);
                }
            }
            else {
                Node current = deque.pollLast();
                level.add(current.value);

                if (current.right != null) {
                    deque.addFirst(current.right);
                }
                if (current.left != null) {
                    deque.addFirst(current.left);
                }

            }
        }
        result.add(level);

    }
    return result;
}


/*
LC 107
    Given the root of a binary tree, return the bottom-up level order traversal of its nodes' values. (i.e., from left to right, level by level from leaf to root).
                10
              /    \
            12      5
           /  \    /  \
         19   15  30  17

    output: [[19, 15, 30, 17],[12, 5], [10]]
*/

    static List<List<Integer>> levelOrderTraversalReverse(Node root) {
        List<List<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                level.add(current.value);

                if (current.left != null) {
                    queue.offer(current.left);
                }
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
            result.add(0,level);// everytime will add at 0th index, so it will be added in reverse order
        }
        return result;
    }

    /*
LC 116
You are given a perfect binary tree where all leaves are on the same level, and every parent has two children. The binary tree has the following definition:

struct Node {
  int val;
  Node *left;
  Node *right;
  Node *next;
}
Populate each next pointer to point to its next right node. If there is no next right node, the next pointer should be set to NULL.
                1
              /    \
            2       3
           /  \    /  \
          4    5  6    7

    output: [1,#,2,3,#,4,5,6,7,#]
*/

    static Node2 connect(Node2 root) {
        if (root == null){
            return null;
        }
        Node2 leftMost = root;
        while(leftMost.left != null){
            Node2 current = leftMost;
            while(current != null) {
                current.left.next = current.right;
                if (current.next != null) {
                    current.right.next = current.next.left;
                }
                current = current.next;
            }
            leftMost=leftMost.left;
        }
        return root;
    }

/*
LC 199
Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.

Input: root = [1,2,3,null,5,null,null]
Output: [1,3,5]

                1 <---
              /    \
            2       3 <---
              \
               5 <----

*/

    static List<Integer> rightSideView(Node root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                Node current = queue.poll();
                if (i == size - 1) {
                    result.add(current.value);
                }
                if (current.left != null) {
                    queue.offer(current.left);
                }
                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
        }
        return result;
    }


/*
LC 993
Given the root of a binary tree with unique values and the values of two different nodes of the tree x and y, return true if the nodes corresponding to the values x and y in the tree are cousins, or false otherwise.
Two nodes of a binary tree are cousins if they have the same depth with different parents.
Note that in a binary tree, the root node is at the depth 0, and children of each depth k node are at the depth k + 1

Input: root = [1,2,3,4], x = 4, y = 3
Output: false

Input: root = [1,2,3,null,4,null,5], x = 5, y = 4
Output: true
                1
              /    \
            2       3
              \       \
               4       5

Approach: find x,y nodes. check x,y nodes on same level, both are not siblings

*/

    static boolean isCousins(Node root) {
        Node xx = findNode(root,5);
        Node yy = findNode(root,4);

        return findLevel(root,xx,0) == findLevel(root,yy,0) && !isSiblings(root,xx,yy);
    }
    static Node findNode(Node node, int key){
        if(node == null){
            return null;
        }
        if(node.value == key){
            return node;
        }
        Node n = findNode(node.left,key);
        if(n != null){
            return n;
        }
        return findNode(node.right,key);
    }

    static int findLevel(Node node,Node xx, int lev){
        if(node == null){
            return 0;
        }
        if(node == xx){
            return lev;
        }
       int l = findLevel(node.left,xx, lev+1);
        if(l != 0){
            return l;
        }
        return findLevel(node.right,xx, lev+1);
    }

    static boolean isSiblings(Node node, Node xx, Node yy){
        if(node == null){
            return false;
        }
       return  (node.left == xx && node.right == yy || node.left == yy && node.right == xx ||
               isSiblings(node.left,xx,yy) || isSiblings(node.right,xx,yy));
    }

/*
LC 101 Symmetric Tree
Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

Input: root = [1,2,2,3,4,4,3]
Output: true
                1
              /    \
            2       2
          /   \   /   \
         3     4 4     3 , 2 2 4 3 3 4

*/

    static boolean isSymmetricTree(Node root) {

        if(root == null){
            return false;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.offer(root.left); // 2
        queue.offer(root.right); // 2

        while(!queue.isEmpty()){
            Node left = queue.poll();
            Node right = queue.poll();

            if(left == null && right == null) {
                continue;
            }
            if(left == null || right == null) {
                return false;
            }
            if(left.value != right.value){
                return false;
            }
            queue.offer(left.left);
            queue.offer(right.right);
            queue.offer(left.right);
            queue.offer(right.left);
        }
        return true;
    }
}











