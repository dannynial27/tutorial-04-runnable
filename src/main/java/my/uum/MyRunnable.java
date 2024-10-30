package my.uum;

import java.util.Scanner;

public class MyRunnable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input for x and y
        System.out.print("Please input x: ");
        int x = scanner.nextInt();
        System.out.print("Please input y: ");
        int y = scanner.nextInt();

        scanner.close();

        // Create and start threads for odd and even number display
        Thread oddThread = new Thread(new OddNumberRunnable(x, y));
        Thread evenThread = new Thread(new EvenNumberRunnable(x, y));

        oddThread.start();
        evenThread.start();
    }
}

