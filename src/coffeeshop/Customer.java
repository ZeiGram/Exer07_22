package coffeeshop;

import java.util.ArrayList;
import java.util.Random;

public class Customer implements Runnable {
    private static volatile int COUNTER = 0;
    private static final Random RNG = new Random();

    private final String name;
    private final Cafe cafe;
    private final int numOrders;

    public Customer(String name, Cafe cafe, int numOrders) {
        this.name = name;
        this.cafe = cafe;
        this.numOrders = numOrders;
        System.out.println("Created Customer with name = " + name + " and numOrders = " + numOrders + ".");
        COUNTER++;
    }

 

    private ArrayList<OrderStep> randomRecipe() {
    	System.out.println("Assigning a random recipe for customer's order...");
        int pick = RNG.nextInt(3);
        ArrayList<OrderStep> steps = new ArrayList<OrderStep>();
        steps.add(new OrderStep("GRIND", StationType.NONE));
        if (pick == 0) {
        	System.out.println("Picked recipe 1 - requires grind, extract, steam, assemble");
            steps.add(new OrderStep("EXTRACT", StationType.ESPRESSO));
            steps.add(new OrderStep("STEAM", StationType.STEAMER));
            steps.add(new OrderStep("ASSEMBLE", StationType.NONE));
        } else if (pick == 1) {
        	System.out.println("Picked recipe 2 - requires grind, extract, assemble");
            steps.add(new OrderStep("EXTRACT", StationType.ESPRESSO));
            steps.add(new OrderStep("ASSEMBLE", StationType.NONE));
        } else {
        	System.out.println("Picked recipe 3 - requires grind, extract, steam, assemble");
            steps.add(new OrderStep("EXTRACT", StationType.ESPRESSO));
            steps.add(new OrderStep("STEAM", StationType.STEAMER));
            steps.add(new OrderStep("ASSEMBLE", StationType.NONE));
        }
        return steps;
    }



	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
}
