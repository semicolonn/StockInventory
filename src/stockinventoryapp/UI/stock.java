package stockinventoryapp.UI;

import java.util.Date;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import utils.functions;

public class stock extends javax.swing.JPanel {

    functions f = new functions();
    ButtonGroup bg = new ButtonGroup();

    public stock() {
        initComponents();

        f.loadProducts(jComboBox_products);
        f.loadStockBranches(jComboBox_branch);

        f.populateJTable(jTable_stock_details, "vw_stocks");
        bg.add(jRadioButton_updated);

        bg.add(jRadioButton_delete);

        jRadioButton_updated.setSelected(true);
        f.operationButton(jButton_operation, "update");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel_stock = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel_addRecord = new javax.swing.JPanel();
        jLabel_product = new javax.swing.JLabel();
        jDateChooser_date = new com.toedter.calendar.JDateChooser();
        jLabel_date = new javax.swing.JLabel();
        jLabel_qty = new javax.swing.JLabel();
        jLabel_stockbranch = new javax.swing.JLabel();
        jLabel_unitPrice = new javax.swing.JLabel();
        jTextField_unitPrice = new javax.swing.JTextField();
        jButton_Save = new javax.swing.JButton();
        jTextField_qty = new javax.swing.JTextField();
        jComboBox_products = new javax.swing.JComboBox<>();
        jComboBox_branch = new javax.swing.JComboBox<>();
        jPanel_stock_table = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_stock_details = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jButton_print = new javax.swing.JButton();
        jRadioButton_updated = new javax.swing.JRadioButton();
        jRadioButton_delete = new javax.swing.JRadioButton();
        jButton_operation = new javax.swing.JButton();

        jPanel_stock.setBackground(new java.awt.Color(102, 102, 102));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/writing.png"))); // NOI18N
        jLabel2.setText("Stock New Entry");

        jPanel_addRecord.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_addRecord.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Add new item", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(255, 255, 255))); // NOI18N

        jLabel_product.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_product.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_product.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_product.setText("Product");

        jLabel_date.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_date.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_date.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_date.setText("Date");

        jLabel_qty.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_qty.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_qty.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_qty.setText("Quantity");

        jLabel_stockbranch.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_stockbranch.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_stockbranch.setText("St Branch");

        jLabel_unitPrice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_unitPrice.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_unitPrice.setText("Unit Price");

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

        jTextField_qty.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_qty.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_qty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_qtyActionPerformed(evt);
            }
        });

        jComboBox_products.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_products.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_products.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Product" }));

        jComboBox_branch.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_branch.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_branch.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Stock Branch" }));

        javax.swing.GroupLayout jPanel_addRecordLayout = new javax.swing.GroupLayout(jPanel_addRecord);
        jPanel_addRecord.setLayout(jPanel_addRecordLayout);
        jPanel_addRecordLayout.setHorizontalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_date)
                    .addComponent(jLabel_qty)
                    .addComponent(jLabel_stockbranch)
                    .addComponent(jLabel_unitPrice)
                    .addComponent(jLabel_product))
                .addGap(17, 17, 17)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addComponent(jButton_Save, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                        .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jComboBox_products, javax.swing.GroupLayout.Alignment.LEADING, 0, 200, Short.MAX_VALUE)
                            .addComponent(jDateChooser_date, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField_unitPrice, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField_qty, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox_branch, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(31, 31, 31))))
        );
        jPanel_addRecordLayout.setVerticalGroup(
            jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addRecordLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel_product)
                    .addComponent(jComboBox_products, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jDateChooser_date, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel_date))
                .addGap(19, 19, 19)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField_qty, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel_qty))
                .addGap(21, 21, 21)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField_unitPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel_unitPrice))
                .addGap(17, 17, 17)
                .addGroup(jPanel_addRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox_branch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel_stockbranch))
                .addGap(32, 32, 32)
                .addComponent(jButton_Save)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        jPanel_stock_table.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_stock_table.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Main Stock Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(255, 255, 255))); // NOI18N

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

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Operations", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(208, 72, 72))); // NOI18N

        jButton_print.setBackground(new java.awt.Color(64, 162, 227));
        jButton_print.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_print.setForeground(new java.awt.Color(255, 255, 255));
        jButton_print.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/printer.png"))); // NOI18N
        jButton_print.setText("Print");
        jButton_print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_printActionPerformed(evt);
            }
        });

        jRadioButton_updated.setForeground(new java.awt.Color(13, 146, 118));
        jRadioButton_updated.setText("Update");
        jRadioButton_updated.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jRadioButton_updatedMouseClicked(evt);
            }
        });
        jRadioButton_updated.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton_updatedActionPerformed(evt);
            }
        });

        jRadioButton_delete.setForeground(new java.awt.Color(208, 72, 72));
        jRadioButton_delete.setText("Delete");
        jRadioButton_delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jRadioButton_deleteMouseClicked(evt);
            }
        });
        jRadioButton_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton_deleteActionPerformed(evt);
            }
        });

        jButton_operation.setBackground(new java.awt.Color(36, 147, 36));
        jButton_operation.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_operation.setForeground(new java.awt.Color(255, 255, 255));
        jButton_operation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_operationActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton_operation, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton_print, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(jRadioButton_updated)
                .addGap(18, 18, 18)
                .addComponent(jRadioButton_delete)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton_print, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                    .addComponent(jButton_operation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton_delete)
                    .addComponent(jRadioButton_updated))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel_stock_tableLayout = new javax.swing.GroupLayout(jPanel_stock_table);
        jPanel_stock_table.setLayout(jPanel_stock_tableLayout);
        jPanel_stock_tableLayout.setHorizontalGroup(
            jPanel_stock_tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_stock_tableLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_stock_tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_stock_tableLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel_stock_tableLayout.setVerticalGroup(
            jPanel_stock_tableLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_stock_tableLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel_stockLayout = new javax.swing.GroupLayout(jPanel_stock);
        jPanel_stock.setLayout(jPanel_stockLayout);
        jPanel_stockLayout.setHorizontalGroup(
            jPanel_stockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_stockLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel_stockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_stockLayout.createSequentialGroup()
                        .addComponent(jPanel_addRecord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel_stock_table, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        jPanel_stockLayout.setVerticalGroup(
            jPanel_stockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_stockLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(41, 41, 41)
                .addGroup(jPanel_stockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel_stock_table, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel_addRecord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(72, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel_stock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel_stock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField_unitPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_unitPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_unitPriceActionPerformed

    private void jTextField_unitPriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_unitPriceKeyTyped

    }//GEN-LAST:event_jTextField_unitPriceKeyTyped

    private void jButton_SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_SaveActionPerformed

        if (jDateChooser_date.getDate() == null
                || jTextField_qty.getText().isEmpty()
                || jTextField_unitPrice.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all the required fields!");

        }
        if (jComboBox_products.getSelectedItem().equals("Select Product")
                || jComboBox_branch.getSelectedItem().equals("Select Stock Branch")) {

            JOptionPane.showMessageDialog(null, "Please select correct items!");

        } else {

            //get the date from datechooser
            java.util.Date utilDate = jDateChooser_date.getDate();
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

            f.insertStockNewItem(jComboBox_products.getSelectedItem().toString(),
                    sqlDate,
                    Integer.parseInt(jTextField_qty.getText()),
                    Double.parseDouble(jTextField_unitPrice.getText()),
                    jComboBox_branch.getSelectedItem().toString(),
                    jTable_stock_details
            );
                jTextField_qty.setText("");
                jTextField_unitPrice.setText("");
                jDateChooser_date.setDate(null);
                jComboBox_products.setSelectedIndex(0);
                jComboBox_branch.setSelectedIndex(0);
        }
    }//GEN-LAST:event_jButton_SaveActionPerformed

    private void jTextField_qtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_qtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_qtyActionPerformed

    private void jButton_printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_printActionPerformed

    }//GEN-LAST:event_jButton_printActionPerformed

    private void jRadioButton_updatedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jRadioButton_updatedMouseClicked
        f.operationButton(jButton_operation, "update");
    }//GEN-LAST:event_jRadioButton_updatedMouseClicked

    private void jRadioButton_updatedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_updatedActionPerformed

    }//GEN-LAST:event_jRadioButton_updatedActionPerformed

    private void jRadioButton_deleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jRadioButton_deleteMouseClicked
        f.operationButton(jButton_operation, "delete");

    }//GEN-LAST:event_jRadioButton_deleteMouseClicked

    private void jRadioButton_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_deleteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton_deleteActionPerformed

    private void jButton_operationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_operationActionPerformed

        if (jTextField_qty.getText().isEmpty()
                || jTextField_unitPrice.getText().isEmpty()
                || jDateChooser_date.getDate() == null) {

            JOptionPane.showMessageDialog(null, "Please fill all the required fields!");

        }
        
            if (jComboBox_products.getSelectedItem().equals("Select Product")
                || jComboBox_branch.getSelectedItem().equals("Select Stock Branch")) {

            JOptionPane.showMessageDialog(null, "Please select correct items!");

        }
        
        else {
            //convert the string type of textbox to date format and pass it to method
            java.util.Date utilDate = jDateChooser_date.getDate();
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

            if (jButton_operation.getText().equals("Update")) {

                // Retrieving the values from the selected row
                int selectedRowIndex = jTable_stock_details.getSelectedRow();
                if (selectedRowIndex != -1) {  // Checking if a row is selected
                    Object branch_id = jTable_stock_details.getValueAt(selectedRowIndex, 0);
                    int b_id = (int) branch_id;

                    f.doOperation(
                            b_id,
                            jComboBox_products.getSelectedItem().toString(),
                            sqlDate,
                            Integer.parseInt(jTextField_qty.getText()),
                            Double.parseDouble(jTextField_unitPrice.getText()),
                            jComboBox_branch.getSelectedItem().toString(),
                            jTable_stock_details
                    );
                }

                jTextField_qty.setText("");
                jTextField_unitPrice.setText("");
                jDateChooser_date.setDate(null);
                jComboBox_products.setSelectedIndex(0);
                jComboBox_branch.setSelectedIndex(0);

            } else if (jButton_operation.getText().equals("Delete")) {

                // Retrieving the values from the selected row
                int selectedRowIndex = jTable_stock_details.getSelectedRow();

                if (selectedRowIndex != -1) {  // Checking if a row is selected
                    Object branch_id = jTable_stock_details.getValueAt(selectedRowIndex, 0);
                    int b_id = (int) branch_id;

                    f.deleteRecord(b_id, jTable_stock_details, "stocks");
                }
                jTextField_qty.setText("");
                jTextField_unitPrice.setText("");
                jDateChooser_date.setDate(null);
                jComboBox_products.setSelectedIndex(0);
                jComboBox_branch.setSelectedIndex(0);
            }

        }

    }//GEN-LAST:event_jButton_operationActionPerformed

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
            jComboBox_products.setSelectedItem(productName);
            jDateChooser_date.setDate((Date) date);
            jTextField_qty.setText(qty_.toString());
            jTextField_unitPrice.setText(unit_price.toString());
            jComboBox_branch.setSelectedItem(branch_code);


    }//GEN-LAST:event_jTable_stock_detailsMouseClicked

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Save;
    private javax.swing.JButton jButton_operation;
    private javax.swing.JButton jButton_print;
    private javax.swing.JComboBox<String> jComboBox_branch;
    private javax.swing.JComboBox<String> jComboBox_products;
    private com.toedter.calendar.JDateChooser jDateChooser_date;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel_date;
    private javax.swing.JLabel jLabel_product;
    private javax.swing.JLabel jLabel_qty;
    private javax.swing.JLabel jLabel_stockbranch;
    private javax.swing.JLabel jLabel_unitPrice;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel_addRecord;
    private javax.swing.JPanel jPanel_stock;
    private javax.swing.JPanel jPanel_stock_table;
    private javax.swing.JRadioButton jRadioButton_delete;
    private javax.swing.JRadioButton jRadioButton_updated;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JTable jTable_stock_details;
    private javax.swing.JTextField jTextField_qty;
    private javax.swing.JTextField jTextField_unitPrice;
    // End of variables declaration//GEN-END:variables
}
