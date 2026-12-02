package edu.monmouth.campusvehicle;


// keeps numbers and words that never change.
public class CampusVehicleConstants {
	
	// private constructors stops anyone from making an object of this class.
	private CampusVehicleConstants() {
		
	}
	// list of vaild campus locations.
	public static final String[] VALID_LOCATIONS = {
	        "University Bluffs",
	        "Library",
	        "Parking Lot",
	        "Laurel Hall",
	        "Spruce Hall",
	        "Campus Police"
	    };


	    // location used when an entered location is not on the valid list.
	    public static final String UNKNOWN_LOCATION = "UNKNOWN";


	    // default starting values for vehicles.
	    public static final String DEFAULT_ID = "unknown";
	    public static final boolean DEFAULT_AVAILABLE = true;
	    public static final Color DEFAULT_COLOR = Color.BLACK;


	    // rules and limits for vehicles.
	    public static final int NUM_VEHICLES = 6;
	    public static final int MIN_BATTERY = 20;
	    public static final int FULL_BATTERY = 90;
	    public static final int MAX_DAYS = 10;

	}
