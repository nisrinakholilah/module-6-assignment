public class Apartment extends Building implements Taxable {

    private double monthlyRevenue;
    public Apartment(String name, String address, int floors, BuildingStatus status, double revenue)
            throws InvalidDataException{
        super(name, address, floors, status);
        this.monthlyRevenue = revenue;
    }

    public double getMonthlyRevenue() {
        return monthlyRevenue;
    }

    @Override
    public void showBuilding() {
        super.showBuilding();
        System.out.println("Monthly Revenue  : " + monthlyRevenue);
        System.out.println("Tax              : " + calculateTax());
        System.out.println("================================");
    }

    @Override
    public double calculateTax() {
        return monthlyRevenue * BASE_TAX_RATE;
    }
}