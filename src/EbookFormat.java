/**
 * This enum is used express the different formats that a ebook can be in, 
 * adding to it will change throughout the program. To add a new format 
 * must add to the constants, toString format and getEnum functions.
 * */
public enum EbookFormat {
	EPUB,
	MOBI,
	PDF;
	
	/**
	 * This method converts the enum to strings, this is how they will be 
	 * presented throughout the program
	 * 
	 * @return string corresponding to constant
	 * */
	public String toString() {
		switch(this) {
			case EPUB: return "EPUB";
			case MOBI: return "MOBI";
			case PDF: return "PDF";
			default: return "";
		}
	}
	
	/**
	 * Method to get enum from string
	 * 
	 * @return enum corresponding to string
	 * */
	public static EbookFormat getEnum(String string) {
		switch(string) {
			case "EPUB": return EPUB;
			case "MOBI": return MOBI;
			case "PDF": return PDF;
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
		for(int i=0;i<EbookFormat.values().length;i++) {
			returnString += EbookFormat.values()[i].toString();
			if(i!=EbookFormat.values().length-1) {
				returnString+=", ";
			}
		}
		return returnString;
	}
}
