package stockinventoryapp.UI;

import java.awt.Color;
import java.awt.event.ItemEvent;
import java.util.Date;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import utils.functions;

public class InvoiceDetails extends javax.swing.JPanel {

    functions f = new functions();
    ButtonGroup bg = new ButtonGroup();

    public InvoiceDetails() {
        initComponents();

        ///#############    REAL TIME CALCULATION FOR THE TOTAL AMOUNT  #############//
        jTextField_qty_.getDocument().addDocumentListener(new InvoiceDetails.QuantityDocumentListener());
        jTextField_unit_price.getDocument().addDocumentListener(new InvoiceDetails.UnitPriceDocumentListener());

        f.populateJTable(jTable_invoiceDet);

        f.loadCustomer(jComboBox_cus_name_srch);

        bg.add(jRadioButton_updated);

        bg.add(jRadioButton_delete);

        jRadioButton_updated.setSelected(true);
        f.operationButton(jButton_operation, "update");

    }

    ///#############    REAL TIME CALCULATION FOR THE TOTAL AMOUNT  #############//
    // Separate class for the QuantityDocumentListener
    private class QuantityDocumentListener implements DocumentListener {

        @Override
        public void insertUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty_, jTextField_unit_price, jTextField_total_Amount);
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty_, jTextField_unit_price, jTextField_total_Amount);
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty_, jTextField_unit_price, jTextField_total_Amount);
        }
    }

    // Separate class for the UnitPriceDocumentListener
    private class UnitPriceDocumentListener implements DocumentListener {

        @Override
        public void insertUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty_, jTextField_unit_price, jTextField_total_Amount);
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty_, jTextField_unit_price, jTextField_total_Amount);
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            f.calculateTotalAmount(jTextField_qty_, jTextField_unit_price, jTextField_total_Amount);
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
        jLabel10 = new javax.swing.JLabel();
        jPanel_loadcustdata = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable_invoiceDet = new javax.swing.JTable();
        jPanel_addinvoice = new javax.swing.JPanel();
        jLabel_invoiceNo = new javax.swing.JLabel();
        jLabel_orderDate = new javax.swing.JLabel();
        jLabel_product = new javax.swing.JLabel();
        jTextField_qty_ = new javax.swing.JTextField();
        jLabel_qty = new javax.swing.JLabel();
        jLabel_soldby = new javax.swing.JLabel();
        jLabel_paymentStatus = new javax.swing.JLabel();
        jLabel_totalAmount = new javax.swing.JLabel();
        jLabel_unitPrice = new javax.swing.JLabel();
        jTextField_invoiceNo = new javax.swing.JTextField();
        jTextField_total_Amount = new javax.swing.JTextField();
        jTextField_productName = new javax.swing.JTextField();
        jTextField_soldBy = new javax.swing.JTextField();
        jTextField_unit_price = new javax.swing.JTextField();
        jTextField_paymentstt = new javax.swing.JTextField();
        jTextField_custName = new javax.swing.JTextField();
        jLabel_custName = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton_print = new javax.swing.JButton();
        jRadioButton_updated = new javax.swing.JRadioButton();
        jRadioButton_delete = new javax.swing.JRadioButton();
        jButton_operation = new javax.swing.JButton();
        jDateChooser_date = new com.toedter.calendar.JDateChooser();
        jComboBox_cus_name_srch = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();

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
        jLabel1.setText("Customer Name");

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Order Date");

        jComboBox_products.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jComboBox_products.setForeground(new java.awt.Color(102, 102, 102));
        jComboBox_products.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Product" }));
        jComboBox_products.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox_productsActionPerformed(evt);
            }
        });

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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
        jLabel5.setText("Quantity");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Sold By");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Payment Status");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Total Amount");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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
                    .addComponent(jComboBox_cust_name, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField_unitPrice)
                    .addComponent(jTextField_totalAmount)
                    .addComponent(jComboBox_payment_stts, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox_soldby, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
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
                .addContainerGap(25, Short.MAX_VALUE))
        );

        setBackground(new java.awt.Color(102, 102, 102));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/file.png"))); // NOI18N
        jLabel10.setText("Invoice Details");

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
            .addComponent(jScrollPane2)
        );
        jPanel_loadcustdataLayout.setVerticalGroup(
            jPanel_loadcustdataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_loadcustdataLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel_addinvoice.setBackground(new java.awt.Color(153, 153, 153));
        jPanel_addinvoice.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), null, new java.awt.Color(0, 0, 204), new java.awt.Color(204, 204, 204)));

        jLabel_invoiceNo.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_invoiceNo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_invoiceNo.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_invoiceNo.setText("Invoice No");

        jLabel_orderDate.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_orderDate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_orderDate.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_orderDate.setText("Order Date");

        jLabel_product.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_product.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_product.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_product.setText("Product");

        jTextField_qty_.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_qty_.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_qty_.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_qty_ActionPerformed(evt);
            }
        });

        jLabel_qty.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_qty.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_qty.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_qty.setText("Quantity");

        jLabel_soldby.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_soldby.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_soldby.setText("Sold By");

        jLabel_paymentStatus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_paymentStatus.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_paymentStatus.setText("Payment Status");

        jLabel_totalAmount.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_totalAmount.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_totalAmount.setText("Total Amount");

        jLabel_unitPrice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_unitPrice.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_unitPrice.setText("Unit Price");

        jTextField_invoiceNo.setEditable(false);
        jTextField_invoiceNo.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_invoiceNo.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_invoiceNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_invoiceNoActionPerformed(evt);
            }
        });
        jTextField_invoiceNo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_invoiceNoKeyTyped(evt);
            }
        });

        jTextField_total_Amount.setEditable(false);
        jTextField_total_Amount.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_total_Amount.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_total_Amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_total_AmountActionPerformed(evt);
            }
        });

        jTextField_productName.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_productName.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_productName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_productNameActionPerformed(evt);
            }
        });
        jTextField_productName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_productNameKeyTyped(evt);
            }
        });

        jTextField_soldBy.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_soldBy.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_soldBy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_soldByActionPerformed(evt);
            }
        });

        jTextField_unit_price.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_unit_price.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_unit_price.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_unit_priceActionPerformed(evt);
            }
        });

        jTextField_paymentstt.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_paymentstt.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_paymentstt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_paymentsttActionPerformed(evt);
            }
        });

        jTextField_custName.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTextField_custName.setForeground(new java.awt.Color(102, 102, 102));
        jTextField_custName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_custNameActionPerformed(evt);
            }
        });
        jTextField_custName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField_custNameKeyTyped(evt);
            }
        });

        jLabel_custName.setBackground(new java.awt.Color(0, 0, 0));
        jLabel_custName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_custName.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_custName.setText("Customer Name");

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Operations", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 11), new java.awt.Color(208, 72, 72))); // NOI18N

        jButton_print.setBackground(new java.awt.Color(64, 162, 227));
        jButton_print.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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
                .addGap(68, 68, 68)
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
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jRadioButton_updated)
                    .addComponent(jRadioButton_delete)))
        );

        javax.swing.GroupLayout jPanel_addinvoiceLayout = new javax.swing.GroupLayout(jPanel_addinvoice);
        jPanel_addinvoice.setLayout(jPanel_addinvoiceLayout);
        jPanel_addinvoiceLayout.setHorizontalGroup(
            jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_orderDate)
                            .addComponent(jLabel_product)
                            .addComponent(jLabel_qty))
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                                .addGap(51, 51, 51)
                                .addComponent(jTextField_qty_, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_addinvoiceLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField_productName, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jDateChooser_date, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_custName)
                            .addComponent(jLabel_invoiceNo))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField_invoiceNo, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                            .addComponent(jTextField_custName))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel_totalAmount)
                            .addComponent(jLabel_unitPrice)
                            .addComponent(jLabel_soldby))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField_unit_price)
                            .addComponent(jTextField_total_Amount)
                            .addComponent(jTextField_soldBy, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                        .addComponent(jLabel_paymentStatus)
                        .addGap(18, 18, 18)
                        .addComponent(jTextField_paymentstt, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(45, Short.MAX_VALUE))
        );
        jPanel_addinvoiceLayout.setVerticalGroup(
            jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_totalAmount)
                            .addComponent(jTextField_total_Amount, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(59, 59, 59)
                        .addComponent(jTextField_soldBy, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 11, Short.MAX_VALUE))
                    .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel_invoiceNo)
                                    .addComponent(jTextField_invoiceNo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_unitPrice)))
                            .addComponent(jTextField_unit_price, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel_paymentStatus)
                                    .addComponent(jTextField_paymentstt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_custName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_custName))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel_orderDate)
                                    .addComponent(jDateChooser_date, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addComponent(jLabel_soldby))
                            .addGroup(jPanel_addinvoiceLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_productName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_product))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel_addinvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_qty_, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_qty))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel_loadcustdata, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel_addinvoice, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel19)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox_cus_name_srch, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(83, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jComboBox_cus_name_srch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel19))
                    .addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addComponent(jPanel_loadcustdata, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel_addinvoice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField_qtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_qtyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_qtyActionPerformed

    private void jTextField_unitPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_unitPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_unitPriceActionPerformed

    private void jTextField_unitPriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_unitPriceKeyTyped

    }//GEN-LAST:event_jTextField_unitPriceKeyTyped

    private void jTextField_totalAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_totalAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_totalAmountActionPerformed

    private void jButton_SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_SaveActionPerformed


    }//GEN-LAST:event_jButton_SaveActionPerformed

    private void jComboBox_cus_name_srchItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_cus_name_srchItemStateChanged

        if (evt.getStateChange() == ItemEvent.SELECTED) {
            f.populateJTable(jTable_invoiceDet, jComboBox_cus_name_srch);
        }
    }//GEN-LAST:event_jComboBox_cus_name_srchItemStateChanged

    private void jTextField_qty_ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_qty_ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_qty_ActionPerformed

    private void jTextField_invoiceNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_invoiceNoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_invoiceNoActionPerformed

    private void jTextField_invoiceNoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_invoiceNoKeyTyped

    }//GEN-LAST:event_jTextField_invoiceNoKeyTyped

    private void jTextField_total_AmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_total_AmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_total_AmountActionPerformed

    private void jButton_printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_printActionPerformed

    }//GEN-LAST:event_jButton_printActionPerformed

    private void jTextField_productNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_productNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_productNameActionPerformed

    private void jTextField_productNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_productNameKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_productNameKeyTyped

    private void jTextField_soldByActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_soldByActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_soldByActionPerformed

    private void jTextField_unit_priceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_unit_priceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_unit_priceActionPerformed

    private void jTextField_paymentsttActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_paymentsttActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_paymentsttActionPerformed

    private void jTextField_custNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_custNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_custNameActionPerformed

    private void jTextField_custNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField_custNameKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_custNameKeyTyped

    private void jTable_invoiceDetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_invoiceDetMouseClicked

        int selectedRowIndex = jTable_invoiceDet.getSelectedRow();

        if (selectedRowIndex != -1) {  // Checking if a row is selected
            // Retrieving the values from the selected row
            Object invoiceNo = jTable_invoiceDet.getValueAt(selectedRowIndex, 0);  
            Object custName = jTable_invoiceDet.getValueAt(selectedRowIndex, 1);  
            Object date = jTable_invoiceDet.getValueAt(selectedRowIndex, 2);  
            Object productName = jTable_invoiceDet.getValueAt(selectedRowIndex, 3);  
            Object qty_ = jTable_invoiceDet.getValueAt(selectedRowIndex, 4);  
            Object unit_price = jTable_invoiceDet.getValueAt(selectedRowIndex, 5);  
            Object total_Amount = jTable_invoiceDet.getValueAt(selectedRowIndex, 6);  
            Object paymentstt = jTable_invoiceDet.getValueAt(selectedRowIndex, 7); 
            Object soldBy = jTable_invoiceDet.getValueAt(selectedRowIndex, 8);  

            // Populating the value into the textbox
            jTextField_invoiceNo.setText(invoiceNo.toString());
            jTextField_custName.setText(custName.toString());
            jDateChooser_date.setDate((Date) date);
            jTextField_productName.setText(productName.toString());
            jTextField_qty_.setText(qty_.toString());
            jTextField_unit_price.setText(unit_price.toString());
            jTextField_total_Amount.setText(total_Amount.toString());
            jTextField_paymentstt.setText(paymentstt.toString());
            jTextField_soldBy.setText(soldBy.toString());

        }


    }//GEN-LAST:event_jTable_invoiceDetMouseClicked

    private void jRadioButton_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_deleteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton_deleteActionPerformed

    private void jButton_operationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_operationActionPerformed

        if (jTextField_invoiceNo.getText().isEmpty()
                || jTextField_custName.getText().isEmpty()
                || jTextField_productName.getText().isEmpty()
                || jTextField_qty_.getText().isEmpty()
                || jTextField_unit_price.getText().isEmpty()
                || jTextField_total_Amount.getText().isEmpty()
                || jTextField_paymentstt.getText().isEmpty()
                || jTextField_soldBy.getText().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Please fill all the required fields!");

        } else {
            //convert the string type of textbox to date format and pass it to method
            java.util.Date utilDate = jDateChooser_date.getDate();
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

            if (jButton_operation.getText().equals("Update")) {
                f.doOperation(
                        Integer.parseInt(jTextField_invoiceNo.getText()),
                        jTextField_custName,
                        sqlDate,
                        jTextField_productName,
                        jTextField_qty_,
                        jTextField_unit_price,
                        jTextField_total_Amount,
                        jTextField_paymentstt,
                        jTextField_soldBy,
                        jTable_invoiceDet
                );

                jTextField_invoiceNo.setText("");
                jTextField_custName.setText("");
                jTextField_productName.setText("");
                jTextField_qty_.setText("");
                jTextField_unit_price.setText("");
                jTextField_total_Amount.setText("");
                jTextField_paymentstt.setText("");
                jTextField_soldBy.setText("");
                jDateChooser_date.setDateFormatString("");


                //f.populateJTable(jTable_invoiceDet);
                //f.doOperationTEST(jTextField_invoiceNo.getText(), jTextField_unit_price);
            } else if (jButton_operation.getText().equals("Delete")) {

                f.deleteRecord(Integer.parseInt(jTextField_invoiceNo.getText()), jTable_invoiceDet);
                
                jTextField_invoiceNo.setText("");
                jDateChooser_date.setDate(null);
                
                jTextField_custName.setText("");
                jTextField_productName.setText("");
                jTextField_qty_.setText("");
                jTextField_unit_price.setText("");
                jTextField_total_Amount.setText("");
                jTextField_paymentstt.setText("");
                jTextField_soldBy.setText("");

            }

        }


    }//GEN-LAST:event_jButton_operationActionPerformed

    private void jRadioButton_updatedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jRadioButton_updatedMouseClicked
        f.operationButton(jButton_operation, "update");

    }//GEN-LAST:event_jRadioButton_updatedMouseClicked

    private void jRadioButton_updatedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton_updatedActionPerformed

    }//GEN-LAST:event_jRadioButton_updatedActionPerformed

    private void jRadioButton_deleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jRadioButton_deleteMouseClicked
        f.operationButton(jButton_operation, "delete");
    }//GEN-LAST:event_jRadioButton_deleteMouseClicked

    private void jComboBox_productsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox_productsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox_productsActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Save;
    private javax.swing.JButton jButton_operation;
    private javax.swing.JButton jButton_print;
    private javax.swing.JComboBox<String> jComboBox_cus_name_srch;
    private javax.swing.JComboBox<String> jComboBox_cust_name;
    private javax.swing.JComboBox<String> jComboBox_payment_stts;
    private javax.swing.JComboBox<String> jComboBox_products;
    private javax.swing.JComboBox<String> jComboBox_soldby;
    private com.toedter.calendar.JDateChooser jDateChooser_date;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel_custName;
    private javax.swing.JLabel jLabel_invoiceNo;
    private javax.swing.JLabel jLabel_orderDate;
    private javax.swing.JLabel jLabel_paymentStatus;
    private javax.swing.JLabel jLabel_product;
    private javax.swing.JLabel jLabel_qty;
    private javax.swing.JLabel jLabel_soldby;
    private javax.swing.JLabel jLabel_totalAmount;
    private javax.swing.JLabel jLabel_unitPrice;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel_addRecord;
    private javax.swing.JPanel jPanel_addinvoice;
    private javax.swing.JPanel jPanel_loadcustdata;
    private javax.swing.JRadioButton jRadioButton_delete;
    private javax.swing.JRadioButton jRadioButton_updated;
    private javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JTable jTable_invoiceDet;
    private javax.swing.JTextField jTextField_custName;
    private javax.swing.JTextField jTextField_invoiceNo;
    private javax.swing.JTextField jTextField_paymentstt;
    private javax.swing.JTextField jTextField_productName;
    private javax.swing.JTextField jTextField_qty;
    private javax.swing.JTextField jTextField_qty_;
    private javax.swing.JTextField jTextField_soldBy;
    private javax.swing.JTextField jTextField_totalAmount;
    private javax.swing.JTextField jTextField_total_Amount;
    private javax.swing.JTextField jTextField_unitPrice;
    private javax.swing.JTextField jTextField_unit_price;
    // End of variables declaration//GEN-END:variables
}
