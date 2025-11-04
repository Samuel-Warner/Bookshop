import java.io.IOException;
import java.text.DecimalFormat;
import java.util.*;
/**
 * This class provides methods for handling the system for customers.
 * 
 * @author S_Warner
 * */
public class CustomerControl extends UserControl {
	//Class variables
	private HashMap<Book,Integer> basket;
	private float creditBalance;
	/**
	 * Constructs CustomerControl with the given id, username, surname,
	 * address, and creditBalance. Also, creates basket which is a 
	 * HashMap<Book,Integer>.
	 * 
	 * @param id the ID of the user controlling the book system, final 
	 * should not change
	 * @param surname the surname of the user controlling the book system
	 * @param creditBalance the about of money that the use has
	 * @throws Exception from super, UserControl
	 * */
	public CustomerControl(int id, String username, String surname, 
			String address, float creditBalance) throws IOException{
		//Constructor for object
		super(id, username, surname, address);
		//Book and number to buy
		basket = new HashMap<Book,Integer>();
		this.creditBalance = creditBalance;
	}
	
	/**
	 * Method to return credit balance of user.
	 * 
	 * @return creditBalance, the amount of money the user has saved
	 * */
	public float getCreditBalance() {
		return this.creditBalance;
	}
	
	/**
	 * Method to return entire basket.
	 * 
	 * @return basket, as a HashMap(Book,Integer).
	 * */
	public HashMap<Book,Integer> getBasket() {
		return this.basket;
	}
	
	/**
	 * Method to return the number of a specific book in the basket.
	 * 
	 * @param book of type Book, it is the book to be looked for in the 
	 * HashMap.
	 * @return the number of a specific book in basket. 
	 * Assumes book is in basket.
	 * */
	public int getNumberInBasket(Book book){
		return this.basket.get(book);
	}
	
	/**
	 * Method returns the size of the basket HashMap.
	 * 
	 * @return the size of the basket HashMap as int
	 * */
	public int getBasketSize() {
		//Returns basket size
		return this.basket.size();
	}
	
	/**
	 * Method to get the total cost of the books in the basket.
	 * 
	 * @return float sum cost of books multiplied by amount in basket
	 * */
	public float getBasketCost() {
		//Calculates and returns basket cost
		float cost = 0;
		for(HashMap.Entry<Book, Integer> entry : this.basket.entrySet())
		{
			Book book = entry.getKey();
			int number = entry.getValue();
			cost += book.getRetailPrice() * number;
		}
		return cost;
	}
	
	/**
	 * Method that checks if a book is in the basket.
	 * 
	 * @return boolean value, true if book is in basket HashMap, else returns 
	 * false.
	 * */
	public boolean checkBookBasket(Book book) {
		//Checks for book in basket, returns true if in basket else false
		//Exists to find if book is in basket outside of class
		return this.basket.containsKey(book);
	}
	
	/**
	 * Method that tries to add a new book to basket HashMap.
	 * 
	 * @param item type Book, to be added to basket HashMap or increases the 
	 * number in basket if it is already in
	 * @throws Exception if cost exceeds credit balance
	 * @throws Exception if item is out of stock
	 * @throws Exception if trying to buy more books than available
	 * */
	public void addBook(Book item) throws Exception {
		//Adds book to basket
		//Checks it enough credits to buy book
		if(item.getRetailPrice()+getBasketCost()>creditBalance) {
			throw new Exception("Basket cost exceeds credit balance");
		}
		//Checks if book in stock
		if(item.getQuantityInStock()<=0) {
			throw new Exception("Item out of stock");
		}
		//If valid adds book
		if(this.basket.containsKey(item)) {
			//Checks if enough books to buy
			if(item.getQuantityInStock() <= this.basket.get(item)) {
				throw new Exception("Cannot buy more than avaliable");
			}
			this.basket.put(item, this.basket.get(item) + 1);
		}
		else {
			this.basket.put(item, 1);
		}
	}
	
	/**
	 * Method to remove funds from creditbalance depending on the cost of the 
	 * basket. It will also remove the stock of the books. Returns true if 
	 * successful, false if unsuccessful.
	 * 
	 * @return boolean value indicating the success of the purchase
	 * @throws IOException error may occur when trying to save new 
	 * creditBalance to text file 
	 * */
	public boolean payBasket() throws IOException {
		//Pays for books in basket
		float cost = 0;
		//Checks if can afford all books
		if(cost<=creditBalance) {
			float actualCost = 0;
			for(HashMap.Entry<Book, Integer> entry : this.basket.entrySet())
			{
				Book book = entry.getKey();
				int number = this.basket.get(book);
				//Prevents errors when adding more books than in stock
				if(number > book.getQuantityInStock()) {
					number = book.getQuantityInStock();
				}
				actualCost += book.getRetailPrice()*number;
				book.reduceStock(number);
			}
			bookControl.saveFile();
			cancelBasket();//Clears basket
			//Gets rid of errors and takes away cost from credit
			DecimalFormat twoDP = new DecimalFormat("#.##");
			cost = Float.valueOf(twoDP.format(actualCost));
			creditBalance -= cost;
			creditBalance = Float.valueOf(twoDP.format(creditBalance));
			saveCreditBalance();
			if(cost>0) {
				//Creates recipt
				String reciptStr="Thank you for the purchase! £"
						+ Float.toString(cost)+" paid and your "
						+ "remaining credit balance is £"
						+ Float.toString(creditBalance)+". Your delivery "
						+ "address is "+address+".";
				Receipt tempRec = new Receipt(reciptStr);
				tempRec.setVisible(true);
			}
			//Return true if successful transition
			return true;
		}
		//Return false in unsuccessful transition
		else {return false;}
		
	}
	
	/**
	 * Method to remove all books from the basket.
	 * */
	public void cancelBasket() {
		//Removes all items from the basket
		this.basket.clear();
	}
	
	/**
	 * Method that takes an array of books, barcode and max listening length 
	 * and returns an array that filters out non similar barcodes and 
	 * listening lengths longer than given listening length.
	 * 
	 * @param bookIn an array of books to be filtered
	 * @param barcode String that compares books barcode to it
	 * @param maxListeningLength a float that all audioBooks with a longer 
	 * listening length to be removed
	 * @return an array of Books that have been filtered
	 * @throws NumberFormatException if input barcode is not convertable to 
	 * an int
	 * */
	public Book[] filterBooks(Book[] booksIn, String barcode, 
			float maxListenLen) {
		//Filters books and returns only wanted books
		ArrayList<Book> booksOutList = new ArrayList<Book>();
		for(int i=0;i<booksIn.length;i++) {
			booksOutList.add(booksIn[i]);
		}
		/*
		 * Check if barcode integer
		 * Removes barcodes not similar to wanted
		 * Checks if part of barcode is partly in books barcode and such 
		 * having little barcode being search for will result in many 
		 * barcodes being displayed
		 * */
		if(!barcode.equals("")){
			//Returns only similar barcodes
			for(int i=0;i<booksOutList.size();i++) {
				if(!booksOutList.get(i).compareBarcode(barcode)) {
					booksOutList.remove(i);
					i--;
				}
			}

		}
		for(int i=0;i<booksOutList.size();i++) {
			if(booksOutList.get(i) instanceof AudioBook) {
				//If audioBook then check against max listening length
				AudioBook tempAudio = ((AudioBook) booksOutList.get(i));
				if(tempAudio.getListeningLength()>maxListenLen) {
					booksOutList.remove(i);
					i--;
				}
			}
		}
		
		for(int i=0;i<booksOutList.size();i++) {
			if(booksOutList.get(i) instanceof AudioBook) {
				//If audioBook then check against max listening length
				AudioBook tempAudio = ((AudioBook) booksOutList.get(i));
				if(tempAudio.getListeningLength()>maxListenLen) {
					booksOutList.remove(i);
					i--;
				}
			}
		}
		Book [] booksOut = new Book[booksOutList.size()];
		for(int i=0;i<booksOutList.size();i++) {
			booksOut[i] = booksOutList.get(i);
		}
		return booksOut;
	}
	
	/**
	 * Method to save users creditBalance to text file.
	 * 
	 * @throws IOException if text file not present, should not be possible 
	 * as user came from text file
	 * */
	public void saveCreditBalance() throws IOException {
		//Save change in credit balance
		String[] users = UserControl.getUsers();
		for(int i=0; i<users.length;i++) {
			String[] split = users[i].split(", ");
			if(Integer.valueOf(split[0]) == this.id) {
				split[6] = Float.toString(this.creditBalance);
				users[i] = String.join(", ", split);
				UserControl.saveUsers(users);
			}
		}
	}
}
