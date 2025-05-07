package Frontend;
import Frontend.auth.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener
{
    JLabel l1,l2,l3;
    JButton b1,b2;

    Main()
    {
        // Load the background image
        ImageIcon i = new ImageIcon("C:\\Users\\gyan6\\OneDrive\\Desktop\\SmartRouteOptimizationSystem\\src\\Background_Main_1.png");
        l1 = new JLabel(i);
        l1.setLayout(null);// So we can place components inside
        l1.setBounds(0,0,getWidth(),getHeight());

        //Smart route heading
        l2=new JLabel("Smart Route Optimization ");
        l2.setFont(new Font("Monotype Corsiva",Font.BOLD,100));
        l2.setForeground(Color.WHITE);
        l2.setBounds(100,50,1500,100);

        //for e-commerce heading
        l3=new JLabel("For E-commerce Deliveries ");
        l3.setFont(new Font("Monotype Corsiva",Font.BOLD,100));
        l3.setForeground(Color.WHITE);
        l3.setBounds(150,150,1500,100);

        //Button 1 login
        b1=new JButton("Login");
        b1.setBorder(null);
        b1.setBackground(new Color(131, 99, 204));
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Segoe Print",Font.BOLD,22));
        b1.setBounds(950,500,250,45);
        b1.setFocusPainted(false);

        //SignUp Button
        b2=new JButton("Sign Up");
        b2.setBorder(null);
        b2.setBackground(new Color(131, 99, 204));
        b2.setForeground(Color.WHITE);
        b2.setFont(new Font("Segoe Print",Font.BOLD,22));
        b2.setBounds(1220,500,250,45);
        b2.setFocusPainted(false);



        l1.add(b1);l1.add(l2);l1.add(l3);l1.add(b2);
        add(l1);
        b1.addActionListener(this);
        b2.addActionListener(this);
        setLayout(null);
        setContentPane(l1);
        setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setLocationRelativeTo(null);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==b1)
        {
            new LoginPage();
            setVisible(false);
        }
        else if(ae.getSource()==b2)
        {
            new SignupPage();
            setVisible(false);
        }
    }
    public static void main(String[] args)
    {
        new Main();
    }

}
