/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.swaptechbyte_feesmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;

/**
 *
 * @author Admin
 */
public class searchRecordPage extends javax.swing.JFrame {

    /**
     * Creates new form searchRecordPage
     */
    public searchRecordPage() {
        initComponents();
        lblrecieptnumber.setVisible(true);
        txtrecieptnumber.setVisible(true);
//        lblrecievername.setVisible(false);
//        txtrecievername.setVisible(false);
        //lblsearchbyreceiptnumber.setVisible(false);
        lblsearchrecobyname.setVisible(true);
        pack();
        setResizable(false); // maximize बंद
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }
    
    
//    public void  searchRecord()
//    {   
//        String receiptNo = txtrecieptnumber.getText();
//        String recname=txtrecievername.getText();
//        
//        try
//        {
//           Class.forName("com.mysql.cj.jdbc.Driver");
//           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
//           Connection con=DriverManager.getConnection(url,"root","root");
//           String sql="";
//           PreparedStatement ps= null;
//           
//           if(!receiptNo.isEmpty())
//           {
//                sql = "SELECT * FROM course WHERE reciept_no = ?";
//                ps = con.prepareStatement(sql);
//                ps.setString(1, receiptNo);
//           }
//           else if(!recname.isEmpty())
//           {
//                sql = "SELECT * FROM course WHERE student_name = ?";
//                ps = con.prepareStatement(sql);
//                ps.setString(1, recname);
//           }
//           
//           if (ps != null)
//           {
//               ResultSet rs=ps.executeQuery(sql);
//               if(rs.next())
//               {
//                    receipt_name.setText(rs.getString("reciept_no"));
//                    paymentmod.setText(rs.getString("payment_mode"));
//                    chequenumber.setText(rs.getString("cheque_no"));
//                    ddnum.setText(rs.getString("dd_no"));
//                    bnkname.setText(rs.getString("bank_name"));
//                    recviname.setText(rs.getString("student_name"));
//                    fromyear.setText(rs.getString("year1"));
//                    toyear.setText(rs.getString("year2"));
//                    date.setText(rs.getString("date"));
//                    //gstnum2.setText(rs.getString(""));
//                    rollno.setText(rs.getString("roll_no"));
//                    course.setText(rs.getString("course_name"));
//                    //head.setText(rs.getString("head"));
//                    amount.setText(rs.getString("amount"));
//                    cgst1.setText(rs.getString("cgst"));
//                    sgst2.setText(rs.getString("sgst"));
//                    total.setText(rs.getString("total_amount"));
//                    totinwords.setText(rs.getString("total_in_words"));
//                    remarkname.setText(rs.getString("remark"));
//               }
//               
//             con.close();
//               
//           }
//          
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//    
    public void searchRecord() 
    {   
    String receiptNo = txtrecieptnumber.getText();
   //String recname = txtrecievername.getText();

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
        Connection con = DriverManager.getConnection(url, "root", "root");

        String sql = "";
        PreparedStatement ps = null;

        if (!receiptNo.isEmpty()) {
            sql = "SELECT * FROM fees_details WHERE reciept_no = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, receiptNo);
        }
//        } else if (!recname.isEmpty()) {
//            sql = "SELECT * FROM fees_details WHERE student_name = ?";
//            ps = con.prepareStatement(sql);
//            ps.setString(1, recname);
//        }

        if (ps != null) {
            ResultSet rs = ps.executeQuery();   // ✅ FIXED
            if (rs.next()) {
                receipt_name.setText(rs.getString("reciept_no"));
                paymentmod.setText(rs.getString("payment_mode"));
                chequenumber.setText(rs.getString("cheque_no"));
                ddnum.setText(rs.getString("dd_no"));
                bnkname.setText(rs.getString("bank_name"));
                recviname.setText(rs.getString("student_name"));
                fromyear.setText(rs.getString("year1"));
                toyear.setText(rs.getString("year2"));
                gstnum.setText(rs.getString("gstin"));
                date.setText(rs.getString("date"));
                rollno.setText(rs.getString("roll_no"));
                course.setText(rs.getString("course_name"));
                head.setText(rs.getString("course_name"));
                amount.setText(rs.getString("amount"));
                cgst1.setText(rs.getString("cgst"));
                sgst2.setText(rs.getString("sgst"));
                total.setText(rs.getString("total_amount"));
                totinwords.setText(rs.getString("total_in_words"));
                remarkname.setText(rs.getString("remark"));
            } else {
                // record not found
                searchlblerror.setText("No record found!");
                receipt_name.setText("");
                paymentmod.setText("");
                chequenumber.setText("");
                ddnum.setText("");
                bnkname.setText("");
                recviname.setText("");
                fromyear.setText("");
                toyear.setText("");
                date.setText("");
                rollno.setText("");
                course.setText("");
                amount.setText("");
                cgst1.setText("");
                sgst2.setText("");
                total.setText("");
                totinwords.setText("");
                remarkname.setText("");
                
            }

            con.close();
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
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
        jPanel3 = new javax.swing.JPanel();
        btnhome = new javax.swing.JButton();
        btnlogout = new javax.swing.JButton();
        viewcourse = new javax.swing.JButton();
        btnnewregis = new javax.swing.JButton();
        btnviewallrecord = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        lblsearch = new javax.swing.JLabel();
        btnsearch = new javax.swing.JButton();
        txtrecieptnumber = new javax.swing.JTextField();
        lblrecieptnumber = new javax.swing.JLabel();
        lblrecnum = new javax.swing.JLabel();
        lblmodpayment = new javax.swing.JLabel();
        lblddnumber = new javax.swing.JLabel();
        lblchecknumber = new javax.swing.JLabel();
        lblbname = new javax.swing.JLabel();
        lblcourse = new javax.swing.JLabel();
        lblgstin = new javax.swing.JLabel();
        lbldate = new javax.swing.JLabel();
        lblrcname = new javax.swing.JLabel();
        lblfromyear = new javax.swing.JLabel();
        lblrollnum = new javax.swing.JLabel();
        lblfromto = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        lblcgst = new javax.swing.JLabel();
        lblsgst = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        lbltotalword = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        remark = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lblsearchrecobyname = new javax.swing.JLabel();
        receipt_name = new javax.swing.JLabel();
        paymentmod = new javax.swing.JLabel();
        chequenumber = new javax.swing.JLabel();
        ddnum = new javax.swing.JLabel();
        bnkname = new javax.swing.JLabel();
        recviname = new javax.swing.JLabel();
        fromyear = new javax.swing.JLabel();
        toyear = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        head = new javax.swing.JLabel();
        gstnum = new javax.swing.JLabel();
        rollno = new javax.swing.JLabel();
        course = new javax.swing.JLabel();
        remarkname = new javax.swing.JLabel();
        amount = new javax.swing.JLabel();
        cgst1 = new javax.swing.JLabel();
        total = new javax.swing.JLabel();
        totinwords = new javax.swing.JLabel();
        sgst2 = new javax.swing.JLabel();
        searchlblerror = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(33, 0, 87));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnhome.setBackground(new java.awt.Color(44, 17, 82));
        btnhome.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnhome.setForeground(new java.awt.Color(255, 255, 255));
        btnhome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home.png"))); // NOI18N
        btnhome.setText("Home");
        btnhome.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnhome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnhomeActionPerformed(evt);
            }
        });
        jPanel3.add(btnhome, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, 170, 41));

        btnlogout.setBackground(new java.awt.Color(44, 17, 82));
        btnlogout.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnlogout.setForeground(new java.awt.Color(255, 255, 255));
        btnlogout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        btnlogout.setText("LogOut");
        btnlogout.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnlogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlogoutActionPerformed(evt);
            }
        });
        jPanel3.add(btnlogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 520, 170, 41));

        viewcourse.setBackground(new java.awt.Color(44, 17, 82));
        viewcourse.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        viewcourse.setForeground(new java.awt.Color(255, 255, 255));
        viewcourse.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/viewcourse.png"))); // NOI18N
        viewcourse.setText("View Courses");
        viewcourse.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        viewcourse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewcourseActionPerformed(evt);
            }
        });
        jPanel3.add(viewcourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, 170, 41));

        btnnewregis.setBackground(new java.awt.Color(44, 17, 82));
        btnnewregis.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnnewregis.setForeground(new java.awt.Color(255, 255, 255));
        btnnewregis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add.png"))); // NOI18N
        btnnewregis.setText("New Registration");
        btnnewregis.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnnewregis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnnewregisActionPerformed(evt);
            }
        });
        jPanel3.add(btnnewregis, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 170, 41));

        btnviewallrecord.setBackground(new java.awt.Color(44, 17, 82));
        btnviewallrecord.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnviewallrecord.setForeground(new java.awt.Color(255, 255, 255));
        btnviewallrecord.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/viewrecord.png"))); // NOI18N
        btnviewallrecord.setText("ViewAll Record");
        btnviewallrecord.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnviewallrecord.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnviewallrecordActionPerformed(evt);
            }
        });
        jPanel3.add(btnviewallrecord, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, 170, 41));

        btnback.setBackground(new java.awt.Color(44, 17, 82));
        btnback.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnback.setForeground(new java.awt.Color(255, 255, 255));
        btnback.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/back-arrow.png"))); // NOI18N
        btnback.setText("Back");
        btnback.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbackActionPerformed(evt);
            }
        });
        jPanel3.add(btnback, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 450, 170, 41));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 770));

        jPanel4.setBackground(new java.awt.Color(43, 0, 112));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblsearch.setFont(new java.awt.Font("Rockwell Condensed", 1, 36)); // NOI18N
        lblsearch.setForeground(java.awt.Color.white);
        lblsearch.setText("Search Record");
        jPanel4.add(lblsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, -1, -1));

        btnsearch.setText("Search");
        btnsearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsearchActionPerformed(evt);
            }
        });
        jPanel4.add(btnsearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 130, -1, -1));

        txtrecieptnumber.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jPanel4.add(txtrecieptnumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, 160, -1));

        lblrecieptnumber.setBackground(new java.awt.Color(204, 255, 255));
        lblrecieptnumber.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblrecieptnumber.setForeground(java.awt.Color.white);
        lblrecieptnumber.setText("Receipt Number :");
        jPanel4.add(lblrecieptnumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 130, 110, -1));

        lblrecnum.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblrecnum.setForeground(java.awt.Color.white);
        lblrecnum.setText("Reciept Number:");
        jPanel4.add(lblrecnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 210, 104, -1));

        lblmodpayment.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblmodpayment.setForeground(java.awt.Color.white);
        lblmodpayment.setText("Mode of Payment : ");
        jPanel4.add(lblmodpayment, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 240, 120, -1));

        lblddnumber.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblddnumber.setForeground(java.awt.Color.white);
        lblddnumber.setText("DD Number : ");
        jPanel4.add(lblddnumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 300, -1, -1));

        lblchecknumber.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblchecknumber.setForeground(java.awt.Color.white);
        lblchecknumber.setText("Cheque Number : ");
        jPanel4.add(lblchecknumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 270, -1, -1));

        lblbname.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblbname.setForeground(java.awt.Color.white);
        lblbname.setText("Bank Name : ");
        jPanel4.add(lblbname, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 340, 90, -1));

        lblcourse.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblcourse.setForeground(java.awt.Color.white);
        lblcourse.setText("Course : ");
        jPanel4.add(lblcourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 310, 60, -1));

        lblgstin.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblgstin.setForeground(java.awt.Color.white);
        lblgstin.setText("GSTIN");
        jPanel4.add(lblgstin, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 250, 50, -1));

        lbldate.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbldate.setForeground(java.awt.Color.white);
        lbldate.setText("Date : ");
        jPanel4.add(lbldate, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 220, 50, -1));

        lblrcname.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblrcname.setForeground(java.awt.Color.white);
        lblrcname.setText("Receiver Name :");
        jPanel4.add(lblrcname, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, 100, -1));

        lblfromyear.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblfromyear.setForeground(java.awt.Color.white);
        lblfromyear.setText("From year : ");
        jPanel4.add(lblfromyear, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, -1, -1));

        lblrollnum.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblrollnum.setForeground(java.awt.Color.white);
        lblrollnum.setText("Roll No. : ");
        jPanel4.add(lblrollnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 280, 70, -1));

        lblfromto.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblfromto.setForeground(java.awt.Color.white);
        lblfromto.setText("to");
        jPanel4.add(lblfromto, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 400, -1, -1));

        jLabel21.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jLabel21.setForeground(java.awt.Color.white);
        jLabel21.setText("Sr No.");
        jPanel4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 450, -1, -1));

        jSeparator3.setBackground(new java.awt.Color(153, 204, 255));
        jSeparator3.setForeground(new java.awt.Color(51, 204, 255));
        jPanel4.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 440, 550, 10));

        jSeparator1.setBackground(new java.awt.Color(0, 0, 204));
        jSeparator1.setForeground(new java.awt.Color(102, 204, 255));
        jPanel4.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 470, 550, 10));

        jLabel22.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jLabel22.setForeground(java.awt.Color.white);
        jLabel22.setText("Head");
        jPanel4.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 450, -1, -1));

        jLabel23.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jLabel23.setForeground(java.awt.Color.white);
        jLabel23.setText("Amount");
        jPanel4.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 450, -1, -1));

        lblcgst.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblcgst.setForeground(java.awt.Color.white);
        lblcgst.setText("CGST (7%)");
        jPanel4.add(lblcgst, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 510, -1, 20));

        lblsgst.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblsgst.setForeground(java.awt.Color.white);
        lblsgst.setText("SGST( 7%)");
        jPanel4.add(lblsgst, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 550, -1, 20));

        jLabel27.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jLabel27.setForeground(java.awt.Color.white);
        jLabel27.setText("Total = ");
        jPanel4.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 610, -1, 20));

        lbltotalword.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbltotalword.setForeground(java.awt.Color.white);
        lbltotalword.setText("Total In Words : ");
        jPanel4.add(lbltotalword, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 650, 110, 20));

        jSeparator2.setBackground(new java.awt.Color(0, 0, 204));
        jSeparator2.setForeground(new java.awt.Color(51, 204, 255));
        jPanel4.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 590, 180, 10));

        remark.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        remark.setForeground(java.awt.Color.white);
        remark.setText("Remark : ");
        jPanel4.add(remark, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 690, 70, 20));

        jLabel29.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jLabel29.setForeground(java.awt.Color.white);
        jLabel29.setText("Reciever Signature");
        jPanel4.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 730, -1, 20));

        lblsearchrecobyname.setBackground(new java.awt.Color(204, 255, 255));
        lblsearchrecobyname.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblsearchrecobyname.setForeground(java.awt.Color.white);
        lblsearchrecobyname.setText("Search record by name?");
        lblsearchrecobyname.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblsearchrecobynameMouseClicked(evt);
            }
        });
        jPanel4.add(lblsearchrecobyname, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 90, 180, -1));

        receipt_name.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        receipt_name.setForeground(java.awt.Color.white);
        jPanel4.add(receipt_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, 120, 20));

        paymentmod.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        paymentmod.setForeground(java.awt.Color.white);
        jPanel4.add(paymentmod, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 240, 120, 20));

        chequenumber.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        chequenumber.setForeground(java.awt.Color.white);
        jPanel4.add(chequenumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 270, 120, 20));

        ddnum.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        ddnum.setForeground(java.awt.Color.white);
        jPanel4.add(ddnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 300, 130, 20));

        bnkname.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        bnkname.setForeground(java.awt.Color.white);
        jPanel4.add(bnkname, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 340, 110, 20));

        recviname.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        recviname.setForeground(java.awt.Color.white);
        jPanel4.add(recviname, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 370, 110, 20));

        fromyear.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        fromyear.setForeground(java.awt.Color.white);
        jPanel4.add(fromyear, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 400, 50, 20));

        toyear.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        toyear.setForeground(java.awt.Color.white);
        jPanel4.add(toyear, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 400, 60, 20));

        date.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        date.setForeground(java.awt.Color.white);
        jPanel4.add(date, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 220, 150, 20));

        head.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        head.setForeground(java.awt.Color.white);
        jPanel4.add(head, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 480, 70, 20));

        gstnum.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        gstnum.setForeground(java.awt.Color.white);
        jPanel4.add(gstnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 250, 150, 20));

        rollno.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        rollno.setForeground(java.awt.Color.white);
        jPanel4.add(rollno, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 280, 150, 20));

        course.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        course.setForeground(java.awt.Color.white);
        jPanel4.add(course, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 310, 150, 20));

        remarkname.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        remarkname.setForeground(java.awt.Color.white);
        jPanel4.add(remarkname, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 690, 230, 60));

        amount.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        amount.setForeground(java.awt.Color.white);
        jPanel4.add(amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 480, 70, 20));

        cgst1.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        cgst1.setForeground(java.awt.Color.white);
        jPanel4.add(cgst1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 510, 70, 20));

        total.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        total.setForeground(java.awt.Color.white);
        jPanel4.add(total, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 610, 70, 20));

        totinwords.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        totinwords.setForeground(java.awt.Color.white);
        jPanel4.add(totinwords, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 650, 230, 20));

        sgst2.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        sgst2.setForeground(java.awt.Color.white);
        jPanel4.add(sgst2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 550, 70, 20));

        searchlblerror.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        searchlblerror.setForeground(new java.awt.Color(255, 51, 51));
        jPanel4.add(searchlblerror, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, 230, 20));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/searchlogo.png"))); // NOI18N
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 10, 70, 70));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, 610, 770));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnhomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnhomeActionPerformed
        HomePage hm=new HomePage();
        hm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnhomeActionPerformed

    private void btnlogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogoutActionPerformed
       loginp lp=new loginp();
       lp.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_btnlogoutActionPerformed

    private void viewcourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewcourseActionPerformed
        // TODO add your handling code here:
        Viewcoursepage vc=new Viewcoursepage();
        vc.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_viewcourseActionPerformed

    private void btnnewregisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnewregisActionPerformed
        AddFees af=new AddFees();
        af.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnnewregisActionPerformed

    private void btnviewallrecordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnviewallrecordActionPerformed
        // TODO add your handling code here:
        ViewAllRecords vr=new ViewAllRecords();
        vr.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnviewallrecordActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
      HomePage hm=new HomePage();
        hm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnbackActionPerformed

    private void lblsearchrecobynameMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblsearchrecobynameMouseClicked
       
            searchrecordbyname srbn=new searchrecordbyname();
            srbn.setVisible(true);
            this.dispose(); 
        
        
    }//GEN-LAST:event_lblsearchrecobynameMouseClicked

    private void btnsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsearchActionPerformed
        searchRecord();
    }//GEN-LAST:event_btnsearchActionPerformed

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
            java.util.logging.Logger.getLogger(searchRecordPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(searchRecordPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(searchRecordPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(searchRecordPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new searchRecordPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel amount;
    private javax.swing.JLabel bnkname;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnhome;
    private javax.swing.JButton btnlogout;
    private javax.swing.JButton btnnewregis;
    private javax.swing.JButton btnsearch;
    private javax.swing.JButton btnviewallrecord;
    private javax.swing.JLabel cgst1;
    private javax.swing.JLabel chequenumber;
    private javax.swing.JLabel course;
    private javax.swing.JLabel date;
    private javax.swing.JLabel ddnum;
    private javax.swing.JLabel fromyear;
    private javax.swing.JLabel gstnum;
    private javax.swing.JLabel head;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JLabel lblbname;
    private javax.swing.JLabel lblcgst;
    private javax.swing.JLabel lblchecknumber;
    private javax.swing.JLabel lblcourse;
    private javax.swing.JLabel lbldate;
    private javax.swing.JLabel lblddnumber;
    private javax.swing.JLabel lblfromto;
    private javax.swing.JLabel lblfromyear;
    private javax.swing.JLabel lblgstin;
    private javax.swing.JLabel lblmodpayment;
    private javax.swing.JLabel lblrcname;
    private javax.swing.JLabel lblrecieptnumber;
    private javax.swing.JLabel lblrecnum;
    private javax.swing.JLabel lblrollnum;
    private javax.swing.JLabel lblsearch;
    private javax.swing.JLabel lblsearchrecobyname;
    private javax.swing.JLabel lblsgst;
    private javax.swing.JLabel lbltotalword;
    private javax.swing.JLabel paymentmod;
    private javax.swing.JLabel receipt_name;
    private javax.swing.JLabel recviname;
    private javax.swing.JLabel remark;
    private javax.swing.JLabel remarkname;
    private javax.swing.JLabel rollno;
    private javax.swing.JLabel searchlblerror;
    private javax.swing.JLabel sgst2;
    private javax.swing.JLabel total;
    private javax.swing.JLabel totinwords;
    private javax.swing.JLabel toyear;
    private javax.swing.JTextField txtrecieptnumber;
    private javax.swing.JButton viewcourse;
    // End of variables declaration//GEN-END:variables
}
