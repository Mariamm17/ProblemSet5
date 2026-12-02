package edu.monmouth.campusvehicle;

//parent class for campus vehicles
public class CampusVehicle {
	
	//vehicle fields;
	private String id;
	private String location;
	private Color color;
	private boolean available;
	
	//default constructor: uses setters.
	public CampusVehicle() {
		setId(CampusVehicleConstants.DEFAULT_ID);
		setLocation(CampusVehicleConstants.UNKNOWN_LOCATION);
        setAvailable(CampusVehicleConstants.DEFAULT_AVAILABLE);
        setColor(CampusVehicleConstants.DEFAULT_COLOR);
	}
	// Three-argument constructor: takes three inputs (id, location, available).
	public CampusVehicle(String id, String location, boolean available) {
		setId(id);
		setLocation(location);
		setAvailable(available);
		setColor(CampusVehicleConstants.DEFAULT_COLOR);
	}
	//Four-argument constructor: takes four inputs (id, location, available, color).
	public CampusVehicle(String id, String location, boolean available, Color color) {
		setId(id);
		setLocation(location);
        setAvailable(available);
        setColor(color);
	}
	//checks out vehicle available again.
	public void checkOut() {
	    if (isAvailable()) 
	        setAvailable(false);
	    }
		//makes vehicle available again.
	public void returnVehicle() {
		setAvailable(true);
	}
	//saves location if valid, else UNKOWKN
	public void setLocation(String location) {
		boolean isValid = false;
		for(int i = 0; i < CampusVehicleConstants.VALID_LOCATIONS.length; i++) {
			if (CampusVehicleConstants.VALID_LOCATIONS[i].equals(location)) {
				isValid = true;
				break;
			}
		}
		if(isValid) {
			this.location = location;
		} else {
			this.location = CampusVehicleConstants.UNKNOWN_LOCATION;
		}
}
	// getters.
    public String getId() {
        return id;
    }

    public String getLocation() {
        return location;
    }

    public boolean isAvailable() {
        return available;
    }

    public Color getColor() {
        return color;
    }


    // setters.
    public void setId(String id) {
        this.id = id;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setColor(Color color) {
        this.color = color;
    }


    // prints vehicle info.
    @Override
    public String toString() {
        return "CampusVehicle [id=" + id
                + ", location=" + location
                + ", available=" + available
                + ", color=" + color + "]";
    }
	
}
