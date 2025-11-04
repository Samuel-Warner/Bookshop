import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * This class stores data and provides methods for audio books.
 * It is final it should not be modified.
 * 
 * @author S_Warner
 * */
public class Ebook extends Book implements NumberPages{
	//Class varaibles
	private final int numberOfPages;
	private final EbookFormat format;
	/**
	 * Constructs AudioBook to store and return data.Stores barcode, title, 
	 * language, genre, releaseDate, quantityInStock, retailPrice, 
	 * numberOfPages, and format. Extends Book.
	 * 
	 * @param barcode integer for identifying books, final should not change, 
	 * final
	 * @param title string to store title of ebook, final
	 * @param language of type Language, stores ebook language, final
	 * @param genre of type Genre, stores genre of ebook, final
	 * @param releaseDate of type LocalDate, stores releaseDate of ebook, 
	 * final
	 * @param quantityInStock of type int, is the number of ebook in 
	 * stock
	 * @param retailPrice of type float, price of ebook
	 * 
	 * @param numberOfPages of type int, number of pages of ebook, 
	 * final
	 * @param format of type EbookFormat, format of ebook, final
	 * 
	 * @throws Exception from super, Book
	 * 
	 * @throws IllegalArgumentException number of pages must be positive
	 * @throws IllegalArgumentException format must be in EbookFormat enum
	 * */
	public Ebook(int barcode, String title, Language language, Genre genre, 
			LocalDate releaseDate, int quantityInStock, float retailPrice,
			int numberOfPages, EbookFormat format) {
		//Constructor of object
		super(barcode, title, language, genre, releaseDate, quantityInStock, 
				retailPrice);
		//Checks valid number of pages
		if(numberOfPages <= 0) {
			throw new IllegalArgumentException("Number of pages must be"
					+ " positive");
		}
		this.numberOfPages = numberOfPages;
		
		//Checks valid format
		if(format.toString() == "") {
			throw new IllegalArgumentException("Ebook format must be "+
					EbookFormat.allOptions()+", cannot be "+format.toString());
		}
		this.format = format;
	}
	
	/**
	 * Method to return number of pages
	 * 
	 * @return numberOfPages of type int
	 * */
	@Override
	public int getNumberOfPages() {
		return this.numberOfPages;
	}
	
	/**
	 * Method to return format
	 * 
	 * @return format of type EbookFormat
	 * */
	public EbookFormat getFormat() {
		//Return format
		return this.format;
	}
	
	/**
	 * Method to convert object to string
	 * 
	 * @return Ebook of type String
	 * */
	@Override
	public String toString() {
		//Converts object to string, used for testing
		return Integer.toString(this.barcode)+", ebook, "+this.title+", "+
				this.language.toString()+", "+this.genre.toString()+", "+
				this.releaseDate.format(
						DateTimeFormatter.ofPattern("dd-MM-yyyy"))+
				", "+this.quantityInStock+", "+
				Float.toString(this.retailPrice)+", "+
				Integer.toString(this.numberOfPages)+", "+
				this.format.toString();
	}
}
