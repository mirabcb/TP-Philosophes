package diningphilosophers;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Philosopher extends Thread {
    private final static int delai = 1000;
    private final ChopStick myLeftStick;
    private final ChopStick myRightStick;
    private volatile boolean running = true;
    private final Random random = new Random();

    public Philosopher(String name, ChopStick left, ChopStick right) {
        super(name);
        myLeftStick = left;
        myRightStick = right;
    }

    private void think() throws InterruptedException {
        System.out.println("M." + getName() + " pense...");
        sleep(delai + random.nextInt(delai + 1));
        System.out.println("M." + getName() + " arrête de penser");
    }

    private void eat() throws InterruptedException {
        System.out.println("M." + getName() + " mange...");
        sleep(delai + random.nextInt(delai + 1));
    }

    @Override
    public void run() {
        while (running) {
            boolean leftTaken = false;
            boolean rightTaken = false;

            try {
                think();

                // Phase 1 : essayer de prendre les deux baguettes
                leftTaken = myLeftStick.tryTake();

                if (leftTaken) {
                    rightTaken = myRightStick.tryTake();
                }

                if (leftTaken && rightTaken) {
                    // Phase 2 : manger puis libérer les deux baguettes
                    eat();
                } else {
                    System.out.println("M." + getName()
                            + " libère sa baguette et réessaie.");
                }

            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                break;
            } finally {
                // Toujours libérer les baguettes prises
                if (rightTaken) {
                    myRightStick.release();
                }
                if (leftTaken) {
                    myLeftStick.release();
                }
            }
        }

        System.out.println("M." + getName() + " quitte la table.");
    }

    public void leaveTable() {
        running = false;
        interrupt();
    }
}