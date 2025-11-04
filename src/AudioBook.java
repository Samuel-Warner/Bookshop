import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * This class stores data and provides methods for audio books.
 * It is final it should not be modified.
 * 
 * @author S_Warner
 * */
public final class AudioBook extends Book {
	//Class variables
	private final float listeningLength;
	private final AudioBookFormat format;
	/**
	 * Constructs AudioBook to store and return data. Stores barcode, title, 
	 * language, genre, releaseDate, quantityInStock, retailPrice, 
	 * listeningLength, and format. Extends Book.
	 * 
	 * @param barcode integer for identifying books, final should not change, 
	 * final
	 * @param title string to store title of audio book, final
	 * @param language of type Language, stores audio book language, final
	 * @param genre of type Genre, stores genre of audio book, final
	 * @param releaseDate of type LocalDate, stores releaseDate of audio book, 
	 * final
	 * @param quantityInStock of type int, is the number of audio books in 
	 * stock
	 * @param retailPrice of type float, price of audio book
	 * 
	 * @param listeningLength of type float, listening length of audio book, 
	 * final
	 * @param format of type AudioBookFormat, format of audio book, final
	 * 
	 * @throws Exception from super, Book
	 * 
	 * @throws IllegalArgumentException listening length must be positive
	 * @throws IllegalArgumentException format must be in AudioBookFormat enum
	 * */
	public AudioBook(int barcode, String title, Language language, Genre genre, 
			LocalDate releaseDate, int quantityInStock, float retailPrice, 
			float listeningLength, AudioBookFormat format) {
		//Constructor for AudioBook using data fields
		super(barcode, title, language, genre, releaseDate, quantityInStock, 
				retailPrice);
		//Checks valid listening length
		if(listeningLength <= 0) {
			throw new IllegalArgumentException("Listening length must be"
					+ " positive");
		}
		this.listeningLength = listeningLength;
		
		//Checks valid format
		if(format.toString() == "") {
			throw new IllegalArgumentException("AudioBook format must be "+
					AudioBookFormat.allOptions()+", cannot be "+
					format.toString());
		}
		this.format = format;
	}
	
	/**
	 * Method to return listening length 
	 * 
	 * @return listening length of type float
	 * */
	public float getListeningLength() {
		return this.listeningLength;
	}
	
	/**
	 * Method to return format
	 * 
	 * @return format of type AudioBookFormat
	 * */
	public AudioBookFormat getFormat() {
		return this.format;
	}
	
	/**
	 * Method to convert AudioBook object to string
	 * 
	 * @return audioBook as type String
	 * */
	@Override
	public String toString() {
		//Return object as string, isn't used much
		return Integer.toString(this.barcode)+", audiobook, "+this.title+", "+
				this.language.toString()+", "+this.genre.toString()+", "+
				this.releaseDate.format(
						DateTimeFormatter.ofPattern("dd-MM-yyyy"))+
				", "+this.quantityInStock+", "+
				Float.toString(this.retailPrice)+", "+
				Float.toString(this.listeningLength)+", "+
				this.format.toString();
	}
}
