/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.swaptechbyte_feesmanagementsystem;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author Admin
 */
public class ViewReportPage extends javax.swing.JFrame {

    /**
     * Creates new form ViewReportPage
     */
    public ViewReportPage() {
        initComponents();
        pack();
        setResizable(false); // maximize बंद
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        fillcombobox();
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
               combocourse.addItem(rs.getString("cname"));
           }   
           
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public void SetRecordtoTable()
    {
        String cname=combocourse.getSelectedItem().toString();
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        String fromDate=dateFormat.format(fromdate.getDate());
        String toDate=dateFormat.format(todate.getDate());
        Float totalamount=0.0f;
         try
         {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
            Connection con = DriverManager.getConnection(url, "root", "root");
            String sql="SELECT * FROM fees_details WHERE date BETWEEN ? AND ? AND course_name = ?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1, fromDate);
            ps.setString(2, toDate);
            ps.setString(3, cname);
            ResultSet rs=ps.executeQuery();
            ResultSetMetaData rsmd=rs.getMetaData();
            while(rs.next())
            {
                String receipt_no=rs.getString("reciept_no");
                String rollNo=rs.getString("roll_no");
                String studentName=rs.getString("student_name");
                String coursename=rs.getString("course_name");
                String bnkname=rs.getString("bank_name");
                float amount=rs.getFloat("total_amount");
                Date date=rs.getDate("date");
                
                totalamount=totalamount+amount;
                Object []obj={receipt_no,rollNo,studentName,coursename, bnkname, amount,date};
                DefaultTableModel model=(DefaultTableModel)Reporttable.getModel();
                model.addRow(obj);
                
            }
            lblcourseselected.setText(cname);
            lbltotalamount.setText(totalamount.toString());
            totalinwords.setText(NumberToWordsConverter.convert(totalamount.intValue()));
         }
         catch(Exception ex)
         {
             ex.printStackTrace();
         }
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
    
    public void clearTable()
    {
         DefaultTableModel model=(DefaultTableModel)Reporttable.getModel();
         model.setRowCount(1);
    }

    
    public void ExporttoExcel()
    {
        XSSFWorkbook wb=new XSSFWorkbook();
        XSSFSheet ws=wb.createSheet();
        DefaultTableModel model=(DefaultTableModel)Reporttable.getModel();
        TreeMap<String, Object[]> map=new TreeMap<>();
        
        map.put("0",new Object[]{model.getColumnName(0),
                                    model.getColumnName(1),
                                    model.getColumnName(2),
                                    model.getColumnName(3),
                                    model.getColumnName(4),
                                    model.getColumnName(5),
                                    model.getColumnName(6)});                                   
        
       
        
        for (int i = 1; i < model.getRowCount(); i++) {
            
            map.put(Integer.toString(i),new Object[]{model.getValueAt(i, 0),
                                                    model.getValueAt(i, 1),
                                                    model.getValueAt(i, 2),
                                                    model.getValueAt(i, 3),
                                                    model.getValueAt(i, 4),
                                                    model.getValueAt(i, 5),
                                                    model.getValueAt(i, 6)
        });
            
        }
         Set<String> id =map.keySet();
         XSSFRow fRow;
         int rowId=0;
         for(String key:id){
             fRow=ws.createRow(rowId++);
             Object[] value=map.get(key);
             
             int cellId=0;
             for(Object object:value){
                 XSSFCell cell=fRow.createCell(cellId++);
                 cell.setCellValue(object.toString());
             }
             
         }
         //try with resource concept
         try(FileOutputStream fos=new FileOutputStream(new File(txt_filepath.getText()))){
             
             wb.write(fos);
             JOptionPane.showMessageDialog(this,"File Exported Successfully : "+txt_filepath.getText());
             
         }catch(Exception ex)
         {
             ex.printStackTrace();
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

        jPanel3 = new javax.swing.JPanel();
        btnhome = new javax.swing.JButton();
        btnlogout = new javax.swing.JButton();
        viewrecords = new javax.swing.JButton();
        btnnewregis = new javax.swing.JButton();
        btnviewallrecord = new javax.swing.JButton();
        btnback = new javax.swing.JButton();
        btncourselist1 = new javax.swing.JButton();
        EditCourses1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        lblreport = new javax.swing.JLabel();
        lbltodate = new javax.swing.JLabel();
        combocourse = new javax.swing.JComboBox<>();
        lblselectdate = new javax.swing.JLabel();
        lblfromdate = new javax.swing.JLabel();
        fromdate = new com.toedter.calendar.JDateChooser();
        todate = new com.toedter.calendar.JDateChooser();
        txt_filepath = new javax.swing.JTextField();
        btnsubmit = new javax.swing.JButton();
        btnprint = new javax.swing.JButton();
        btnbrowse = new javax.swing.JButton();
        btnimportexcel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Reporttable = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        totalinwords = new javax.swing.JLabel();
        lblcourseselected = new javax.swing.JLabel();
        lbltotalamount = new javax.swing.JLabel();
        lblcourseselect = new javax.swing.JLabel();
        totalamount = new javax.swing.JLabel();
        lbltotalinword = new javax.swing.JLabel();
        lblselectcourse1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(33, 0, 87));
        jPanel3.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jPanel3AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnhome.setBackground(new java.awt.Color(44, 17, 82));
        btnhome.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnhome.setForeground(new java.awt.Color(255, 255, 255));
        btnhome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/home.png"))); // NOI18N
        btnhome.setText("Home");
        btnhome.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnhome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnhomeActionPerformed(evt);
            }
        });
        jPanel3.add(btnhome, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 170, 41));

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
        jPanel3.add(btnlogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 630, 170, 41));

        viewrecords.setBackground(new java.awt.Color(44, 17, 82));
        viewrecords.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        viewrecords.setForeground(new java.awt.Color(255, 255, 255));
        viewrecords.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/viewrecord.png"))); // NOI18N
        viewrecords.setText("View All Records");
        viewrecords.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        viewrecords.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewrecordsActionPerformed(evt);
            }
        });
        jPanel3.add(viewrecords, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 510, 170, 41));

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
        jPanel3.add(btnnewregis, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 170, 41));

        btnviewallrecord.setBackground(new java.awt.Color(44, 17, 82));
        btnviewallrecord.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btnviewallrecord.setForeground(new java.awt.Color(255, 255, 255));
        btnviewallrecord.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnsearch.png"))); // NOI18N
        btnviewallrecord.setText("Search Records");
        btnviewallrecord.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btnviewallrecord.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnviewallrecordActionPerformed(evt);
            }
        });
        jPanel3.add(btnviewallrecord, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 170, 41));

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
        jPanel3.add(btnback, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, 170, 41));

        btncourselist1.setBackground(new java.awt.Color(44, 17, 82));
        btncourselist1.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        btncourselist1.setForeground(new java.awt.Color(255, 255, 255));
        btncourselist1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/viewcourse.png"))); // NOI18N
        btncourselist1.setText("View Courses");
        btncourselist1.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        btncourselist1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncourselist1ActionPerformed(evt);
            }
        });
        jPanel3.add(btncourselist1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 170, 41));

        EditCourses1.setBackground(new java.awt.Color(44, 17, 82));
        EditCourses1.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        EditCourses1.setForeground(new java.awt.Color(255, 255, 255));
        EditCourses1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnsearch.png"))); // NOI18N
        EditCourses1.setText("Edit Course");
        EditCourses1.setBorder(javax.swing.BorderFactory.createEtchedBorder(java.awt.Color.white, java.awt.Color.white));
        EditCourses1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditCourses1ActionPerformed(evt);
            }
        });
        jPanel3.add(EditCourses1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 440, 170, 41));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 770));

        jPanel1.setBackground(new java.awt.Color(43, 0, 112));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblreport.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        lblreport.setForeground(new java.awt.Color(255, 255, 255));
        lblreport.setText("Report");
        jPanel1.add(lblreport, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 30, 70, -1));

        lbltodate.setBackground(new java.awt.Color(255, 255, 255));
        lbltodate.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbltodate.setForeground(new java.awt.Color(255, 255, 255));
        lbltodate.setText("To Date :");
        jPanel1.add(lbltodate, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 180, 60, -1));

        combocourse.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        jPanel1.add(combocourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 130, 160, -1));

        lblselectdate.setBackground(new java.awt.Color(255, 255, 255));
        lblselectdate.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblselectdate.setForeground(new java.awt.Color(255, 255, 255));
        lblselectdate.setText("Select Date : ");
        jPanel1.add(lblselectdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, -1, -1));

        lblfromdate.setBackground(new java.awt.Color(255, 255, 255));
        lblfromdate.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblfromdate.setForeground(new java.awt.Color(255, 255, 255));
        lblfromdate.setText("From Date : ");
        jPanel1.add(lblfromdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 180, 80, -1));
        jPanel1.add(fromdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 130, -1));
        jPanel1.add(todate, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 180, 130, -1));
        jPanel1.add(txt_filepath, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 260, -1));

        btnsubmit.setText("submit");
        btnsubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsubmitActionPerformed(evt);
            }
        });
        jPanel1.add(btnsubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, -1, -1));

        btnprint.setText("Print");
        btnprint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnprintActionPerformed(evt);
            }
        });
        jPanel1.add(btnprint, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 220, -1, -1));

        btnbrowse.setText("Browse");
        btnbrowse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbrowseActionPerformed(evt);
            }
        });
        jPanel1.add(btnbrowse, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 260, -1, -1));

        btnimportexcel.setText("Import to Excel");
        btnimportexcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnimportexcelActionPerformed(evt);
            }
        });
        jPanel1.add(btnimportexcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 260, 180, -1));

        Reporttable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Reciept No.", "Roll No.", "Student Name", "Course", "Bank Name", "Amount", "Date"
            }
        ));
        jScrollPane1.setViewportView(Reporttable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 940, -1));

        jPanel2.setBackground(new java.awt.Color(73, 25, 130));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        totalinwords.setBackground(new java.awt.Color(255, 255, 255));
        totalinwords.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        totalinwords.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(totalinwords, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 330, 20));

        lblcourseselected.setBackground(new java.awt.Color(255, 255, 255));
        lblcourseselected.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblcourseselected.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(lblcourseselected, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 20, 200, 20));

        lbltotalamount.setBackground(new java.awt.Color(255, 255, 255));
        lbltotalamount.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbltotalamount.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(lbltotalamount, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 60, 160, 20));

        lblcourseselect.setBackground(new java.awt.Color(255, 255, 255));
        lblcourseselect.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblcourseselect.setForeground(new java.awt.Color(255, 255, 255));
        lblcourseselect.setText("Course Selected :");
        jPanel2.add(lblcourseselect, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 100, -1));

        totalamount.setBackground(new java.awt.Color(255, 255, 255));
        totalamount.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        totalamount.setForeground(new java.awt.Color(255, 255, 255));
        totalamount.setText("Total Amount Collected : ");
        jPanel2.add(totalamount, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 170, -1));

        lbltotalinword.setBackground(new java.awt.Color(255, 255, 255));
        lbltotalinword.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbltotalinword.setForeground(new java.awt.Color(255, 255, 255));
        lbltotalinword.setText("Total In Words : ");
        jPanel2.add(lbltotalinword, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 110, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 120, 360, 190));

        lblselectcourse1.setBackground(new java.awt.Color(255, 255, 255));
        lblselectcourse1.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lblselectcourse1.setForeground(new java.awt.Color(255, 255, 255));
        lblselectcourse1.setText("Select Course :");
        jPanel1.add(lblselectcourse1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 100, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/report.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 10, 70, 70));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, 960, 770));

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

    private void viewrecordsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewrecordsActionPerformed
        // TODO add your handling code here:
        ViewAllRecords vr=new ViewAllRecords();
        vr.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_viewrecordsActionPerformed

    private void btnnewregisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnewregisActionPerformed
        AddFees af=new AddFees();
        af.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnnewregisActionPerformed

    private void btnviewallrecordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnviewallrecordActionPerformed
        searchrecordbyname srbn=new searchrecordbyname();
        srbn.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnviewallrecordActionPerformed

    private void btnbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbackActionPerformed
       HomePage hm=new HomePage();
        hm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnbackActionPerformed

    private void btnsubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsubmitActionPerformed
        clearTable();
        SetRecordtoTable();
    }//GEN-LAST:event_btnsubmitActionPerformed

    private void btnprintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnprintActionPerformed
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        String fromDate=dateFormat.format(fromdate.getDate());
        String toDate=dateFormat.format(todate.getDate());
        
        MessageFormat header=new MessageFormat("Report Form"+fromDate+"To"+toDate);
        MessageFormat footer=new MessageFormat("page{0,number,integer}");
        try{
            Reporttable.print(JTable.PrintMode.FIT_WIDTH,header, footer);
        }catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnprintActionPerformed

    private void btncourselist1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncourselist1ActionPerformed
        // TODO add your handling code here:
        Viewcoursepage vcp=new Viewcoursepage();
        vcp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btncourselist1ActionPerformed

    private void EditCourses1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditCourses1ActionPerformed
        // TODO add your handling code here:
        Edit_CoursePage ecp=new Edit_CoursePage();
        ecp.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_EditCourses1ActionPerformed

    private void jPanel3AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jPanel3AncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel3AncestorAdded

    private void btnbrowseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbrowseActionPerformed
        // TODO add your handling code here:
        JFileChooser filechooser=new JFileChooser();
        filechooser.showOpenDialog(this);
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd");
        String Date=dateFormat.format(new Date());
        try{
            File f=filechooser.getSelectedFile();
            String path=f.getAbsolutePath();
            path=path+"_"+Date+".xlsx";
            txt_filepath.setText(path);
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnbrowseActionPerformed

    private void btnimportexcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnimportexcelActionPerformed
        ExporttoExcel();
    }//GEN-LAST:event_btnimportexcelActionPerformed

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
            java.util.logging.Logger.getLogger(ViewReportPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewReportPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewReportPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewReportPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewReportPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EditCourses1;
    private javax.swing.JTable Reporttable;
    private javax.swing.JButton btnback;
    private javax.swing.JButton btnbrowse;
    private javax.swing.JButton btncourselist1;
    private javax.swing.JButton btnhome;
    private javax.swing.JButton btnimportexcel;
    private javax.swing.JButton btnlogout;
    private javax.swing.JButton btnnewregis;
    private javax.swing.JButton btnprint;
    private javax.swing.JButton btnsubmit;
    private javax.swing.JButton btnviewallrecord;
    private javax.swing.JComboBox<String> combocourse;
    private com.toedter.calendar.JDateChooser fromdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblcourseselect;
    private javax.swing.JLabel lblcourseselected;
    private javax.swing.JLabel lblfromdate;
    private javax.swing.JLabel lblreport;
    private javax.swing.JLabel lblselectcourse1;
    private javax.swing.JLabel lblselectdate;
    private javax.swing.JLabel lbltodate;
    private javax.swing.JLabel lbltotalamount;
    private javax.swing.JLabel lbltotalinword;
    private com.toedter.calendar.JDateChooser todate;
    private javax.swing.JLabel totalamount;
    private javax.swing.JLabel totalinwords;
    private javax.swing.JTextField txt_filepath;
    private javax.swing.JButton viewrecords;
    // End of variables declaration//GEN-END:variables
}
