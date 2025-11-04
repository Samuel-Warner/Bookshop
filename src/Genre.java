/**
 * This enum is used express the different genres that a book can be in, 
 * adding to it will change throughout the program. To add a new format 
 * must add to the constants, toString format and getEnum functions.
 * */
public enum Genre {
	POLITICS,
	BUSINESS,
	COMPUTERSCIENCE,
	BIOGRAPHY;
	
	/**
	 * This method converts the enum to strings, this is how they will be 
	 * presented throughout the program
	 * 
	 * @return string corresponding to constant
	 * */
	public String toString() {
		//convert from enum to string
		switch(this) {
			case POLITICS: return "Politics";
			case BUSINESS: return "Business";
			case COMPUTERSCIENCE: return "Computer Science";
			case BIOGRAPHY: return "Biography";
			default: return "";
		}
	}
	
	/**
	 * Method to get enum from string
	 * 
	 * @return enum corresponding to string
	 * */
	public static Genre getEnum(String string) {
		//Convert from string to enum
		switch(string) {
			case "Politics": return POLITICS;
			case "Business": return BUSINESS;
			case "Computer Science": return COMPUTERSCIENCE;
			case "Biography": return BIOGRAPHY;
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
		for(int i=0;i<Genre.values().length;i++) {
			returnString += Genre.values()[i].toString();
			if(i!=Genre.values().length-1) {
				returnString+=", ";
			}
		}
		return returnString;
	}
}
