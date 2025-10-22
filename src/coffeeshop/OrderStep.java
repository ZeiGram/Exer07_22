package coffeeshop;

import java.util.Random;

public class OrderStep {
    private static final Random RNG = new Random();

    private final String name;
    private final int requiredStationType;

    public OrderStep(String name, int requiredStationType) {
        this.name = name;
        this.requiredStationType = requiredStationType;
    }

    public String getName() { return name; }

    public int getRequiredStationType() { return requiredStationType; }

    // 250–700 ms per step
    public int durationMs() {
        int ms = RNG.nextInt(451) + 250;
        return ms;
    }

}
