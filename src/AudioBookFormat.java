/**
 * This enum is used express the different types of formats that an audio book 
 * can be in, adding to it will change throughout the program. To add a 
 * new format must add to the constants, toString format and getEnum functions.
 * 
 * @author S_Warner
 * */
public enum AudioBookFormat {
	MP3,
	WMA,
	AAC;
	
	/**
	 * This method converts the enum to strings, this is how they will be 
	 * presented throughout the program
	 * 
	 * @return string corresponding to constant
	 * */
	public String toString() {
		switch(this) {
			case MP3: return "MP3";
			case WMA: return "WMA";
			case AAC: return "AAC";
			default: return "";
		}
	}
	
	/**
	 * Method to get enum from string
	 * 
	 * @return enum corresponding to string
	 * */
	public static AudioBookFormat getEnum(String string) {
		switch(string) {
			case "MP3": return MP3;
			case "WMA": return WMA;
			case "AAC": return AAC;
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
		for(int i=0;i<AudioBookFormat.values().length;i++) {
			returnString += AudioBookFormat.values()[i].toString();
			if(i!=AudioBookFormat.values().length-1) {
				returnString+=", ";
			}
		}
		return returnString;
	}
}
