public abstract class Building {

    protected String name;
    protected String address;
    protected int numberOfFloors;
    protected BuildingStatus status;

    public Building(String name, String address, int numberOfFloors,
                    BuildingStatus status) throws InvalidDataException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidDataException("Building name cannot be empty!");
        }

        if (numberOfFloors <= 0) {
            throw new InvalidDataException("Number of floors must be greater than 0!");
        }

        this.name = name;
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        this.status = status;
    }

    public void showBuilding() {
        System.out.println("================================");
        System.out.println("Building Name    : " + name);
        System.out.println("Building Address : " + address);
        System.out.println("Number of Floors : " + numberOfFloors);
        System.out.println("Status           : " + status);
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public BuildingStatus getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setNumberOfFloors(int numberOfFloors) {
        this.numberOfFloors = numberOfFloors;
    }

    public void setStatus(BuildingStatus status) {
        this.status = status;
    }
}