package stockinventoryapp.UI;

import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import stockinventoryapp.testthisPanel;
import utils.sub_stock_map;

public class Dashboard_ii extends javax.swing.JFrame {

    CardLayout layout;
    // Panel Layout set to Card Layout to allow switching between different sections

    private boolean flag_customer_sales = false;  // Initial flag state

    public Dashboard_ii() {
        initComponents();

        //set the sidbar panels hidden on run till clicked on title
        jPanel_customersales.setVisible(false);
        jPanel_stocks.setVisible(false);
        jPanel_payments.setVisible(false);
        jPanel_corporation.setVisible(false);  // Toggle submenu visibility

        //Switching between JPanel forms to access different section of the app
        layout = new CardLayout();
        jPanel_content.setLayout(layout);
        jPanel_content.add("Home", new Home());
        jPanel_content.add("m", new testthisPanel());
        jPanel_content.add("Create Invoice", new CreateInvoice());
        jPanel_content.add("Invoice Details", new InvoiceDetails());
        jPanel_content.add("Stock", new stock());
        jPanel_content.add("Stock Item Transfer", new StockItemsTransfer());
        jPanel_content.add("Sub Stock Panel", new viewStock());
        jPanel_content.add("Collected Payments", new CollectedPayments());
        jPanel_content.add("Unpaid Details", new Unpaid());
        jPanel_content.add("Main Stock Details", new mainStock());
        jPanel_content.add("Employee Details", new employee());
        jPanel_content.add("Manage Employee", new ManageEmployee());
        jPanel_content.add("Financial Details", new FinancialDetails());

        setTitle("Inventory Manager");
        setVisible(true);

    }

    public void visitHome() {
        layout.show(jPanel_content, "Home");
    }

    public void createInvoice() {
        layout.show(jPanel_content, "Create Invoice");
    }

    public void getInvoiceDetails() {
        layout.show(jPanel_content, "Invoice Details");
    }

    public void getStockDetails() {
        layout.show(jPanel_content, "Stock");
    }

    public void getStockTransfer() {
        layout.show(jPanel_content, "Stock Item Transfer");
    }

    private void getSubStockDetails() {
        layout.show(jPanel_content, "Sub Stock Panel");
    }

    private void getUnpaidDetails() {
        layout.show(jPanel_content, "Unpaid Details");
    }

    private void getCollectedPayments() {
        layout.show(jPanel_content, "Collected Payments");
    }

    private void getMainStockDetails() {
        layout.show(jPanel_content, "Main Stock Details");
    }

    private void getEmployee() {
        layout.show(jPanel_content, "Employee Details");
    }

    private void getManageEmployee() {
        layout.show(jPanel_content, "Manage Employee");
    }
    private void  getFinancialDetails(){
        layout.show(jPanel_content, "Financial Details");

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDialog1 = new javax.swing.JDialog();
        jPanel_content = new javax.swing.JPanel();
        jPanel_header = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel_logout = new javax.swing.JLabel();
        jPanelfooter = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane_sidebar = new javax.swing.JScrollPane();
        jPanel_sidebar_pnl = new javax.swing.JPanel();
        jLabel_mainMenu = new javax.swing.JLabel();
        jPanel_customersales = new javax.swing.JPanel();
        jLabel_createInvoice = new javax.swing.JLabel();
        jLabel_invoice_det = new javax.swing.JLabel();
        jLabel_customer_sales = new javax.swing.JLabel();
        jLabel_stock = new javax.swing.JLabel();
        jPanel_stocks = new javax.swing.JPanel();
        jLabel_TransferStockItems = new javax.swing.JLabel();
        jLabel_sales_reciept1 = new javax.swing.JLabel();
        jLabel_vwStocks = new javax.swing.JLabel();
        jLabel_vwMainStockdetails = new javax.swing.JLabel();
        jLabel_payments = new javax.swing.JLabel();
        jPanel_payments = new javax.swing.JPanel();
        jLabel_unpaid_details3 = new javax.swing.JLabel();
        jLabel_coll_pay3 = new javax.swing.JLabel();
        jLabel_Corporation = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel_corporation = new javax.swing.JPanel();
        jLabel_EmpDetails = new javax.swing.JLabel();
        jLabel_Assets = new javax.swing.JLabel();
        jLabel_MangEmp = new javax.swing.JLabel();
        jLabel_financial_rep = new javax.swing.JLabel();

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(131, 0, 0));
        setResizable(false);

        jPanel_content.setBackground(new java.awt.Color(102, 102, 102));
        jPanel_content.setBorder(javax.swing.BorderFactory.createMatteBorder(20, 0, 0, 0, new java.awt.Color(0, 0, 0)));
        jPanel_content.setLayout(new java.awt.CardLayout());

        jPanel_header.setBackground(new java.awt.Color(131, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-home-50.png"))); // NOI18N
        jLabel1.setText("HOME");

        jLabel_logout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_logout.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-logout-50.png"))); // NOI18N
        jLabel_logout.setText("Logout");

        javax.swing.GroupLayout jPanel_headerLayout = new javax.swing.GroupLayout(jPanel_header);
        jPanel_header.setLayout(jPanel_headerLayout);
        jPanel_headerLayout.setHorizontalGroup(
            jPanel_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_headerLayout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel_logout)
                .addGap(70, 70, 70))
        );
        jPanel_headerLayout.setVerticalGroup(
            jPanel_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_headerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_logout)
                    .addComponent(jLabel1))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jPanelfooter.setBackground(new java.awt.Color(131, 0, 0));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Behzad Bahir LTD - Kabul Afghanistan");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Inventory Management System - 2023 Developed By Code Oriented Company");

        javax.swing.GroupLayout jPanelfooterLayout = new javax.swing.GroupLayout(jPanelfooter);
        jPanelfooter.setLayout(jPanelfooterLayout);
        jPanelfooterLayout.setHorizontalGroup(
            jPanelfooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelfooterLayout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 75, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(77, 77, 77))
        );
        jPanelfooterLayout.setVerticalGroup(
            jPanelfooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelfooterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelfooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jScrollPane_sidebar.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel_sidebar_pnl.setBackground(new java.awt.Color(131, 0, 0));
        jPanel_sidebar_pnl.setBorder(javax.swing.BorderFactory.createMatteBorder(20, 0, 0, 0, new java.awt.Color(0, 0, 0)));

        jLabel_mainMenu.setBackground(new java.awt.Color(255, 255, 255));
        jLabel_mainMenu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_mainMenu.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_mainMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/hamburger.png"))); // NOI18N
        jLabel_mainMenu.setText("Menu");
        jLabel_mainMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_mainMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_mainMenuMouseClicked(evt);
            }
        });

        jPanel_customersales.setBackground(new java.awt.Color(196, 0, 14));
        jPanel_customersales.setAutoscrolls(true);

        jLabel_createInvoice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_createInvoice.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_createInvoice.setText("Create Invoice");
        jLabel_createInvoice.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_createInvoice.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_createInvoiceMouseClicked(evt);
            }
        });

        jLabel_invoice_det.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_invoice_det.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_invoice_det.setText("Invoice Details");
        jLabel_invoice_det.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_invoice_det.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_invoice_detMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel_customersalesLayout = new javax.swing.GroupLayout(jPanel_customersales);
        jPanel_customersales.setLayout(jPanel_customersalesLayout);
        jPanel_customersalesLayout.setHorizontalGroup(
            jPanel_customersalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_customersalesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_customersalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_invoice_det)
                    .addComponent(jLabel_createInvoice))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel_customersalesLayout.setVerticalGroup(
            jPanel_customersalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_customersalesLayout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(jLabel_createInvoice)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_invoice_det)
                .addGap(47, 47, 47))
        );

        jLabel_customer_sales.setBackground(new java.awt.Color(255, 255, 255));
        jLabel_customer_sales.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_customer_sales.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_customer_sales.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-sales-30.png"))); // NOI18N
        jLabel_customer_sales.setText("Customers & Sales");
        jLabel_customer_sales.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_customer_sales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_customer_salesMouseClicked(evt);
            }
        });

        jLabel_stock.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_stock.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_stock.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-stock-30(1).png"))); // NOI18N
        jLabel_stock.setText("Stocks");
        jLabel_stock.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_stock.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_stockMouseClicked(evt);
            }
        });

        jPanel_stocks.setBackground(new java.awt.Color(196, 0, 14));

        jLabel_TransferStockItems.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_TransferStockItems.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_TransferStockItems.setText("Transfer Stock Items");
        jLabel_TransferStockItems.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_TransferStockItems.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_TransferStockItemsMouseClicked(evt);
            }
        });

        jLabel_sales_reciept1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_sales_reciept1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_sales_reciept1.setText("Stock New Entry");
        jLabel_sales_reciept1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_sales_reciept1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_sales_reciept1MouseClicked(evt);
            }
        });

        jLabel_vwStocks.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_vwStocks.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_vwStocks.setText("View Sub Stocks");
        jLabel_vwStocks.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_vwStocks.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_vwStocksMouseClicked(evt);
            }
        });

        jLabel_vwMainStockdetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_vwMainStockdetails.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_vwMainStockdetails.setText("View Main Stock");
        jLabel_vwMainStockdetails.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_vwMainStockdetails.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_vwMainStockdetailsMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel_stocksLayout = new javax.swing.GroupLayout(jPanel_stocks);
        jPanel_stocks.setLayout(jPanel_stocksLayout);
        jPanel_stocksLayout.setHorizontalGroup(
            jPanel_stocksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_stocksLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_stocksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_TransferStockItems)
                    .addComponent(jLabel_sales_reciept1)
                    .addComponent(jLabel_vwStocks)
                    .addComponent(jLabel_vwMainStockdetails))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel_stocksLayout.setVerticalGroup(
            jPanel_stocksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_stocksLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel_sales_reciept1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_TransferStockItems)
                .addGap(4, 4, 4)
                .addComponent(jLabel_vwMainStockdetails)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_vwStocks)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jLabel_payments.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_payments.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_payments.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-payment-30.png"))); // NOI18N
        jLabel_payments.setText("Payments");
        jLabel_payments.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_payments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_paymentsMouseClicked(evt);
            }
        });

        jPanel_payments.setBackground(new java.awt.Color(196, 0, 14));

        jLabel_unpaid_details3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_unpaid_details3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_unpaid_details3.setText("Unpaid Details");
        jLabel_unpaid_details3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_unpaid_details3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_unpaid_details3MouseClicked(evt);
            }
        });

        jLabel_coll_pay3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_coll_pay3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_coll_pay3.setText("Collected Payments");
        jLabel_coll_pay3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_coll_pay3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_coll_pay3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel_paymentsLayout = new javax.swing.GroupLayout(jPanel_payments);
        jPanel_payments.setLayout(jPanel_paymentsLayout);
        jPanel_paymentsLayout.setHorizontalGroup(
            jPanel_paymentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_paymentsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_paymentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_unpaid_details3)
                    .addComponent(jLabel_coll_pay3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel_paymentsLayout.setVerticalGroup(
            jPanel_paymentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_paymentsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel_coll_pay3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_unpaid_details3)
                .addContainerGap(68, Short.MAX_VALUE))
        );

        jLabel_Corporation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel_Corporation.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_Corporation.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-corporation-30.png"))); // NOI18N
        jLabel_Corporation.setText("Corporation");
        jLabel_Corporation.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_Corporation.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_CorporationMouseClicked(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-user-50.png"))); // NOI18N

        jPanel_corporation.setBackground(new java.awt.Color(196, 0, 14));

        jLabel_EmpDetails.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_EmpDetails.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_EmpDetails.setText("Employees");
        jLabel_EmpDetails.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_EmpDetails.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_EmpDetailsMouseClicked(evt);
            }
        });

        jLabel_Assets.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_Assets.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_Assets.setText("Asset");
        jLabel_Assets.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_Assets.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_AssetsMouseClicked(evt);
            }
        });

        jLabel_MangEmp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_MangEmp.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_MangEmp.setText("Manage Employee");
        jLabel_MangEmp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_MangEmp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_MangEmpMouseClicked(evt);
            }
        });

        jLabel_financial_rep.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel_financial_rep.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_financial_rep.setText("Financial Details");
        jLabel_financial_rep.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel_financial_rep.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel_financial_repMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel_corporationLayout = new javax.swing.GroupLayout(jPanel_corporation);
        jPanel_corporation.setLayout(jPanel_corporationLayout);
        jPanel_corporationLayout.setHorizontalGroup(
            jPanel_corporationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_corporationLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_corporationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_EmpDetails)
                    .addComponent(jLabel_Assets)
                    .addComponent(jLabel_MangEmp)
                    .addComponent(jLabel_financial_rep))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel_corporationLayout.setVerticalGroup(
            jPanel_corporationLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_corporationLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel_Assets)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_EmpDetails)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_MangEmp)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_financial_rep)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel_sidebar_pnlLayout = new javax.swing.GroupLayout(jPanel_sidebar_pnl);
        jPanel_sidebar_pnl.setLayout(jPanel_sidebar_pnlLayout);
        jPanel_sidebar_pnlLayout.setHorizontalGroup(
            jPanel_sidebar_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_sidebar_pnlLayout.createSequentialGroup()
                .addGroup(jPanel_sidebar_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_sidebar_pnlLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel_mainMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(120, 120, 120)
                        .addComponent(jLabel5))
                    .addGroup(jPanel_sidebar_pnlLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel_sidebar_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel_Corporation, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_payments, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel_customersales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel_customer_sales, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                            .addComponent(jLabel_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel_stocks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel_corporation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel_payments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel_sidebar_pnlLayout.setVerticalGroup(
            jPanel_sidebar_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_sidebar_pnlLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel_sidebar_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel_mainMenu)
                    .addComponent(jLabel5))
                .addGap(9, 9, 9)
                .addComponent(jLabel_customer_sales, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel_customersales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_stock, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel_stocks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel_payments, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel_payments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel_Corporation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel_corporation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane_sidebar.setViewportView(jPanel_sidebar_pnl);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane_sidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel_content, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelfooter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(jPanel_header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel_header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel_content, javax.swing.GroupLayout.PREFERRED_SIZE, 540, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanelfooter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane_sidebar, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel_CorporationMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_CorporationMouseClicked
        jPanel_corporation.setVisible(!jPanel_corporation.isVisible());  // Toggle submenu visibility

    }//GEN-LAST:event_jLabel_CorporationMouseClicked

    private void jLabel_AssetsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_AssetsMouseClicked

        layout.show(jPanel_content, "Collected Payments");
    }//GEN-LAST:event_jLabel_AssetsMouseClicked

    private void jLabel_paymentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_paymentsMouseClicked
        jPanel_payments.setVisible(!jPanel_payments.isVisible());  // Toggle submenu visibility
    }//GEN-LAST:event_jLabel_paymentsMouseClicked

    private void jLabel_sales_reciept1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_sales_reciept1MouseClicked
        getStockDetails();
    }//GEN-LAST:event_jLabel_sales_reciept1MouseClicked

    private void jLabel_stockMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_stockMouseClicked
        jPanel_stocks.setVisible(!jPanel_stocks.isVisible());  // Toggle submenu visibility
    }//GEN-LAST:event_jLabel_stockMouseClicked

    private void jLabel_customer_salesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_customer_salesMouseClicked
        jPanel_customersales.setVisible(!jPanel_customersales.isVisible());  // Toggle submenu visibility
    }//GEN-LAST:event_jLabel_customer_salesMouseClicked

    private void jLabel_invoice_detMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_invoice_detMouseClicked
        getInvoiceDetails();
    }//GEN-LAST:event_jLabel_invoice_detMouseClicked

    private void jLabel_createInvoiceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_createInvoiceMouseClicked
        createInvoice();
    }//GEN-LAST:event_jLabel_createInvoiceMouseClicked

    private void jLabel_mainMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_mainMenuMouseClicked
        jPanel_customersales.setVisible(!jPanel_customersales.isVisible());  // Toggle submenu visibility
        jPanel_stocks.setVisible(!jPanel_stocks.isVisible());  // Toggle submenu visibility
        jPanel_payments.setVisible(!jPanel_payments.isVisible());  // Toggle submenu visibility
        jPanel_corporation.setVisible(!jPanel_corporation.isVisible());  // Toggle submenu visibility

    }//GEN-LAST:event_jLabel_mainMenuMouseClicked

    private void jLabel_TransferStockItemsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_TransferStockItemsMouseClicked
        getStockTransfer();
    }//GEN-LAST:event_jLabel_TransferStockItemsMouseClicked

    private void jLabel_vwStocksMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_vwStocksMouseClicked
        getSubStockDetails();
    }//GEN-LAST:event_jLabel_vwStocksMouseClicked

    private void jLabel_EmpDetailsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_EmpDetailsMouseClicked
        getEmployee();
    }//GEN-LAST:event_jLabel_EmpDetailsMouseClicked

    private void jLabel_vwMainStockdetailsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_vwMainStockdetailsMouseClicked
        getMainStockDetails();
    }//GEN-LAST:event_jLabel_vwMainStockdetailsMouseClicked

    private void jLabel_unpaid_details3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_unpaid_details3MouseClicked
        getUnpaidDetails();
    }//GEN-LAST:event_jLabel_unpaid_details3MouseClicked

    private void jLabel_coll_pay3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_coll_pay3MouseClicked
        getCollectedPayments();
    }//GEN-LAST:event_jLabel_coll_pay3MouseClicked

    private void jLabel_MangEmpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_MangEmpMouseClicked
        getManageEmployee();
    }//GEN-LAST:event_jLabel_MangEmpMouseClicked

    private void jLabel_financial_repMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel_financial_repMouseClicked
        getFinancialDetails();
    }//GEN-LAST:event_jLabel_financial_repMouseClicked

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
            java.util.logging.Logger.getLogger(Dashboard_ii.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard_ii.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard_ii.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard_ii.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard_ii().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDialog jDialog1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel_Assets;
    private javax.swing.JLabel jLabel_Corporation;
    private javax.swing.JLabel jLabel_EmpDetails;
    private javax.swing.JLabel jLabel_MangEmp;
    private javax.swing.JLabel jLabel_TransferStockItems;
    private javax.swing.JLabel jLabel_coll_pay3;
    private javax.swing.JLabel jLabel_createInvoice;
    private javax.swing.JLabel jLabel_customer_sales;
    private javax.swing.JLabel jLabel_financial_rep;
    private javax.swing.JLabel jLabel_invoice_det;
    private javax.swing.JLabel jLabel_logout;
    private javax.swing.JLabel jLabel_mainMenu;
    private javax.swing.JLabel jLabel_payments;
    private javax.swing.JLabel jLabel_sales_reciept1;
    private javax.swing.JLabel jLabel_stock;
    private javax.swing.JLabel jLabel_unpaid_details3;
    private javax.swing.JLabel jLabel_vwMainStockdetails;
    private javax.swing.JLabel jLabel_vwStocks;
    private javax.swing.JPanel jPanel_content;
    private javax.swing.JPanel jPanel_corporation;
    private javax.swing.JPanel jPanel_customersales;
    private javax.swing.JPanel jPanel_header;
    private javax.swing.JPanel jPanel_payments;
    private javax.swing.JPanel jPanel_sidebar_pnl;
    private javax.swing.JPanel jPanel_stocks;
    private javax.swing.JPanel jPanelfooter;
    private javax.swing.JScrollPane jScrollPane_sidebar;
    // End of variables declaration//GEN-END:variables

    private void jScrollBar_sidebar(JPanel jPanel_sidebar_pnl) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
