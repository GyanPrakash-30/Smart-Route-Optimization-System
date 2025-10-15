package Frontend.auth;

import Frontend.dashboard.AdminPage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Backend.UserDAO;
import Frontend.dashboard.DeliveryPerson;

public class LoginPage extends JFrame implements ActionListener
{
    JPanel login;
    BackgroundPanel full;
    JLabel l1,l2,l3,l4;
    JTextField t1;
    JButton b1,b2;
    JPasswordField p1;

    public LoginPage()
    {
        full=new BackgroundPanel("src/Background_Final.png");
        full.setLayout(null);

        //Login panel
        login = new JPanel();
        login.setBounds(575,120,400,550);
        login.setBackground(new Color(37, 54, 82, 190));
        login.setBorder(null);
        login.setLayout(null);

        // Fonts
        Font flabel = new Font("Times New Roman", Font.BOLD, 22);
        Font fsub = new Font("Arial", Font.PLAIN, 14);

        //Adding label,textfield,combo in signup panel
        //Welcome Back
        l1 = new JLabel("Welcome Back!");
        l1.setFont(new Font("Monotype Corsiva", Font.BOLD, 46));
        l1.setForeground(Color.white);
        l1.setBounds(50,75,300,60);

        //Username
        l2 = new JLabel("Username");
        l2.setFont(flabel);
        l2.setForeground(Color.white);
        l2.setBounds(50,165,120,30);

        t1 = new JTextField(30);
        t1.setFont(fsub);
        t1.setBorder(null);
        t1.setBounds(50,195,295,25);

        //Password
        l3 = new JLabel("Password");
        l3.setFont(flabel);
        l3.setForeground(Color.white);
        l3.setBounds(50,260,120,30);

        p1 = new JPasswordField(30);
        p1.setBorder(null);
        p1.setBounds(50,290,295,25);


        //Login button
        b1 = new JButton("Login");
        b1.setFont(flabel);
        b1.setBorder(null);
        b1.setForeground(Color.white);
        b1.setFocusPainted(false);
        b1.setBackground(new Color(250,4,227));
        b1.setBounds(50,360,295,40);

        //Signup
        l4 = new JLabel("Don't have an account? ");
        l4.setFont(fsub);
        l4.setForeground(Color.white);
        l4.setBounds(50,420,200,25);

        b2 = new JButton("Sign Up");
        b2.setFont(fsub);
        b2.setBackground(new Color(250,4,227));
        b2.setForeground(Color.white);
        b2.setBorder(null);
        b2.setFocusPainted(false);
        b2.setBounds(220,420,125,25);

        //Adding all component
        login.add(l1);login.add(l2);
        login.add(t1);
        login.add(l3);login.add(p1);
        login.add(b1);login.add(l4);login.add(b2);
        b1.addActionListener(this);
        b2.addActionListener(this);
        full.add(login);
        add(full);

        setTitle("Login Page");
        setExtendedState(MAXIMIZED_BOTH);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
       if(ae.getSource() == b1)
       {
           //Fetch values of Login Email and Password
           String email = t1.getText();
           String pass = String.valueOf(p1.getPassword());

           //Validate values From DataBase to Login
           if(UserDAO.validateLogin(email,pass))
           {
               //If Exits,Open Delivery Page
               JOptionPane.showMessageDialog(this,"Login Successful.");
               setVisible(false);
               new DeliveryPerson(email);
           }
           else
           {
               //Invalid Username and Password
               JOptionPane.showMessageDialog(this,"Invalid Credentials. Please try again!");
           }
       }
        else if (ae.getSource()==b2){
            setVisible(false);
            new SignupPage();
        }

        else if((t1.getText().equals("admin123@gmail.com")) && (String.valueOf(p1.getPassword()).equals("Admin123")))
        {
            setVisible(false);
            new AdminPage();
        }
        else
        {
            setVisible(true);
        }
    }

    public static void main(String[] args)
    {

        new LoginPage();
    }

}

class BackgroundPanel extends JPanel
{
    Image img;
    BackgroundPanel(String path)
    {
        img = new ImageIcon(path).getImage();
    }

    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        g.drawImage(img,0,0,getWidth(),getHeight(),this);
    }
}
