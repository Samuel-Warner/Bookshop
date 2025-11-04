import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * This is a class that is used to store and process many Books.
 * It provides methods to modify the ArrayList.
 * 
 * @author S_Warner
 * */
public class BookControl extends ArrayList<Book>{
	/**
	 * Constructor for BookControl. Extends ArrayList<Book>
	 * */
	public BookControl(){
	}
	
	/**
	 * Method to check if a given barcode is in BookControl. Does not 
	 * check valid barcode.
	 * 
	 * @param barcode int, barcode to check if in BookControl
	 * @return boolean value, if in BookControl returns true, else false
	 * */
	public boolean checkBarcode(int barcode) {
		//Tries to check if barcode already used
		for(int i=0; i<this.size();i++) {
			if(barcode==this.get(i).barcode) {
				return true;
			}
		}
		//If barcode not in use returns false
		return false;
	}
	
	/**
	 * Method to create and save Paperback from string of bookData to 
	 * BookControl. Assumes that data is correct.
	 * 
	 * @param bookData data for Paperback separated using ', '
	 * */
	public void loadPaperback(String bookData){
		//Assume valid book, adds book to ArrayList from string
		String[] dataArray = bookData.split(", ");
		LocalDate ldTemp = LocalDate.parse(
				dataArray[5],DateTimeFormatter.ofPattern("dd-MM-yyyy")
		);
		this.add(new Paperback(Integer.valueOf(dataArray[0]), dataArray[2], 
				Language.getEnum(dataArray[3]), Genre.getEnum(dataArray[4]), 
				ldTemp, Integer.valueOf(dataArray[6]), 
				Float.valueOf(dataArray[7]), Integer.valueOf(dataArray[8]), 
				Condition.getEnum(dataArray[9])));
	}
	
	/**
	 * Method to create and save Ebook from string of bookData to 
	 * BookControl. Assumes that data is correct.
	 * 
	 * @param bookData data for Ebook separated using ', '
	 * */
	public void loadEbook(String bookData){
		//Assume valid book, adds book to ArrayList from string
		String[] dataArray = bookData.split(", ");
		LocalDate ldTemp = LocalDate.parse(
				dataArray[5],DateTimeFormatter.ofPattern("dd-MM-yyyy")
		);
		this.add(new Ebook(Integer.valueOf(dataArray[0]), dataArray[2], 
				Language.getEnum(dataArray[3]), Genre.getEnum(dataArray[4]), 
				ldTemp, Integer.valueOf(dataArray[6]), 
				Float.valueOf(dataArray[7]), Integer.valueOf(dataArray[8]), 
				EbookFormat.getEnum(dataArray[9])));
	}
	
	/**
	 * Method to create and save AudioBook from string of bookData to 
	 * BookControl. Assumes that data is correct.
	 * 
	 * @param bookData data for AudioBook separated using ', '
	 * */
	public void loadAudioBook(String bookData){
		//Assume valid book, adds book to ArrayList from string
		String[] dataArray = bookData.split(", ");
		LocalDate ldTemp = LocalDate.parse(
				dataArray[5],DateTimeFormatter.ofPattern("dd-MM-yyyy")
		);
		this.add(new AudioBook(Integer.valueOf(dataArray[0]), dataArray[2], 
				Language.getEnum(dataArray[3]), Genre.getEnum(dataArray[4]), 
				ldTemp, Integer.valueOf(dataArray[6]), 
				Float.valueOf(dataArray[7]), Float.valueOf(dataArray[8]), 
				AudioBookFormat.getEnum(dataArray[9])));
	}
	
	/**
	 * Method to save Book to BookControl.
	 * 
	 * @param bookToAdd it is a Book to add to BookControl
	 * */
	public void loadBook(Book bookToAdd) {
		//Adds book to ArrayList
		this.add(bookToAdd);
	}
	
	/**
	 * Method that remove all Books from BookControl.
	 * */
	public void clearList() {
		//Removes all Books from arrayList
		int size = this.size();
		for(int i=0; i<size;i++) {
			this.remove(0);
		}
	}
	
	/**
	 * Method that get data from the file and saves it to itself. If no file
	 *  is found it will try to create it.
	 * 
	 * @throws IOException error that is thrown when cannot create file when
	 *  there is not file.
	 * */
	public void loadFile() throws IOException{
		this.clearList();
		File stockFile = new File("Stock.txt");
		Scanner stockScanner;
		try {
			//Loads data from text file if it exists
			stockScanner = new Scanner(stockFile);
			String tempArray[];
			String bookString;
			while(stockScanner.hasNextLine()) {
				bookString = stockScanner.nextLine();
				tempArray = bookString.split(", ");
				if(tempArray[1].equals("paperback")) {
					this.loadPaperback(bookString);
				}
				else if(tempArray[1].equals("audiobook")) {
					this.loadAudioBook(bookString);
				}
				else if(tempArray[1].equals("ebook")) {
					this.loadEbook(bookString);
				}
			}
			stockScanner.close();
			
		} 
		catch (FileNotFoundException e) {
			//If file not found try to create it
			createStockFile();
		}
		
	}
	
	/**
	 * Method that will try to save stock to a file. If no file is found will
	 *  make a new one.
	 *  
	 *  @throws IOException error that is thrown when no file is present and 
	 *  tries to create a new one
	 * */
	public void saveFile() throws IOException{
		FileWriter stockWriter = null;
		try {
			//Saves books to stock file
			stockWriter = new FileWriter("Stock.txt");
			for(int i=0;i<this.size();i++) {
				stockWriter.write(this.get(i).toString()+"\n");
			}
			stockWriter.close();
		}
		catch(IOException e){
			//Creates stock file if not found
			createStockFile();
		}
	}
	
	/**
	 * Method to create a stock file if none is present. If file already
	 *  present then will throw error.
	 *  
	 *  @throws IOException file already pressent
	 * */
	public void createStockFile() throws IOException {
		//Creates empty stock file
		File newFile = new File("Stock.txt");
		newFile.createNewFile();
	}
	
	/**
	 * Method to convert BookControl object to string
	 * 
	 * @return Books in BookControl as type String
	 * */
	@Override
	public String toString() {
		//Converts object to string, used for testing
		String[] returnArray = new String[this.size()];
		int i = 0;
		for(Book book : this) {
			returnArray[i] = book.toString();
			i++;
		}
		String returnString = String.join("\n",returnArray);
		return returnString;
	}
}
