/*
Design and implement a multithreaded Java program that performs different numerical tasks concurrently using multiple threads.
The program should:
    1. Create three separate threads, each performing a distinct task:
        o Thread 1: Prints even numbers from 1 to 20.
        o Thread 2: Prints odd numbers from 1 to 20.
        o Thread 3: Calculates and displays the sum of numbers from 1 to 20.
*/

package Lab_Assignment_2;

// -------- Thread 1: Print Even Numbers --------
class EvenThread extends Thread {
    public void run() {
        System.out.println("Even Numbers (1 to 20):");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n");
    }
}

// -------- Thread 2: Print Odd Numbers --------
class OddThread extends Thread {
    public void run() {
        System.out.println("Odd Numbers (1 to 20):");
        for (int i = 1; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n");
    }
}

// -------- Thread 3: Sum of 1 to 20 --------
class SumThread extends Thread {
    public void run() {
        int sum = 0;
        for (int i = 1; i <= 20; i++) {
            sum += i;
        }
        System.out.println("Sum of numbers from 1 to 20: " + sum);
    }
}

// -------- Main Class --------
public class MultiThreadDemo {
    public static void main(String[] args) {

        EvenThread t1 = new EvenThread();
        OddThread t2 = new OddThread();
        SumThread t3 = new SumThread();

        // Start all threads
        t1.start();
        t2.start();
        t3.start();
    }
}

