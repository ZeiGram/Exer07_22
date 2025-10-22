package coffeeshop;

public abstract class Station {
    private final String name;
    private boolean occupied = false;

    protected Station(String name, Cafe cafe) {
        this.name = name;
        System.out.println("Created Station with name = " + name + " and occupied = false.");
    }

    public String getName() { return name; }


}
