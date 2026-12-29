public class CenterResources {
    public int food;
    public int ambulance;
    public int fuel;
    public int medicine;

    public CenterResources(int food, int ambulance, int fuel, int medicine) {
        this.food = food;
        this.ambulance = ambulance;
        this.fuel = fuel;
        this.medicine = medicine;
    }

    public CenterResources copy() {
        return new CenterResources(food, ambulance, fuel, medicine);
    }

    public boolean canServe(City zone) {
        return food >= zone.reqFood
                && ambulance >= zone.reqAmbulance
                && fuel >= zone.reqFuel
                && medicine >= zone.reqMedicine;
    }

    public void deduct(City zone) {
        food -= zone.reqFood;
        ambulance -= zone.reqAmbulance;
        fuel -= zone.reqFuel;
        medicine -= zone.reqMedicine;
    }
}