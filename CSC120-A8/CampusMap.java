
import java.util.ArrayList;

public class CampusMap {

    /** List of all buildings on the campus */
    ArrayList<Building> buildings;

    /**
     * Constructs an empty CampusMap.
     */
    public CampusMap() {
        buildings = new ArrayList<Building>();
    }

    /**
     * Adds a building to the campus map.
     * @param b the building to add
     */
    public void addBuilding(Building b) {
        System.out.println("Adding building...");
        buildings.add(b);
        System.out.println("-->Successfully added " + b.getName() + " to the map.");
    }

    /**
     * Removes a building from the campus map.
     * @param b the building to remove
     * @return the building that was removed
     */
    public Building removeBuilding(Building b) {
        System.out.println("Removing building...");
        buildings.remove(b);
        System.out.println("-->Successfully removed " + b.getName() + " from the map.");
        return b;
    }

    /**
     * Returns a formatted string directory of all buildings on the map.
     * @return directory string
     */
    public String toString() {
        String mapString = " DIRECTORY of BUILDINGS ";
        for (int i = 0; i < this.buildings.size(); i++) {
            mapString += "\n  " + (i + 1) + ". " + this.buildings.get(i).getName() +
                         " (" + this.buildings.get(i).getAddress() + ")";
        }
        return mapString;
    }

    /**
     * Main method to demonstrate use of CampusMap and its buildings.
     */
    public static void main(String[] args) {
        CampusMap myMap = new CampusMap();

        // Add myfavorite Smith buildings
        myMap.addBuilding(new House("Yolanda King House", "Elm Street", 3, true, true));
        myMap.addBuilding(new Cafe("Lamont Dining Hall", "Green Street", 1, 100, 50, 40, 30, true));
        myMap.addBuilding(new Building("Helen Hills Chapel", "Chapel Ave", 2));
        myMap.addBuilding(new Building("Ainsworth Gym", "Lower College Lane", 2));
        myMap.addBuilding(new Building("Alumni Gym", "College Lane", 3));
        myMap.addBuilding(new Building("McConnell Hall", "Sabin-Reed Walk", 4));
        myMap.addBuilding(new Building("Scharf Center", "John M. Greene Hall Wing", 2));
        myMap.addBuilding(new Library("Seelye Hall", "Seelye Drive", 3, true));
        myMap.addBuilding(new Library("Hillyer Art Museum", "Elm Street", 2, false));
        myMap.addBuilding(new House("Northrop House", "Green Street", 3, true, false));
        myMap.addBuilding(new House("Cutter House", "Elm Street", 3, false, false));

       
        System.out.println(myMap);

        // Demonstrate showOptions for each building
        System.out.println("\n DEMO: Building Options");
        for (Building b : myMap.buildings) {
            System.out.println("\n🔹 " + b.getName() + " Options:");
            b.showOptions();
        }
    }
}
