package iscot.server;

public class TesteLatch {

    public static void main(String[] args)
            throws InterruptedException {

        ModifiedCountdownLatch latch =
                new ModifiedCountdownLatch(3);

        latch.countdown();
        latch.countdown();
        latch.countdown();

        System.out.println("Inicio da espera");

        latch.await(5000);

        System.out.println("Fim da espera");
    }
}