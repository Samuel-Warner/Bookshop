import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextPane;
import javax.swing.JLabel;
/**
 * 
 * */
public class StartFrame extends JFrame {
	//Global variables for companents
	private JPanel contentPane;
	private JButton btnSubmit;
	private JTextPane tpErrorPane;
	private JComboBox<String> cbUsers;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				StartFrame frame = new StartFrame();
				frame.setVisible(true);
			}
		});
	}
	

	/**
	 * Create the frame. This frame is used to get the user of the programme
	 */
	public StartFrame(){
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		//Creates button to confirm user
		btnSubmit = new JButton("Submit");
		
		//Creates listener for clicking
		btnSubmit.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				/*This function tries open get user from combobox and tries to
				 * create UserConrol with it and create a MainFrame for rest of
				 * programme
				 */
				try {
					UserControl userObj = 
							UserControl.findAccount((String)cbUsers.
							getSelectedItem());
					MainFrame mainFrm = new MainFrame(userObj);
					mainFrm.setVisible(true);
					dispose();
				} catch (Exception e1) {
					tpErrorPane.setText(e1.toString());
				}
			}
		});
		btnSubmit.setBounds(295, 77, 89, 23);
		contentPane.add(btnSubmit);
		//Creates a ComboBox used to get which user is logging on
		cbUsers = new JComboBox<String>();
		cbUsers.setBounds(162, 77, 89, 22);
		try {
			String users[] = UserControl.getUserNames();
			for(int i=0; i<users.length;i++) {
				cbUsers.addItem(users[i]);
			}
		}
		catch(Exception e){
			tpErrorPane.setText(e.toString());
		}
		contentPane.add(cbUsers);
		
		tpErrorPane = new JTextPane();
		tpErrorPane.setEditable(false);
		tpErrorPane.setBounds(10, 121, 418, 133);
		contentPane.add(tpErrorPane);
		
		JLabel lblNewLabel = new JLabel("Select user name the press select");
		lblNewLabel.setBounds(10, 11, 418, 34);
		contentPane.add(lblNewLabel);
	}
}
