package Frontend.dashboard;

import Backend.DBConnection;
import Backend.RouteOptimizer;
import Backend.GraphData;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import java.util.List;


public class DeliveryPerson extends JFrame implements ActionListener
{
    JPanel left, right;
    private final String userEmail;
    String name;
    JLabel l1,l2,l3,l4,l5,l6,l7;
    JTextField t1,t2;
    JComboBox<String> c1;
    JTextArea ta1,ta2;
    JScrollPane sp1;
    JButton b1,b2;

    public void fetchUserDetails()
    {
        try
        {
            Connection conn= DBConnection.getConnection();
            String query = "SELECT name FROM user WHERE email = ?";
            PreparedStatement ps= conn.prepareStatement(query);
            ps.setString(1,userEmail);

            ResultSet rs = ps.executeQuery();
            if(rs.next())
            {
                name = rs.getString("name");
            }
        }
        catch (Exception e)
        {
            System.out.println("Login Failed: "+e.getMessage());
        }
    }

    public DeliveryPerson(String email)
    {
        //Fetching user email
        this.userEmail=email;
        fetchUserDetails();

        setTitle("Delivery Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Maximize the window
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true); // Important: show frame first to get dimensions

        // Get screen width and height
        int width = getWidth();
        int height = getHeight();

        // Calculate 30% and 70%
        int leftWidth = (int) (width * 0.3);
        int rightWidth = width - leftWidth;

        // Left panel (30%)
        left = new JPanel();
        left.setBounds(0, 0, leftWidth, height);
        left.setLayout(null);
        left.setBackground(new Color(94, 64, 160));
        add(left);

        //Welcome user Label
        l1=new JLabel("WELCOME ");
        l1.setFont(new Font("Times New Roman",Font.BOLD,30));
        l1.setBounds(30,30,leftWidth-60,40);
        l1.setForeground(Color.WHITE);
        left.add(l1);

        //name label
        l2=new JLabel("   "+name.toUpperCase()+" !");
        l2.setFont(new Font("Times New Roman",Font.BOLD,30));
        l2.setBounds(45,75,leftWidth-60,40);
        l2.setForeground(Color.WHITE);
        left.add(l2);


        // Right panel (70%)
        right = new JPanel();
        right.setBounds(leftWidth, 0, rightWidth, height);
        right.setLayout(null);
        right.setBackground(new Color(239, 236, 236));
        add(right);

        //!Starting Locations Label
        l3= new JLabel("Starting Location: ");
        l3.setBounds(50,70,200,40);
        l3.setFont(new Font("Arial", Font.BOLD, 20));
        right.add(l3);

        //TextField for starting Location(Clement Town)
        t1=new JTextField();
        t1.setBounds(250,75,150,30);
        t1.setText("Clement Town");
        t1.setFont(new Font("Arial", Font.BOLD, 14));
        t1.setEditable(false);
        t1.setBackground(Color.LIGHT_GRAY);
        t1.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        right.add(t1);

        //Add Locations Label
        l4= new JLabel("Add Locations: ");
        l4.setBounds(50,140,200,40);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        right.add(l4);

        //ComboBox for Adding Locations - Locations come from Database
        List<String> locations = GraphData.getAllLocationsFromDB();
        c1 = new JComboBox<>();
        c1.addItem("----- Select Locations -----");

        for(String loc : locations)
        {
            c1.addItem(loc);
        }
        c1.setBackground(Color.WHITE);
        c1.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        c1.setForeground(Color.BLACK);
        c1.setFont(new Font("Arial",Font.BOLD,12));
        c1.setBounds(250,140,170,30);
        c1.addActionListener(this);
        right.add(c1);

        //Selected Locations Label
        l5= new JLabel("Selected Location: ");
        l5.setBounds(50,210,200,40);
        l5.setFont(new Font("Arial", Font.BOLD, 20));
        right.add(l5);

        //TextArea for selected Items
        ta1=new JTextArea();
        //ta1.setEditable(false);
        ta1.setBounds(250,210,200,100);
        ta1.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        ta1.setLineWrap(true);
        ta1.setWrapStyleWord(true);
        ta1.setFont(new Font("Arial", Font.PLAIN, 14));
        right.add(ta1);

        //Making ta1 Scrollable
        sp1=new JScrollPane(ta1);
        sp1.setBounds(250,210,200,100);
        // ScrollBar Appears only When Needed
        sp1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        sp1.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        right.add(sp1);

        //Button b1 for getting Shortest path
        b1=new JButton("Generate Shortest Path");
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(94, 64, 160));
        b1.setBounds(250,320,200,40);
        b1.setFont(new Font("Arial", Font.PLAIN,16));
        b1.setFocusPainted(false);
        b1.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        b1.addActionListener(this);
        right.add(b1);

        //Button b2 as Clear button for textArea
        b2 = new JButton("Clear");
        b2.setBounds(470,210,80,30);
        b2.setBackground(Color.RED);
        b2.setForeground(Color.WHITE);
        b2.setFont(new Font("Arial", Font.PLAIN, 14 ));
        b2.setFocusPainted(false);
        b2.addActionListener(this);
        right.add(b2);

        //Shortest Path Label
        l6=new JLabel("Shortest Path: ");
        l6.setBounds(50,380,200,40);
        l6.setFont(new Font("Arial", Font.BOLD, 20));
        right.add(l6);

        //TextArea for Shortest Path
        ta2=new JTextArea();
        ta2.setEditable(false);
        ta2.setBounds(250,380,300,100);
        ta2.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        ta2.setLineWrap(true);
        ta2.setWrapStyleWord(true);
        ta2.setFont(new Font("Arial", Font.PLAIN, 14));
        right.add(ta2);

        //Total Distance Label
        l7 = new JLabel("Total Distance");
        l7.setBounds(50,500,200,40);
        l7.setFont(new Font("Arial", Font.BOLD, 20));
        right.add(l7);

        //t2 as Tea=xtField for total distance
        t2 = new JTextField();
        t2.setBounds(250,500,150,30);
        t2.setEditable(false);
        t2.setFont(new Font("Arial", Font.BOLD, 14));
        t2.setBackground(Color.LIGHT_GRAY);
        t2.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        right.add(t2);
    }

    public void actionPerformed(ActionEvent ae)
    {
        Object source = ae.getSource();
        //Actions for selecting items from ComboBox into TextArea
        if(source == c1)
        {
            String s = (String)c1.getSelectedItem();
            if(!s.equals("----- Select Locations -----") && !ta1.getText().contains(s + "\n")) //For remove duplicacy of locations selected in text area
            {
                ta1.append(s + "\n");
            }

        }
        else if (source == b2)
        {
               ta1.setText("");
        }
        else if(source == b1)
        {
            String start = t1.getText();
            String[] lines = ta1.getText().split("\n");
            List<String> stops = new ArrayList<>();

            for(String line : lines)
            {
                if(!line.trim().isEmpty())
                {
                    stops.add(line.trim());
                }
            }
            List<String> route = RouteOptimizer.getOptimizedRoute(start,stops);
            int distance = RouteOptimizer.getPathDistance(route);
            ta2.setText(String.join(" -> ",route));
            t2.setText(distance + " Km ");
        }
    }

//    public static void main(String[] args)
//    {
//        new DeliveryPerson("gyan@gmail.com");
//    }
}