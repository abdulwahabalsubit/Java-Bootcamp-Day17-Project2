public class Car {
    private String code;
    private Route fixedRoute;
    private int maximumCapcity;


    public Car() {
    }

    public Car(String code, int maximumCapcity, Route fixedRoute) {
        this.code = code;
        this.fixedRoute = fixedRoute;
        this.maximumCapcity = maximumCapcity;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getFixedRoute() {
        return fixedRoute;
    }

    public void setFixedRoute(Route fixedRoute) {
        this.fixedRoute = fixedRoute;
    }

    public int getMaximumCapcity() {
        return maximumCapcity;
    }

    public void setMaximumCapcity(int maximumCapcity) {
        this.maximumCapcity = maximumCapcity;
    }
}
