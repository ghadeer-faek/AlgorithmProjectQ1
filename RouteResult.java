import java.util.ArrayList;
class RouteResult {
    ArrayList<City> route;
    double distance;

    RouteResult(ArrayList<City> route, double distance) {
        this.route = route;
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public ArrayList<City> getRoute() {
        return route;
    }
    
}
