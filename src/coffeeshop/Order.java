package coffeeshop;

import java.util.ArrayList;

public class Order {
    private final int id;
    private final String customerName;
    private final ArrayList<OrderStep> steps;
    private final long orderStartTime;
    private long startTime;
    private long endTime;

    public Order(int id, String customerName, ArrayList<OrderStep> steps) {
        this.id = id;
        this.customerName = customerName;
        this.steps = steps;
        this.orderStartTime = System.currentTimeMillis();
        System.out.println("Created Order: id = " + id + ", customer = " + customerName + ", steps = " + steps.size() + ".");
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public ArrayList<OrderStep> getSteps() { return steps; }

    public long getorderStartTime() { return orderStartTime; }
    public long getStartTime() { return startTime; }
    public void setStartTime(long t) { startTime = t; }
    public long getEndTime() { return endTime; }
    public void setEndTime(long t) { endTime = t; }
}
