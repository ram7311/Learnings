package my.coding.random;

public class Tests {
    public static void main(String[] args) {

        //System.out.println(nums());
        System.out.println(nums2());
    }

    public static int nums(){
        int i=10;
        try{
            System.out.println("I value is "+i);
            return i++;//even return here still finally executes

        } catch(Exception e){

            e.printStackTrace();

        }finally {

            System.out.println("its finally");
        }
        return i;
    }

    public static int nums2(){
        int i=100;
        try{
            System.out.println("I value is "+i);
            System.exit(1);//THis is the only case where finally will not be executed
        } catch(Exception e){
            e.printStackTrace();
        }finally {
            System.out.println("its finally in nums2");//never printed
        }
        return i;
    }



}
