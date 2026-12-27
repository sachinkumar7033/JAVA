/*import javax.swing.*;

public class prac {

    public static void main(String[] args) {

        JFrame frame = new JFrame("My First GUI");

        frame.setSize(400, 300);

        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}



import java.awt.*;
import javax.swing.*;

public class prac {

    public static void main(String[] args) {

        JFrame frame = new JFrame("LOGIN PAGE");

        JPanel panel = new JPanel();

        JLabel label = new JLabel("Username:");

        JTextField username = new JTextField(15);

        JLabel pass = new JLabel("Password:");

        JPasswordField password = new JPasswordField(15);

        JCheckBox remember = new JCheckBox("Remember Me");

        JButton login = new JButton("Login");
login.setBorder(
    BorderFactory.createEtchedBorder()
);

panel.setBackground(Color.YELLOW);

        panel.add(label);
        panel.add(username);
        panel.add(pass);
        panel.add(password);
        panel.add(remember);
        panel.add(login);

        frame.add(panel);

        frame.setSize(300, 250);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}
 

*/

import javax.swing.*;
public class prac{
public static void main(String[] args){
String name=jOptionpane.showInputDialog("enter your name bro..");
if (name !=null &&!name.trim().isEmpty()){
JOptionpane.showMessageDialog(null,"welcome "+name);
  } else {

            JOptionPane.showMessageDialog(
                null,
                "Please enter your name!"
            );
        }
    }
}



























