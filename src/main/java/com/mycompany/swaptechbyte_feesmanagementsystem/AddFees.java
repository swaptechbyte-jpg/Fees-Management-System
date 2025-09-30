/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.swaptechbyte_feesmanagementsystem;

import com.mysql.cj.protocol.Resultset;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author Admin
 */
public class AddFees extends javax.swing.JFrame {

    public void displayCashFirst()
    {
        lblddnum.setVisible(false);
        lblchequenum.setVisible(false);
        txtddnum.setVisible(false);
        txtchequenum.setVisible(false);
        lblbankname.setVisible(false);
        txtbankname.setVisible(false);
        pack();
        setResizable(false); // maximize बंद
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }
    
    public AddFees() {
        initComponents();
        pack();
        setResizable(false); // maximize बंद
        this.setLocationRelativeTo(null);
        displayCashFirst();
        fillcombobox();
        int r=getreceiptnumber();
        r++;
        txtrecieptnum.setText(Integer.toString(r));
    }

   
    public String insertData()
    {
        int recieptno=Integer.parseInt(txtrecieptnum.getText());
        String sname=txt_rec_name.getText();
        String rollno=txtrollno.getText();
        String modepayment=combo_mod_payment.getSelectedItem().toString();
        String chequeno=txtchequenum.getText();
        String bankname=txtbankname.getText();
        String ddnum=txtddnum.getText();
        String coursename=txtcourse_list.getSelectedItem().toString();
        String gst=lblgstin.getText();
        Date datevalue=datec.getDate();
        float total=Float.parseFloat(txttotal.getText());
        SimpleDateFormat sd=new SimpleDateFormat("yyyy-MM-dd");
        String date=sd.format(datevalue);
        float amount=Float.parseFloat(txtamount.getText());
        float cgst=Float.parseFloat(txtcgst.getText());
        float sgst=Float.parseFloat(txtsgst.getText());
        String totinwords=txttot_in_words.getText();
        String remark=txtremark.getText();
        int year1=Integer.parseInt(txtfromyear.getText());
        int year2=Integer.parseInt(txtto.getText());
        String status="";

        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           String sql="insert into fees_details values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
           PreparedStatement ps=con.prepareStatement(sql);
           ps.setInt(1, recieptno);
           ps.setString(2, sname);
           ps.setString(3, rollno);
           ps.setString(4, modepayment);
           ps.setString(5, chequeno);
           ps.setString(6, bankname);
           ps.setString(7, ddnum);
           ps.setString(8, coursename);
           ps.setString(9, gst);
           ps.setFloat(10, total);
           ps.setString(11,date);
           ps.setFloat(12, amount);
           ps.setFloat(13, cgst);
           ps.setFloat(14, sgst);
           ps.setString(15, totinwords);
           ps.setString(16, remark);
           ps.setInt(17, year1);
           ps.setInt(18, year2);
           int c=ps.executeUpdate();
           if(c==1)
           {
            status="success";   
           }
           else
           {
            status="failed";
           }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
public class NumberToWordsConverter {

	public static final String[] units = { "", "One", "Two", "Three", "Four",
			"Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve",
			"Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen",
			"Eighteen", "Nineteen" };

	public static final String[] tens = { 
			"", 		// 0
			"",		// 1
			"Twenty", 	// 2
			"Thirty", 	// 3
			"Forty", 	// 4
			"Fifty", 	// 5
			"Sixty", 	// 6
			"Seventy",	// 7
			"Eighty", 	// 8
			"Ninety" 	// 9
	};

	public static String convert(final int n) {
		if (n < 0) 
                {
			return "Minus " + convert(-n);
		}

		if (n < 20) 
                {
			return units[n];
		}

		if (n < 100) {
			return tens[n / 10] + ((n % 10 != 0) ? " " : "") + units[n % 10];
		}

		if (n < 1000) {
			return units[n / 100] + " Hundred" + ((n % 100 != 0) ? " " : "") + convert(n % 100);
		}

		if (n < 100000) {
			return convert(n / 1000) + " Thousand" + ((n % 10000 != 0) ? " " : "") + convert(n % 1000);
		}

		if (n < 10000000) {
			return convert(n / 100000) + " Lakh" + ((n % 100000 != 0) ? " " : "") + convert(n % 100000);
		}

		return convert(n / 10000000) + " Crore" + ((n % 10000000 != 0) ? " " : "") + convert(n % 10000000);
	}

	public static void main(final String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the Amount : ");
		int n=sc.nextInt();

		
		System.out.println( convert(n)+ " Only");

	
	}
}
    
    boolean validation()
    {
        if(txt_rec_name.getText().equals(""))
        {
            JOptionPane.showMessageDialog(this, "Please Enter Receiver Name.");
            return false;
        }
        if(datec.getDate()==null){
            JOptionPane.showMessageDialog(this, "Please Choose Date.");
            return false;
        }
        if(txtrollno.getText().equals("") || txtrollno.getText().matches("[0-9]+")==false)
        {
            JOptionPane.showMessageDialog(this, "Please Enter amount (in numbers).");
            return false;
        }
        if(combo_mod_payment.getSelectedItem().toString().equalsIgnoreCase("cheque"))
        {
            if(txtchequenum.getText().equals(""))
            {
                 JOptionPane.showMessageDialog(this, "Please Enter cheque number.");
                 return false;
            }
            if(txtbankname.getText().equals(""))
            {
                JOptionPane.showMessageDialog(this, "Please Enter Bank name.");
                return false;
            }
        }
        if(combo_mod_payment.getSelectedItem().toString().equalsIgnoreCase("DD"))
        {
            if(txtddnum.getText().equals(""))
            {
                 JOptionPane.showMessageDialog(this, "Please Enter DD number.");
                 return false;
            }
            if(txtbankname.getText().equals(""))
            {
                JOptionPane.showMessageDialog(this, "Please Enter Bank name.");
                return false;
            }
        }
        
        return true;
    }
    
    public void fillcombobox()
    {
        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           String sql="select cname from course";
           PreparedStatement ps=con.prepareStatement(sql);
           ResultSet rs=ps.executeQuery(sql);
           while(rs.next())
           {
               txtcourse_list.addItem(rs.getString("cname"));
           }   
           
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
     public int getreceiptnumber()
    {
        int rno=0;
        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           PreparedStatement ps=con.prepareStatement("select max(reciept_no) from fees_details");
           ResultSet rs=ps.executeQuery();
           if(rs.next()==true)
           {
               rno=rs.getInt(1);
           }
           
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return rno;
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        homebtn = new javax.swing.JButton();
        searchbtn = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        backbutton = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblbankname = new javax.swing.JLabel();
        lbl_modpayment = new javax.swing.JLabel();
        lblddnum = new javax.swing.JLabel();
        lblchequenum = new javax.swing.JLabel();
        lblreceiptnum = new javax.swing.JLabel();
        lbl_date = new javax.swing.JLabel();
        txtrecieptnum = new javax.swing.JTextField();
        txtddnum = new javax.swing.JTextField();
        datec = new com.toedter.calendar.JDateChooser();
        jPanel3 = new javax.swing.JPanel();
        lbl_rec_name = new javax.swing.JLabel();
        txt_rec_name = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txthead = new javax.swing.JTextField();
        txttot_in_words = new javax.swing.JTextField();
        txtcgst = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        txtsgst = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txttotal = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtremark = new javax.swing.JTextArea();
        jLabel19 = new javax.swing.JLabel();
        btnprint = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtfromyear = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtto = new javax.swing.JTextField();
        txtamount = new javax.swing.JTextField();
        combo_mod_payment = new javax.swing.JComboBox<>();
        txtbankname = new javax.swing.JTextField();
        lblgstin = new javax.swing.JLabel();
        lblgstin1 = new javax.swing.JLabel();
        txtchequenum = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtcourse_list = new javax.swing.JComboBox<>();
        feeshead = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtrollno = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(800, 759));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(33, 0, 87));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        homebtn.setBackground(new java.awt.Color(44, 17, 82));
        homebtn.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        homebtn.setForeground(new java.awt.Color(255, 255, 255));
        homebtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home.png"))); // NOI18N
        homebtn.setText("Home");
        homebtn.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        homebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homebtnActionPerformed(evt);
            }
        });
        jPanel1.add(homebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 170, 40));

        searchbtn.setBackground(new java.awt.Color(44, 17, 82));
        searchbtn.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        searchbtn.setForeground(new java.awt.Color(255, 255, 255));
        searchbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnsearch.png"))); // NOI18N
        searchbtn.setText("Search Record");
        searchbtn.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        searchbtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchbtnMouseClicked(evt);
            }
        });
        jPanel1.add(searchbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 170, 41));

        jButton3.setBackground(new java.awt.Color(44, 17, 82));
        jButton3.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnedit.png"))); // NOI18N
        jButton3.setText("Edit Course");
        jButton3.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 170, 41));

        jButton4.setBackground(new java.awt.Color(44, 17, 82));
        jButton4.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/viewcourse.png"))); // NOI18N
        jButton4.setText("View Course");
        jButton4.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 170, 41));

        jButton5.setBackground(new java.awt.Color(44, 17, 82));
        jButton5.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/viewrecord.png"))); // NOI18N
        jButton5.setText("View All Record");
        jButton5.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 170, 41));

        jButton6.setBackground(new java.awt.Color(44, 17, 82));
        jButton6.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        jButton6.setText("Log Out");
        jButton6.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 490, 170, 41));

        backbutton.setBackground(new java.awt.Color(44, 17, 82));
        backbutton.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        backbutton.setForeground(new java.awt.Color(255, 255, 255));
        backbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/back-arrow.png"))); // NOI18N
        backbutton.setText("Back");
        backbutton.setBorder(javax.swing.BorderFactory.createEtchedBorder(null, java.awt.Color.white));
        backbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backbuttonActionPerformed(evt);
            }
        });
        jPanel1.add(backbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 170, 41));
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 100, 70));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 231, 690));

        jPanel2.setBackground(new java.awt.Color(43, 0, 112));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblbankname.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblbankname.setForeground(new java.awt.Color(255, 255, 255));
        lblbankname.setText("Bank Name : ");
        jPanel2.add(lblbankname, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 90, -1));

        lbl_modpayment.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_modpayment.setForeground(new java.awt.Color(255, 255, 255));
        lbl_modpayment.setText("Mode of Payment : ");
        jPanel2.add(lbl_modpayment, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, 110, -1));

        lblddnum.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblddnum.setForeground(new java.awt.Color(255, 255, 255));
        lblddnum.setText("DD Number : ");
        jPanel2.add(lblddnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, -1, -1));

        lblchequenum.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblchequenum.setForeground(new java.awt.Color(255, 255, 255));
        lblchequenum.setText("Cheque Number : ");
        jPanel2.add(lblchequenum, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, -1, -1));

        lblreceiptnum.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblreceiptnum.setForeground(new java.awt.Color(255, 255, 255));
        lblreceiptnum.setText("Reciept Number:");
        jPanel2.add(lblreceiptnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 104, -1));

        lbl_date.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_date.setForeground(new java.awt.Color(255, 255, 255));
        lbl_date.setText("Date : ");
        jPanel2.add(lbl_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, -1, -1));
        jPanel2.add(txtrecieptnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 130, -1));

        txtddnum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtddnumActionPerformed(evt);
            }
        });
        jPanel2.add(txtddnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, 130, -1));
        jPanel2.add(datec, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 100, 110, -1));

        jPanel3.setBackground(new java.awt.Color(43, 0, 112));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_rec_name.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_rec_name.setForeground(new java.awt.Color(255, 255, 255));
        lbl_rec_name.setText("Receiver Name :");
        jPanel3.add(lbl_rec_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 100, -1));
        jPanel3.add(txt_rec_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 10, 180, -1));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 204));
        jSeparator1.setForeground(new java.awt.Color(102, 204, 255));
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 550, 10));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 204));
        jSeparator2.setForeground(new java.awt.Color(51, 204, 255));
        jPanel3.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 230, 190, 10));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Sr No.");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Head");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Amount");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 90, -1, -1));
        jPanel3.add(txthead, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, 110, -1));

        txttot_in_words.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttot_in_wordsActionPerformed(evt);
            }
        });
        jPanel3.add(txttot_in_words, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 270, 250, -1));
        jPanel3.add(txtcgst, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 160, 130, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Remark : ");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 60, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("CGST 7%");
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 160, -1, -1));

        jSeparator3.setBackground(new java.awt.Color(153, 204, 255));
        jSeparator3.setForeground(new java.awt.Color(51, 204, 255));
        jPanel3.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 550, 10));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("SGST 7%");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 200, -1, -1));
        jPanel3.add(txtsgst, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 200, 130, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Total = ");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, -1, -1));
        jPanel3.add(txttotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 240, 130, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText("Total In Words : ");
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 100, -1));

        txtremark.setColumns(20);
        txtremark.setRows(5);
        jScrollPane1.setViewportView(txtremark);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 300, 250, 60));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Reciever Signature");
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 360, -1, 20));

        btnprint.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnprint.setText("Save");
        btnprint.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnprint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnprintActionPerformed(evt);
            }
        });
        jPanel3.add(btnprint, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 390, 140, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("From year : ");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, -1));

        txtfromyear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtfromyearActionPerformed(evt);
            }
        });
        jPanel3.add(txtfromyear, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 110, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("to");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 40, -1, -1));

        txtto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttoActionPerformed(evt);
            }
        });
        jPanel3.add(txtto, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 40, 100, -1));

        txtamount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtamountActionPerformed(evt);
            }
        });
        jPanel3.add(txtamount, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 120, 130, -1));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 560, 440));

        combo_mod_payment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "DD", "Cash", "Cheque" }));
        combo_mod_payment.setSelectedIndex(1);
        combo_mod_payment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_mod_paymentActionPerformed(evt);
            }
        });
        jPanel2.add(combo_mod_payment, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 130, -1));

        txtbankname.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPanel2.add(txtbankname, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, 130, -1));

        lblgstin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblgstin.setForeground(new java.awt.Color(255, 255, 255));
        lblgstin.setText("AVC567JH9");
        jPanel2.add(lblgstin, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 140, 110, -1));

        lblgstin1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblgstin1.setForeground(new java.awt.Color(255, 255, 255));
        lblgstin1.setText("GSTIN");
        jPanel2.add(lblgstin1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));
        jPanel2.add(txtchequenum, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, 130, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Course : ");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, 50, -1));

        txtcourse_list.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcourse_listActionPerformed(evt);
            }
        });
        jPanel2.add(txtcourse_list, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 170, 120, -1));

        feeshead.setFont(new java.awt.Font("Rockwell Condensed", 1, 36)); // NOI18N
        feeshead.setForeground(new java.awt.Color(255, 255, 255));
        feeshead.setText("Fees Form");
        jPanel2.add(feeshead, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 30, 190, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/exam.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 70, 60));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Roll No. : ");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, -1, -1));

        txtrollno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtrollnoActionPerformed(evt);
            }
        });
        jPanel2.add(txtrollno, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 210, 130, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 554, 690));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        Edit_CoursePage ecp=new Edit_CoursePage();
        ecp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void txtddnumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtddnumActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtddnumActionPerformed

    private void combo_mod_paymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_mod_paymentActionPerformed
        if(combo_mod_payment.getSelectedIndex()==0)
        {
            lblddnum.setVisible(true);
            lblchequenum.setVisible(false);
            txtddnum.setVisible(true);
            txtchequenum.setVisible(false);
            lblbankname.setVisible(true);
            txtbankname.setVisible(true);
        }
        if(combo_mod_payment.getSelectedIndex()==1)
        {
             lblddnum.setVisible(false);
            lblchequenum.setVisible(false);
            txtddnum.setVisible(false);
            txtchequenum.setVisible(false);
            lblbankname.setVisible(false);
            txtbankname.setVisible(false);
        }
         if(combo_mod_payment.getSelectedIndex()==2)
        {
            lblddnum.setVisible(false);
            lblchequenum.setVisible(true);
            txtddnum.setVisible(false);
            txtchequenum.setVisible(true);
            lblbankname.setVisible(true);
            txtbankname.setVisible(true);
        }
    }//GEN-LAST:event_combo_mod_paymentActionPerformed

    private void btnprintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnprintActionPerformed
       if(validation()==true)
       {
           String s=insertData();
           if(s.equals("success"))
           {
               JOptionPane.showMessageDialog(this, "Record inserted successfully....");
               printReciept rp=new printReciept();
               rp.setVisible(true);
               this.dispose();
           }
           else
           {
               JOptionPane.showMessageDialog(this, "Record not inserted..");
           }
       }
       
    }//GEN-LAST:event_btnprintActionPerformed

    private void txtrollnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtrollnoActionPerformed
      
    }//GEN-LAST:event_txtrollnoActionPerformed

    private void txtcourse_listActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcourse_listActionPerformed
        String s1=txtcourse_list.getSelectedItem().toString();
        txthead.setText(s1);
    }//GEN-LAST:event_txtcourse_listActionPerformed

    private void txtfromyearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtfromyearActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtfromyearActionPerformed

    private void txttoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttoActionPerformed

    private void txtamountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtamountActionPerformed
       String s1=txtamount.getText();
       float amt=Float.parseFloat(s1);
       
       float cgst=amt*0.07f;
       float sgst=amt*0.07f;
       txtcgst.setText(Float.toString(cgst));
       txtsgst.setText(Float.toString(sgst));
       float t=amt+cgst+sgst;
       txttotal.setText(Float.toString(t));
       
       txttot_in_words.setText(NumberToWordsConverter.convert((int)t));
    }//GEN-LAST:event_txtamountActionPerformed

    private void homebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homebtnActionPerformed
        HomePage hp=new HomePage();
        hp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homebtnActionPerformed

    private void searchbtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchbtnMouseClicked
       searchRecordPage srp=new searchRecordPage();
       srp.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_searchbtnMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        ViewAllRecords var=new ViewAllRecords();
        var.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void txttot_in_wordsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttot_in_wordsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttot_in_wordsActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Viewcoursepage vcp=new Viewcoursepage();
        vcp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
       HomePage hp=new HomePage();
        hp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backbuttonActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        loginp lo=new loginp();
        lo.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton6ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AddFees.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddFees.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddFees.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddFees.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddFees().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backbutton;
    private javax.swing.JButton btnprint;
    private javax.swing.JComboBox<String> combo_mod_payment;
    private com.toedter.calendar.JDateChooser datec;
    private javax.swing.JLabel feeshead;
    private javax.swing.JButton homebtn;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel lbl_date;
    private javax.swing.JLabel lbl_modpayment;
    private javax.swing.JLabel lbl_rec_name;
    private javax.swing.JLabel lblbankname;
    private javax.swing.JLabel lblchequenum;
    private javax.swing.JLabel lblddnum;
    private javax.swing.JLabel lblgstin;
    private javax.swing.JLabel lblgstin1;
    private javax.swing.JLabel lblreceiptnum;
    private javax.swing.JButton searchbtn;
    private javax.swing.JTextField txt_rec_name;
    private javax.swing.JTextField txtamount;
    private javax.swing.JTextField txtbankname;
    private javax.swing.JTextField txtcgst;
    private javax.swing.JTextField txtchequenum;
    private javax.swing.JComboBox<String> txtcourse_list;
    private javax.swing.JTextField txtddnum;
    private javax.swing.JTextField txtfromyear;
    private javax.swing.JTextField txthead;
    private javax.swing.JTextField txtrecieptnum;
    private javax.swing.JTextArea txtremark;
    private javax.swing.JTextField txtrollno;
    private javax.swing.JTextField txtsgst;
    private javax.swing.JTextField txtto;
    private javax.swing.JTextField txttot_in_words;
    private javax.swing.JTextField txttotal;
    // End of variables declaration//GEN-END:variables
}
