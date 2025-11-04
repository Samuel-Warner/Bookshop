import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * This class provides methods for handling the system for admins.
 * 
 * @author S_Warner
 * */
public final class AdminControl extends UserControl {
	/**
	 * Constructs AdminControl with the given id, username, surname, and 
	 * address.
	 * 
	 * @param id the ID of the user controlling the book system, final 
	 * should not change
	 * @param username the username of the user controlling the book system
	 * @param surname the surname of the user controlling the book system
	 * @param address the address of the user controlling the book system
	 * @throws Exception from super, UserControl
	 * */
	public AdminControl(int id, String username, String surname, 
			String address) throws IOException{
		//Constructor for AdminControl
		super(id, username, surname, address);
	}
	
	/**
	 * This takes book data as strings and adds Paperback to bookControl
	 * 
	 * @param barcodeStr barcode of book as a string (8 digit integer)
	 * @param title title of book as string (string)
	 * @param languageStr language of book as string (in Language enum format)
	 * @param genreStr genre of book as string (in Genre enum format)
	 * @param releaseDateStr release date as string (in format dd-mm-yyyy)
	 * @param numberOfPagesStr number of pages as string (positive integer)
	 * @param conditionStr conditon of book as string 
	 * (in Condition enum format)
	 * @throws Exception from generalChecks
	 * @throws Exception from new Paperback
	 * @throws NumberFormatException if date not in valid format dd-mm-yyyy
	 * @throws NumberFormatException if number of pages not integer
	 * @throws NumberFormatException if condition not in Condition enum
	 * */
	public void addPaperback(String barcodeStr, String title, 
			String languageStr, String genreStr, String releaseDateStr, 
			String quantityInStockStr, String retailPriceStr, 
			String numberOfPagesStr, String conditionStr) throws IOException {
		//Creates paperback with given data
		//Tries to convert strings to data types
		this.generalChecks(barcodeStr, title, languageStr, genreStr, 
				releaseDateStr, quantityInStockStr, retailPriceStr);
		//Sets book data
		int barcode = Integer.valueOf(barcodeStr.trim());
		title = title.trim();
		Language language = Language.getEnum(languageStr.trim());
		Genre genre = Genre.getEnum(genreStr.trim());
		LocalDate releaseDate;
		int quantityInStock = Integer.valueOf(quantityInStockStr.trim());
		float retailPrice = Float.valueOf(retailPriceStr.trim());
		int numberOfPages;
		Condition condition;
		//Tests received date
		try {
			if(releaseDateStr.length() < 10) {
				//Adds 0 to fill gaps in day and month
				int firstDash = releaseDateStr.indexOf("-");
				int lastDash = releaseDateStr.indexOf("-", firstDash+1);
				String dayStr = releaseDateStr.substring(0,firstDash);
				if(dayStr.length() == 1) {
					dayStr = "0" + dayStr;
				}
				String monthStr = 
						releaseDateStr.substring(firstDash+1,lastDash);
				if(monthStr.length() == 1) {
					monthStr = "0" + monthStr;
				}
				String yearStr = releaseDateStr.substring(lastDash+1);
				releaseDateStr = dayStr+"-"+monthStr+"-"+yearStr;
			}
			releaseDate = LocalDate.parse(releaseDateStr,DateTimeFormatter.
					ofPattern("dd-MM-yyyy"));
		}
		catch(Exception e) {
			throw new NumberFormatException("Date must be in format "
					+ "dd-MM-yyyy and valid");
		}
		
		//Tests number of pages
		try {numberOfPages = Integer.valueOf(numberOfPagesStr);}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Number of pages must be an"
					+ " integer");
		}
		
		//Tests condition
		try {condition = Condition.getEnum(conditionStr);}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Condition must be "+Condition.allOptions());
		}
		//If no error then adds book
		this.bookControl.loadBook(
				new Paperback(barcode, title, language, genre, releaseDate, 
						quantityInStock, retailPrice, numberOfPages, 
						condition));
		//Saves created paperback to file
		this.bookControl.saveFile();
	}
	
	/**
	 * This takes book data as strings and adds Ebook to bookControl
	 * 
	 * @param barcodeStr barcode of book as a string (8 digit integer)
	 * @param title title of book as string (string)
	 * @param languageStr language of book as string (in Language enum format)
	 * @param genreStr genre of book as string (in Genre enum format)
	 * @param releaseDateStr release date as string (in format dd-mm-yyyy)
	 * @param numberOfPagesStr number of pages as string (positive integer)
	 * @param formatStr format of book as string 
	 * (in Condition enum format)
	 * @throws Exception from generalChecks
	 * @throws Exception from new Ebook
	 * @throws NumberFormatException if date not in valid format dd-mm-yyyy
	 * @throws NumberFormatException if number of pages not integer
	 * @throws NumberFormatException if format not in EbookFormat enum
	 * */
	public void addEbook(String barcodeStr, String title, String languageStr, 
			String genreStr, String releaseDateStr, String quantityInStockStr, 
			String retailPriceStr, String numberOfPagesStr, String formatStr) 
					throws IOException{
		//Creates Ebook using provided data
		this.generalChecks(barcodeStr, title, languageStr, genreStr, 
				releaseDateStr, quantityInStockStr, retailPriceStr);
		int barcode = Integer.valueOf(barcodeStr.trim());
		title = title.trim();
		Language language = Language.getEnum(languageStr.trim());
		Genre genre = Genre.getEnum(genreStr.trim());
		LocalDate releaseDate;
		int quantityInStock = Integer.valueOf(quantityInStockStr.trim());
		float retailPrice = Float.valueOf(retailPriceStr.trim());
		int numberOfPages;
		EbookFormat format;
		//Checks if valid data structures
		
		try {
			if(releaseDateStr.length() < 10) {
				//Adds 0 to fill gaps in day and month
				int firstDash = releaseDateStr.indexOf("-");
				int lastDash = releaseDateStr.indexOf("-", firstDash+1);
				String dayStr = releaseDateStr.substring(0,firstDash);
				if(dayStr.length() == 1) {
					dayStr = "0" + dayStr;
				}
				String monthStr = 
						releaseDateStr.substring(firstDash+1,lastDash);
				if(monthStr.length() == 1) {
					monthStr = "0" + monthStr;
				}
				String yearStr = releaseDateStr.substring(lastDash+1);
				releaseDateStr = dayStr+"-"+monthStr+"-"+yearStr;
			}
			releaseDate = LocalDate.parse(releaseDateStr,DateTimeFormatter.
					ofPattern("dd-MM-yyyy"));
		}
		catch(Exception e) {
			throw new NumberFormatException("Date must be in format "
					+ "dd-MM-yyyy and valid");
		}
		
		try {numberOfPages = Integer.valueOf(numberOfPagesStr);}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Number of pages must be an"
					+ " integer");
		}
		
		try {format = EbookFormat.getEnum(formatStr);}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Condition must be "+
					EbookFormat.allOptions());
		}
		
		//If valid creates new Ebook
		this.bookControl.loadBook(
				new Ebook(barcode, title, language, genre, releaseDate, 
						quantityInStock, retailPrice, numberOfPages, format));

		//Saves new Ebook
		this.bookControl.saveFile();
	}
	
	/**
	 * This takes book data as strings and adds AudioBook to bookControl
	 * 
	 * @param barcodeStr barcode of book as a string (8 digit integer)
	 * @param title title of book as string (string)
	 * @param languageStr language of book as string (in Language enum format)
	 * @param genreStr genre of book as string (in Genre enum format)
	 * @param releaseDateStr release date as string (in format dd-mm-yyyy)
	 * @param listeningLengthStr number of pages as string (positive float)
	 * @param formatStr format of book as string 
	 * (in Condition enum format)
	 * @throws Exception from generalChecks
	 * @throws Exception from new AudioBook
	 * @throws NumberFormatException if date not in valid format dd-mm-yyyy
	 * @throws NumberFormatException if listening length not float
	 * @throws NumberFormatException if format not in AudioBookFormat enum
	 * */
	public void addAudioBook(String barcodeStr, String title, 
			String languageStr, String genreStr, String releaseDateStr, 
			String quantityInStockStr, String retailPriceStr, 
			String listeningLengthStr, String formatStr)throws IOException{
		
		//Tries to convert strings to data types
		this.generalChecks(barcodeStr, title, languageStr, genreStr, 
				releaseDateStr, quantityInStockStr, retailPriceStr);
		int barcode = Integer.valueOf(barcodeStr.trim());
		title = title.trim();
		Language language = Language.getEnum(languageStr.trim());
		Genre genre = Genre.getEnum(genreStr.trim());
		LocalDate releaseDate;
		int quantityInStock = Integer.valueOf(quantityInStockStr.trim());
		float retailPrice = Float.valueOf(retailPriceStr.trim());
		float listeningLength;
		AudioBookFormat format;
		//Checks if valid data structures
		
		try {
			if(releaseDateStr.length() < 10) {
				//Adds 0 to fill gaps in day and month
				int firstDash = releaseDateStr.indexOf("-");
				int lastDash = releaseDateStr.indexOf("-", firstDash+1);
				String dayStr = releaseDateStr.substring(0,firstDash);
				if(dayStr.length() == 1) {
					dayStr = "0" + dayStr;
				}
				String monthStr = 
						releaseDateStr.substring(firstDash+1,lastDash);
				if(monthStr.length() == 1) {
					monthStr = "0" + monthStr;
				}
				String yearStr = releaseDateStr.substring(lastDash+1);
				releaseDateStr = dayStr+"-"+monthStr+"-"+yearStr;
			}
			releaseDate = LocalDate.parse(releaseDateStr,DateTimeFormatter.
					ofPattern("dd-MM-yyyy"));
		}
		catch(Exception e) {
			throw new NumberFormatException("Date must be in format "
					+ "dd-MM-yyyy and valid");
		}
		
		try {listeningLength = Float.valueOf(listeningLengthStr);}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Listening length must be float");
		}
		
		try {format = AudioBookFormat.getEnum(formatStr);}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Condition must be MP3, WMA, "
					+ "or AAC;");
		}
		this.bookControl.loadBook(
				new AudioBook(barcode, title, language, genre, releaseDate, 
						quantityInStock, retailPrice, listeningLength, 
						format));
		//Saves new AudioBook
		this.bookControl.saveFile();
	}
	
	/**
	 * This takes book data as strings and tests if they are valid data types
	 * 
	 * @param barcodeStr barcode of book as a string (8 digit integer)
	 * @param title title of book as string (string)
	 * @param languageStr language of book as string (in Language enum format)
	 * @param genreStr genre of book as string (in Genre enum format)
	 * @param releaseDateStr release date as string (in format dd-mm-yyyy)
	 * @throws NumberFormatException if barcode is not integer
	 * @throws IllegalArgumentException if language not in Language enum
	 * @throws IllegalArgumentException if genre not in Genre enum
	 * @throws NumberFormatException if stock not integer
	 * @throws NumberFormatException if retail price is not integer
	 * @throws IllegalArgumentException if barcode already in use
	 * 
	 * */
	public void generalChecks(String barcodeStr, String title, 
			String languageStr, String genreStr, String releaseDateStr, 
			String quantityInStockStr, String retailPriceStr) {
		//Checks and saves barcode
		int barcode;
		try {barcode = Integer.valueOf(barcodeStr.trim());}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Barcode must be integer");
		}
		
		//Checks for valid language
		try {
			if(Language.getEnum(languageStr)==null) {
				throw new IllegalArgumentException("Language must be "+
						Language.allOptions());
			}
		}
		catch(NumberFormatException e) {
			throw new IllegalArgumentException("Language must be "+
					Language.allOptions());
		}
		
		//Checks for valid genre
		try {
			if(Genre.getEnum(genreStr)==null) {
				throw new IllegalArgumentException("Genre can only be "+
						Genre.allOptions());
			}
		}
		catch(NumberFormatException e) {
			throw new IllegalArgumentException("Genre can only be "+
					Genre.allOptions());
		}
		
		//Tests if stock is integer
		try {Integer.valueOf(quantityInStockStr.trim());}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Stock must be integer");
		}
		
		//Checks if retail price is float
		try {Float.valueOf(retailPriceStr.trim());}
		catch(NumberFormatException e) {
			throw new NumberFormatException("Retail price must be float");
		}
		
		//Checks if barcode is unique
		if(this.bookControl.checkBarcode(barcode)) {
			throw new IllegalArgumentException("Barcode must be unique");
		}
	}
}
