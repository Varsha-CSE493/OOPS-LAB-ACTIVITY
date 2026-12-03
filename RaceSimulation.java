
package exp8;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;

public class RaceSimulation {

    private static final AtomicReference<String> winner =
            new AtomicReference<>(null);

    static class Runner implements Runnable {

        private String name;
        private int minDelay;
        private int maxDelay;

        public Runner(String name, int minDelay, int maxDelay) {
            this.name = name;
            this.minDelay = minDelay;
            this.maxDelay = maxDelay;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 10; i++) {
                    int delay = ThreadLocalRandom.current()
                            .nextInt(minDelay, maxDelay + 1);

                    Thread.sleep(delay);
                }

                winner.compareAndSet(null, name);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {

        Thread runnerA = new Thread(
                new Runner("Runner A", 200, 300));

        Thread runnerB = new Thread(
                new Runner("Runner B", 50, 100));

        runnerA.start();
        runnerB.start();

        try {
            runnerA.join();
            runnerB.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Runner A finished!");
        System.out.println(winner.get() + " wins the Race!");
        System.out.println("Runner B finished!");

       
        System.out.println("~~~~~~~~~~~~~~~~~~~~~");
       ;   
	System.out.println("Name:V.Sasidharan "); 
    System.out.println("Reg.no:2117250020390"); 

        System.out.println("~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Runner B finished!");
    }
}
