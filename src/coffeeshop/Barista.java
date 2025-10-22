package coffeeshop;

public class Barista implements Runnable {
    private final String name;
    private final Cafe cafe;

    public Barista(String name, Cafe cafe) {
        this.name = name;
        this.cafe = cafe;
        System.out.println("Created Barista with name = " + name + ".");
    }

 
}
