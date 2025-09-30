/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.swaptechbyte_feesmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.UIManager.getInt;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author Admin
 */
public class Edit_CoursePage extends javax.swing.JFrame {

    /**
     * Creates new form Edit_CoursePage
     */
    public Edit_CoursePage() {
        initComponents();
        pack();
        setResizable(false); // maximize बंद
        this.setLocationRelativeTo(null);
        int cid=callcourseid();
        cid++;
        txt_course_id.setText(Integer.toString(cid));
        Viewtabledata();
        pack();
        setResizable(false); // maximize बंद
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }

    
    
    
    
    String coursename, coursecost;
    void Addcourse()
    {
        coursename=txt_course_name.getText();
        coursecost=txt_course_cost.getText();
        String status="";
        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           String sql="insert into course values(?,?,?)";
           PreparedStatement ps=con.prepareStatement(sql);
           ps.setInt(1,getcourseid());
           ps.setString(2, coursename);
           ps.setString(3, coursecost);
           
           int i=ps.executeUpdate();
           if(i>0)
           {
               JOptionPane.showMessageDialog(this, "Course Added successfully..");
               Viewtabledata();
               getcourseid();
               txt_course_name.setText("");
               txt_course_cost.setText("");
           }
           else
           {
                JOptionPane.showMessageDialog(this, "Course not inserted....");

           }
           con.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    int id=0;
    int getcourseid()
    {
        ResultSet rs=null;
         try
       {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           String sql="select max(id) from course";
           Statement st=con.createStatement();
           rs=st.executeQuery(sql);
           while(rs.next())
           {
               id=rs.getInt(1);
               id++;
               
           }
           txt_course_id.setText(String.valueOf(id));
           con.close();

       }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return id;
    }
    
    void updatecourse()
    {
        coursename = txt_course_name.getText();
        coursecost = txt_course_cost.getText();
        String status = "";
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
            Connection con = DriverManager.getConnection(url, "root", "root");

           
            int courseid = Integer.parseInt(txt_course_id.getText()); // एक textfield ठेव ID साठी

            String sql = "UPDATE course SET cname = ?, cost = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, coursename);
            ps.setString(2, coursecost);
            ps.setInt(3, courseid);

            int i = ps.executeUpdate();
            if (i > 0)
            {
                JOptionPane.showMessageDialog(this, "Course Updated successfully..");
                Viewtabledata(); 
                txt_course_id.setText("");
                txt_course_name.setText("");
                txt_course_cost.setText("");
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Course not updated....");
            }
            con.close();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    
    void deletecourse()
    {
        try
{
    Class.forName("com.mysql.cj.jdbc.Driver");
    String url = "jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
    Connection con = DriverManager.getConnection(url, "root", "root");

  
    int courseid = Integer.parseInt(txt_course_id.getText());

    String sql = "DELETE FROM course WHERE id = ?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, courseid);

    int i = ps.executeUpdate();
    if (i > 0)
    {
        JOptionPane.showMessageDialog(this, "Course Deleted successfully..");
        Viewtabledata();  
        txt_course_id.setText("");
        txt_course_name.setText("");
        txt_course_cost.setText("");
        getcourseid();
    }
    else
    {
        JOptionPane.showMessageDialog(this, "Course not found / not deleted....");
    }
    con.close();
}
catch(Exception e)
{
    e.printStackTrace();
}

    }
    
    void Viewtabledata()
    {
        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           String sql="select * from course";
           PreparedStatement ps=con.prepareStatement(sql);
           ResultSet rs=ps.executeQuery(sql);
           ResultSetMetaData rsmd=rs.getMetaData();
           DefaultTableModel model=(DefaultTableModel) tblcourses.getModel();
           model.setRowCount(0);
           int cols=rsmd.getColumnCount();
           String[] colname=new String[cols];
           for(int i=0;i<cols; i++)
           {
               colname[i]=rsmd.getColumnName(i+1);
               model.setColumnIdentifiers(colname);
           }
           String Id,cname,cost;
           while(rs.next())
           {
               Id=rs.getString(1);
               cname=rs.getString(2);
               cost=rs.getString(3);
               String[] row={Id,cname,cost};
               model.addRow(row);
           }
           con.close();
                   
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public int callcourseid()
    {
        int rno=0;
        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
           String url="jdbc:mysql://localhost:3306/stfmdb?zeroDateTimeBehavior=CONVERT_TO_NULL";
           Connection con=DriverManager.getConnection(url,"root","root");
           PreparedStatement ps=con.prepareStatement("select max(Id) from course");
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
    
    boolean validation()
    {
        if(txt_course_name.getText().equals("") || txt_course_cost.getText().equals(""))
        {
            lblerrorupdate.setText("*Please fill Course Name and Cost");
            return false;
        }
        return true;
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
        lblupdatecoursetitle = new javax.swing.JLabel();
        titbackicon = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lbl_course_id = new javax.swing.JLabel();
        lbl_course_name = new javax.swing.JLabel();
        lbl_course_cost = new javax.swing.JLabel();
        txt_course_id = new javax.swing.JTextField();
        txt_course_cost = new javax.swing.JTextField();
        txt_course_name = new javax.swing.JTextField();
        btn_delete = new javax.swing.JButton();
        btn_add = new javax.swing.JButton();
        btn_update = new javax.swing.JButton();
        lblerrorupdate = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblcourses = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(33, 0, 87));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblupdatecoursetitle.setBackground(new java.awt.Color(255, 255, 255));
        lblupdatecoursetitle.setFont(new java.awt.Font("Rockwell Condensed", 1, 36)); // NOI18N
        lblupdatecoursetitle.setForeground(new java.awt.Color(255, 255, 255));
        lblupdatecoursetitle.setText("Update Course");
        jPanel1.add(lblupdatecoursetitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(393, 6, 215, 49));

        titbackicon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/back.png"))); // NOI18N
        titbackicon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                titbackiconMouseClicked(evt);
            }
        });
        jPanel1.add(titbackicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 10, 40, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 70));

        jPanel2.setBackground(new java.awt.Color(33, 0, 87));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_course_id.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbl_course_id.setForeground(new java.awt.Color(255, 255, 255));
        lbl_course_id.setText("Course Id :");
        jPanel2.add(lbl_course_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 81, 65, -1));

        lbl_course_name.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbl_course_name.setForeground(new java.awt.Color(255, 255, 255));
        lbl_course_name.setText("Course Name :");
        jPanel2.add(lbl_course_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 132, -1, -1));

        lbl_course_cost.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        lbl_course_cost.setForeground(new java.awt.Color(255, 255, 255));
        lbl_course_cost.setText("Course Cost :");
        jPanel2.add(lbl_course_cost, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 179, 85, -1));
        jPanel2.add(txt_course_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, 170, -1));

        txt_course_cost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_course_costActionPerformed(evt);
            }
        });
        jPanel2.add(txt_course_cost, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 180, 170, -1));
        jPanel2.add(txt_course_name, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 130, 170, -1));

        btn_delete.setBackground(new java.awt.Color(44, 17, 82));
        btn_delete.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        btn_delete.setForeground(new java.awt.Color(255, 255, 255));
        btn_delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/delete.png"))); // NOI18N
        btn_delete.setText("Delete");
        btn_delete.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.white, java.awt.Color.white, null));
        btn_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_deleteActionPerformed(evt);
            }
        });
        jPanel2.add(btn_delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 250, 100, 30));

        btn_add.setBackground(new java.awt.Color(44, 17, 82));
        btn_add.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        btn_add.setForeground(new java.awt.Color(255, 255, 255));
        btn_add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/addbtn.png"))); // NOI18N
        btn_add.setText("Add");
        btn_add.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.white, java.awt.Color.white, null));
        btn_add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_addActionPerformed(evt);
            }
        });
        jPanel2.add(btn_add, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 90, 30));

        btn_update.setBackground(new java.awt.Color(44, 17, 82));
        btn_update.setFont(new java.awt.Font("Rockwell Condensed", 1, 14)); // NOI18N
        btn_update.setForeground(new java.awt.Color(255, 255, 255));
        btn_update.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/update.png"))); // NOI18N
        btn_update.setText("Update");
        btn_update.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.white, java.awt.Color.white, null));
        btn_update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_updateActionPerformed(evt);
            }
        });
        jPanel2.add(btn_update, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 250, 100, 30));

        lblerrorupdate.setForeground(new java.awt.Color(255, 51, 51));
        jPanel2.add(lblerrorupdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 250, 20));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 410, 460));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        tblcourses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tblcourses.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblcoursesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblcourses);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 530, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 70, 530, 460));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void titbackiconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_titbackiconMouseClicked
        AddFees af=new AddFees();
        af.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_titbackiconMouseClicked

    private void txt_course_costActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_course_costActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_course_costActionPerformed

    private void btn_addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addActionPerformed
        
        if(validation())
        {
            Addcourse();
            lblerrorupdate.setText("");
            tblcourses.repaint();
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Validation Issues.");
        }
    }//GEN-LAST:event_btn_addActionPerformed

    private void tblcoursesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblcoursesMouseClicked
            DefaultTableModel model=(DefaultTableModel) tblcourses.getModel();
            int selectrowindex=tblcourses.getSelectedRow();
            txt_course_id.setText(model.getValueAt(selectrowindex, 0).toString());
            txt_course_name.setText(model.getValueAt(selectrowindex, 1).toString());
            txt_course_cost.setText(model.getValueAt(selectrowindex, 2).toString());
    }//GEN-LAST:event_tblcoursesMouseClicked

    private void btn_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_updateActionPerformed
        updatecourse();
    }//GEN-LAST:event_btn_updateActionPerformed

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_deleteActionPerformed
        deletecourse();
    }//GEN-LAST:event_btn_deleteActionPerformed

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
            java.util.logging.Logger.getLogger(Edit_CoursePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Edit_CoursePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Edit_CoursePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Edit_CoursePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Edit_CoursePage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_add;
    private javax.swing.JButton btn_delete;
    private javax.swing.JButton btn_update;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_course_cost;
    private javax.swing.JLabel lbl_course_id;
    private javax.swing.JLabel lbl_course_name;
    private javax.swing.JLabel lblerrorupdate;
    private javax.swing.JLabel lblupdatecoursetitle;
    private javax.swing.JTable tblcourses;
    private javax.swing.JLabel titbackicon;
    private javax.swing.JTextField txt_course_cost;
    private javax.swing.JTextField txt_course_id;
    private javax.swing.JTextField txt_course_name;
    // End of variables declaration//GEN-END:variables
}
