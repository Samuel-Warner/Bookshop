import java.util.Comparator;
/**
 * Class the implements Comparator for Book. Allows for comparing Books by 
 * price.
 * */
public class PriceCompare implements Comparator<Book>{
	/**
	 * Method used to compare books.
	 * 
	 * @param book1 first book to compare
	 * @param book2 second book to compare
	 * @return int for whether the books are in the correct or wrong order
	 * */
	public int compare(Book book1, Book book2) {
		return Float.valueOf(book1.getRetailPrice()).compareTo(
				Float.valueOf(book2.getRetailPrice()));
	}
}
