
public class Cafe extends Building implements CafeRequirements {

    /** Inventory attributes */
    private int nCoffeeOunces;
    private int nSugarPackets;
    private int nCreams;
    private int nCups;
    private boolean hasElevator;

    /**
     * Constructs a Cafe with full inventory and elevator specification.
     * @param name the name of the cafe
     * @param address the address of the cafe
     * @param nFloors number of floors
     * @param nCoffeeOunces coffee stock in ounces
     * @param nSugarPackets sugar packet stock
     * @param nCreams cream stock
     * @param nCups cup stock
     * @param hasElevator whether the cafe has an elevator
     */
    public Cafe(String name, String address, int nFloors, int nCoffeeOunces,
                int nSugarPackets, int nCreams, int nCups, boolean hasElevator) {
        super(name, address, nFloors);
        this.nCoffeeOunces = nCoffeeOunces;
        this.nSugarPackets = nSugarPackets;
        this.nCreams = nCreams;
        this.nCups = nCups;
        this.hasElevator = hasElevator;
        System.out.println("You have built a cafe: ☕");
    }

    /**
     * Constructs a Cafe without specifying elevator (defaults to false).
     * @param name the name of the cafe
     * @param address the address of the cafe
     * @param nFloors number of floors
     * @param nCoffeeOunces coffee stock in ounces
     * @param nSugarPackets sugar packet stock
     * @param nCreams cream stock
     * @param nCups cup stock
     */
    public Cafe(String name, String address, int nFloors, int nCoffeeOunces,
                int nSugarPackets, int nCreams, int nCups) {
        this(name, address, nFloors, nCoffeeOunces, nSugarPackets, nCreams, nCups, false);
    }

    /**
     * Sells coffee with specified size and ingredients.
     * Restocks if there is insufficient inventory.
     * @param size number of ounces of coffee
     * @param nSugarPackets number of sugar packets
     * @param nCreams number of creams
     */
    @Override
    public void sellCoffee(int size, int nSugarPackets, int nCreams) {
        if (this.nCoffeeOunces < size || this.nSugarPackets < nSugarPackets ||
            this.nCreams < nCreams || this.nCups < 1) {
            System.out.println("Not enough inventory. Restocking...");
            restock(100, 50, 50, 30);
        }

        this.nCoffeeOunces -= size;
        this.nSugarPackets -= nSugarPackets;
        this.nCreams -= nCreams;
        this.nCups -= 1;

        System.out.println("Sold a " + size + "oz coffee with " + nSugarPackets +
                           " sugar packet(s) and " + nCreams + " cream(s).");
    }

    /**
     * Sells coffee with default 1 sugar and 1 cream.
     * @param size size of coffee in ounces
     */
    public void sellCoffee(int size) {
        sellCoffee(size, 1, 1);
    }

    /**
     * Restocks inventory of coffee, sugar, cream, and cups.
     * @param nCoffeeOunces coffee to add in ounces
     * @param nSugarPackets sugar packets to add
     * @param nCreams creams to add
     * @param nCups cups to add
     */
    private void restock(int nCoffeeOunces, int nSugarPackets, int nCreams, int nCups) {
        this.nCoffeeOunces += nCoffeeOunces;
        this.nSugarPackets += nSugarPackets;
        this.nCreams += nCreams;
        this.nCups += nCups;
        System.out.println("Restocked inventory.");
    }

    /**
     * Displays options available for Cafe class.
     */
    @Override
    public void showOptions() {
        super.showOptions();
        System.out.println(" + sellCoffee(size, sugar, cream)");
        System.out.println(" + sellCoffee(size)");
    }

    /**
     * Restricts all movement to the first floor only.
     * Throws an exception if trying to move off the 1st floor.
     * @param floorNum the floor to go to
     */
    @Override
    public void goToFloor(int floorNum) {
        if (floorNum != 1) {
            throw new RuntimeException("Customers can only stay on the first floor of the cafe.");
        }
        this.activeFloor = 1;
        System.out.println("You are on the first floor of the cafe.");
    }

    /**
     * Demonstrates functionality of Cafe class.
     */
    public static void main(String[] args) {
        Cafe myCafe = new Cafe("Campus Cafe", "789 University Blvd", 1, 50, 20, 20, 10, true);
        myCafe.showOptions();
        myCafe.sellCoffee(12, 2, 1);
        myCafe.sellCoffee(8);
        myCafe.goToFloor(1);
    }
}
