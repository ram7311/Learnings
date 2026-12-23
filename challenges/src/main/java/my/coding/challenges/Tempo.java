package my.coding.challenges;

import org.springframework.scheduling.annotation.Async;
import java.util.concurrent.CompletableFuture;

public class Tempo {

    public static void main(String[] args) {
        Tempo t = new Tempo();
        CompletableFuture<Integer> m1Result  = (CompletableFuture<Integer>)t.m1(1000);

        CompletableFuture<Integer> m2Result  = (CompletableFuture<Integer>)t.m2(1000);


        CompletableFuture.allOf(
                m1Result,m2Result
        ).join();

    }

    @Async
    //@Retryable(value = { Exception.class }, backoff = @Backoff(delay = 3000))
    public CompletableFuture<Integer> m1(int num1){
        int total =0;
        for(int i = 1;i<=num1;i++){
            total +=i;
            System.out.println("m---1");
        }
        return CompletableFuture.completedFuture(total);
    }

    @Async
    public CompletableFuture<Integer> m2(int num2){
        int totall =0;
        for(int i = 1;i<=num2;i++){
            totall +=i;
            System.out.println("m---2");
        }
        return CompletableFuture.completedFuture(totall);
    }
}