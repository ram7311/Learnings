package my.coding.challenges;

public class Kaa {
    public static void main(String[] args) {
        String myMail = "Ramkumar7311@gmail.com";

        if(myMail.matches("^[a-zA-Z0-9.+-_]+@[a-zA-Z0-9]+\\.[a-zA-Z]{3,}$"))
        {
            System.out.println("valid");
        } else {
            System.out.println("in-valid");
        }
    }
}
