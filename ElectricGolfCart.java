package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle {
	// golf cart battery field.
    private int batteryLevel;


    // constructor: calls parent constructor and battery setter.
    public ElectricGolfCart(int batteryLevel, String id, String location, boolean available, Color color) {
        super(id, location, available, color);
        setBatteryLevel(batteryLevel);
    }


    // gets battery level.
    public int getBatteryLevel() {
        return batteryLevel;
    }


    // sets battery level.
    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }


    // checks out only if available and battery > 20.
    @Override
    public void checkOut() {
        if (isAvailable() && batteryLevel > CampusVehicleConstants.MIN_BATTERY) {
            setAvailable(false);
        }
    }


    // prints parent info plus battery.
    @Override
    public String toString() {
        return super.toString() + " ElectricGolfCart [batteryLevel=" + batteryLevel + "]";
    }

}
