import java.util.Objects;

public class City {
    int x;
    int y;
    String name;
    int beneficiaries ;
    int importance;
    int reqFood;
    int reqAmbulance;
    int reqFuel;
    int reqMedicine;


    public City(int x, int y, String name) {
        this.x = x;
        this.y = y;
        this.name = name;
    }
   
    public City(int x, int y, String name, int importance,int beneficiaries,
                int reqFood, int reqAmbulance, int reqFuel, int reqMedicine) {
        this(x, y, name);
        this.importance = importance;
        this.beneficiaries = beneficiaries;
        this.reqFood = reqFood;
        this.reqAmbulance = reqAmbulance;
        this.reqFuel = reqFuel;
        this.reqMedicine = reqMedicine;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof City))
            return false;

        City other = (City) obj;
        return Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}