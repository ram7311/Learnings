package com.practice.package2.linkedlist;

public class NodeTest2 {
    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        printList(head);
        System.out.println("\n--------------------------");
        head = insertAtBeginning(head, 2);
        System.out.println("\n--------------------------");
        printList(head);

        System.out.println("\n--------------------------");
        insertAtEnd(head, 31);
        printList(head);
        System.out.println("\n--------------------------");
       head = insertAtPosition(head, 25,3);
       printList(head);
        System.out.println("\n--------------------------");
        head = deleteFromBeginning(head);
        printList(head);

        System.out.println("\n--------------------------");
        head = deleteFromEnd(head);
        printList(head);

        System.out.println("\n--------------------------");
        head = deleteAtPosition(head,2);
        printList(head);

        System.out.println("\n--------------------------");

        // 10 20 30
        System.out.println(search(head,209));

        Node node1 = new Node(10);
        node1.next = new Node(20);
        node1.next.next = new Node(30);
        node1.next.next.next = new Node(40);
        System.out.println("\n--------------------------");
        printList(node1);

        System.out.println("\n--------------------------");
        node1 = reverseLinkedList(node1);
        printList(node1);

        Node input = new Node(1);
        input.next = new Node(2);
        input.next.next = new Node(3);
        input.next.next.next = new Node(4);
        //input.next.next.next.next = new Node(5);

        Node i= reverseLinkedListRecursive(input);

        System.out.println("\n--------------------------");
        printList(i);

        System.out.println("\n--------------------------");
        middleElementInLL();

        System.out.println("\n--------------------------");
        middleElementInLLSlowFastPointerWay();

        System.out.println("\n--------------------------");
        boolean cycled=cycleExistsLL(createCycledLL());
        System.out.println("cycled --> "+cycled);

        System.out.println("\n--------------------------");
        boolean cyc = cycleExistsLLSlowFastPointer(createCycledLL());
        System.out.println("cyc --> "+cyc);

        System.out.println("\n-------remove duplicates-------------------");
        Node noDuplicates = removeDuplicatesInSortedLL(createDuplicatesLL());
        printList(noDuplicates);

        System.out.println("\n--------------------------");
        //mergeTwoSortedLL(sortedLL1(),sortedLL2());
        System.out.println("\n--------------------------");

        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        printList(n1);
        deleteNode(n4);
        System.out.println("\n--------------------------");
        printList(n1);

        System.out.println("\n--------------------------");
        Node[] narray = intersectionInput();
        Node intersected = intersection(narray[0],narray[1]);
        System.out.println("intersected "+intersected.data);

        System.out.println("\n--------------------------");
        Node intersected2 = intersectionTwoPointer(narray[0],narray[1]);
        System.out.println("intersected2 --> "+intersected2.data);

        System.out.println("\n------------removeLLElements--------------");
        Node removed = removeLLElements(removeLLInput(),6);
        printList(removed);

        System.out.println("\n--------------------------");
        boolean isPalindrome = palindrome(palindromeInput());
        System.out.println("isPalindrome --> "+isPalindrome);


        System.out.println("\n--------------------------");
        int binaryToDecimal = convertBinaryToDecimal(binaryToDecimalInput());
        System.out.println("binaryToDecimal --> "+binaryToDecimal);

        System.out.println("\n-------------removeNthNodeFromEnd-------------");
        Node result = removeNthNodeFromEnd(createLL(),2);
        printList(result);
    }

    static Node createLL(){
        Node input = new Node(1);
        input.next = new Node(2);
        input.next.next = new Node(3);
        input.next.next.next = new Node(4);
        input.next.next.next.next = new Node(5);
        input.next.next.next.next.next = new Node(6);
        return input;
    }
    static Node createCycledLL(){
        Node input = new Node(1);
        input.next = new Node(2);
        input.next.next = new Node(3);
        Node node4 = new Node(4);
        input.next.next.next = node4;
        input.next.next.next.next = new Node(5);
        input.next.next.next.next.next = node4;
        return input;
    }
    static Node createDuplicatesLL(){
        Node input = new Node(1);
        input.next = new Node(1);
        input.next.next = new Node(2);
        input.next.next.next = new Node(3);
        input.next.next.next.next = new Node(3);
        input.next.next.next.next.next = new Node(3);
        return input;
    }

    static Node sortedLL1(){
        Node input = new Node(1);
        input.next = new Node(2);
        input.next.next = new Node(10);
        return input;
    }
    static Node sortedLL2(){
        Node input = new Node(5);
        input.next = new Node(6);
        return input;
    }
    static Node[] intersectionInput(){
        Node[] narray = new Node[2];
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n7 = new Node(7);
        Node n8 = new Node(8);
        Node n9 = new Node(9);

        Node aHead = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n7;
        n7.next = n8;
        n8.next = n9;

        Node bHead = new Node(4);
        Node b2 = new Node(5);
        bHead.next = b2;
        b2.next = n7;   // 👈 IMPORTANT: b2.next points to SAME n7
        System.out.println(n7+"----"+b2.next);
        narray[0]=aHead;
        narray[1]=bHead;
        return narray;

    }
    static Node removeLLInput(){
        Node input = new Node(1);
        input.next = new Node(2);
        input.next.next = new Node(6);
        input.next.next.next = new Node(3);
        input.next.next.next.next = new Node(6);
        input.next.next.next.next.next = new Node(6);
        return input;
    }

    static Node palindromeInput(){
        Node input = new Node(1);
        input.next = new Node(2);
        input.next.next = new Node(3);
        input.next.next.next = new Node(2);
        input.next.next.next.next = new Node(1);
        return input;
    }

    static Node binaryToDecimalInput(){
        Node input = new Node(1);
        input.next = new Node(0);
        input.next.next = new Node(1);
        //input.next.next.next = new Node(2);
        //input.next.next.next.next = new Node(1);
        return input;
    }
    static void printList(Node head){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
    static Node insertAtBeginning(Node head, int value){
        Node newNode = new Node(value);
        newNode.next = head;
        return newNode;
    }

    static Node insertAtEnd(Node head, int value) {
        Node newNode = new Node(value);

        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;

        return head;
    }

    // 10 20 (25) 30
    static Node insertAtPosition(Node head, int value, int position) {
        Node newNode = new Node(value);

        Node temp = head;

        for (int i =1; i<position && temp!=null ;i++){
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        return head;
    }

    // 2 10 20 25 30 31
    static Node deleteFromBeginning(Node head) {
        if(head == null){
            System.out.println("List is empty");
            return null;
        }
        return head.next;
    }
    // 10 20 25 30 31
    static Node deleteFromEnd(Node head) {

        if(head == null || head.next==null){
            return null;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next=null;
        return head;
    }

    // 10 20 (25) 30 position = 3
    static Node deleteAtPosition(Node head, int position) {
        if(head == null || head.next==null){
            return null;
        }

        Node temp = head;
        for (int i = 1; i < position ; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }

    static boolean search(Node head, int key) {
        Node temp = head;
        while(temp != null){
            if(temp.data == key){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // MFQ
    // 10 -> 20 -> 30 -> 40 -> null
    // 40 -> 30 -> 20 -> 10 -> null
    static Node reverseLinkedList(Node head) {

        Node current = head;
        Node prev = null;// 10

        while (current != null){
            Node next = current.next;// 20
            current.next = prev; // 20 -> 10 -> null remember this point you can do remaining logic automatically

            prev = current;
            current = next;
        }
        return prev;

    }

    // https://www.youtube.com/watch?v=ps2Z9n5H03Y
    //input -->  1 2 3 4 5
    // output --> 5->4->3->2->1
    static Node reverseLinkedListRecursive(Node node){

        if(node == null || node.next == null){
            return node;
        }
        Node newHead = reverseLinkedListRecursive(node.next);
        node.next.next = node;
        node.next = null; // to break old link
        return newHead;
    }

    // head = 1 2 3 4 5
    static void middleElementInLL(){
        Node head = createLL();
        Node temp = head;
        Node temp2 = head;
        int counter = 0;
        while (temp != null){
            temp = temp.next;
            counter++;
        }

        for (int i = 0; i < counter/2; i++) {
            temp2 = temp2.next;
        }
        System.out.println("Middle element in LL --> "+temp2.data);
    }

    // 1 2 3 4 5
    // slow pointer moves 1 step fast moves two steps per each iteration. when fast pointer reached to end then slow pointer exactly would be at middle
    static void middleElementInLLSlowFastPointerWay(){
        Node head = createLL();

        Node slow = head;
        Node fast = head;

        while(fast !=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("middleElementInLLSlowFastPointerWay --> "+slow.data);

    }

    // 1-> 2-> 3-> 4-> 5->4(if this 5 next points back to prev 4 means it forms cycle).
    // it works only when last node points to exactly prev node.
    // if it points to 3 nodes back to last node then below slow fast pointer is best
    static boolean cycleExistsLL(Node head){
        if(head == null)
            return false;
        Node temp = head;
        Node prev= head;
        while(temp != null){
            if(prev == temp.next){
                return true;
            }
            prev=temp;
            temp= temp.next;
        }
        return false;
    }

    //If there is a loop, fast will eventually meet slow at some point inside the loop.
    //If no loop, fast will reach null.
    // 1-> 2-> 3-> 4-> 5->4
    static boolean cycleExistsLLSlowFastPointer(Node head){
        if(head == null || head.next == null)
            return false;

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast)
                return true;
        }
        return false;
    }

    // 1 1 2 3 3 4
    // approach: when found 1 == 1 linking the left side one next to 2
    static Node removeDuplicatesInSortedLL(Node head){

        if(head == null || head.next == null){
            return head;
        }
        Node curr = head.next;
        Node prev = head;

        while(curr != null){
            if(prev.data == curr.data){
                prev.next=curr.next;
            }else {
                prev = curr; // its required when 3 3 3 then use pen and paper to understand this
            }
            curr = curr.next;
        }
        return head;
    }

    // a = 1->2->10
    // b = 5->6
    // 1 2 5
    static Node mergeTwoSortedLLUsingTemporaryNode(Node a, Node b) {

        if (a == null) return b;
        if (b == null) return a;

        Node dummy = new Node(-1);  // temporary dummy node
        Node tail = dummy;          // tail pointer to build merged list

        Node p1 = a;
        Node p2 = b;

        // merge while both lists have nodes
        while (p1 != null && p2 != null) {
            if (p1.data <= p2.data) {
                tail.next = p1;     // attach p1
                p1 = p1.next;       // move p1
            } else {
                tail.next = p2;     // attach p2
                p2 = p2.next;       // move p2
            }
            tail = tail.next;       // move tail forward
        }

        // attach the remainder list
        if (p1 != null) {
            tail.next = p1;
        } else {
            tail.next = p2;
        }

        return dummy.next;          // result list begins after dummy
    }

    // a = 1->2->10
    // b = 5->6
    // 1 2 5
    static Node mergeTwoSortedLLInPlace(Node a, Node b) {

        if (a == null) return b;
        if (b == null) return a;

        // Decide the head first
        Node head;
        Node prev;

        if (a.data <= b.data) {
            head = a;
            prev = a;
            a = a.next;
        } else {
            head = b;
            prev = b;
            b = b.next;
        }

        // Merge using prev, a, b
        while (a != null && b != null) {
            if (a.data <= b.data) {
                prev.next = a;
                prev = a;
                a = a.next;
            } else {
                prev.next = b;
                prev = b;
                b = b.next;
            }
        }

        // Attach remaining part
        if (a != null) {
            prev.next = a;
        } else {
            prev.next = b;
        }

        return head;
    }

/*
🧩 Question: Delete Node in a Linked List

You are given a node to delete in a singly linked list.
You are NOT given the head of the list.
The node to delete is not the last node of the linked list.
here we don’t have prev and no head, so we can’t reach previous node.
approach: copy the next node’s data into the current node,
and skip the next node.
*/

    // input : node 3
    static void deleteNode(Node node){
        if(node == null || node.next == null)
            return;

        node.data = node.next.data;
        node.next = node.next.next;
    }

/*
It does NOT mean: Same value appears in both lists
It DOES mean: At some point, both lists point to the exact same node in memory
        List A
          |
          v
A:  1 → 2 → 3
              \
               7 → 8 → 9 → null
              /
B:       4 → 5
          ^
          |
        List B

*/

    // a: 1->2->3->7->8->9
    // b: 4->5->7->8->9
    static Node intersection(Node a, Node b){

        Node b1 = b;
        while(a != null){
            b1 = b;
            while(b1 != null){
                if(a==b1)
                    return b1;
                b1=b1.next;
            }
            a=a.next;
        }
        return null;
    }

    // a: 1->2->3->7->8->9
    // b: 4->5->7->8->9

    static Node intersectionTwoPointer(Node a, Node b){
        Node p1 =a;
        Node p2 =b;
        while(p1 != p2){

            if(p1==null){
                p1 = b;
            }
            if(p2==null){
                p2 = a;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return p1;
    }

    // same above logic using ? instead of if
    static Node intersectionTwoPointerSimplified(Node a, Node b){
        Node p1 =a;
        Node p2 =b;
        while(p1 != p2){
            p1 = (p1==null) ? b : p1.next;
            p2 = (p2==null) ? a : p2.next;
        }
        return p1;
    }
/*
🧩 Remove Linked List Elements
Given the head of a singly linked list and an integer value val,
remove all nodes from the list that have value equal to val, and return the updated head.
Input:
List: 1 → 2 → 6 → 3 → 4 → 6 → 5
val = 6

Output:
1 → 2 → 3 → 4 → 5

Input:
List: 7 → 7 → 7 → 7
val = 7

Output:
null

*/
    static Node removeLLElements(Node head, int value){
        while(head != null && head.data == value) {
            head = head.next;
        }
        if(head == null){
            return null;
        }
        Node prev = head;
        Node curr = head.next;

        while(curr != null){
            if(curr.data == value){
                prev.next = curr.next;
            }else {
                prev = curr;
            }
            curr = curr.next;
        }
        return head;
    }
/*
🧩 Question: Palindrome Linked List
input : 1->2->3->2->1
*/
    static boolean palindrome(Node head){
        if(head == null){
            return false;
        }
        Node slow = head;
        Node fast= head;
        while(fast !=null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node prev = null;
        Node curr = slow;
        while(curr !=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node front = head;
         while(prev != null){
             if(prev.data != front.data){
                 return false;
             }
             front = front.next;
             prev = prev.next;
         }
         return true;
    }
/*
🧩 Question 10: Convert Binary Number in Linked List to Integer
You are given the head of a singly linked list.
The linked list represents a binary number, where:
Input: 1 → 0 → 1
Binary: (1 0 1)₂
Output: 5
*/

    static int convertBinaryToDecimal(Node head){

        if(head == null)
            return 0;

        //reverse LL
        Node prev = null;
        Node curr = head;

        while (curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr=next;
        }
        int count=0;
        for (int i = 0; prev!=null; i++) {
           count += (int) (Math.pow(2,i)* prev.data);
           prev=prev.next;
        }
        return count;
    }
/*
  Multiplying by 2 is equal to shifting the binary number left by 1 bit.
1 (binary) = 1
Left shift = 10 (binary) = 2

approach : left shift+add current bit
res = 0
res = 0*2 + 1 = 1
res = 1*2 + 0 = 2
res = 2*2 + 1 = 5


*/
    static int convertBinaryToDecimalLeftShift(Node head) {

        int result = 0;

        while (head != null) {
            result = result * 2 + head.data;  // shift left + add bit
            head = head.next;
        }

        return result;
    }
/*
LL Medium problems
🧩 Problem 1: Remove N-th Node From End of List
Given the head of a singly linked list and an integer n,
remove the n-th node from the end of the list, and return the head.
Input:
List: 1 → 2 → 3 → 4 → 5
n = 2

Output: removed 4 because it's 2nd from last
1 → 2 → 3 → 5
*/
// here i did in two pass
    static Node removeNthNodeFromEnd(Node head, int n){

        Node p1 = head;
        Node p2 = head;
        int p1Counter = 1;
        int p2Counter = 1;

        while(p2.next!=null ){
            p2Counter++;
            p2 = p2.next;
        }
        int removableNode = (p2Counter-n)+1;

        // delete head, if n = 1 //edge case
        if (removableNode == 1) {
            return head.next;
        }

        Node prev = null;
        while(p1 != null){
            if(p1Counter == removableNode){
                prev.next = p1.next;
            }
            prev = p1;
            p1 = p1.next;
            p1Counter++;
        }
        return head;
    }

    // its one pass : Two-Pointer Fixed-Gap Pattern.
    //fast and slow.
    //Then move both pointers together until fast reaches the end.
    //At that moment, slow will be just before the node we must delete.
    static Node removeNthFromEnd(Node head, int n) {

        Node dummy = new Node(-1);
        dummy.next = head;

        Node slow = dummy;
        Node fast = dummy;

        // create gap n
        for (int i = 0; i < n + 1; i++) {
            fast = fast.next;
        }

        // move both until fast reaches end
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // delete
        slow.next = slow.next.next;

        return dummy.next;
    }
/*
Input:
head = 1 → 2 → 3 → 4 → 5
k = 2

Output:
4 → 5 → 1 → 2 → 3

*/
    static Node rotateRight(Node head, int k) {

        if (head == null || k == 0) return head;

        Node temp = head;
        int n = 0;

        // reach last element & count nodes
        while (temp.next != null) {
            temp = temp.next;
            n++;               // number of edges, like n = length-1
        }

        // make circular
        temp.next = head;     // last node points to head

        // normalize k
        k = k % (n + 1);// actually n-k is enough to find the middle but this equation is required for a edge case
        // when size of LL is 3 k=4 then rotating 4 times or 1 time both same so with this equation will get 1
        // length = 3
        //k % length = 4 % 3 = 1

        int jump = n - k;     // number of steps to new tail

        temp = head;
        while (jump > 0) {
            temp = temp.next;
            jump--;
        }

        Node returnHead = temp.next;  // new head
        temp.next = null;             // break the circle

        return returnHead;
    }
/*

🧩 Odd–Even Linked List — Problem Statement
Given the head of a singly linked list, rearrange the nodes so that all nodes at odd indices appear first,
followed by nodes at even indices, and return the reordered list.
Input:
1 → 2 → 3 → 4 → 5

Positions:
1(O),2(E),3(O),4(E),5(O)

Output:
1 → 3 → 5 → 2 → 4
*/
    static Node oddEvenList(Node head) {
        if (head == null || head.next == null) return head;

        Node odd = head;
        Node even = head.next;
        Node evenHead = even; // to connect later

        while (even != null && even.next != null) {
            odd.next = even.next;  // link next odd
            odd = odd.next;

            even.next = odd.next;  // link next even
            even = even.next;
        }

        odd.next = evenHead;  // attach even list at the end

        return head;
    }

/*
🧩 Problem 4: Reorder List
Given the head of a singly linked list, reorder the list in the following pattern:
L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → ...
Input:
1 → 2 → 3 → 4 → 5
Reordered form:
1 → 5 → 2 → 4 → 3
*/
static void reorderList(Node head) {
    if (head == null || head.next == null) return;

    // 1. Find middle (end of first half)
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    // slow is at middle

    // 2. Reverse second half starting from slow.next
    Node second = slow.next;
    slow.next = null; // break first and second halves

    Node prev = null;
    Node curr = second;
    while (curr != null) {
        Node next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    // now 'prev' is head of reversed second half

    // 3. Merge first half (head) and reversed second half (prev)
    Node first = head;
    second = prev;

    while (second != null) {
        Node tmp1 = first.next;
        Node tmp2 = second.next;

        first.next = second;
        second.next = tmp1;

        first = tmp1;
        second = tmp2;
    }
}
/*
https://www.youtube.com/watch?v=lIar1skcQYI
🧩 Problem 5: Reverse Nodes in K-Group
Given the head of a singly linked list, reverse the nodes of the list k at a time, and return the modified list.
 Input:
head = 1 → 2 → 3 → 4 → 5
k = 2
Group reversals:
(1 → 2) → (3 → 4) → 5
Output:
2 → 1 → 4 → 3 → 5
*/


    // Doubly LL is easy
/*
1️⃣ Head node : Has no previous node so head.prev = null
2️⃣ Tail node : Has no next node so tail.next = null
NULL ← 1 ⇄ 2 ⇄ 3 ⇄ 4 ⇄ 5 → NULL

*/
    static DLLNode deleteNode(DLLNode node) {
        if (node == null) return null;

        if (node.prev != null) {
            node.prev.next = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        }

        return node; // optional: return deleted node
    }
    static DLLNode reverseDLL(DLLNode head) {
        if (head == null) return null;

        DLLNode curr = head;
        DLLNode prev = null;

        // NULL->1 ==> 1->NULL
        // NULL ← 1 ⇄ 2 ⇄ 3 ⇄ 4 ⇄ 5 → NULL
        // NULL ← 5 ⇄ 4 ⇄ 3 ⇄ 2 ⇄ 1 → NULL
        while (curr != null) {
            // swap next and prev
            DLLNode next = curr.next;
            curr.next = curr.prev;
            curr.prev = next;

            prev = curr;
            curr = next;
        }

        return prev; // new head
    }
}