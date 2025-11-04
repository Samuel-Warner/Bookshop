/**
 * This enum is used express the different condition that a paperback  
 * can be in, adding to it will change throughout the program. To add a 
 * new format must add to the constants, toString format and getEnum functions.
 * 
 * @author S_Warner
 * */
public enum Condition {
	NEW,
	USED;
	
	/**
	 * This method converts the enum to strings, this is how they will be 
	 * presented throughout the program
	 * 
	 * @return string corresponding to constant
	 * */
	public String toString(){
		switch(this) {
			case NEW: return "new";
			case USED: return "used";
			default: return "";
		}
	}
	
	/**
	 * Method to get enum from string
	 * 
	 * @return enum corresponding to string
	 * */
	public static Condition getEnum(String string) {
		switch(string) {
			case "new": return NEW;
			case "used": return USED;
			default: return null;
		}
	}
	
	/**
	 * Static method to return all options for the enum
	 * 
	 * @return string of enum values separated using ', '
	 * */
	public static String allOptions() {
		String returnString = "";
		//Go though all values for enum
		for(int i=0;i<Condition.values().length;i++) {
			returnString += Condition.values()[i].toString();
			if(i!=Condition.values().length-1) {
				returnString+=", ";
			}
		}
		return returnString;
	}
}
