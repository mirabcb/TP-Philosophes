package diningphilosophers;

public class ChopStick {
    private static int stickCount = 0;
    private boolean iAmFree = true;
    private final int myNumber;

    public ChopStick() {
        synchronized (ChopStick.class) {
            myNumber = ++stickCount;
        }
    }

    // Essayer de prendre la baguette sans attendre
    synchronized public boolean tryTake() {
        if (!iAmFree) {
            return false;
        }

        iAmFree = false;
        System.out.println("baguette " + myNumber + " prise");
        return true;
    }

    // Libérer la baguette
    synchronized public void release() {
        if (!iAmFree) {
            iAmFree = true;
            System.out.println("baguette " + myNumber + " relâchée");
            notifyAll();
        }
    }

    @Override
    public String toString() {
        return "baguette #" + myNumber;
    }
}