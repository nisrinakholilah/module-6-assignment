public class Hospital extends Building {

    private int numberOfBeds;

    public Hospital(String name, String address, int floors, BuildingStatus status, int numberOfBeds)
            throws InvalidDataException{
        super(name, address, floors, status);
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    @Override
    public void showBuilding() {
        super.showBuilding();
        System.out.println("Number of Beds   : " + numberOfBeds);
        System.out.println("================================");
    }

}