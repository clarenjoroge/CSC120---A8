interface HouseRequirements {
    boolean hasDiningRoom(); 
    int nResidents(); 
    void moveIn(Student s);
    String moveOut(String name); 
    boolean isResident(Student s); 
}
