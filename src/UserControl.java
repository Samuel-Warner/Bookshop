import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
/**
 * A class which provides basic methods for storing books
 * 
 * @author S_Warner
 * */
public abstract class UserControl {
	//Class variables
	protected BookControl bookControl;
	protected final int id;
	protected String username;
	protected String surname;
	protected String address;
	/**
	 * Constructs AdminControl with the given id, username, surname, and 
	 * address.
	 * 
	 * @param id the ID of the user controlling the book system, final 
	 * should not change
	 * @param username the username of the user controlling the book system
	 * @param surname the surname of the user controlling the book system
	 * @param address the address of the user controlling the book system
	 * @throws IOException if problem with loading or creating files if not 
	 * found
	 * */
	public UserControl(int id, String username, String surname, 
			String address) throws IOException{
		this.bookControl = new BookControl();
		this.bookControl.loadFile();
		this.id = id;
		this.username = username;
		this.surname = surname;
		this.address = address;
	}
	
	/**
	 * Method to get the size of BookControl.
	 * 
	 * @return int size of BookControl
	 * */
	public int size() {
		//Get size of bookControl
		return bookControl.size();
	}
	
	/**
	 * Method that converts BookControl to and Array of Books and then sends 
	 * this Array to another method to sort then returns that sorted Array.
	 * 
	 * @param sortAttribute string of either 'stock' or 'price', it is the 
	 * attribute that the Array is sorted by. If neither of then then returns 
	 * unsorted Array.
	 * @return an array of sorted books
	 * */
	public Book[] displayBooks(String sortAttribute) {
		//Gets all Books
		String allowedFields[] = {"stock","price"};
		int size = this.bookControl.size();
		Book[] returnArray = new Book[size];
		for(int i=0; i<size;i++) {
			returnArray[i] = this.bookControl.get(i);
		}
		for(int j=0;j<allowedFields.length;j++) {
			if(sortAttribute == allowedFields[j]) {
				returnArray = sortBooks(returnArray, sortAttribute);
				break;
			}
		}
		return returnArray;
	}
	
	/**
	 * Method that takes an Array of Books, and a sorting attribute and then 
	 * sorts the books depending on the given sortedAttribute.
	 * 
	 * @param books an array of unsorted books
	 * @param sortedAttribute a string which is used decide which attribute to
	 *  sort the books by, either 'stock' or 'price'. Returns origional array 
	 *  if no valid sortedAttribute
	 * */
	public Book[] sortBooks(Book[] books, String sortedAttribute) {
		//Sorts books by certain attributes
		Book[] returnArray = books;
		if(sortedAttribute.equals("stock")) {
			Arrays.sort(returnArray,new StockCompare());
		}
		else if(sortedAttribute.equals("price")) {
			Arrays.sort(returnArray,new PriceCompare());
		}
		return returnArray;
	}
	
	/**
	 * This static method is used to get the usernames of all users from the 
	 * UserAccounts text file, if no file exists then it will create one.
	 * 
	 * @return an Array of usernames of type string
	 * @throws IOException if file not found and creates another file when a 
	 * file already exists. This can only happen when UserAccounts is in an 
	 * invalid format
	 * */
	public static String[] getUserNames() throws IOException {
		//Gets array of Usernames
		try {
			ArrayList<String> nameList = new ArrayList<String>();
			String[] userDataArray = new String[7];
			File userFile = new File("UserAccounts.txt");
			Scanner userScanner = new Scanner(userFile);
			String tempLine;
			while(userScanner.hasNextLine()) {
				tempLine = userScanner.nextLine();
				userDataArray = tempLine.split(", ");
				nameList.add(userDataArray[1]);
			}
			String[] returnArray = new String[nameList.size()];
			for(int i=0; i< nameList.size(); i++) {
				returnArray[i] = nameList.get(i); 
				userScanner.close();
			}
			return returnArray;
		}
		catch(Exception e) {
			//Creates new file if none found
			createUsersFile();
			return new String[]{""};
		}
	}
	
	/**
	 * This static method returns an array of string containing data from 
	 * UserAccounts text file. Each index in the array is a different account. 
	 * The data is separated using ', '.
	 * 
	 * @return an Array of account data
	 * @throws IOException if file not found and creates another file when a 
	 * file already exists. This should not be possible
	 * */
	public static String[] getUsers() throws IOException {
		//Gets array of Users and details
		try {
			ArrayList<String> userList = new ArrayList<String>();
			File userFile = new File("UserAccounts.txt");
			Scanner userScanner = new Scanner(userFile);
			String tempLine;
			while(userScanner.hasNextLine()) {
				tempLine = userScanner.nextLine();
				userList.add(tempLine);
			}
			String[] returnArray = new String[userList.size()];
			for(int i=0; i< userList.size(); i++) {
				returnArray[i] = userList.get(i); 
				userScanner.close();
			}
			return returnArray;
		}
		catch(Exception e) {
			//Creates new file if none found
			createUsersFile();
			return new String[]{""};
		}
	}
	
	/**
	 * Static method that takes and Array of string of users data and saves 
	 * it to the UserAccounts text file. Data is separated with ', '.
	 * 
	 * @param users an array of user data with data separated with ', '
	 * @throws IOException if file not found and creates another file when a 
	 * file already exists. This should not be possible
	 * */
	public static void saveUsers(String[] users) throws IOException {
		//Saves users data
		FileWriter userWriter = null;
		try {
			userWriter = new FileWriter("UserAccounts.txt");
			for(int i=0;i<users.length;i++) {
				userWriter.write(users[i]+"\n");
			}
			userWriter.close();
		}
		//Create new file if none found
		catch(Exception e){
			createUsersFile();
			UserControl.saveUsers(users);
		}
	}
	
	/**
	 * This static method creates UserAccounts file.
	 * 
	 * @throws IOException if UserAccounts file already exists
	 * */
	public static void createUsersFile() throws IOException {
		//Creates a new file
		File userFile = new File("UserAccounts.txt");
		userFile.createNewFile();

	}
	
	/**
	 * This static method to get UserControl of a username.
	 * 
	 * @param user the username the the UserControl will be made from
	 * @return the users controller for the system
	 * @throws Exception from creation of UserControl
	 * */
	public static UserControl findAccount(String user) throws Exception {
		//Tries to find a user using the users username
		String[] userDataArray = new String[7];
		File userFile = new File("UserAccounts.txt");
		Scanner userScanner = new Scanner(userFile);
		String tempLine;
		while(userScanner.hasNextLine()) {
			tempLine = userScanner.nextLine();
			userDataArray = tempLine.split(", ");
			//Create AdminControl
			if(userDataArray[1].equals(user)) {
				if(userDataArray[7].equals("admin")) {
					userScanner.close();
					return new AdminControl(
							Integer.valueOf(userDataArray[0]), 
							userDataArray[1], userDataArray[2], 
							userDataArray[3]+", "+userDataArray[4]+
							", "+userDataArray[5]);
				}
				//Create CustomerControl
				else {
					userScanner.close();
					return new CustomerControl(
							Integer.valueOf(userDataArray[0]), 
							userDataArray[1], userDataArray[2], 
							userDataArray[3]+", "+userDataArray[4]+
							", "+userDataArray[5],
							Float.valueOf(userDataArray[6]));
				}
			}
		}
		userScanner.close();
		return null;
	}
}
