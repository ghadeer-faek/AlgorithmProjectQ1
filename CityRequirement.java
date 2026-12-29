

public class CityRequirement {
    public City city;
    public int ambulance;
    public int fuel;
    public int medicine;
    public int food;
    public int beneficiaries;
    public int importance;

    public CityRequirement(City city, int ambulance, int fuel, int medicine,
                           int food, int beneficiaries, int importance) {
        this.city = city;
        this.ambulance = ambulance;
        this.fuel = fuel;
        this.medicine = medicine;
        this.food = food;
        this.beneficiaries = beneficiaries;
        this.importance = importance;
    }

    public City getCity() {
        return city;
    }

    public int getAmbulance() {
        return ambulance;
    }

    public int getFuel() {
        return fuel;
    }

    public int getMedicine() {
        return medicine;
    }

    public int getFood() {
        return food;
    }

    public int getBeneficiaries() {
        return beneficiaries;
    }
   
    
}