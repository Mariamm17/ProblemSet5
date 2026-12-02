package edu.monmouth.campusvehicle;

import java.time.LocalDate;

// child class for maintenance trucks.
public class MaintenanceTruck extends CampusVehicle {


    // date of the truck's last check-up.
    private LocalDate lastCheckUp;


    // five-argument constructor: calls parent constructor and sets last check-up date using setter.
    public MaintenanceTruck(LocalDate lastCheckUp, String id, String location, boolean available, Color color) {

        super(id, location, available, color);
        setLastCheckUp(lastCheckUp);

    }


    // returns the date of the last check-up.
    public LocalDate getLastCheckUp() {
        return lastCheckUp;
    }


    // sets the date of the last check-up.
    public void setLastCheckUp(LocalDate lastCheckUp) {
        this.lastCheckUp = lastCheckUp;
    }


    // sets available to false only if available is true and last check-up is less than 10 days ago.
    @Override
    public void checkOut() {

        LocalDate tenDaysAgo = LocalDate.now().minusDays(CampusVehicleConstants.MAX_DAYS);

        if (isAvailable() && lastCheckUp.isAfter(tenDaysAgo)) {
            setAvailable(false);
        }

    }


    // overrides toString() from edu.monmouth.campusvehicle.CampusVehicle.
    @Override
    public String toString() {
        return super.toString() + " MaintenanceTruck [lastCheckUp=" + lastCheckUp + "]";
    }

}
