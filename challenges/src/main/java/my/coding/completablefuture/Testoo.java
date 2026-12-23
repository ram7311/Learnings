package my.coding.completablefuture;

public class Testoo {
    public static void main(String[] args) {
        int pre=0;
        int next=1;
        while(next<=100){


            System.out.print(next+" ");
            int temp=pre+next;
            pre=next;
            next=temp;
        }
    }
}
