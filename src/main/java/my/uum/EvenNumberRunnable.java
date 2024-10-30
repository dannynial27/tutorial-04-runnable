package my.uum;

public class EvenNumberRunnable implements Runnable {
    private final int start;
    private final int end;

    public EvenNumberRunnable(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) { // Check if number is even
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        }
    }
}
