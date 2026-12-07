
package diningphilosophers;

import java.util.concurrent.locks.ReentrantLock;

public class ChopStick {

    private static int stickCount = 0;

    private final int myNumber;
    private final ReentrantLock lock = new ReentrantLock();

    public ChopStick() {
        synchronized (ChopStick.class) {
            myNumber = ++stickCount;
        }
    }

    // Essayer de prendre la baguette sans attendre
    public boolean tryTake() {
        if (lock.tryLock()) {
            System.out.println("baguette " + myNumber + " prise");
            return true;
        }

        return false;
    }

    // Libérer la baguette
    public void release() {
        if (lock.isHeldByCurrentThread()) {
            System.out.println("baguette " + myNumber + " relâchée");
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        return "baguette #" + myNumber;
    }
}
