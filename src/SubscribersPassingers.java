public class SubscribersPassingers extends Passinger {

    public SubscribersPassingers() {
    }

    public SubscribersPassingers(String id, String name) {
        super(id, name);
    }

    public SubscribersPassingers(String id, String name, Car reservedCar, double tripCost) {
        super(id, name, reservedCar, tripCost);
    }

    @Override
    public void reservedCar(Car car) throws Exception {
        double price = car.getFixedRoute().getTripPrice();
        double tripCost = 0;
        if (car.getMaximumCapcity() == 0)
            throw new Exception("the capcity of car must be grater than Zero(0)!!!");
        tripCost = price - (price * 0.5);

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
