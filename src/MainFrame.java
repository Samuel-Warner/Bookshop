import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTabbedPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextPane;

/**
 * 
 * */
public class MainFrame extends JFrame {
	//Global variables
	private final UserControl user;
	private Book[] sortedBooks;
	
	//Global components
	private JPanel contentPane;
	private JButton btnLogout;
	private JTabbedPane tabbedPane;
	private JPanel pnSearch;
	private JPanel pnBuy;
	private JPanel pnBasket;
	private JPanel pnAdd;
	
	//Components to add book
	private JTextField tfBarcode;
	private JTextField tfTitle;
	private JTextField tfReleaseDate;
	private JTextField tfQunatityInStock;
	private JTextField tfRetailPrice;
	private JComboBox<String> cbLanguage;
	private JComboBox<String> cbGenre;
	private JComboBox<String> cbType;
	private JButton btnAddBook;
	private JTextPane tpAddErrorTextPane;
	
	//Paperback components
	private JTextField tfPBNumberOfPages;
	private JComboBox<String> cbPBCondition;
	//EBook components
	private JTextField tfEBNumberOfPages;
	private JComboBox<?> cbEBFormat;
	//AudioBook components
	private JTextField tfABListeningLength;
	private JComboBox<?> cbABFormat;
	
	/*Labels that can be change in code, if not here then label is only used 
	 * once and not changed
	 */
	private JLabel lbEBFormat;
	private JLabel lbPBCondition;
	private JLabel lbPBNumberOfPages;
	private JLabel lbEBNumberOfPages;
	private JLabel lbABListeningLength;
	private JLabel lbABFormat;
	
	//Components for admin table
	private JScrollPane spAdminScroll;
	private JTable tbAdminTable;
	private DefaultTableModel dtbAdminTable;
	
	//Components to buy a book
	private DefaultTableModel dtbBuyTable;
	private JTable tbBuyTable;
	private JScrollPane spBuyScroll;
	
	//Components for the basket tab
	private JTable tbBasketTable;
	private DefaultTableModel dtbBasketTable;
	private JScrollPane spBasketScroll;
	private JLabel lbCost;
	private JLabel lbCredit;
	private JButton btClearButton;
	private JButton btnBuyButton;
	private JTextField tfSearchBarcode;
	private JLabel lbMaxListenLen;
	private JSlider sdMaxListenLength;
	private JScrollPane spAddErrorScroll;
	private JTextPane tpBuyErrorTextPane;
	private JScrollPane spBuyErrorScroll;
	private JTextPane tpBasketErrorTextPane;
	private JScrollPane spBasketErrorScroll;
	
	//Non static functions
	/**
	 * 
	 * */
	public void removeAddInfo() {
		/*This function remove the information from text fields in the add 
		 * books tab
		 */
		tfBarcode.setText("");
		tfTitle.setText("");
		tfReleaseDate.setText("");
		tfQunatityInStock.setText("");
		tfRetailPrice.setText("");
		tfPBNumberOfPages.setText("");
		tfEBNumberOfPages.setText("");
		tfABListeningLength.setText("");
	}
	
	/**
	 * 
	 * */
	public void refreshOptional() {
		/*This function resets which fields and labels are displayed when 
		 * adding a book it does this depending on which book type is 
		 * being added
		 */
		String entryType = cbType.getSelectedItem().toString();
		//Sets all components to visibility false
		lbEBNumberOfPages.setVisible(false);
		lbEBFormat.setVisible(false);
		lbPBCondition.setVisible(false);
		lbPBNumberOfPages.setVisible(false);
		lbABFormat.setVisible(false);
		lbABListeningLength.setVisible(false);
		tfPBNumberOfPages.setVisible(false);
		tfEBNumberOfPages.setVisible(false);
		tfABListeningLength.setVisible(false);
		cbPBCondition.setVisible(false);
		cbEBFormat.setVisible(false);
		cbABFormat.setVisible(false);
		if(entryType.equals("Paperback")) {
			//If Paperback shows related components
			lbPBCondition.setVisible(true);
			lbPBNumberOfPages.setVisible(true);
			tfPBNumberOfPages.setVisible(true);
			cbPBCondition.setVisible(true);
		}
		else if(entryType.equals("Ebook")) {
			//If Ebook shows related components
			lbEBNumberOfPages.setVisible(true);
			lbEBFormat.setVisible(true);
			tfEBNumberOfPages.setVisible(true);
			cbEBFormat.setVisible(true);
		}
		else {
			//If Audiobook shows related components
			lbABFormat.setVisible(true);
			lbABListeningLength.setVisible(true);
			tfABListeningLength.setVisible(true);
			cbABFormat.setVisible(true);
		}
	}
	
	/**
	 * 
	 * */
	public void removeBookDisplay() {
		//Gets rid of all rows from both book tables to be replaced
		int count = tbAdminTable.getRowCount();
		for(int i=0;i<count;i++) {
			dtbAdminTable.removeRow(0);
		}
		count = tbBuyTable.getRowCount();
		for(int i=0;i<count;i++) {
			dtbBuyTable.removeRow(0);
		}
	}
	
	/**
	 * 
	 * */
	public void updateCostCredit() {
		//Updates credit and cost labels
		if(user instanceof CustomerControl) {
			float cost = ((CustomerControl) user).getBasketCost();
			lbCost.setText(Float.toString(cost));
			lbCredit.setText(Float.toString(((CustomerControl) user).
					getCreditBalance()));
		}
	}
	
	/**
	 * 
	 * */
	public void displayBasket() {
		//Refreshes basket to display all books in basket
		removeBasket();
		if(user instanceof CustomerControl) {
			CustomerControl customer = (CustomerControl)user;
			HashMap<Book, Integer> basket = customer.getBasket();
			Book book;
			int number;
			String type;
			for(HashMap.Entry<Book, Integer> entry : basket.entrySet())
			{
				book = entry.getKey();
				number = entry.getValue();
				if(book instanceof AudioBook) {
					type = "AudioBook";
				}
				else if(book instanceof Ebook) {
					type = "Ebook";
				}
				else if(book instanceof Paperback) {
					type = "PaperBack";
				}
				else {type = "";}
				Object[] rowData = new Object[]{book.getBarcode(),
						type,book.getTitle(),book.getRetailPrice(),number};
				dtbBasketTable.addRow(rowData);
			}
		}
		
	}
	
	/**
	 * 
	 * */
	public void removeBasket() {
		//Removes all rows in basket table
		int count = tbBasketTable.getRowCount();
		for(int i=0;i<count;i++) {
			dtbBasketTable.removeRow(0);
		}
	}
	
	/**
	 * 
	 * */
	public void refreshBookDisplay() {
		/*Refreshes books in the table depending on which type of user is 
		 * using the programme
		 */
		removeBookDisplay();
		if(user instanceof AdminControl) {
			sortedBooks = user.displayBooks("stock");
			String type;
			String info1;
			String info2;
			for(int i=0; i<sortedBooks.length;i++) {
				if(sortedBooks[i] instanceof Paperback) {
					type = "paperback";
					Paperback paperback = (Paperback)sortedBooks[i];
					info1 = Integer.toString(paperback.getNumberOfPages());
					info2 = paperback.getCondition().toString();
				}
				else if(sortedBooks[i] instanceof Ebook) {
					type = "ebook";
					Ebook ebook = (Ebook)sortedBooks[i];
					info1 = Integer.toString(ebook.getNumberOfPages());
					info2 = ebook.getFormat().toString();
				}
				else {
					type = "audiobook";
					AudioBook audioBook = (AudioBook)sortedBooks[i];
					info1 = Float.toString(audioBook.getListeningLength());
					info2 = audioBook.getFormat().toString();
				}
				//Adds row
				Object[] rowData = new Object[]{sortedBooks[i].getBarcode(),
						type,sortedBooks[i].getTitle(),
						sortedBooks[i].getLanguage(),sortedBooks[i].getGenre(),
						sortedBooks[i].getReleaseDate().format(
								DateTimeFormatter.ofPattern("dd-MM-yyyy")),
						sortedBooks[i].getQuantityInStock(),
						sortedBooks[i].getRetailPrice(),info1,info2};
				dtbAdminTable.addRow(rowData);
			}	
		}
		else {
			CustomerControl customer = ((CustomerControl)user);
			sortedBooks = customer.displayBooks("price");
			sortedBooks = customer.filterBooks(sortedBooks,
					tfSearchBarcode.getText(),
					Float.valueOf(sdMaxListenLength.getValue()));
			String type;
			String info1;
			String info2;
			for(int i=0; i<sortedBooks.length;i++) {
				if(sortedBooks[i] instanceof Paperback) {
					type = "paperback";
					Paperback paperback = (Paperback)sortedBooks[i];
					info1 = Integer.toString(paperback.getNumberOfPages());
					info2 = paperback.getCondition().toString();
				}
				else if(sortedBooks[i] instanceof Ebook) {
					type = "ebook";
					Ebook ebook = (Ebook)sortedBooks[i];
					info1 = Integer.toString(ebook.getNumberOfPages());
					info2 = ebook.getFormat().toString();
				}
				else {
					type = "audiobook";
					AudioBook audioBook = (AudioBook)sortedBooks[i];
					info1 = Float.toString(audioBook.getListeningLength());
					info2 = audioBook.getFormat().toString();
				}
				String inStock = "Buy";
				if(sortedBooks[i].getQuantityInStock() == 0) {
					inStock = "";
				}
				//Adds row to table
				Object[] rowData = new Object[]{sortedBooks[i].getBarcode(),
						type,sortedBooks[i].getTitle(),
						sortedBooks[i].getLanguage(),sortedBooks[i].getGenre(),
						sortedBooks[i].getReleaseDate().format(
								DateTimeFormatter.ofPattern("dd-MM-yyyy")),
						sortedBooks[i].getQuantityInStock(),
						sortedBooks[i].getRetailPrice(),info1,info2,inStock};
				dtbBuyTable.addRow(rowData);
			}
		}
	}
	/*
	 * Create the frame.
	 */
	/**
	 * 
	 * */
	public MainFrame(UserControl userObj) {
		//Sets the connected user
		user = userObj;
		
		//Creates main frame
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 662, 495);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		//Tabbed pane
		tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(10, 35, 630, 414);
		contentPane.add(tabbedPane);
		/*
		 * Defines all tabbed panes
		 */
		
		pnSearch = new JPanel();
		pnSearch.setLayout(null);
		
		pnBuy = new JPanel();
		pnBuy.setLayout(null);
		
		pnBasket = new JPanel();
		pnBasket.setLayout(null);
		
		pnAdd = new JPanel();
		pnAdd.setLayout(null);
		if(user instanceof AdminControl) {
			tabbedPane.addTab("Search Books", null, pnSearch, null);
			tabbedPane.addTab("Add books", null, pnAdd, null);
		}
		else if(user instanceof CustomerControl) {
			tabbedPane.addTab("Buy Books", null, pnBuy, null);
			tabbedPane.addTab("Basket", null, pnBasket, null);
		}
		
		/*
		 * This is the section of code for admin search
		 */
		
		//Scroll pane for books
		spAdminScroll = new JScrollPane();
		spAdminScroll.setBounds(10, 46, 605, 329);
		pnSearch.add(spAdminScroll);
		
		//Table to display books for admin
		tbAdminTable = new JTable();
		tbAdminTable.setFocusable(false);
		tbAdminTable.setRowSelectionAllowed(false);
		spAdminScroll.setViewportView(tbAdminTable);
		//Adds event listener for clicking table
		tbAdminTable.addMouseListener(new java.awt.event.MouseAdapter() {
		    @Override
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		    	/*This function runs when table is click, it expands the column
		    	 * clicked and sets the rest to default values, if clicked on 
		    	 * the expanded column it is shrank.*/
		        int col = tbAdminTable.columnAtPoint(evt.getPoint());
		        boolean change = false;
		        int currentWidth = tbAdminTable.getColumnModel().getColumn(col)
		        		.getPreferredWidth();
		        if(currentWidth != 300) {change = true;}
		        for(int i=0;i<=9;i++) {
		        	tbAdminTable.getColumnModel().getColumn(i)
		    		.setPreferredWidth(70);
		        }
				if(change) {
					tbAdminTable.getColumnModel().
						getColumn(col).setPreferredWidth(300);
				}
		    }
		});
		
		//Creates model for table
		dtbAdminTable = new DefaultTableModel(){
		    @Override
		    public boolean isCellEditable(int row, int column) {
		       //all cells false
		       return false;
		    }
		};
		
		dtbAdminTable.setColumnIdentifiers(new Object[] {"Barcode","Type",
				"Title","Language","Genre","Release Date","Stock",
				"Retail Price","No Pages/Listening Length(h)",
				"Condition/Format"});	
		tbAdminTable.setModel(dtbAdminTable);
		
		//Sets preferred widths for each column
		for(int i=0;i<=9;i++) {
        	tbAdminTable.getColumnModel().getColumn(i)
    		.setPreferredWidth(70);
        }
		
		//Permanent labels
		JLabel lblNewLabel_14 = new JLabel("Click colunm to expand");
		lblNewLabel_14.setBounds(10, 11, 223, 14);
		pnSearch.add(lblNewLabel_14);
		
		/*
		 * Buy section of code
		 */
		//Scroll pane for table 
		spBuyScroll = new JScrollPane();
		spBuyScroll.setBounds(10, 29, 605, 289);
		pnBuy.add(spBuyScroll);
		
		tbBuyTable = new JTable();
		tbBuyTable.setFocusable(false);
		tbBuyTable.setRowSelectionAllowed(true);
		spBuyScroll.setViewportView(tbBuyTable);
		//Adds event listener for clicking table
		tbBuyTable.addMouseListener(new java.awt.event.MouseAdapter() {
		    @Override
		    public void mouseClicked(java.awt.event.MouseEvent evt) {
		        int row = tbBuyTable.rowAtPoint(evt.getPoint());
		        int col = tbBuyTable.columnAtPoint(evt.getPoint());
		        if(col == 10 && row >= 0) {
		        	if(user instanceof CustomerControl) {
		        		try {
		        			CustomerControl customer = (CustomerControl)user;
		        			customer.addBook(sortedBooks[row]);
			        		updateCostCredit();
			        		displayBasket();
			        		tpBuyErrorTextPane.setText("");
		        		}
		        		catch(Exception e) {
		        			tpBuyErrorTextPane.setText(e.toString());
		        		}
		   
		        	}
		        }
		        else if(col <= 9){
		        	boolean change = false;
		        	if(tbBuyTable.getColumnModel().getColumn(col)
				    		.getPreferredWidth() != 300) {
		        		change = true;
		        	}
		        	for(int i=0;i<=10;i++) {
			        	tbBuyTable.getColumnModel().getColumn(i)
			    		.setPreferredWidth(70);
			        }
		        	if(change) {
		        		tbBuyTable.getColumnModel().getColumn(col)
			    		.setPreferredWidth(300);
		        	}
		        }
		    }
		});
		//Creates model for table
		dtbBuyTable = new DefaultTableModel(){
		    @Override
		    public boolean isCellEditable(int row, int column) {
		       //all cells false
		       return false;
		    }
		};
		
		dtbBuyTable.setColumnIdentifiers(new Object[] {"Barcode","Type",
				"Title","Language","Genre","Release Date","Stock",
				"Retail Price","No Pages/Listening Length(h)",
				"Condition/Format","Click to Buy"});
		tbBuyTable.setModel(dtbBuyTable);
		for(int i=0;i<=10;i++) {
        	tbBuyTable.getColumnModel().getColumn(i)
    		.setPreferredWidth(70);
        }
		
		//Entry field for searching barcode
		tfSearchBarcode = new JTextField();
		tfSearchBarcode.setBounds(80, 1, 96, 20);
		//Adds event listener for pressing a key
		tfSearchBarcode.addKeyListener(new KeyListener() {
			@Override
			public void keyTyped(KeyEvent e) {
			}

			@Override
			public void keyPressed(KeyEvent e) {
			}

			@Override
			public void keyReleased(KeyEvent e) {
				refreshBookDisplay();
			}
			
		});
		pnBuy.add(tfSearchBarcode);
		
		tfSearchBarcode.setColumns(10);
		lbMaxListenLen = new JLabel("0");
		lbMaxListenLen.setBounds(507, 4, 48, 14);
		pnBuy.add(lbMaxListenLen);
		
		sdMaxListenLength = new JSlider();
		int maxLength = 1;
		for(int i=0; i<user.bookControl.size();i++) {
			if(user.bookControl.get(i) instanceof AudioBook) {
				float tempFloat = ((AudioBook)user.bookControl.get(i)).
						getListeningLength();
				int tempLength = (int)Math.ceil(tempFloat);
				if(tempLength>maxLength) {
					maxLength = tempLength;		
				}
			}
		}
		sdMaxListenLength.setValue(maxLength);
		lbMaxListenLen.setText(Integer.toString(sdMaxListenLength.getValue()));
		sdMaxListenLength.setMaximum(maxLength);
		sdMaxListenLength.addChangeListener(new ChangeListener() {
			//Listener to update label displaying max listening length
			public void stateChanged(ChangeEvent event) {
				lbMaxListenLen.setText(Integer.toString(sdMaxListenLength.
						getValue()));
				refreshBookDisplay();
			}
		});
		sdMaxListenLength.setBounds(297, 4, 200, 15);
		pnBuy.add(sdMaxListenLength);
		
		spBuyErrorScroll = new JScrollPane();
		spBuyErrorScroll.setBounds(10, 318, 605, 42);
		pnBuy.add(spBuyErrorScroll);
		
		tpBuyErrorTextPane = new JTextPane();
		tpBuyErrorTextPane.setEditable(false);
		spBuyErrorScroll.setViewportView(tpBuyErrorTextPane);
		
		//Permanent labels
		JLabel lblNewLabel_13 = new JLabel("Max listening length:");
		lblNewLabel_13.setBounds(178, 4, 121, 14);
		pnBuy.add(lblNewLabel_13);
		
		JLabel lblNewLabel_15 = new JLabel("Click colunm to expand");
		lblNewLabel_15.setBounds(10, 361, 223, 14);
		pnBuy.add(lblNewLabel_15);
		
		JLabel lblNewLabel_12 = new JLabel("Barcode:");
		lblNewLabel_12.setBounds(10, 4, 60, 14);
		pnBuy.add(lblNewLabel_12);
		
		/*
		 * This is the section for all components for basket tab
		 */
		
		spBasketScroll = new JScrollPane();
		spBasketScroll.setBounds(10, 24, 455, 312);
		pnBasket.add(spBasketScroll);
		
		tbBasketTable = new JTable();
		tbBasketTable.setFocusable(false);
		tbBasketTable.setRowSelectionAllowed(false);
		dtbBasketTable = new DefaultTableModel(){
		    @Override
		    public boolean isCellEditable(int row, int column) {
		       //all cells not editable
		       return false;
		    }
		};
		
		dtbBasketTable.setColumnIdentifiers(
				new Object[] {"Barcode","Type","Title","Price","Number"}
		);	
		spBasketScroll.setViewportView(tbBasketTable);
		tbBasketTable.setModel(dtbBasketTable);
		
		lbCost = new JLabel("0.00");
		lbCost.setBounds(567, 53, 48, 14);
		pnBasket.add(lbCost);
		
		lbCredit = new JLabel("0.00");
		lbCredit.setBounds(567, 78, 48, 14);
		pnBasket.add(lbCredit);
		
		spBasketErrorScroll = new JScrollPane();
		spBasketErrorScroll.setBounds(10, 338, 455, 37);
		pnBasket.add(spBasketErrorScroll);
		
		tpBasketErrorTextPane = new JTextPane();
		tpBasketErrorTextPane.setEditable(false);
		spBasketErrorScroll.setViewportView(tpBasketErrorTextPane);
		
		btClearButton = new JButton("Clear Basket");
		btClearButton.setBounds(486, 128, 129, 23);
		btClearButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(user instanceof CustomerControl) {
					((CustomerControl)user).cancelBasket();
					updateCostCredit();
					displayBasket();
					
				}
			}
		});
		pnBasket.add(btClearButton);
		
		btnBuyButton = new JButton("Buy Basket");
		btnBuyButton.setBounds(486, 163, 129, 23);
		btnBuyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(user instanceof CustomerControl) {
					try {
						boolean processed = ((CustomerControl)user)
								.payBasket();
						if(processed) {
							updateCostCredit();
							displayBasket();
							refreshBookDisplay();
							tpBasketErrorTextPane.setText("");
						}
					}
					catch(Exception exc) {
						tpBasketErrorTextPane.setText(exc.toString());
					}
					
				}
			}
		});
		pnBasket.add(btnBuyButton);
		
		//Static labels
		JLabel lblNewLabel_9 = new JLabel("Basket:");
		lblNewLabel_9.setBounds(10, 11, 48, 14);
		pnBasket.add(lblNewLabel_9);
		
		JLabel lblNewLabel_10 = new JLabel("Basket Cost:");
		lblNewLabel_10.setBounds(475, 53, 82, 14);
		pnBasket.add(lblNewLabel_10);
		
		JLabel lblNewLabel_11 = new JLabel("Credit:");
		lblNewLabel_11.setBounds(475, 78, 82, 14);
		pnBasket.add(lblNewLabel_11);
		
		/*
		 * Section for add books tab
		 */
		
		//These fields are used to get the data from user about books
		tfBarcode = new JTextField();
		tfBarcode.setBounds(165, 8, 96, 20);
		pnAdd.add(tfBarcode);
		tfBarcode.setColumns(10);
		
		tfTitle = new JTextField();
		tfTitle.setBounds(165, 39, 96, 20);
		pnAdd.add(tfTitle);
		tfTitle.setColumns(10);
		
		cbLanguage = new JComboBox(Language.values());
		cbLanguage.setBounds(165, 70, 96, 22);
		pnAdd.add(cbLanguage);
		
		cbGenre = new JComboBox(Genre.values());
		cbGenre.setBounds(165, 103, 96, 22);
		pnAdd.add(cbGenre);
		
		tfReleaseDate = new JTextField();
		tfReleaseDate.setBounds(165, 136, 96, 20);
		pnAdd.add(tfReleaseDate);
		tfReleaseDate.setColumns(10);
		
		tfQunatityInStock = new JTextField();
		tfQunatityInStock.setBounds(165, 167, 96, 20);
		pnAdd.add(tfQunatityInStock);
		tfQunatityInStock.setColumns(10);
		
		tfRetailPrice = new JTextField();
		tfRetailPrice.setBounds(165, 201, 96, 20);
		pnAdd.add(tfRetailPrice);
		tfRetailPrice.setColumns(10);
		
		cbType = new JComboBox();
		cbType.addItem("Paperback");
		cbType.addItem("Ebook");
		cbType.addItem("AudioBook");
		cbType.setBounds(356, 7, 96, 22);
		//When this combo box changes the entry fields change as well
		cbType.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
            	refreshOptional();
            }
        });
		pnAdd.add(cbType);
		
		lbPBCondition = new JLabel("Condition:");
		lbPBCondition.setBounds(366, 42, 89, 14);
		pnAdd.add(lbPBCondition);
		
		cbPBCondition = new JComboBox(Condition.values());
		cbPBCondition.setBounds(475, 38, 96, 22);
		pnAdd.add(cbPBCondition);
		
		lbPBNumberOfPages = new JLabel("Number of Pages:");
		lbPBNumberOfPages.setBounds(356, 74, 107, 14);
		pnAdd.add(lbPBNumberOfPages);
		
		tfPBNumberOfPages = new JTextField();
		tfPBNumberOfPages.setText("");
		tfPBNumberOfPages.setBounds(475, 71, 96, 20);
		pnAdd.add(tfPBNumberOfPages);
		tfPBNumberOfPages.setColumns(10);
		
		lbEBFormat = new JLabel("Format:");
		lbEBFormat.setBounds(366, 42, 89, 14);
		pnAdd.add(lbEBFormat);
		
		tfEBNumberOfPages = new JTextField();
		tfEBNumberOfPages.setBounds(475, 71, 96, 20);
		pnAdd.add(tfEBNumberOfPages);
		tfEBNumberOfPages.setColumns(10);
		
		lbEBNumberOfPages = new JLabel("Number of Pages:");
		lbEBNumberOfPages.setBounds(356, 74, 107, 14);
		pnAdd.add(lbEBNumberOfPages);
		
		lbABFormat = new JLabel("Format:");
		lbABFormat.setBounds(366, 42, 89, 14);
		pnAdd.add(lbABFormat);
		
		cbEBFormat = new JComboBox(EbookFormat.values());
		cbEBFormat.setBounds(475, 38, 96, 22);
		pnAdd.add(cbEBFormat);
		
		cbABFormat = new JComboBox(AudioBookFormat.values());
		cbABFormat.setBounds(475, 38, 96, 22);
		pnAdd.add(cbABFormat);
		
		tfABListeningLength = new JTextField();
		tfABListeningLength.setBounds(475, 71, 96, 20);
		pnAdd.add(tfABListeningLength);
		tfABListeningLength.setColumns(10);
		
		lbABListeningLength = new JLabel("Listeing Length (hour):");
		lbABListeningLength.setBounds(330, 74, 133, 14);
		pnAdd.add(lbABListeningLength);
		
		//This button is used to add a book using data from other components
		btnAddBook = new JButton("Submit");
		btnAddBook.setBounds(363, 263, 89, 23);
		btnAddBook.addActionListener(new ActionListener() {
			//Function runs when add button is clicked
			public void actionPerformed(ActionEvent e) {
				/*
				 * We know that user must be admin as option to add book isn't 
				 * available if not admin so no need to check
				 */
				AdminControl admin = ((AdminControl)user);
				try {
					if("Paperback".equals(cbType.getSelectedItem().toString())) {
						//Tries to add paperback book
						admin.addPaperback(tfBarcode.getText(), 
								tfTitle.getText(),
								cbLanguage.getSelectedItem().toString(), 
								cbGenre.getSelectedItem().toString(), 
								tfReleaseDate.getText(),
								tfQunatityInStock.getText(), 
								tfRetailPrice.getText(), 
								tfPBNumberOfPages.getText(), 
								cbPBCondition.getSelectedItem().toString());
						removeAddInfo();
					}
					else if("Ebook".equals(cbType.getSelectedItem().toString())) {
						//Tries to add ebook
						admin.addEbook(tfBarcode.getText(), tfTitle.getText(), 
								cbLanguage.getSelectedItem().toString(), 
								cbGenre.getSelectedItem().toString(), 
								tfReleaseDate.getText(),
								tfQunatityInStock.getText(), 
								tfRetailPrice.getText(), 
								tfEBNumberOfPages.getText(), 
								cbEBFormat.getSelectedItem().toString());
						removeAddInfo();
						
					}
						
					else {
						//Tries to add audiobook
						admin.addAudioBook(tfBarcode.getText(), 
								tfTitle.getText(), 
								cbLanguage.getSelectedItem().toString(), 
								cbGenre.getSelectedItem().toString(), 
								tfReleaseDate.getText(),
								tfQunatityInStock.getText(), 
								tfRetailPrice.getText(), 
								tfABListeningLength.getText(), 
								cbABFormat.getSelectedItem().toString());
						removeAddInfo();
						
					}
					tpAddErrorTextPane.setText("");
				}
				catch(Exception exc) {
					tpAddErrorTextPane.setText(exc.toString());
				}
			refreshBookDisplay();
			}
		});
		pnAdd.add(btnAddBook);
		
		spAddErrorScroll = new JScrollPane();
		spAddErrorScroll.setBounds(10, 266, 348, 109);
		pnAdd.add(spAddErrorScroll);
		
		tpAddErrorTextPane = new JTextPane();
		tpAddErrorTextPane.setEditable(false);
		spAddErrorScroll.setViewportView(tpAddErrorTextPane);
		
		//Static labels
		JLabel lblNewLabel = new JLabel("Barcode (8-numbers):");
		lblNewLabel.setBounds(10, 11, 131, 14);
		pnAdd.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Title:");
		lblNewLabel_1.setBounds(10, 45, 107, 14);
		pnAdd.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Language:");
		lblNewLabel_2.setBounds(10, 76, 107, 14);
		pnAdd.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Genre");
		lblNewLabel_3.setBounds(10, 109, 107, 14);
		pnAdd.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Release Date:");
		lblNewLabel_4.setBounds(10, 142, 107, 14);
		pnAdd.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("Quantity in Stock:");
		lblNewLabel_5.setBounds(10, 173, 107, 14);
		pnAdd.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Retial Price (£):");
		lblNewLabel_6.setBounds(10, 207, 107, 14);
		pnAdd.add(lblNewLabel_6);
		
		JLabel lblNewLabel_7 = new JLabel("Type:");
		lblNewLabel_7.setBounds(292, 11, 48, 14);
		pnAdd.add(lblNewLabel_7);
		
		JLabel lblNewLabel_8 = new JLabel("(DD-MM-YYYY)");
		lblNewLabel_8.setBounds(264, 139, 89, 14);
		pnAdd.add(lblNewLabel_8);
		
		/*
		 * This section constant for all tabs
		 */
		
		btnLogout = new JButton("Logout");
		btnLogout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				StartFrame frame;
				frame = new StartFrame();
				frame.setVisible(true);
				dispose();
			}
		});
		
		btnLogout.setBounds(551, 11, 89, 23);
		contentPane.add(btnLogout);
		refreshOptional();
		refreshBookDisplay();
		updateCostCredit();
	}
}
