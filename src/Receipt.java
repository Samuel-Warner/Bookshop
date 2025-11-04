import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.Font;
/**
 * 
 * */
public class Receipt extends JFrame {
	//Global functions
	private JPanel contentPane;
	/**
	 * Create the frame.
	 */
	private String reciptText;
	
	private JTextPane tpText;
	private JButton btCloseButton;
	
	/**
	 * 
	 * */
	public Receipt(String reciptText) {
		//Gets text to display
		this.reciptText = reciptText;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 303, 474);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		//Button to close receipt
		btCloseButton = new JButton("Close");
		btCloseButton.setBounds(192, 409, 89, 23);
		btCloseButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		contentPane.add(btCloseButton);
		
		//Text pane to display receipt
		tpText = new JTextPane();
		tpText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		tpText.setEditable(false);
		tpText.setText(this.reciptText);
		tpText.setBounds(10, 11, 271, 387);
		contentPane.add(tpText);
	}
}
