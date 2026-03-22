
package stockinventoryapp.UI;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import utils.functions;

/**
 *
 * @author DE LL
 */
public class CreateInvoice extends javax.swing.JPanel {

    functions f = new functions();
    
    public CreateInvoice() {
        initComponents();
        
        ///#############    REAL TIME CALCULATION FOR THE TOTAL AMOUNT  #############//
        jTextField_qty.getDocument().addDocumentListener(new QuantityDocumentListener());
        jTextField_unitPrice.getDocument().addDocumentListener(new UnitPriceDocumentListener());
       
        f.loadPayStatus(jComboBox_payment_stts);
        f.loadCustomers(jComboBox_cust_name);
        f.loadUsers(jComboBox_soldby);
        f.loadProducts(jComboBox_products);
        
    }
    
    ///#############    REAL TIME CALCULATION FOR THE TOTAL AMOUNT  #############//
    
        // Separate class for the QuantityDocumentListener
    private class QuantityDocumentListener implements DocumentListener {
        @Override
        public void insertUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty, jTextField_unitPrice, jTextField_totalAmount);
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty, jTextField_unitPrice, jTextField_totalAmount);
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty, jTextField_unitPrice, jTextField_totalAmount);
        }
    }
    
    
        // Separate class for the UnitPriceDocumentListener
    private class UnitPriceDocumentListener implements DocumentListener {
        @Override
        public void insertUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty, jTextField_unitPrice, jTextField_totalAmount);
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty, jTextField_unitPrice, jTextField_totalAmount);
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty, jTextField_unitPrice, jTextField_totalAmount);
        }
    }
    
    /////   END OF THE SUB CLASSES FOR THE REAL TIME CALCULATION OVER THE TOTAL AMOUNT////

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPanel_addRecord = new javax.swing.JPanel();
        jComboBox_cust_name = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox_products = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jTextField_qty = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField_unitPrice = new javax.swing.JTextField();
        jTextField_totalAmount = new javax.swing.JTextField();
        jComboBox_payment_stts = new javax.swing.JComboBox<>();
        jComboBox_soldby = new javax.swing.JComboBox<>();
        jButton_Save = new javax.swing.JButton();
        jDateChooser_orderDate = new com.toedter.calendar.JDateChooser();

        setBackground(new java.awt.Color(102, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/writing.png"))); // NOI18N
        jLabel2.setText("Create New Invoice");

        jPanel_addRecord.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_addRecord.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), null, new java.awt.Color(0, 0, 204), new java.awt.Color(204, 204, 204)));

        jComboBox_cust_name.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_cust_name.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_cust_name.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Customer" }));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Customer Name");

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Order Date");

        jComboBox_products.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_products.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_products.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Product" }));

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Product");

        jTextField_qty.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_qty.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_qty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_qtyActionPerformed(evt);
            }
        });

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Quantity");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Sold By");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Payment Status");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Total Amount");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Unit Price");

        jTextField_unitPrice.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_unitPrice.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_unitPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_unitPriceActionPerformed(evt);
            }
        });
        jTextField_unitPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_unitPriceKeyTyped(evt);
            }
        });

        jTextField_totalAmount.setEditable(false);
        jTextField_totalAmount.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_totalAmount.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_totalAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_totalAmountActionPerformed(evt);
            }
        });

        jComboBox_payment_stts.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_payment_stts.setForeground(new java.awt.Color(102, 102, 102));

        jComboBox_soldby.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_soldby.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_soldby.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select User" }));

        jButton_Save.setBackground(new java.awt.Color(36, 147, 36));
        jButton_Save.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Save.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Save.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/diskette.png"))); // NOI18N
        jButton_Save.setText("Save");
        jButton_Save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_SaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel_addRecordLayout = new javax.swing.GroupLayout(jPanel_addRecord);
        jPanel_addRecord.setLayout(jPanel_addRecordLayout);
        jPanel_addRecordLayout.setHorizontalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                            .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3)
                                .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                                    .addGap(4, 4, 4)
                                    .addComponent(jLabel4))
                                .addComponent(jLabel5))
                            .addGap(23, 23, 23))
                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING))
                    .addComponent(jLabel7)
                    .addComponent(jLabel9)
                    .addComponent(jLabel6)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField_qty)
                    .addComponent(jComboBox_products, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox_cust_name, javax.swing.GroupLayout.Alignment.TRAILING, 0, 223, Short.MAX_VALUE)
                    .addComponent(jTextField_unitPrice)
                    .addComponent(jTextField_totalAmount)
                    .addComponent(jComboBox_payment_stts, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox_soldby, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jDateChooser_orderDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(31, 31, 31))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addRecordLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton_Save, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(97, 97, 97))
        );
        jPanel_addRecordLayout.setVerticalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox_cust_name, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel3))
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jDateChooser_orderDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox_products, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(20, 20, 20)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5)
                    .addComponent(jTextField_qty, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextField_unitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(33, 33, 33))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addRecordLayout.createSequentialGroup()
                        .addComponent(jTextField_totalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox_payment_stts, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(15, 15, 15)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jComboBox_soldby, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jButton_Save)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(211, Short.MAX_VALUE)
                .addComponent(jPanel_addRecord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(193, 193, 193))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel_addRecord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField_qtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_qtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_qtyActionPerformed

    private void jTextField_unitPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_unitPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_unitPriceActionPerformed

    private void jButton_SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_SaveActionPerformed

        if (jTextField_qty.getText().isEmpty() || jTextField_unitPrice.getText().isEmpty()
                || jTextField_totalAmount.getText().isEmpty() || jDateChooser_orderDate.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Please fill all the required fields!");
        } else {

            try {

                //get the date from datechooser
                java.util.Date utilDate = jDateChooser_orderDate.getDate();
                java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

                f.newSale(
                        jComboBox_cust_name.getSelectedItem().toString(),
                        sqlDate,
                        jComboBox_products.getSelectedItem().toString(),
                        Integer.parseInt(jTextField_qty.getText()),
                        Double.parseDouble(jTextField_unitPrice.getText()),
                        Double.parseDouble(jTextField_totalAmount.getText()),
                        jComboBox_payment_stts.getSelectedItem().toString(),
                        jComboBox_soldby.getSelectedItem().toString(),
                        new InvoiceDetails().jTable_invoiceDet
                        );

                jTextField_qty.setText("");
                jTextField_unitPrice.setText("");
                jTextField_totalAmount.setText("");
                
            } catch (SQLException ex) {
                Logger.getLogger(CreateInvoice.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jButton_SaveActionPerformed

    private void jTextField_totalAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_totalAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_totalAmountActionPerformed

    private void jTextField_unitPriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_unitPriceKeyTyped


    }//GEN-LAST:event_jTextField_unitPriceKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Save;
    private javax.swing.JComboBox<String> jComboBox_cust_name;
    private javax.swing.JComboBox<String> jComboBox_payment_stts;
    private javax.swing.JComboBox<String> jComboBox_products;
    private javax.swing.JComboBox<String> jComboBox_soldby;
    private com.toedter.calendar.JDateChooser jDateChooser_orderDate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel_addRecord;
    private javax.swing.JTextField jTextField_qty;
    private javax.swing.JTextField jTextField_totalAmount;
    private javax.swing.JTextField jTextField_unitPrice;
    // End of variables declaration//GEN-END:variables
}
