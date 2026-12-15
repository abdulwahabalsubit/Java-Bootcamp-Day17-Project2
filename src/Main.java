//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    List<Passinger> passingerList = new ArrayList<>();

    Route route1 = new Route("RUH-KA Road", "RUH-KS Road", 50.0);
    Route route2 = new Route("DMA- Suad Street", "DMA- Train", 78.80);

    Car car1 = new Car("car-00001", 4, route1);
    Car car2 = new Car("car-00002", 0, route2);

    Passinger passinger1 = new SubscribersPassingers("PS-000001", "Ali", car1, 40.57);
    Passinger passinger2 = new NonSubscribersPassingers("PNS-000001", "Mostafa", car2, 50, true);
//    Passinger passinger1 = new SubscribersPassingers("PS-000001", "Ali");
//    Passinger passinger2 = new NonSubscribersPassingers("PNS-000001", "Mostafa", false);
    try {
        passinger1.reservedCar(car1);
        passinger2.reservedCar(car2);
    } catch (Exception e) {
        System.out.println("the capcity of car must be grater than Zero(0)!!!");
    }
    passingerList.add(passinger1);
    passingerList.add(passinger2);

    for (Passinger passinger : passingerList) {
        System.out.println("++++++++  Trip Details  ++++++++");
        passinger.displayDetails();
    }
}
