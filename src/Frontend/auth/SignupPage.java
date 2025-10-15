package Frontend.auth;


import Backend.UserDAO;
import Backend.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupPage extends JFrame implements ActionListener
{

    JPanel signup;
    BackgroundPanel full;
    JLabel l1,l2,l3,l4,l5,l6;
//    JLabel emailErr, nameErr, passErr;
    JTextField t1,t2;
    JButton b1,b2;
    JPasswordField p1;

    public SignupPage()
    {
        full=new BackgroundPanel("src/Background_Final.png");
        full.setLayout(null);

        //SignUp panel
        signup = new JPanel();
        signup.setBounds(575,120,400,550);
        signup.setBackground(new Color(37, 54, 82, 190));
        signup.setLayout(null);

        // Fonts
        Font flabel = new Font("Times New Roman", Font.BOLD, 22);
        Font fsub = new Font("Arial", Font.PLAIN, 14);

        //Defining all Components to the signup page
        l1 = new JLabel("Welcome New User!");
        l1.setFont(new Font("Monotype Corsiva", Font.BOLD, 40));
        l1.setForeground(Color.white);
        l1.setBounds(40,50,320,60);

        //Username
        l2=new JLabel("Username ");
        l2.setFont(flabel);
        l2.setForeground(Color.WHITE);
        l2.setBounds(50,140,200,40);

        //(as email)

        l3=new JLabel("(as E-mail)");
        l3.setFont(new Font("Times New Roman", Font.PLAIN,16));
        l3.setForeground(Color.WHITE);
        l3.setBounds(158,140,100,40);

        // email textfield
        t1=new JTextField(40);
        t1.setBounds(50,175,300,30);
        t1.setBorder(null);

        //Name
        l4=new JLabel("Name");
        l4.setFont(flabel);
        l4.setForeground(Color.WHITE);
        l4.setBounds(50,210,100,40);

        //textfield for name
        t2=new JTextField(40);
        t2.setBounds(50,245,300,30);
        t2.setBorder(null);

        //Password
        l5=new JLabel("Password");
        l5.setFont(flabel);
        l5.setForeground(Color.WHITE);
        l5.setBounds(50,280,100,40);

        //textfield for password
        p1=new JPasswordField();
        p1.setBounds(50,315,300,30);
        p1.setBorder(null);

        //Signup Button
        b1=new JButton("SignUp");
        b1.setFont(flabel);
        b1.setBorder(null);
        b1.setFocusPainted(false);
        b1.setForeground(Color.white);
        b1.setBackground(new Color(250,4,227));
        b1.setBounds(50,380,300,40);

        //already having account
        l6 = new JLabel("Already have an account? ");
        l6.setFont(fsub);
        l6.setForeground(Color.white);
        l6.setBounds(50,430,200,27);

        //login button
        b2=new JButton("Login");
        b2.setFont(fsub);
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(250,4,227));
        b2.setBorder(null);
        b2.setFocusPainted(false);
        b2.setBounds(230,435,120,25);

        //Adding all component
        signup.add(l1);signup.add(l2);signup.add(l3);signup.add(t1);signup.add(l4);
        signup.add(t2);signup.add(l5);signup.add(p1);signup.add(b1);signup.add(l6);
        signup.add(b2);
        b1.addActionListener(this);
        b2.addActionListener(this);
        full.add(signup);
        add(full);

        setExtendedState(MAXIMIZED_BOTH);
        setTitle("SignUp Page");
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == b1)
        {
            //Get Data for signup TextFields
            String email = t1.getText();
            String name = t2.getText();
            String pass = String.valueOf(p1.getPassword()).trim();

//            boolean isValid = true;
//            //Email Validation
//            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
//            {
//                JOptionPane.showMessageDialog(this,"Invalid email format");
//                isValid = false;
//            }
//
//            // Name Validation
//            if (!name.matches("^[A-Za-z ]+$"))
//            {
//                JOptionPane.showMessageDialog(this,"Name must contain only letters");
//                isValid = false;
//            }
//
//            // Password Validation
//            if (pass.length() < 6)
//            {
//                JOptionPane.showMessageDialog(this,"Password must be at least 6 characters");
//                isValid = false;
//            }
//
//            //
//            if(isValid)
            {
                //Initialize  user.java Constructor to pass data and store in new User.java class variable
                User u = new User(email, name, pass);

                //Redirect to UserDAO to insert data in DataBase
                if (UserDAO.registerUser(u))
                {
                    //if data successful inserted in database show this Dialog box
                    JOptionPane.showMessageDialog(this, "Sign Up Successful");
                    setVisible(false);// for Signup page
                    new LoginPage();
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Sigh Up Failed. Please Try again !");
                }
            }
        }
        else if (ae.getSource() == b2)
        {
            setVisible(false);
            new LoginPage();
        }
    }

    public static void main(String [] args)
    {
        new SignupPage();
    }
}



