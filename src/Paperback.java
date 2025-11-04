import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * This class stores data and provides methods for paperback books.
 * It is final it should not be modified.
 * 
 * @author S_Warner
 * */
public class Paperback extends Book implements NumberPages{
	/**
	 * 
	 * */
	//Class varaibles
	private final int numberOfPages;
	private Condition condition;
	/**
	 * Constructs PaperBack to store and return data.Stores barcode, title, 
	 * language, genre, releaseDate, quantityInStock, retailPrice, 
	 * numberOfPages, and condition. Extends Book.
	 * 
	 * @param barcode integer for identifying books, final should not change, 
	 * final
	 * @param title string to store title of paperback, final
	 * @param language of type Language, stores paperback language, final
	 * @param genre of type Genre, stores genre of paperback, final
	 * @param releaseDate of type LocalDate, stores releaseDate of paperback, 
	 * final
	 * @param quantityInStock of type int, is the number of paperback in 
	 * stock
	 * @param retailPrice of type float, price of paperback
	 * 
	 * @param numberOfPages of type int, number of pages of paperback, 
	 * final
	 * @param condition of type Condition, condition of paperback
	 * @throws Exception from super, Book
	 * @throws IllegalArgumentException number of pages must be positive
	 * @throws IllegalArgumentException condition must be in Condition enum
	 * */
	public Paperback(int barcode, String title, Language language, Genre genre, 
			LocalDate releaseDate, int quantityInStock, float retailPrice, 
			int numberOfPages, Condition condition) {
		//Constructor for paperback
		super(barcode, title, language, genre, releaseDate, quantityInStock, 
				retailPrice);
		if(numberOfPages <= 0) {
			throw new IllegalArgumentException("Number of pages must"
					+ " be positive");
		}
		this.numberOfPages = numberOfPages;
		
		if(condition.toString() == "") {
			throw new IllegalArgumentException("Condition must be 'new' or "
					+ "'used', cannot be "+condition.toString());
		}
		this.condition = condition;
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
	 * Method to return condition
	 * 
	 * @return condition of type Condition
	 * */
	public Condition getCondition() {
		//Return condition
		return this.condition;
	}
	
	/**
	 * Method to convert object to string
	 * 
	 * @return Paperback of type String
	 * */
	@Override
	public String toString() {
		//Convert object to string, used for testing
		return Integer.toString(this.barcode)+", paperback, "+this.title+", "+
				this.language.toString()+", "+this.genre.toString()+", "+
				this.releaseDate.format(
						DateTimeFormatter.ofPattern("dd-MM-yyyy"))+
				", "+this.quantityInStock+", "+
				Float.toString(this.retailPrice)+", "+
				Integer.toString(this.numberOfPages)+", "+
				this.condition.toString();
	}
}
