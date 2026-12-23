package com.practice.package2.binarytrees;

// my own impl

//https://www.youtube.com/watch?v=4s1Tcvm00pA&list=PL9gnSGHSqcnqfctdbCQKaw5oZ9Up2cmsq
public class ImplementBinarySearchTree {

    public static void main(String[] args) {
        int[] input = {20,15,25,10,12,22,30};
        insertElements(input);

        // if input is ascending order then tree will be complete right side only there won't be any left element so to make it both left and right hand side.
        int[] input2 = {1,2,3,4,5,6,7,8,9,10};

    }
    // insert element
   static void insertElements(int[] input) {
        Node root = new Node(input[0]);

        for (int i = 1; i < input.length;i++){
            Node newNode = new Node(input[i]);
            insertElements(root,newNode);
        }
        display(root,"");
    }

    static Node insertElements(Node root, Node newNode) { //root 25, newNode 30
        if(root == null){
            return newNode;
        }
        if(newNode.value < root.value){
            root.left = insertElements(root.left , newNode);
        }
        else {
            root.right = insertElements(root.right , newNode);
        }
        return root;
    }

    static void display(Node root, String indent){
        if(root == null){
            return;
        }
        System.out.println(indent+root.value);
        display(root.left,indent+"\t");
        display(root.right, indent+"\t");
    }

}
