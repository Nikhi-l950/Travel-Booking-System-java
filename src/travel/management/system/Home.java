package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Home extends JFrame {

    String username;

    public static void main(String[] args) {
        new Home("").setVisible(true);
    }

    public Home(String username) {
        super("Travel and Tourism Management System");
        this.username = username;
        setLayout(null);

        
        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("travel/management/system/icons/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550, 800, Image.SCALE_SMOOTH);
        JLabel bg = new JLabel(new ImageIcon(i2));
        bg.setBounds(0, 0, 1550, 800);
        add(bg);

       
        JPanel overlay = new JPanel();
        overlay.setBackground(new Color(0, 0, 0, 130));
        overlay.setBounds(0, 0, 1550, 800);
        overlay.setLayout(null);
        bg.add(overlay);

       
        JLabel title = new JLabel("Nikhil Travel & Tourism");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 56));
        title.setBounds(420, 120, 900, 70);
        overlay.add(title);

        JLabel subtitle = new JLabel("Explore • Discover • Book Your Dream Journey");
        subtitle.setForeground(new Color(255, 215, 0));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        subtitle.setBounds(430, 190, 900, 40);
        overlay.add(subtitle);

       
        JButton btn1 = new JButton("Explore Packages");
        JButton btn2 = new JButton("Book Now");

        styleButton(btn1);
        styleButton(btn2);

        btn1.setBounds(500, 260, 220, 45);
        btn2.setBounds(750, 260, 180, 45);

        overlay.add(btn1);
        overlay.add(btn2);

       
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(15, 23, 42));
        menuBar.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        setJMenuBar(menuBar);

        Font menuFont = new Font("Segoe UI", Font.BOLD, 16);
        Font itemFont = new Font("Segoe UI", Font.PLAIN, 15);

        
        JMenu m1 = new JMenu("CUSTOMER");
        m1.setForeground(Color.WHITE);
        m1.setFont(menuFont);
        menuBar.add(m1);

        JMenuItem mi1 = new JMenuItem("Add Customer");
        JMenuItem mi2 = new JMenuItem("Update Customer");
        JMenuItem mi3 = new JMenuItem("View Customers");
        JMenuItem mi4 = new JMenuItem("Delete Customer");

        styleItem(mi1, itemFont);
        styleItem(mi2, itemFont);
        styleItem(mi3, itemFont);
        styleItem(mi4, itemFont);

        m1.add(mi1);
        m1.add(mi2);
        m1.add(mi3);
        m1.add(mi4);

        mi1.addActionListener(ae -> new AddCustomer(username).setVisible(true));
        mi2.addActionListener(ae -> new UpdateCustomer(username).setVisible(true));
        mi3.addActionListener(ae -> new ViewCustomers().setVisible(true));
        
        JMenu m2 = new JMenu("PACKAGES");
        m2.setForeground(new Color(56, 189, 248));
        m2.setFont(menuFont);
        menuBar.add(m2);

        JMenuItem mi6 = new JMenuItem("Check Packages");
        JMenuItem mi7 = new JMenuItem("Book Package");
        JMenuItem mi5 = new JMenuItem("View Package");

        styleItem(mi6, itemFont);
        styleItem(mi7, itemFont);
        styleItem(mi5, itemFont);

        m2.add(mi6);
        m2.add(mi7);
        m2.add(mi5);

        mi6.addActionListener(ae -> new CheckPackage().setVisible(true));
        mi7.addActionListener(ae -> new BookPackage(username).setVisible(true));
        mi5.addActionListener(ae -> new ViewPackage(username).setVisible(true));

        
        JMenu m3 = new JMenu("HOTELS");
        m3.setForeground(new Color(34, 197, 94));
        m3.setFont(menuFont);
        menuBar.add(m3);

        JMenuItem mi8 = new JMenuItem("Book Hotel");
        JMenuItem mi9 = new JMenuItem("View Hotels");
        JMenuItem mi10 = new JMenuItem("Booked Hotels");

        styleItem(mi8, itemFont);
        styleItem(mi9, itemFont);
        styleItem(mi10, itemFont);

        m3.add(mi8);
        m3.add(mi9);
        m3.add(mi10);

        mi8.addActionListener(ae -> new BookHotel(username).setVisible(true));
        mi9.addActionListener(ae -> new CheckHotels().setVisible(true));
        mi10.addActionListener(ae -> new ViewBookedHotel(username).setVisible(true));

       
        JMenu m4 = new JMenu("DESTINATION");
        m4.setForeground(new Color(244, 114, 182));
        m4.setFont(menuFont);
        menuBar.add(m4);

        JMenuItem mi11 = new JMenuItem("Explore Destination");
        styleItem(mi11, itemFont);
        m4.add(mi11);

        mi11.addActionListener(ae -> new Destination().setVisible(true));

       
        JMenu m7 = new JMenu("ABOUT");
        m7.setForeground(new Color(186, 230, 253));
        m7.setFont(menuFont);
        menuBar.add(m7);

        JMenuItem mi15 = new JMenuItem("About Project");
        styleItem(mi15, itemFont);
        m7.add(mi15);

        mi15.addActionListener(ae -> new About().setVisible(true));

       
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

   
    private void styleButton(JButton btn) {
        btn.setBackground(new Color(255, 215, 0));
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleItem(JMenuItem item, Font font) {
        item.setFont(font);
        item.setBackground(Color.WHITE);
        item.setForeground(Color.BLACK);
    }
}

