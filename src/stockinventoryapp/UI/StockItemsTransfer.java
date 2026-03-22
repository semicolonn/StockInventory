package stockinventoryapp.UI;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import javax.swing.JOptionPane;
import utils.functions;

public class StockItemsTransfer extends javax.swing.JPanel {

    functions f = new functions();

    public StockItemsTransfer() {
        initComponents();

        f.populateJTable(jTable_stock_details, "vw_stocks");

        f.loadStocks(jComboBox_main_stock);
        f.loadStocks(jComboBox_sub_stock);
        f.loadUsers(jComboBox_user_author);

        jLabel_selected_stock.setVisible(false);
        jLabel_t_selected_stock.setVisible(false);
        jTextField_product.setEditable(false);

        jTextField_unitPrice.setEditable(false);

        jTextField_qty.setEditable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPanel_addRecord1 = new javax.swing.JPanel();
        jButton_transfer = new javax.swing.JButton();
        jLabel_t_selected_stock = new javax.swing.JLabel();
        jLabel_t_sel_stock = new javax.swing.JLabel();
        jTextField_product = new javax.swing.JTextField();
        jLabel_product = new javax.swing.JLabel();
        jLabel_transfer_date = new javax.swing.JLabel();
        jTextField_unitPrice = new javax.swing.JTextField();
        jTextField_qty = new javax.swing.JTextField();
        jLabel_qty = new javax.swing.JLabel();
        jLabel_unit_price = new javax.swing.JLabel();
        jTextField_comment = new javax.swing.JTextField();
        jLabel_comment = new javax.swing.JLabel();
        jComboBox_user_author = new javax.swing.JComboBox<>();
        jLabel_user_author = new javax.swing.JLabel();
        jDateChooser_tf_date = new com.toedter.calendar.JDateChooser();
        jTextField_qty_tf = new javax.swing.JTextField();
        jLabel__qty_tf = new javax.swing.JLabel();
        jComboBox_main_stock = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jComboBox_sub_stock = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jPanel_addRecord = new javax.swing.JPanel();
        jLabel_selected_stock = new javax.swing.JLabel();
        jLabel_title_selectStock = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_stock_details = new javax.swing.JTable();

        setBackground(new java.awt.Color(102, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/data-transfer.png"))); // NOI18N
        jLabel2.setText("Transfer Items to Stocks");

        jPanel_addRecord1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_addRecord1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), null, new java.awt.Color(0, 0, 204), new java.awt.Color(204, 204, 204)));

        jButton_transfer.setBackground(new java.awt.Color(36, 147, 36));
        jButton_transfer.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_transfer.setForeground(new java.awt.Color(255, 255, 255));
        jButton_transfer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/data-transfer.png"))); // NOI18N
        jButton_transfer.setText("Transfer");
        jButton_transfer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_transferActionPerformed(evt);
            }
        });

        jLabel_t_selected_stock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_t_selected_stock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_t_selected_stock.setText("ABC");

        jLabel_t_sel_stock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_t_sel_stock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_t_sel_stock.setText("Transfer Selected Stock:");

        jTextField_product.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_product.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_product.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_productActionPerformed(evt);
            }
        });

        jLabel_product.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_product.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_product.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_product.setText("Product");

        jLabel_transfer_date.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_transfer_date.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_transfer_date.setText("Trns Date");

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

        jTextField_qty.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_qty.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_qty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_qtyActionPerformed(evt);
            }
        });

        jLabel_qty.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_qty.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_qty.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_qty.setText("Quantity");

        jLabel_unit_price.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_unit_price.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_unit_price.setText("Unit Price");

        jTextField_comment.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_comment.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_comment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_commentActionPerformed(evt);
            }
        });

        jLabel_comment.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_comment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_comment.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_comment.setText("Comment");

        jComboBox_user_author.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_user_author.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_user_author.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Author" }));
        jComboBox_user_author.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox_user_authorItemStateChanged(evt);
            }
        });

        jLabel_user_author.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_user_author.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_user_author.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_user_author.setText("Author");

        jTextField_qty_tf.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_qty_tf.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_qty_tf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_qty_tfActionPerformed(evt);
            }
        });

        jLabel__qty_tf.setBackground(new java.awt.Color(0, 0, 0));
        jLabel__qty_tf.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel__qty_tf.setForeground(new java.awt.Color(255, 255, 255));
        jLabel__qty_tf.setText("Qty_Transfer");

        javax.swing.GroupLayout jPanel_addRecord1Layout = new javax.swing.GroupLayout(jPanel_addRecord1);
        jPanel_addRecord1.setLayout(jPanel_addRecord1Layout);
        jPanel_addRecord1Layout.setHorizontalGroup(
            jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                .addGap(301, 301, 301)
                .addComponent(jLabel_t_sel_stock)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_t_selected_stock)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addRecord1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_transfer_date)
                    .addComponent(jLabel_product)
                    .addComponent(jLabel_qty)
                    .addComponent(jLabel__qty_tf))
                .addGap(51, 51, 51)
                .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextField_product, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField_qty, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jDateChooser_tf_date, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField_qty_tf, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(67, 67, 67)
                .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                            .addComponent(jLabel_user_author)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBox_user_author, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                            .addComponent(jLabel_comment)
                            .addGap(51, 51, 51)
                            .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jButton_transfer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jTextField_comment, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE))))
                    .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                        .addComponent(jLabel_unit_price)
                        .addGap(49, 49, 49)
                        .addComponent(jTextField_unitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(55, 55, 55))
        );
        jPanel_addRecord1Layout.setVerticalGroup(
            jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addRecord1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel_t_selected_stock)
                    .addComponent(jLabel_t_sel_stock))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_product, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_product))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                                .addComponent(jLabel_transfer_date)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel_qty)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel__qty_tf)
                                .addGap(8, 8, 8))
                            .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                                .addComponent(jDateChooser_tf_date, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextField_qty, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextField_qty_tf, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel_addRecord1Layout.createSequentialGroup()
                        .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_unitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_unit_price))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox_user_author, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_user_author))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_addRecord1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_comment, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_comment))
                        .addGap(32, 32, 32)
                        .addComponent(jButton_transfer)))
                .addGap(39, 39, 39))
        );

        jComboBox_main_stock.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_main_stock.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_main_stock.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Stock" }));
        jComboBox_main_stock.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox_main_stockItemStateChanged(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("From");

        jComboBox_sub_stock.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_sub_stock.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_sub_stock.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Stock" }));
        jComboBox_sub_stock.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox_sub_stockItemStateChanged(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("To");

        jPanel_addRecord.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_addRecord.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Transfer Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(255, 255, 255))); // NOI18N

        jLabel_selected_stock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_selected_stock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_selected_stock.setText("ABC");

        jLabel_title_selectStock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_title_selectStock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_title_selectStock.setText("Selected Stock:");

        jTable_stock_details.setBackground(new java.awt.Color(102, 102, 102));
        jTable_stock_details.setForeground(new java.awt.Color(255, 255, 255));
        jTable_stock_details.setModel(new javax.swing.table.DefaultTableModel(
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
        jTable_stock_details.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_stock_detailsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable_stock_details);

        javax.swing.GroupLayout jPanel_addRecordLayout = new javax.swing.GroupLayout(jPanel_addRecord);
        jPanel_addRecord.setLayout(jPanel_addRecordLayout);
        jPanel_addRecordLayout.setHorizontalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addRecordLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel_title_selectStock)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_selected_stock)
                .addGap(282, 282, 282))
        );
        jPanel_addRecordLayout.setVerticalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel_selected_stock)
                    .addComponent(jLabel_title_selectStock))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel_addRecord, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(149, 149, 149)
                        .addComponent(jLabel10)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox_main_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel11)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox_sub_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel_addRecord1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox_main_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(jComboBox_sub_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(jPanel_addRecord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel_addRecord1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_transferActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_transferActionPerformed
        if (jTextField_product.getText().equals("")
                || jDateChooser_tf_date.getDate() == null
                || jTextField_qty.getText().equals("")
                || jTextField_qty_tf.getText().equals("")
                || jComboBox_user_author.getSelectedItem().equals("Author")
                || jComboBox_main_stock.getSelectedItem().equals("Select Stock")
                || jComboBox_sub_stock.getSelectedItem().equals("Select Stock")) {

            JOptionPane.showMessageDialog(null, "Please fill all the required fields!");

        } else {
                //get the date from datechooser
                java.util.Date utilDate = jDateChooser_tf_date.getDate();
                java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
            int selectedRowIndex = jTable_stock_details.getSelectedRow();

            if (selectedRowIndex != -1) {  // Checking if a row is selected

                Object stockID = jTable_stock_details.getValueAt(selectedRowIndex, 0);

                f.transferItem(jTextField_product.getText(),
                        sqlDate,
                        Integer.parseInt(jTextField_qty_tf.getText()),
                        Double.parseDouble(jTextField_unitPrice.getText()),
                        jComboBox_user_author.getSelectedItem().toString(),
                        jTextField_comment.getText(),
                        jComboBox_sub_stock.getSelectedItem().toString(), 
                        jComboBox_main_stock.getSelectedItem().toString(),
                        (int) stockID,
                        Integer.parseInt(jTextField_qty.getText()),
                        jTable_stock_details
                        );
                        f.populateJTable(new stock().jTable_stock_details, "vw_stocks");
            }
        }
    }//GEN-LAST:event_jButton_transferActionPerformed

    private void jTextField_productActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_productActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_productActionPerformed

    private void jComboBox_main_stockItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_main_stockItemStateChanged

        jLabel_selected_stock.setVisible(true);

        jLabel_selected_stock.setText(jComboBox_main_stock.getSelectedItem().toString());

    }//GEN-LAST:event_jComboBox_main_stockItemStateChanged

    private void jComboBox_sub_stockItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_sub_stockItemStateChanged
        jLabel_t_selected_stock.setVisible(true);

        jLabel_t_selected_stock.setText(jComboBox_sub_stock.getSelectedItem().toString());

    }//GEN-LAST:event_jComboBox_sub_stockItemStateChanged

    private void jTable_stock_detailsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_stock_detailsMouseClicked

        int selectedRowIndex = jTable_stock_details.getSelectedRow();

        if (selectedRowIndex != -1) {  // Checking if a row is selected
            // Retrieving the values from the selected row
            Object productName = jTable_stock_details.getValueAt(selectedRowIndex, 1);
            Object date = jTable_stock_details.getValueAt(selectedRowIndex, 2);
            Object qty_ = jTable_stock_details.getValueAt(selectedRowIndex, 3);
            Object unit_price = jTable_stock_details.getValueAt(selectedRowIndex, 4);
            Object branch_code = jTable_stock_details.getValueAt(selectedRowIndex, 5);

            // Populating the value into the textbox
            jTextField_product.setText(productName.toString());
            jDateChooser_tf_date.setDate((Date) date);
            jTextField_qty.setText(qty_.toString());
            jTextField_unitPrice.setText(unit_price.toString());
        }
    }//GEN-LAST:event_jTable_stock_detailsMouseClicked

    private void jTextField_unitPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_unitPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_unitPriceActionPerformed

    private void jTextField_unitPriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_unitPriceKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_unitPriceKeyTyped

    private void jTextField_qtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_qtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_qtyActionPerformed

    private void jTextField_commentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_commentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_commentActionPerformed

    private void jComboBox_user_authorItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_user_authorItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox_user_authorItemStateChanged

    private void jTextField_qty_tfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_qty_tfActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_qty_tfActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_transfer;
    private javax.swing.JComboBox<String> jComboBox_main_stock;
    private javax.swing.JComboBox<String> jComboBox_sub_stock;
    private javax.swing.JComboBox<String> jComboBox_user_author;
    private com.toedter.calendar.JDateChooser jDateChooser_tf_date;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel__qty_tf;
    private javax.swing.JLabel jLabel_comment;
    private javax.swing.JLabel jLabel_product;
    private javax.swing.JLabel jLabel_qty;
    private javax.swing.JLabel jLabel_selected_stock;
    private javax.swing.JLabel jLabel_t_sel_stock;
    private javax.swing.JLabel jLabel_t_selected_stock;
    private javax.swing.JLabel jLabel_title_selectStock;
    private javax.swing.JLabel jLabel_transfer_date;
    private javax.swing.JLabel jLabel_unit_price;
    private javax.swing.JLabel jLabel_user_author;
    private javax.swing.JPanel jPanel_addRecord;
    private javax.swing.JPanel jPanel_addRecord1;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JTable jTable_stock_details;
    private javax.swing.JTextField jTextField_comment;
    private javax.swing.JTextField jTextField_product;
    private javax.swing.JTextField jTextField_qty;
    private javax.swing.JTextField jTextField_qty_tf;
    private javax.swing.JTextField jTextField_unitPrice;
    // End of variables declaration//GEN-END:variables
}
