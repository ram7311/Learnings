package my.coding.questions_faced_in_interviews.atomic_integer.problem;

public class MyThread extends Thread{

    Main obj;
    public MyThread(Main obj){
        this.obj = obj;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 1000; i++) {
            obj.incrementCounter();
            System.out.println(Thread.currentThread().getName()+" ---> "+ obj.counter);
        }
    }
}