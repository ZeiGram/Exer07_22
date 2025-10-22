package coffeeshop;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Cafe {
    private final ArrayList<Order> pendingOrders = new ArrayList<Order>();
    private boolean closing = false;

    private final ArrayList<Station> espressoMachines = new ArrayList<Station>();
    private final ArrayList<Station> steamers = new ArrayList<Station>();

    private final ArrayList<String> history = new ArrayList<String>();
    private final HashMap<String, Long> baristaTotals = new HashMap<String, Long>();

    private final int retryMs;

    public Cafe(int espressoCount, int steamerCount, int retryMs) {
        this.retryMs = retryMs;
        System.out.println("Cafe created. Initial: pendingOrders size = 0, closing = false, retry interval = " + retryMs + " ms.");
        for (int i = 1; i <= espressoCount; i++) {
            espressoMachines.add(new EspressoMachine("Espresso-" + i, this));
            System.out.println("Created EspressoMachine name = Espresso-" + i + ", occupied = false.");
        }
        for (int i = 1; i <= steamerCount; i++) {
            steamers.add(new Steamer("Steamer-" + i, this));
            System.out.println("Created Steamer name = Steamer-" + i + ", occupied = false.");
        }
    }

	public ArrayList<Order> getPendingOrders() {
		return pendingOrders;
	}

	public void closeForTheDay() {
		// TODO Auto-generated method stub
		
	}

	public void printReport() {
		// TODO Auto-generated method stub
		
	}


}
