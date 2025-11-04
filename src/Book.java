import java.text.DecimalFormat;
import java.time.LocalDate;
/**
 * This class is used stores and returns data about a book. Also provides 
 * methods for checks
 * 
 * @author S_Warner
 * */
public abstract class Book {
	//Class fields
	protected final int barcode;
	protected final String title;
	protected final Language language;
	protected final Genre genre;
	protected final LocalDate releaseDate;
	protected int quantityInStock;
	protected float retailPrice;
	/**
	 * Constructs Book to store data and methods get get data. Is abstract, 
	 * is only used for different book types.
	 * 
	 * @param barcode integer for identifying books, final should not change, 
	 * final
	 * @param title string to store title of book, final
	 * @param language of type Language, stores audio language, final
	 * @param genre of type Genre, stores genre of audio book, final
	 * @param releaseDate of type LocalDate, stores releaseDate of audio book, 
	 * final
	 * @param quantityInStock of type int, is the number of audio books in 
	 * stock
	 * @param retailPrice of type float, price of audio book
	 * @throws IllegalArgumentException barcode must be 8 digits and not 
	 * start with 0
	 * @throws NullPointerException title cannot be null
	 * @throws IllegalArgumentException language must be in type Language enum
	 * @throws IllegalArgumentException genre must be in type Genre enum
	 * @throws NullPointerException release date cannot be null
	 * @throws IllegalArgumentException stock cannot be negative
	 * @throws IllegalArgumentException retail price must be two decimal places
	 * */
	public Book(int barcode, String title, Language language, Genre genre, 
			LocalDate releaseDate, int quantityInStock, float retailPrice) {
		//Constructor for class
		if(barcode<=10000000 || barcode>=99999999) {
			throw new IllegalArgumentException("Barcode must be 8 digits, "
					+ "cannot start with 0 and be positive");
		}
		this.barcode = barcode;
		
		if (title == null || title.equals("")) {
			throw new NullPointerException("Title cannot be null");
		}
		this.title = title;
		
		if(language.toString() == "") {
			throw new IllegalArgumentException("Language can only be "+
					Language.allOptions()+", cannot be "+language.toString());
		}
		this.language = language;
		
		if(genre.toString() == "") {
			throw new IllegalArgumentException("Genre can only be "+
					Genre.allOptions()+", cannot be "+genre.toString());
		}
		this.genre = genre;
		
		if (releaseDate == null) {
			throw new NullPointerException("Release date cannot be null");
			}
		this.releaseDate = releaseDate;
		
		if(quantityInStock < 0) {
			throw new IllegalArgumentException("Stock must be positive");
		}
		this.quantityInStock = quantityInStock;
		
		float rePrice = retailPrice;
		if(!(rePrice >= 0) || !Book.twoDecialPlace(rePrice)) {
			throw new IllegalArgumentException("Price must be "
					+ "2 decimal places and positive");
		}
		
		this.retailPrice = retailPrice;
		if(retailPrice <= 0) {
			throw new IllegalArgumentException("Retail price must be positive");
		}
	}
	
	/**
	 * Method to return barcode.
	 * 
	 * @return barcode type integer
	 * */
	public int getBarcode() {
		//Return barcode
		return this.barcode;
	}
	
	/**
	 * Method to return title.
	 * 
	 * @return title type String
	 * */
	public String getTitle() {
		//Return title
		return this.title;
	}
	
	/**
	 * Method to return language
	 * 
	 * @return language type Language
	 * */
	public Language getLanguage() {
		//Return language
		return this.language;
	}
	
	/**
	 * Method to return genre
	 * 
	 * @return genre type Genre
	 * */
	public Genre getGenre() {
		//Return genre
		return this.genre;
	}
	
	/**
	 * Method to return releaseDate
	 * 
	 * @return releaseDate type LocalDate
	 * */
	public LocalDate getReleaseDate() {
		//Return release date
		return this.releaseDate;
	}
	
	/**
	 * Method to return stock
	 * 
	 * @return quantityInStock type integer
	 * */
	public int getQuantityInStock() {
		//Return quantity in stock
		return this.quantityInStock;
	}
	
	/**
	 * Method to return retail price
	 * 
	 * @return retailPrice type float
	 * */
	public float getRetailPrice() {
		//Return retail price
		return this.retailPrice;
	}
	
	/**
	 * Method to reduce stock buy an amount
	 * 
	 * @param amount type integer, reduces stock by this
	 * */
	public void reduceStock(int amount) {
		//Decreases stock by i
		this.quantityInStock = this.quantityInStock - amount;
	}
	
	/**
	 * Method to check if given barcode is in Book barcode
	 * 
	 * @param barcode type integer, the barcode that is being checked
	 * @return if barcode is in this barcode then true else false
	 * */
	public boolean compareBarcode(String strBarcode1) {
		//Checks if input barcode is in this.barcode, used for search
		String strBarcode2 = String.valueOf(this.barcode);
		if(strBarcode2.contains(strBarcode1)) {
			return true;
		}
		else {
			return false;
		}
	} 
	
	/**
	 * Method to check if float is to two decimal places
	 * 
	 * @param inValue type float, the value to check is to two decimal places
	 * @return boolean value true if inValue is to two decimal places else 
	 * false
	 * */
	public static boolean twoDecialPlace(float inValue) {
		//Checks if given float is to two decimal places, in currency format
		DecimalFormat twoDP = new DecimalFormat("#.##");
		if(Float.valueOf(twoDP.format(inValue))==inValue) {
			return true;
		}
		return false;
	}
}
