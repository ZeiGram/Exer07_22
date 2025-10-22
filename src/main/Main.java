package main;

import coffeeshop.Cafe;
import coffeeshop.Barista;
import coffeeshop.Customer;

public class Main {
    public static void main(String[] args) {
        final int NUM_BARISTAS = 2;
        final int NUM_CUSTOMERS = 4;
        final int ESPRESSO_MACHINES = 2;
        final int STEAMERS = 2;

        System.out.println("Welcome! Our shop - " + NUM_BARISTAS + " baristas, " + NUM_CUSTOMERS + " customers, "
                + ESPRESSO_MACHINES + " espresso machines, " + STEAMERS + " steamers. Retry every 50 ms.");
        Cafe cafe = new Cafe(ESPRESSO_MACHINES, STEAMERS, 50);

        Thread[] baristas = new Thread[NUM_BARISTAS];
        for (int i = 0; i < NUM_BARISTAS; i++) {
            Barista worker = new Barista("B" + (i+1), cafe);
            baristas[i] = new Thread(worker, "Barista-" + (i+1));
        }

        Thread[] customers = new Thread[NUM_CUSTOMERS];
        for (int i = 0; i < NUM_CUSTOMERS; i++) {
            int drinks = 1 + (i % 2); // 1 or 2 per customer
            Customer c = new Customer("Customer-" + (i+1), cafe, drinks);
            customers[i] = new Thread(c, "Customer-" + (i+1));
            //System.out.println("Initialized Customer with name = Customer-" + (i+1) + " and number of orders = " + drinks + ".");
        }

        for (Thread t : baristas) t.start();
        for (Thread t : customers) t.start();

        for (Thread t : customers) {
           
        }

        cafe.closeForTheDay();

        for (Thread t : baristas) {
           
        }

        cafe.printReport();
        System.out.println("Goodbye.");
    }
}
