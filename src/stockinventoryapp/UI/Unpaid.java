/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package stockinventoryapp.UI;

import java.awt.event.ItemEvent;
import java.util.Date;
import utils.functions;
/**
 *
 * @author DE LL
 */
public class Unpaid extends javax.swing.JPanel {


    functions f= new functions();
    
    public Unpaid() {
        initComponents();
        f.populateJTable_paid(jTable_invoiceDet, jComboBox_cus_name_srch,"No");

        f.loadCustomer(jComboBox_cus_name_srch);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel_title = new javax.swing.JLabel();
        jComboBox_cus_name_srch = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        jPanel_loadcustdata = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable_invoiceDet = new javax.swing.JTable();
        jLabel_total_nr = new javax.swing.JLabel();
        jLabel_total_ = new javax.swing.JLabel();

        setBackground(new java.awt.Color(102, 102, 102));

        jLabel_title.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel_title.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_title.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/eye.png"))); // NOI18N
        jLabel_title.setText("Unpaid");

        jComboBox_cus_name_srch.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_cus_name_srch.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_cus_name_srch.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Customer" }));
        jComboBox_cus_name_srch.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox_cus_name_srchItemStateChanged(evt);
            }
        });

        jLabel19.setBackground(new java.awt.Color(0, 0, 0));
        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/loupe.png"))); // NOI18N
        jLabel19.setText("Select Customer");

        jPanel_loadcustdata.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_loadcustdata.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), null, new java.awt.Color(0, 0, 204), new java.awt.Color(204, 204, 204)));

        jTable_invoiceDet.setBackground(new java.awt.Color(102, 102, 102));
        jTable_invoiceDet.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jTable_invoiceDet.setForeground(new java.awt.Color(255, 255, 255));
        jTable_invoiceDet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jTable_invoiceDet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_invoiceDetMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable_invoiceDet);

        javax.swing.GroupLayout jPanel_loadcustdataLayout = new javax.swing.GroupLayout(jPanel_loadcustdata);
        jPanel_loadcustdata.setLayout(jPanel_loadcustdataLayout);
        jPanel_loadcustdataLayout.setHorizontalGroup(
            jPanel_loadcustdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 749, Short.MAX_VALUE)
        );
        jPanel_loadcustdataLayout.setVerticalGroup(
            jPanel_loadcustdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_loadcustdataLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jLabel_total_nr.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_total_nr.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_total_nr.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_total_nr.setText("0.00");

        jLabel_total_.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_total_.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_total_.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_total_.setText("Total:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel_total_)
                .addGap(18, 18, 18)
                .addComponent(jLabel_total_nr)
                .addGap(80, 80, 80))
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel_title)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel19)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox_cus_name_srch, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel_loadcustdata, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel_title)
                    .addComponent(jLabel19)
                    .addComponent(jComboBox_cus_name_srch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addComponent(jPanel_loadcustdata, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel_total_)
                    .addComponent(jLabel_total_nr))
                .addContainerGap(126, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox_cus_name_srchItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_cus_name_srchItemStateChanged
        if (evt.getStateChange() == ItemEvent.SELECTED) {
            f.populateJTable_paid(jTable_invoiceDet, jComboBox_cus_name_srch, "No");

            //count the sales column
          

//            if (selectedRowIndex != -1) {  // Checking if a row is selected
//                // Retrieving the values from the selected row
//                Object productName = jTable_stock_details.getValueAt(selectedRowIndex, 1);
//
//                // Populating the value into the textbox
//                jTextField_product.setText(productName.toString());
//
//            }


        }
    }//GEN-LAST:event_jComboBox_cus_name_srchItemStateChanged

    private void jTable_invoiceDetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_invoiceDetMouseClicked

    }//GEN-LAST:event_jTable_invoiceDetMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jComboBox_cus_name_srch;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel_title;
    private javax.swing.JLabel jLabel_total_;
    private javax.swing.JLabel jLabel_total_nr;
    private javax.swing.JPanel jPanel_loadcustdata;
    private javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JTable jTable_invoiceDet;
    // End of variables declaration//GEN-END:variables
}
