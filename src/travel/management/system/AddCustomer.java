package travel.management.system;

import java.awt.*;
import java.awt.EventQueue;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;

public class AddCustomer extends JFrame {

    private JPanel contentPane;
    private JTextField t1, t2, t3, t5, t6, t7, t8;
    JComboBox comboBox;
    JRadioButton r1, r2;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                AddCustomer frame = new AddCustomer("");
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public AddCustomer(String username) {

        setTitle("Add Customer | Travel Management System");
        setBounds(450, 180, 820, 580);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        
        contentPane = new JPanel();
        contentPane.setLayout(null);
        contentPane.setBackground(new Color(25, 28, 45)); // DARK THEME
        setContentPane(contentPane);

        
        JLabel title = new JLabel("ADD NEW CUSTOMER", SwingConstants.CENTER);
        title.setBounds(220, 20, 380, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0, 200, 255));
        contentPane.add(title);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 15);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        Color labelColor = new Color(210, 210, 210);
        Color fieldBg = new Color(40, 45, 70);

        int lx = 140, fx = 360, y = 90, gap = 40;

      
        t7 = createField("Username", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);
        y += gap;

        JLabel lId = new JLabel("ID Proof");
        lId.setBounds(lx, y, 180, 25);
        lId.setFont(labelFont);
        lId.setForeground(labelColor);
        contentPane.add(lId);

        comboBox = new JComboBox(new String[]{
                "Passport", "Aadhar Card", "Voter ID", "Driving License"
        });
        comboBox.setBounds(fx, y, 220, 28);
        comboBox.setFont(fieldFont);
        comboBox.setBackground(fieldBg);
        comboBox.setForeground(Color.WHITE);
        contentPane.add(comboBox);

        y += gap;

        t1 = createField("ID Number", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);
        y += gap;

        t2 = createField("Full Name", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);
        y += gap;

        JLabel lGender = new JLabel("Gender");
        lGender.setBounds(lx, y, 180, 25);
        lGender.setFont(labelFont);
        lGender.setForeground(labelColor);
        contentPane.add(lGender);

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        r1.setBounds(fx, y, 90, 25);
        r2.setBounds(fx + 100, y, 120, 25);

        r1.setFont(fieldFont);
        r2.setFont(fieldFont);

        r1.setBackground(contentPane.getBackground());
        r2.setBackground(contentPane.getBackground());
        r1.setForeground(Color.WHITE);
        r2.setForeground(Color.WHITE);

        contentPane.add(r1);
        contentPane.add(r2);

        y += gap;

        t3 = createField("Country", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);
        y += gap;

        t5 = createField("Address", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);
        y += gap;

        t6 = createField("Phone", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);
        y += gap;

        t8 = createField("Email", lx, fx, y, labelFont, fieldFont, labelColor, fieldBg);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(
                    "select * from account where username='" + username + "'");
            if (rs.next()) {
                t7.setText(rs.getString("username"));
                t2.setText(rs.getString("name"));
            }
        } catch (Exception e) {}

        JButton btnAdd = new JButton("ADD CUSTOMER");
        btnAdd.setBounds(260, 480, 150, 40);
        styleButton(btnAdd, new Color(0, 160, 220));
        contentPane.add(btnAdd);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(440, 480, 150, 40);
        styleButton(btnBack, new Color(120, 120, 120));
        contentPane.add(btnBack);

        btnAdd.addActionListener(e -> {
            try {
                Conn c = new Conn();
                String gender = r1.isSelected() ? "Male" : "Female";

                String q = "insert into customer values('" + t7.getText() + "','" +
                        comboBox.getSelectedItem() + "','" + t1.getText() + "','" +
                        t2.getText() + "','" + gender + "','" + t3.getText() + "','" +
                        t5.getText() + "','" + t6.getText() + "','" + t8.getText() + "')";

                c.s.executeUpdate(q);
                JOptionPane.showMessageDialog(this, "Customer Added Successfully");
                setVisible(false);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        btnBack.addActionListener(e -> setVisible(false));
    }

    private JTextField createField(String text, int lx, int fx, int y,
                                   Font lf, Font ff, Color lc, Color bg) {

        JLabel lbl = new JLabel(text);
        lbl.setBounds(lx, y, 180, 25);
        lbl.setFont(lf);
        lbl.setForeground(lc);
        contentPane.add(lbl);

        JTextField tf = new JTextField();
        tf.setBounds(fx, y, 220, 28);
        tf.setFont(ff);
        tf.setForeground(Color.WHITE);
        tf.setBackground(bg);
        tf.setCaretColor(Color.WHITE);
        tf.setBorder(BorderFactory.createLineBorder(new Color(90, 120, 200)));
        contentPane.add(tf);

        return tf;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
    }
}
//package travel.management.system;
//
//import java.awt.*;
//import java.awt.EventQueue;
//import java.sql.*;
//import javax.swing.*;
//import java.awt.event.ActionListener;
//import java.awt.event.ActionEvent;
//
//public class AddCustomer extends JFrame {
//
//    Connection conn = null;
//    PreparedStatement pst = null;
//
//    private JPanel contentPane;
//    private JTextField t1, t2, t3, t5, t6, t7, t8;
//    JComboBox comboBox;
//    JRadioButton r1, r2;
//
//    public static void main(String[] args) {
//        EventQueue.invokeLater(() -> {
//            try {
//                AddCustomer frame = new AddCustomer("");
//                frame.setVisible(true);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//    }
//
//    public AddCustomer(String username) throws SQLException {
//
//        setTitle("Add New Customer");
//        setBounds(450, 180, 900, 580);
//        setResizable(false);
//
//        contentPane = new JPanel();
//        contentPane.setBackground(new Color(245, 248, 255)); // Soft light blue
//        setContentPane(contentPane);
//        contentPane.setLayout(null);
//
//        // ================== IMAGE ==================
//        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource(
//                "travel/management/system/icons/newcustomer.jpg"));
//        Image i3 = i1.getImage().getScaledInstance(420, 480, Image.SCALE_SMOOTH);
//        JLabel imageLabel = new JLabel(new ImageIcon(i3));
//        imageLabel.setBounds(460, 40, 420, 460);
//        contentPane.add(imageLabel);
//
//        // ================== TITLE ==================
//        JLabel title = new JLabel("NEW CUSTOMER FORM");
//        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
//        title.setForeground(new Color(30, 30, 90));
//        title.setBounds(120, 20, 300, 40);
//        contentPane.add(title);
//
//        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);
//        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
//
//        int lx = 40, fx = 260, y = 80, gap = 40;
//
//        // ================== USERNAME ==================
//        JLabel lUser = new JLabel("Username");
//        lUser.setFont(labelFont);
//        lUser.setBounds(lx, y, 200, 20);
//        contentPane.add(lUser);
//
//        t7 = new JTextField();
//        t7.setFont(fieldFont);
//        t7.setBounds(fx, y, 170, 25);
//        contentPane.add(t7);
//
//        // ================== ID TYPE ==================
//        y += gap;
//        JLabel lId = new JLabel("ID Proof");
//        lId.setFont(labelFont);
//        lId.setBounds(lx, y, 200, 20);
//        contentPane.add(lId);
//
//        comboBox = new JComboBox(new String[]{"Passport", "Aadhar Card", "Voter ID", "Driving License"});
//        comboBox.setFont(fieldFont);
//        comboBox.setBounds(fx, y, 170, 25);
//        contentPane.add(comboBox);
//
//        // ================== ID NUMBER ==================
//        y += gap;
//        JLabel lNumber = new JLabel("ID Number");
//        lNumber.setFont(labelFont);
//        lNumber.setBounds(lx, y, 200, 20);
//        contentPane.add(lNumber);
//
//        t1 = new JTextField();
//        t1.setFont(fieldFont);
//        t1.setBounds(fx, y, 170, 25);
//        contentPane.add(t1);
//
//        // ================== NAME ==================
//        y += gap;
//        JLabel lName = new JLabel("Full Name");
//        lName.setFont(labelFont);
//        lName.setBounds(lx, y, 200, 20);
//        contentPane.add(lName);
//
//        t2 = new JTextField();
//        t2.setFont(fieldFont);
//        t2.setBounds(fx, y, 170, 25);
//        contentPane.add(t2);
//
//        // ================== GENDER ==================
//        y += gap;
//        JLabel lGender = new JLabel("Gender");
//        lGender.setFont(labelFont);
//        lGender.setBounds(lx, y, 200, 20);
//        contentPane.add(lGender);
//
//        r1 = new JRadioButton("Male");
//        r2 = new JRadioButton("Female");
//
//        ButtonGroup bg = new ButtonGroup();
//        bg.add(r1);
//        bg.add(r2);
//
//        r1.setBackground(contentPane.getBackground());
//        r2.setBackground(contentPane.getBackground());
//
//        r1.setFont(fieldFont);
//        r2.setFont(fieldFont);
//
//        r1.setBounds(fx, y, 70, 20);
//        r2.setBounds(fx + 80, y, 90, 20);
//
//        contentPane.add(r1);
//        contentPane.add(r2);
//
//        // ================== COUNTRY ==================
//        y += gap;
//        JLabel lCountry = new JLabel("Country");
//        lCountry.setFont(labelFont);
//        lCountry.setBounds(lx, y, 200, 20);
//        contentPane.add(lCountry);
//
//        t3 = new JTextField();
//        t3.setFont(fieldFont);
//        t3.setBounds(fx, y, 170, 25);
//        contentPane.add(t3);
//
//        // ================== ADDRESS ==================
//        y += gap;
//        JLabel lAddress = new JLabel("Address");
//        lAddress.setFont(labelFont);
//        lAddress.setBounds(lx, y, 200, 20);
//        contentPane.add(lAddress);
//
//        t5 = new JTextField();
//        t5.setFont(fieldFont);
//        t5.setBounds(fx, y, 170, 25);
//        contentPane.add(t5);
//
//        // ================== PHONE ==================
//        y += gap;
//        JLabel lPhone = new JLabel("Phone");
//        lPhone.setFont(labelFont);
//        lPhone.setBounds(lx, y, 200, 20);
//        contentPane.add(lPhone);
//
//        t6 = new JTextField();
//        t6.setFont(fieldFont);
//        t6.setBounds(fx, y, 170, 25);
//        contentPane.add(t6);
//
//        // ================== EMAIL ==================
//        y += gap;
//        JLabel lEmail = new JLabel("Email");
//        lEmail.setFont(labelFont);
//        lEmail.setBounds(lx, y, 200, 20);
//        contentPane.add(lEmail);
//
//        t8 = new JTextField();
//        t8.setFont(fieldFont);
//        t8.setBounds(fx, y, 170, 25);
//        contentPane.add(t8);
//
//        // ================== AUTO FILL USER ==================
//        try {
//            Conn c = new Conn();
//            ResultSet rs = c.s.executeQuery(
//                    "select * from account where username='" + username + "'");
//            if (rs.next()) {
//                t7.setText(rs.getString("username"));
//                t2.setText(rs.getString("name"));
//            }
//        } catch (Exception e) {
//        }
//
//        // ================== BUTTONS ==================
//        JButton btnAdd = new JButton("Add Customer");
//        btnAdd.setBounds(90, 460, 150, 35);
//        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
//        btnAdd.setBackground(new Color(40, 90, 180));
//        btnAdd.setForeground(Color.WHITE);
//        contentPane.add(btnAdd);
//
//        JButton btnBack = new JButton("Back");
//        btnBack.setBounds(260, 460, 150, 35);
//        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
//        btnBack.setBackground(new Color(120, 120, 120));
//        btnBack.setForeground(Color.WHITE);
//        contentPane.add(btnBack);
//
//        // ================== ACTIONS ==================
//        btnAdd.addActionListener(e -> {
//            try {
//                Conn c = new Conn();
//                String gender = r1.isSelected() ? "Male" : "Female";
//
//                String q = "insert into customer values('" + t7.getText() + "','" +
//                        comboBox.getSelectedItem() + "','" + t1.getText() + "','" +
//                        t2.getText() + "','" + gender + "','" + t3.getText() + "','" +
//                        t5.getText() + "','" + t6.getText() + "','" + t8.getText() + "')";
//
//                c.s.executeUpdate(q);
//                JOptionPane.showMessageDialog(null, "Customer Added Successfully");
//                setVisible(false);
//
//            } catch (Exception ex) {
//                JOptionPane.showMessageDialog(null, "Error : " + ex.getMessage());
//            }
//        });
//
//        btnBack.addActionListener(e -> setVisible(false));
//    }
//}
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates and open the template
 * in the editor.
 * 
 * package travel.management.system;
 * 
 * 
 * import java.awt.BorderLayout; import java.awt.*; import java.awt.EventQueue;
 * 
 * import javax.swing.border.EmptyBorder;
 * 
 * import java.awt.Font; import java.awt.Image; import java.sql.*; import
 * javax.swing.*; import java.awt.event.ActionListener; import
 * java.awt.event.ActionEvent; public class AddCustomer extends JFrame {
 * Connection conn = null; PreparedStatement pst = null; private JPanel
 * contentPane; private JTextField t1,t2,t3,t4,t5,t6,t7,t8; JComboBox comboBox;
 * JRadioButton r1,r2; Choice c1;
 *//**
	 * Launch the application.
	 *//*
		 * public static void main(String[] args) { EventQueue.invokeLater(new
		 * Runnable() { public void run() { try { AddCustomer frame = new
		 * AddCustomer(""); frame.setVisible(true); } catch (Exception e) {
		 * e.printStackTrace(); } } }); }
		 * 
		 * public AddCustomer(String username) throws SQLException {
		 * System.out.println(username); setBounds(580, 220, 850, 550); contentPane =
		 * new JPanel(); setContentPane(contentPane); contentPane.setLayout(null);
		 * 
		 * ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource(
		 * "travel/management/system/icons/newcustomer.jpg")); Image i3 =
		 * i1.getImage().getScaledInstance(450, 500,Image.SCALE_DEFAULT); ImageIcon i2 =
		 * new ImageIcon(i3); JLabel l1 = new JLabel(i2); l1.setBounds(450,40,450,420);
		 * add(l1);
		 * 
		 * JLabel lblName = new JLabel("NEW CUSTOMER FORM"); lblName.setFont(new
		 * Font("Yu Mincho", Font.PLAIN, 20)); lblName.setBounds(118, 11, 260, 53);
		 * contentPane.add(lblName);
		 * 
		 * JLabel l3 = new JLabel("Username :"); l3.setBounds(35, 70, 200, 14);
		 * contentPane.add(l3);
		 * 
		 * t7 = new JTextField(); t7.setBounds(271, 70, 150, 20); contentPane.add(t7);
		 * t7.setColumns(10);
		 * 
		 * JLabel lblId = new JLabel("ID :"); lblId.setBounds(35, 110, 200, 14);
		 * contentPane.add(lblId);
		 * 
		 * comboBox = new JComboBox(new String[] {"Passport", "Aadhar Card", "Voter Id",
		 * "Driving license"}); comboBox.setBounds(271, 110, 150, 20);
		 * contentPane.add(comboBox);
		 * 
		 * JLabel l2 = new JLabel("Number :"); l2.setBounds(35, 150, 200, 14);
		 * contentPane.add(l2);
		 * 
		 * t1 = new JTextField(); t1.setBounds(271, 150, 150, 20); contentPane.add(t1);
		 * t1.setColumns(10);
		 * 
		 * JLabel lblName_1 = new JLabel("Name :"); lblName_1.setBounds(35, 190, 200,
		 * 14); contentPane.add(lblName_1);
		 * 
		 * t2 = new JTextField(); t2.setBounds(271, 190, 150, 20); contentPane.add(t2);
		 * t2.setColumns(10);
		 * 
		 * 
		 * JLabel lblGender = new JLabel("Gender :"); lblGender.setBounds(35, 230, 200,
		 * 14); contentPane.add(lblGender);
		 * 
		 * r1 = new JRadioButton("Male"); r1.setFont(new Font("Raleway", Font.BOLD,
		 * 14)); r1.setBackground(Color.WHITE); r1.setBounds(271, 230, 80, 12); add(r1);
		 * 
		 * r2 = new JRadioButton("Female"); r2.setFont(new Font("Raleway", Font.BOLD,
		 * 14)); r2.setBackground(Color.WHITE); r2.setBounds(350, 230, 100, 12);
		 * add(r2);
		 * 
		 * JLabel lblCountry = new JLabel("Country :"); lblCountry.setBounds(35, 270,
		 * 200, 14); contentPane.add(lblCountry);
		 * 
		 * t3 = new JTextField(); t3.setBounds(271, 270, 150, 20); contentPane.add(t3);
		 * t3.setColumns(10);
		 * 
		 * JLabel lblReserveRoomNumber = new JLabel("Permanent Address :");
		 * lblReserveRoomNumber.setBounds(35, 310, 200, 14);
		 * contentPane.add(lblReserveRoomNumber);
		 * 
		 * t5 = new JTextField(); t5.setBounds(271, 310, 150, 20); contentPane.add(t5);
		 * t5.setColumns(10);
		 * 
		 * JLabel lblCheckInStatus = new JLabel("Phone :");
		 * lblCheckInStatus.setBounds(35, 350, 200, 14);
		 * contentPane.add(lblCheckInStatus);
		 * 
		 * t6 = new JTextField(); t6.setBounds(271, 350, 150, 20); contentPane.add(t6);
		 * t6.setColumns(10);
		 * 
		 * JLabel lblDeposite = new JLabel("Email :"); lblDeposite.setBounds(35, 390,
		 * 200, 14); contentPane.add(lblDeposite);
		 * 
		 * t8 = new JTextField(); t8.setBounds(271, 390, 150, 20); contentPane.add(t8);
		 * t8.setColumns(10);
		 * 
		 * 
		 * try{ Conn c = new Conn(); ResultSet rs =
		 * c.s.executeQuery("select * from account where username = '"+username+"'");
		 * while(rs.next()){ t7.setText(rs.getString("username"));
		 * t2.setText(rs.getString("name")); } }catch(Exception e){ }
		 * 
		 * 
		 * 
		 * JButton btnNewButton = new JButton("Add"); btnNewButton.addActionListener(new
		 * ActionListener() { public void actionPerformed(ActionEvent e) { Conn c = new
		 * Conn(); String radio = null;
		 * 
		 * if(r1.isSelected()){ radio = "Male"; } else if(r2.isSelected()){ radio =
		 * "Female"; }
		 * 
		 * 
		 * try{ String s9 = t7.getText(); //username String s1 =
		 * (String)comboBox.getSelectedItem(); String s2 = t1.getText(); String s3 =
		 * t2.getText(); String s4 = radio; String s5 = t3.getText(); String s7 =
		 * t5.getText(); //address String s8 = t6.getText(); String s10 = t8.getText();
		 * //email
		 * 
		 * String q1 =
		 * "insert into customer values('"+s9+"','"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+
		 * s5+"','"+s7+"','"+s8+"','"+s10+"')"; c.s.executeUpdate(q1);
		 * 
		 * JOptionPane.showMessageDialog(null, "Customer Added Successfully");
		 * setVisible(false); }catch(SQLException e1){
		 * System.out.println(e1.getMessage()); } catch(NumberFormatException s){
		 * JOptionPane.showMessageDialog(null, "Please enter a valid Number"); } } });
		 * btnNewButton.setBounds(100, 430, 120, 30);
		 * btnNewButton.setBackground(Color.BLACK);
		 * btnNewButton.setForeground(Color.WHITE); contentPane.add(btnNewButton);
		 * 
		 * JButton btnExit = new JButton("Back"); btnExit.addActionListener(new
		 * ActionListener() { public void actionPerformed(ActionEvent e) {
		 * setVisible(false); } }); btnExit.setBounds(260, 430, 120, 30);
		 * btnExit.setBackground(Color.BLACK); btnExit.setForeground(Color.WHITE);
		 * contentPane.add(btnExit);
		 * 
		 * getContentPane().setBackground(Color.WHITE); } }
		 */