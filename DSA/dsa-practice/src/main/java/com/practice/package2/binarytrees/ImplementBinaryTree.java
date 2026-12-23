package com.practice.package2.binarytrees;

import java.util.Scanner;
//https://www.youtube.com/watch?v=4s1Tcvm00pA&list=PL9gnSGHSqcnqfctdbCQKaw5oZ9Up2cmsq
public class ImplementBinaryTree {
    private Node root;
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        insertElements(scanner);
    }
    // insert element
   static void insertElements(Scanner scanner) {

        System.out.println("Enter the root node value ");
        int value = scanner.nextInt();
        Node root = new Node(value);
        insertElements(scanner,root);
        display(root,"");
    }

    static void insertElements(Scanner scanner,Node root) {
        System.out.println("you wanna insert element at left ");
        boolean left = scanner.nextBoolean();
        if(left){
            System.out.println("enter left node value ");
            int value = scanner.nextInt();
            Node leftNode = new Node(value);
            root.left = leftNode;
            insertElements(scanner,leftNode);
        }
        System.out.println("you wanna insert element at right ");
        boolean right = scanner.nextBoolean();
        if(right){
            System.out.println("enter right node value ");
            int value = scanner.nextInt();
            Node rightNode = new Node(value);
            root.right = rightNode;
            insertElements(scanner,rightNode);
        }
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
