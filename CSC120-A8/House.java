
import java.util.ArrayList;

public class House extends Building implements HouseRequirements {

    private ArrayList<String> residents;
    private boolean hasDiningRoom;
    private boolean hasElevator;

    /**
     * Constructs a House with specified parameters.
     * @param name the name of the house
     * @param address the address of the house
     * @param nFloors number of floors
     * @param hasDiningRoom true if the house has a dining room
     * @param hasElevator true if the house has an elevator
     */
    public House(String name, String address, int nFloors, boolean hasDiningRoom, boolean hasElevator) {
        super(name, address, nFloors);
        this.hasDiningRoom = hasDiningRoom;
        this.hasElevator = hasElevator;
        this.residents = new ArrayList<>();
    }

    /**
     * Constructs a House assuming it does not have an elevator.
     */
    public House(String name, String address, int nFloors, boolean hasDiningRoom) {
        this(name, address, nFloors, hasDiningRoom, false);
    }

    /**
     * @return true if the house has a dining room
     */
    public boolean hasDiningRoom() {
        return this.hasDiningRoom;
    }

    /**
     * @return number of current residents
     */
    public int nResidents() {
        return this.residents.size();
    }

    /**
     * Moves a person into the house.
     * @param name name of the person
     */
    public void moveIn(String name) {
        if (!residents.contains(name)) {
            residents.add(name);
            System.out.println(name + " has moved in.");
        } else {
            System.out.println(name + " is already a resident.");
        }
    }

    /**
     * Overloaded moveIn: optionally suppress message.
     */
    public void moveIn(String name, boolean silent) {
        if (!residents.contains(name)) {
            residents.add(name);
            if (!silent) {
                System.out.println(name + " has moved in.");
            }
        }
    }

    /**
     * Removes a resident from the house.
     * @param name name of the person
     * @return name of the person who moved out
     * @throws IllegalArgumentException if not a resident
     */
    public String moveOut(String name) throws IllegalArgumentException {
        if (residents.contains(name)) {
            residents.remove(name);
            System.out.println(name + " has moved out.");
            return name;
        } else {
            throw new IllegalArgumentException(name + " is not a resident.");
        }
    }

    /**
     * Overloaded moveOut with a farewell note.
     */
    public String moveOut(String name, String farewellNote) throws IllegalArgumentException {
        if (residents.contains(name)) {
            residents.remove(name);
            System.out.println(name + " has moved out. Note: " + farewellNote);
            return name;
        } else {
            throw new IllegalArgumentException(name + " is not a resident.");
        }
    }

    /**
     * Checks if a person is a resident.
     * @param name name to check
     * @return true if resident
     */
    public boolean isResident(String name) {
        return residents.contains(name);
    }

    /**
     * Overrides floor movement logic for House.
     * Allows non-adjacent floor movement only if there's an elevator.
     * @param floorNum target floor
     */
    @Override
    public void goToFloor(int floorNum) {
        if (this.activeFloor == -1) {
            throw new RuntimeException("You must enter the building before moving between floors.");
        }
        if (floorNum < 1 || floorNum > this.nFloors) {
            throw new RuntimeException("Invalid floor number.");
        }
        if (!hasElevator && Math.abs(floorNum - this.activeFloor) > 1) {
            throw new RuntimeException("No elevator: You can only move to adjacent floors.");
        }
        this.activeFloor = floorNum;
        System.out.println("You are now on floor #" + floorNum + ".");
    }

    /**
     * Displays all available options in House.
     */
    @Override
    public void showOptions() {
        super.showOptions();
        System.out.println(" + hasDiningRoom()\n + moveIn(name)\n + moveOut(name)\n + isResident(name)\n + nResidents()");
    }

    /**
     * Not implemented: move in Student object
     */
    @Override
    public void moveIn(Student s) {
        throw new UnsupportedOperationException("Unimplemented method 'moveIn'");
    }

    /**
     * Not implemented: check if Student object is resident
     */
    @Override
    public boolean isResident(Student s) {
        throw new UnsupportedOperationException("Unimplemented method 'isResident'");
    }

    public static void main(String[] args) {
        House chase = new House("Chase House", "123 Green St", 3, true, true);
        chase.showOptions();
        chase.moveIn("Alice");
        chase.moveIn("Bob", true);
        chase.moveOut("Alice", "Goodbye Alice!");
        System.out.println("Current residents: " + chase.nResidents());
        System.out.println("Has dining room? " + chase.hasDiningRoom());
        chase.enter();
        chase.goToFloor(2);
    }
}
