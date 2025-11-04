/**
 * This enum is used express the different languages that a book can be in,
 * adding to it will change throughout the program. To add a new format 
 * must add to the constants, toString format and getEnum functions.
 * */
public enum Language {
	ENGLISH,
	FRENCH;
	
	/**
	 * This method converts the enum to strings, this is how they will be 
	 * presented throughout the program
	 * 
	 * @return string corresponding to constant
	 * */
	public String toString() {
		//convert from enum to string
		switch(this) {
			case ENGLISH: return "English";
			case FRENCH: return "French";
			default: return "";
		}
	}
	
	/**
	 * Method to get enum from string
	 * 
	 * @return enum corresponding to string
	 * */
	public static Language getEnum(String string) {
		//Convert from string to enum
		switch(string) {
			case "English": return ENGLISH;
			case "French": return FRENCH;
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
		for(int i=0;i<Language.values().length;i++) {
			returnString += Language.values()[i].toString();
			if(i!=Language.values().length-1) {
				returnString+=", ";
			}
		}
		return returnString;
	}
}
