public class NonSubscribersPassingers extends Passinger {
    private boolean discountCoupon;

    public NonSubscribersPassingers() {
    }

    public NonSubscribersPassingers(String id, String name, boolean discountCoupon) {
        super(id, name);
        this.discountCoupon = discountCoupon;
    }

    public NonSubscribersPassingers(String id, String name, Car reservedCarObject, double tripCost, boolean discountCoupon) {
        super(id, name, reservedCarObject, tripCost);
        this.discountCoupon = discountCoupon;
    }

    public NonSubscribersPassingers(String id, String name, Car reservedCarObject, double tripCost) {
        super(id, name, reservedCarObject, tripCost);
    }

    @Override
    public void reservedCar(Car car) throws Exception {
        double price = car.getFixedRoute().getTripPrice();
        double tripCost = 0;
        if (car.getMaximumCapcity() == 0)
            throw new Exception("the capcity of car must be grater than Zero(0)!!!");
        if (discountCoupon)
            tripCost = price - (price * 0.1);

    }

    @Override
    public void displayDetails() {
        String detail = ""
                + "\nPassinger Id: " + getId()
                + "\nPassinger Name: " + getName()
                + "\nCar Code: " + getReservedCar().getCode()
                + "\nTrip Price: " + getReservedCar().getFixedRoute().getTripPrice()
                + "\n";
        System.out.println(detail);
    }
}
