package utils;

import java.awt.Color;
import java.awt.Image;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import stockinventoryapp.UI.employee;
import utils.employee_;

public class functions {

    static Connection con;

    public functions() {
        con = (Connection) utils.databaseDetails.conDB();
    }

    //get current date and time
    public void currentDateTime(JLabel l) {

        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = new Date();
        l.setText((dateFormat.format(date))); //2016/11/16 12:08:43

    }// end of the function

    //load data to the table to show all the fines of the vehicles
    public void loadDataToTable(JTable x) {

        try {
            String query = "SELECT * FROM ProductSupplierView";

            Statement st;

            st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            DefaultTableModel dm = (DefaultTableModel) x.getModel();
            while (rs.next()) {

                Object obj[] = {
                    rs.getInt("ProductID"),
                    rs.getString("ProductName"),
                    rs.getString("Description"),
                    rs.getString("Category"),
                    rs.getInt("UnitPrice"),
                    rs.getString("QuantityOnHand"),
                    rs.getString("ReorderLevel"),
                    rs.getString("SupplierName"),
                    rs.getString("DateAdded"),};
                dm.addRow(obj);

            }

            //con.close();
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//end of the function

    //load the customer name
    public void loadCustomers(JComboBox<String> c) {
        try {
            String query = "SELECT FirstName FROM customer";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    // Iterate through the result set and add customer names to the JComboBox
                    while (rs.next()) {
                        c.addItem(rs.getString("FirstName"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function

    //load the user name
    public void loadUsers(JComboBox<String> c) {
        try {
            String query = "SELECT Username FROM users";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    while (rs.next()) {
                        c.addItem(rs.getString("Username"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function

    //load the products to combobox
    public void loadProducts(JComboBox<String> c) {
        try {
            String query = "SELECT productName FROM product";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    while (rs.next()) {
                        c.addItem(rs.getString("productName"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function

    //get the calculation data for the totalAmount textfield
    public void calculateTotalAmount(JTextField quantityTxt,
            JTextField unitPriceTxt,
            JTextField totalTxt) {
        try {
            int quantity = Integer.parseInt(quantityTxt.getText());
            double unitPrice = Double.parseDouble(unitPriceTxt.getText());

            double totalAmount = quantity * unitPrice;
            totalTxt.setText(String.valueOf(totalAmount));
        } catch (NumberFormatException ex) {
            //Handle the case when the text fields contain non-numeric values
        }
    }// end of the function

    //get the status of payment from the database
    public void loadPayStatus(JComboBox<String> c) {
        try {
            String query = "SELECT pay_status FROM `payment_status`";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    while (rs.next()) {
                        c.addItem(rs.getString("pay_status"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function

    //insert data into sales table
    public void newSale(
            String customerName,
            Date orderDate,
            String product,
            int qty,
            double unitPrice,
            double total,
            String paymentStatus,
            String soldBy,
            JTable jt
    ) throws SQLException {

        //get the customer id from the table
        String queryGetCustId = "SELECT CustomerID FROM customer WHERE FirstName="
                + "'" + customerName + "'";

        Statement st_CustID = con.createStatement();

        ResultSet rs_CustID = st_CustID.executeQuery(queryGetCustId);

        int customerID_ = 0;

        while (rs_CustID.next()) {
            customerID_ = rs_CustID.getInt("customerID");
        }

        //get the user id from the table
        String queryGetUserId = "SELECT UserId FROM users WHERE Username="
                + "'" + soldBy + "'";

        Statement st_UserID = con.createStatement();

        ResultSet rs_UserID = st_UserID.executeQuery(queryGetUserId);

        int UserId = 0;

        while (rs_UserID.next()) {
            UserId = rs_UserID.getInt("UserID");
        }
        //get the product id from the table
        String queryGetProdId = "SELECT ProductID FROM product WHERE ProductName="
                + "'" + product + "'";

        Statement st_pID = con.createStatement();

        ResultSet rs_pID = st_pID.executeQuery(queryGetProdId);

        int prodId = 0;

        while (rs_pID.next()) {
            prodId = rs_pID.getInt("ProductID");
        }

        //get the payment status id from the table
        String queryGetPayStId = "SELECT id FROM payment_status WHERE pay_status="
                + "'" + paymentStatus + "'";

        Statement st_payStID = con.createStatement();

        ResultSet rs_payStID = st_payStID.executeQuery(queryGetPayStId);

        int paySttsId = 0;

        while (rs_payStID.next()) {
            paySttsId = rs_payStID.getInt("id");
        }

        final String INSERT_QUERY = "INSERT INTO sales_ (sales_id,customer_id_fk, "
                + "order_date, product_id_fk, quantity, UnitPrice, TotalAmount,"
                + "Payment_Status_id_fk, Soldby_User_id_fk) VALUES (null,?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pst = con.prepareStatement(INSERT_QUERY);
        pst.setInt(1, customerID_);
        pst.setDate(2, (java.sql.Date) orderDate);
        pst.setInt(3, prodId);
        pst.setInt(4, qty);
        pst.setDouble(5, unitPrice);
        pst.setDouble(6, total);
        pst.setInt(7, paySttsId);
        pst.setInt(8, UserId);

        int rowsAffected = pst.executeUpdate();
        if (rowsAffected > 0) {

            // Show success message when data is inserted
            JOptionPane.showMessageDialog(null, "Record saved successfully!");

            populateJTable(jt);

        } else {
            // Show error message when data insertion fails
            JOptionPane.showMessageDialog(null, "Failed to save the record!");
        }

    }// end of the function

    //binding data for the table
    public ArrayList<Invoice> BindTable() {

        ArrayList<Invoice> list = new ArrayList<Invoice>();
        Statement st;
        ResultSet rs;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM sale_details_view");
            Invoice inv;
            while (rs.next()) {

                inv = new Invoice(
                        rs.getInt("sales_id"),
                        rs.getString("FirstName"),
                        rs.getDate("order_date"),
                        rs.getString("ProductName"),
                        rs.getInt("quantity"),
                        rs.getDouble("UnitPrice"),
                        rs.getDouble("totalAmount"),
                        rs.getString("pay_status"),
                        rs.getString("Username")
                );
                list.add(inv);
            }
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end

    //populate the table for invoicing
    public void populateJTable(JTable jt) {

        ArrayList<Invoice> list = BindTable();
        String[] columnName = {"Invoice No", "Customer", "Date", "Product",
            "Quantity", "Unit Price", "Total Amount", "Payment Statys", "Soldby"};
        Object[][] rows = new Object[list.size()][9];

        for (int i = 0; i < list.size(); i++) {
            rows[i][0] = list.get(i).getSales_id();
            rows[i][1] = list.get(i).getFirstName();
            rows[i][2] = list.get(i).getOrder_date();
            rows[i][3] = list.get(i).getProduct_name();
            rows[i][4] = list.get(i).getQty();
            rows[i][5] = list.get(i).getUnitPrice();
            rows[i][6] = list.get(i).getTotalAmount();
            rows[i][7] = list.get(i).getPayment_status();
            rows[i][8] = list.get(i).getUser();

        }

        theModelingTable model = new theModelingTable(rows, columnName);
        jt.setModel(model);
        //jt.setRowHeight(120);
        // jt.getColumnModel().getColumn(6).setPreferredWidth(150);
    }

    public void loadCustomer(JComboBox<String> c) {
        try {
            String query = "SELECT FirstName FROM `customer`";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    while (rs.next()) {
                        c.addItem(rs.getString("FirstName"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function

    //get the customer names in the jcombo as conditional 
    public ArrayList<Invoice> BindTable(String custName) {

        ArrayList<Invoice> list = new ArrayList<Invoice>();
        Statement st;
        ResultSet rs;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM "
                    + "sale_details_view "
                    + "WHERE FirstName='" + custName + "'");
            Invoice inv;
            while (rs.next()) {

                inv = new Invoice(
                        rs.getInt("sales_id"),
                        rs.getString("FirstName"),
                        rs.getDate("order_date"),
                        rs.getString("ProductName"),
                        rs.getInt("quantity"),
                        rs.getDouble("UnitPrice"),
                        rs.getDouble("totalAmount"),
                        rs.getString("pay_status"),
                        rs.getString("Username")
                );
                list.add(inv);
            }
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end

    //load data to jtable for invoice details
    public void populateJTable(JTable jt, JComboBox<String> c) {

        String selectedCust = c.getSelectedItem().toString();

        //String vwTableName = "sale_details_view";
        ArrayList<Invoice> list = BindTable(selectedCust);

        String[] columnName = {"Invoice No", "Customer", "Date", "Product",
            "Quantity", "Unit Price", "Total Amount", "Payment Status", "Soldby"};

        Object[][] rows = new Object[list.size()][9];

        for (int i = 0; i < list.size(); i++) {
            rows[i][0] = list.get(i).getSales_id();
            rows[i][1] = list.get(i).getFirstName();
            rows[i][2] = list.get(i).getOrder_date();
            rows[i][3] = list.get(i).getProduct_name();
            rows[i][4] = list.get(i).getQty();
            rows[i][5] = list.get(i).getUnitPrice();
            rows[i][6] = list.get(i).getTotalAmount();
            rows[i][7] = list.get(i).getPayment_status();
            rows[i][8] = list.get(i).getUser();

        }

        theModelingTable model = new theModelingTable(rows, columnName);
        jt.setModel(model);

        model.fireTableDataChanged();
        //jt.setRowHeight(120);
        // jt.getColumnModel().getColumn(6).setPreferredWidth(150);
    }

    //load data for the collected payments with paid condition
    public ArrayList<Invoice> BindTable(String custName, String condition) {

        ArrayList<Invoice> list = new ArrayList<>();
        Statement st;
        ResultSet rs;
        try {

            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM "
                    + "sale_details_view "
                    + "WHERE FirstName='" + custName + "' AND pay_status='" + condition + "'");
            Invoice inv;
            while (rs.next()) {

                inv = new Invoice(
                        rs.getInt("sales_id"),
                        rs.getString("FirstName"),
                        rs.getDate("order_date"),
                        rs.getString("ProductName"),
                        rs.getInt("quantity"),
                        rs.getDouble("UnitPrice"),
                        rs.getDouble("totalAmount"),
                        rs.getString("pay_status"),
                        rs.getString("Username")
                );
                list.add(inv);
            }
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }

        return list;

    }//end

    public void populateJTable_paid(JTable jt, JComboBox<String> c, String condition) {

        String selectedCust = c.getSelectedItem().toString();

        if (condition.equals("Yes")) {

            ArrayList<Invoice> list = BindTable(selectedCust, "Yes");

            String[] columnName = {"Invoice No", "Customer", "Date", "Product",
                "Quantity", "Unit Price", "Total Amount", "Payment Status", "Soldby"};

            Object[][] rows = new Object[list.size()][9];

            for (int i = 0; i < list.size(); i++) {
                rows[i][0] = list.get(i).getSales_id();
                rows[i][1] = list.get(i).getFirstName();
                rows[i][2] = list.get(i).getOrder_date();
                rows[i][3] = list.get(i).getProduct_name();
                rows[i][4] = list.get(i).getQty();
                rows[i][5] = list.get(i).getUnitPrice();
                rows[i][6] = list.get(i).getTotalAmount();
                rows[i][7] = list.get(i).getPayment_status();
                rows[i][8] = list.get(i).getUser();

            }

            theModelingTable model = new theModelingTable(rows, columnName);
            jt.setModel(model);

            model.fireTableDataChanged();
            //jt.setRowHeight(120);
            // jt.getColumnModel().getColumn(6).setPreferredWidth(150);
        } else if (condition.equals("No")) {

            ArrayList<Invoice> list = BindTable(selectedCust, "No");

            String[] columnName = {"Invoice No", "Customer", "Date", "Product",
                "Quantity", "Unit Price", "Total Amount", "Payment Status", "Soldby"};

            Object[][] rows = new Object[list.size()][9];

            for (int i = 0; i < list.size(); i++) {
                rows[i][0] = list.get(i).getSales_id();
                rows[i][1] = list.get(i).getFirstName();
                rows[i][2] = list.get(i).getOrder_date();
                rows[i][3] = list.get(i).getProduct_name();
                rows[i][4] = list.get(i).getQty();
                rows[i][5] = list.get(i).getUnitPrice();
                rows[i][6] = list.get(i).getTotalAmount();
                rows[i][7] = list.get(i).getPayment_status();
                rows[i][8] = list.get(i).getUser();

            }

            theModelingTable model = new theModelingTable(rows, columnName);
            jt.setModel(model);

            model.fireTableDataChanged();
        }
    }//end

    //operation button property settings
    public void operationButton(JButton b, String operationType) {
        switch (operationType) {
            case "update":
                setButtonProperties(b, "Update", "/Images/system-update.png", new Color(13, 146, 118));
                break;
            case "delete":
                setButtonProperties(b, "Delete", "/Images/delete.png", new Color(208, 72, 72));
                break;
        }
    }//end

    public void setButtonProperties(JButton button, String buttonText, String iconPath, Color backgroundColor) {
        button.setSelected(true);
        button.setIcon(new javax.swing.ImageIcon(getClass().getResource(iconPath)));
        button.setBackground(backgroundColor);
        button.setForeground(Color.BLACK);
        button.setText(buttonText);
    }

    //update invoice details if any
    public void doOperation(
            int inv_salesOrd_no,
            JTextField jTextField_custName,
            Date text_date,
            JTextField jTextField_productName,
            JTextField jTextField_qty_,
            JTextField jTextField_unit_price,
            JTextField jTextField_total_Amount,
            JTextField jTextField_paymentstt,
            JTextField jTextField_soldBy,
            JTable tableBindingUpdateData
    ) {

        try {

            String queryGetCustId = "SELECT CustomerID FROM customer WHERE FirstName = ?";
            try (PreparedStatement pstCustID = con.prepareStatement(queryGetCustId)) {
                pstCustID.setString(1, jTextField_custName.getText());
                ResultSet rsCustId = pstCustID.executeQuery();

                int custID = 0;
                if (rsCustId.next()) {
                    custID = rsCustId.getInt("CustomerID");
                }

                String queryGetUserId = "SELECT UserID FROM users WHERE Username = ?";
                try (PreparedStatement pstUserId = con.prepareStatement(queryGetUserId)) {
                    pstUserId.setString(1, jTextField_soldBy.getText());
                    ResultSet rsUserId = pstUserId.executeQuery();

                    int userId = 0;
                    if (rsUserId.next()) {
                        userId = rsUserId.getInt("UserID");
                    }

                    String queryGetProdId = "SELECT ProductID FROM product WHERE ProductName = ?";
                    try (PreparedStatement pstProdId = con.prepareStatement(queryGetProdId)) {
                        pstProdId.setString(1, jTextField_productName.getText());
                        ResultSet rsProdId = pstProdId.executeQuery();

                        int prodID = 0;
                        if (rsProdId.next()) {
                            prodID = rsProdId.getInt("ProductID");
                        }

                        String queryPayStatus = "SELECT id FROM payment_status WHERE pay_status = ?";
                        try (PreparedStatement pstPayStatus = con.prepareStatement(queryPayStatus)) {
                            pstPayStatus.setString(1, jTextField_paymentstt.getText());
                            ResultSet rsPayStatus = pstPayStatus.executeQuery();

                            int PayStatusID = 0;
                            if (rsPayStatus.next()) {
                                PayStatusID = rsPayStatus.getInt("id");
                            }
                            String queryUpdate
                                    = "UPDATE sales_ SET "
                                    + "customer_id_fk = ?,"
                                    + "order_date = ?,"
                                    + "product_id_fk = ?,"
                                    + "quantity = ?,"
                                    + "UnitPrice = ?,"
                                    + "TotalAmount = ?,"
                                    + "Payment_Status_id_fk = ?,"
                                    + "Soldby_User_id_fk = ? "
                                    + "WHERE sales_id = '" + inv_salesOrd_no + "'"; // Ensure spaces between clauses

                            try (PreparedStatement ps = con.prepareStatement(queryUpdate)) {
                                //ps.setInt(1, inv_salesOrd_no); // Assuming sales_id is an integer
                                ps.setInt(1, custID);
                                ps.setDate(2, new java.sql.Date(text_date.getTime())); // Convert Java Date to java.sql.Date
                                ps.setInt(3, prodID);
                                ps.setInt(4, Integer.parseInt(jTextField_qty_.getText()));
                                ps.setDouble(5, Double.parseDouble(jTextField_unit_price.getText()));
                                ps.setDouble(6, Double.parseDouble(jTextField_total_Amount.getText()));
                                ps.setInt(7, PayStatusID);
                                ps.setInt(8, userId);

                                int rowsAffected = ps.executeUpdate();

                                if (rowsAffected > 0) {

                                    JOptionPane.showMessageDialog(null, "Update saved successfully!");

                                    populateJTable(tableBindingUpdateData);
                                } else {
                                    JOptionPane.showMessageDialog(null, "Failed to update the record!");
                                }
                            } catch (SQLException ex) {
                                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
                            }

                        }
                    }
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error in the database system!");
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
            System.err.println("functions.java: " + ex.getMessage());
        }

    }//end

    //DELETE RECORD FOR INVOICE DETAILS
    public void deleteRecord(int sales_id, JTable tableBindingUpdateData) {
        int option = JOptionPane.showConfirmDialog(null,
                "Are you sure you want to delete the record with sales ID " + sales_id + "?",
                "Delete Confirmation", JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            // The user confirmed the deletion
            String query = "DELETE FROM sales_ WHERE sales_id = ?";

            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setInt(1, sales_id);

                int rowsAffected = ps.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Record with sales ID " + sales_id + " deleted successfully");

                    populateJTable(tableBindingUpdateData);
                } else {
                    JOptionPane.showMessageDialog(null, "No record found with sales ID " + sales_id);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error deleting record from sales_ table: " + ex.getMessage());
            }
        } else {
            // The user canceled the deletion
            JOptionPane.showMessageDialog(null, "Deletion canceled by the user");
        }
    }

    //add new entry of items to stock
    public void insertToStock(
            String product,
            Date date,
            int qty,
            double unit_price,
            String stock_branch
    ) {
        //get product id
        String queryGetProdId = "SELECT ProductID FROM product WHERE ProductName = ?";
        try (PreparedStatement pstProdId = con.prepareStatement(queryGetProdId)) {
            pstProdId.setString(1, product);
            ResultSet rsProdId = pstProdId.executeQuery();

            int prodID = 0;
            if (rsProdId.next()) {
                prodID = rsProdId.getInt("ProductID");
            }
            //get the customer id from the table
            String queryGetStockId = "SELECT id FROM stock_branches WHERE branch = ?";
            try (PreparedStatement pstStktID = con.prepareStatement(queryGetStockId)) {
                pstStktID.setString(1, stock_branch);
                ResultSet rsStktID = pstStktID.executeQuery();

                int branchID = 0;
                if (rsStktID.next()) {
                    branchID = rsStktID.getInt("id");
                }
                final String INSERT_QUERY = "INSERT INTO `stocks`"
                        + "(`stockID`, `productID_FK`, `date`, "
                        + "`quantity`, `unitPrice`, `stock_branch_fkID`)"
                        + " VALUES (null,?,?,?,?,?)";
                PreparedStatement pst = con.prepareStatement(INSERT_QUERY);
                pst.setInt(1, prodID);
                pst.setDate(2, (java.sql.Date) date);
                pst.setInt(3, qty);
                pst.setDouble(4, unit_price);
                pst.setDouble(5, branchID);

                int rowsAffected = pst.executeUpdate();
                if (rowsAffected > 0) {

                    // Show success message when data is inserted
                    JOptionPane.showMessageDialog(null, "Record saved successfully!");

                    //populateJTable(jt);
                } else {
                    // Show error message when data insertion fails
                    JOptionPane.showMessageDialog(null, "Failed to save the record!");
                }

            } catch (SQLException ex) {
                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//end

    //load the branches
    public void loadStockBranches(JComboBox<String> c) {
        try {
            String query = "SELECT branch FROM stock_branches";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    // Iterate through the result set and add customer names to the JComboBox
                    while (rs.next()) {
                        c.addItem(rs.getString("branch"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function

    // Populate the JTable for stocks
    public ArrayList<stock_map> populateJTable(JTable jt, String vw) {
        ArrayList<stock_map> list = new ArrayList<>();

        try {

            //vw="vw_stocks";
            String queryGetUserId = "SELECT* FROM " + vw;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(queryGetUserId);

            try {

                while (rs.next()) {
                    stock_map stk;
                    stk = new stock_map(
                            rs.getInt("stockID"),
                            rs.getString("ProductName"),
                            rs.getDate("date"),
                            rs.getInt("quantity"),
                            rs.getDouble("UnitPrice"),
                            rs.getString("branch")
                    );
                    list.add(stk);

                }
            } catch (SQLException ex) {
                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
            }
            String[] columnName = {"Stock ID", "Product", "Date", "Quantity", "Unit Price", "Branch Code"};
            Object[][] rows = new Object[list.size()][6];

            for (int i = 0; i < list.size(); i++) {
                stock_map currentItem = list.get(i);
                rows[i][0] = currentItem.getStock_id();
                rows[i][1] = currentItem.getProduct_name();
                rows[i][2] = currentItem.getDate_();
                rows[i][3] = currentItem.getQty();
                rows[i][4] = currentItem.getUnit_price();
                rows[i][5] = currentItem.getBranch_code();
            }

            theModelingTable model = new theModelingTable(rows, columnName);
            jt.setModel(model);
            // jt.setRowHeight(120);
            // jt.getColumnModel().getColumn(6).setPreferredWidth(150);
            //return list;

        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end

    //insert new items to the stocks
    public void insertStockNewItem(
            String product,
            Date entry_date,
            int qty,
            double unit_price,
            String branch_code,
            JTable jt
    ) {

        try {
            //get the product id from the table
            String queryGetProdId = "SELECT ProductID FROM product WHERE ProductName="
                    + "'" + product + "'";

            Statement st_pID = con.createStatement();

            ResultSet rs_pID = st_pID.executeQuery(queryGetProdId);

            int prodId = 0;

            while (rs_pID.next()) {
                prodId = rs_pID.getInt("ProductID");
            }

            //get the stock branch ID
            String queryGetBrnchId = "SELECT id FROM stock_branches WHERE branch="
                    + "'" + branch_code + "'";

            Statement st_bID = con.createStatement();

            ResultSet rs_bID = st_bID.executeQuery(queryGetBrnchId);

            int bId = 0;

            while (rs_bID.next()) {
                bId = rs_bID.getInt("id");
            }

            final String INSERT_QUERY = "INSERT INTO `stocks`"
                    + "(`stockID`, `productID_FK`, `date`, `quantity`, "
                    + "`unitPrice`, `stock_branch_fkID`) "
                    + "VALUES (null,?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(INSERT_QUERY);
            pst.setInt(1, prodId);
            pst.setDate(2, (java.sql.Date) entry_date);
            pst.setInt(3, qty);
            pst.setDouble(4, unit_price);
            pst.setDouble(5, bId);

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {

                // Show success message when data is inserted
                JOptionPane.showMessageDialog(null, "Record saved successfully!");

                populateJTable(jt, "vw_stocks");

            } else {
                // Show error message when data insertion fails
                JOptionPane.showMessageDialog(null, "Failed to save the record!");
            }
        } // end of the function
        catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end

    //update stocks details if any
    public void doOperation(
            int stock_ID,
            String product,
            Date text_date,
            int qty,
            double unit_price,
            String branch_code,
            JTable jt
    ) {

        String queryGetProdId = "SELECT ProductID FROM product WHERE ProductName = ?";
        try (PreparedStatement pstProdId = con.prepareStatement(queryGetProdId)) {
            pstProdId.setString(1, product);
            ResultSet rsProdId = pstProdId.executeQuery();

            int prodID = 0;
            if (rsProdId.next()) {
                prodID = rsProdId.getInt("ProductID");
            }

            String queryPayStatus = "SELECT id FROM stock_branches WHERE branch = ?";
            try (PreparedStatement pstbrnch = con.prepareStatement(queryPayStatus)) {
                pstbrnch.setString(1, branch_code);
                ResultSet rsBrnch = pstbrnch.executeQuery();

                int bID = 0;
                if (rsBrnch.next()) {
                    bID = rsBrnch.getInt("id");
                }
                String queryUpdate
                        = "UPDATE `stocks` SET"
                        + "`productID_FK`=?,"
                        + "`date`=?,"
                        + "`quantity`=?,"
                        + "`unitPrice`=?,"
                        + "`stock_branch_fkID`=? WHERE stockID='" + stock_ID + "'";

                try (PreparedStatement ps = con.prepareStatement(queryUpdate)) {
                    //ps.setInt(1, inv_salesOrd_no); // Assuming sales_id is an integer
                    ps.setInt(1, prodID);
                    ps.setDate(2, new java.sql.Date(text_date.getTime())); // Convert Java Date to java.sql.Date
                    ps.setInt(3, qty);
                    ps.setDouble(4, unit_price);
                    ps.setInt(5, bID);

                    int rowsAffected = ps.executeUpdate();

                    if (rowsAffected > 0) {

                        JOptionPane.showMessageDialog(null, "Update saved successfully!");

                        populateJTable(jt, "vw_stocks");
                    } else {
                        JOptionPane.showMessageDialog(null, "Failed to update the record!");
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
                }

            }
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end

    // DELETE STOCK RECORD
    public void deleteRecord(int stock_id, JTable jt, String dbTableName) {
        int option = JOptionPane.showConfirmDialog(null,
                "Are you sure you want to delete the record with Stock ID " + stock_id + "?",
                "Delete Confirmation", JOptionPane.YES_NO_OPTION);

        if (option == JOptionPane.YES_OPTION) {
            // The user confirmed the deletion
            String query = "DELETE FROM " + dbTableName + " WHERE stockID = ?";

            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setInt(1, stock_id);

                int rowsAffected = ps.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(null, "Record with Stock ID " + stock_id + " deleted successfully");

                    populateJTable(jt, "vw_stocks");

                } else {
                    JOptionPane.showMessageDialog(null, "No record found with Stock ID " + stock_id);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error deleting record from " + dbTableName + " table: " + ex.getMessage());
                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            // The user canceled the deletion
            JOptionPane.showMessageDialog(null, "Deletion canceled by the user");
        }
    }

    //load the stock branches
    public void loadStocks(JComboBox c) {
        try {
            String query = "SELECT branch FROM stock_branches";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    // Iterate through the result set and add customer names to the JComboBox
                    while (rs.next()) {
                        c.addItem(rs.getString("branch"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end

    //populate fields for stock item transferring
    public void transferItem(
            String product,
            Date tf_date,
            int newQty,
            double unit_price,
            String author,
            String comment,
            String branch_code,
            String initial_stock,
            int stockID,
            int currentQty,
            JTable jt
    ) {

        //get the branch stock ID
        String queryGetbId = "SELECT id FROM stock_branches WHERE branch = ?";
        try (PreparedStatement pstBId = con.prepareStatement(queryGetbId)) {
            pstBId.setString(1, branch_code);
            ResultSet rsBId = pstBId.executeQuery();

            int BrId = 0;
            if (rsBId.next()) {
                BrId = rsBId.getInt("id");
            }
            //GET THE INITIAL STOCK ID
            String queryGetIniStkId = "SELECT id FROM stock_branches WHERE branch = ?";
            try (PreparedStatement pstIniId = con.prepareStatement(queryGetIniStkId)) {
                pstIniId.setString(1, initial_stock);
                ResultSet rsIniId = pstIniId.executeQuery();

                int IniStkId = 0;
                if (rsIniId.next()) {
                    IniStkId = rsBId.getInt("id");
                }

                //get the author ID    
                String queryGetUserId = "SELECT UserID FROM users WHERE Username = ?";
                try (PreparedStatement pstUserId = con.prepareStatement(queryGetUserId)) {
                    pstUserId.setString(1, author);
                    ResultSet rsUserId = pstUserId.executeQuery();

                    int userId = 0;
                    if (rsUserId.next()) {
                        userId = rsUserId.getInt("UserID");
                    }
                    //GET THE PRODUCT ID
                    String queryGetProdId = "SELECT ProductID FROM product WHERE ProductName = ?";
                    try (PreparedStatement pstProdId = con.prepareStatement(queryGetProdId)) {
                        pstProdId.setString(1, product);
                        ResultSet rsProdId = pstProdId.executeQuery();

                        int prodID = 0;
                        if (rsProdId.next()) {
                            prodID = rsProdId.getInt("ProductID");
                        }

                        //GET THE current stock qty 
                        String queryGetcQty = "SELECT QuantityOnHand FROM product WHERE ProductName = ?";
                        try (PreparedStatement pstCQty = con.prepareStatement(queryGetcQty)) {
                            pstCQty.setInt(1, currentQty);
                            ResultSet rsCQty = pstCQty.executeQuery();

                            int currQty = 0;
                            if (rsCQty.next()) {
                                currQty = rsCQty.getInt("QuantityOnHand");
                            }
                            try {
                                final String INSERT_QUERY = "INSERT INTO `transferred_stock`"
                                        + "(`ts_ID`, "
                                        + "`product_id_fk`, "
                                        + "`transferred_date`, "
                                        + "`qty`, "
                                        + "`unit_price`, "
                                        + "`t_person_id_fk`, "
                                        + "`branch_id_fk`, "
                                        + "`comment`, "
                                        + "`initial_stockID_fk`) VALUES (null,?,?,?,?,?,?,?,?)";

                                PreparedStatement pst = con.prepareStatement(INSERT_QUERY);
                                pst.setInt(1, prodID);
                                pst.setDate(2, (java.sql.Date) tf_date);
                                pst.setInt(3, newQty);
                                pst.setDouble(4, unit_price);
                                pst.setInt(5, userId);
                                pst.setInt(6, BrId);
                                pst.setString(7, comment);
                                pst.setInt(8, IniStkId);

                                int updatedQty = currentQty - newQty;

                                String queryUpdate = "UPDATE `stocks` SET"
                                        + "`quantity`=? WHERE stockID='" + stockID + "'";

                                try (PreparedStatement ps = con.prepareStatement(queryUpdate)) {
                                    ps.setInt(1, updatedQty);

                                    int updatedRowAffected = ps.executeUpdate();

                                    int rowsAffected = pst.executeUpdate();
                                    if (rowsAffected > 0 && updatedRowAffected > 0) {

                                        // Show success message when data is inserted
                                        JOptionPane.showMessageDialog(null, "' " + product + " '"
                                                + "item(s) transferred to " + branch_code + " "
                                                + "and " + initial_stock + " "
                                                + "stock is updated successfully!");

                                        populateJTable(jt, "vw_stocks");

                                    } else {
                                        // Show error message when data insertion fails
                                        JOptionPane.showMessageDialog(null, "Failed to transfer the item and update the stock!");
                                    }
                                }
                            } catch (SQLException ex) {
                                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }
                    }

                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end

    //populate jtable for all sub stocks
    // Populate the JTable for stocks
    public ArrayList<sub_stock_map> populateJTable(JTable jt, String vw, String stockBranch) {
        //ArrayList<sub_stock_map> list = new ArrayList<>();
        ArrayList<sub_stock_map> list = new ArrayList<>();

        try {

            if (stockBranch.equals("All")) {

                String query = "SELECT* FROM " + vw;

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(query);

                try {

                    while (rs.next()) {
                        sub_stock_map stk;
                        stk = new sub_stock_map(
                                rs.getInt("ts_ID"),
                                rs.getString("ProductName"),
                                rs.getDate("transferred_date"),
                                rs.getInt("TF_QTY"),
                                rs.getDouble("unit_price"),
                                rs.getString("Username"),
                                rs.getString("branch"),
                                rs.getString("comment")
                        );
                        list.add(stk);

                    }
                } catch (SQLException ex) {
                    Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
                }

            } else {

                String query = "SELECT* FROM " + vw + " WHERE branch='" + stockBranch + "'";

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(query);

                try {

                    while (rs.next()) {
                        sub_stock_map stk;
                        stk = new sub_stock_map(
                                rs.getInt("ts_ID"),
                                rs.getString("ProductName"),
                                rs.getDate("transferred_date"),
                                rs.getInt("TF_QTY"),
                                rs.getDouble("unit_price"),
                                rs.getString("Username"),
                                rs.getString("branch"),
                                rs.getString("comment")
                        );
                        list.add(stk);

                    }
                } catch (SQLException ex) {
                    Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            String[] columnName = {"TF_ID", "Product", "TF_Date", "Quantity", "Unit Price", "User",
                "Branch", "Comments"};
            Object[][] rows = new Object[list.size()][8];

            for (int i = 0; i < list.size(); i++) {
                sub_stock_map currentItem = list.get(i);
                rows[i][0] = currentItem.getTs_ID();
                rows[i][1] = currentItem.getProductName();
                rows[i][2] = currentItem.getTf_date();
                rows[i][3] = currentItem.getTf_qty();
                rows[i][4] = currentItem.getUnit_price();
                rows[i][5] = currentItem.getUser_name();
                rows[i][6] = currentItem.getBranch();
                rows[i][7] = currentItem.getComment();

            }

            theModelingTable model = new theModelingTable(rows, columnName);
            jt.setModel(model);
            // jt.setRowHeight(120);
            // jt.getColumnModel().getColumn(6).setPreferredWidth(150);
            //return list;

        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end

    //populate jtable for the employees
    public ArrayList<employee_> populateJTable_emp(JTable jt, String vw) {
        //ArrayList<sub_stock_map> list = new ArrayList<>();
        ArrayList<employee_> list = new ArrayList<>();

        try {
            String query = "SELECT* FROM " + vw;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            try {

                while (rs.next()) {
                    employee_ emp;
                    emp = new employee_(
                            rs.getInt("emp_id"),
                            rs.getString("Firstname"),
                            rs.getString("Lastname"),
                            rs.getString("address"),
                            rs.getString("phone"),
                            rs.getString("address"),
                            rs.getString("tazkera_id"),
                            rs.getDouble("salary"),
                            rs.getBytes("photo"),
                            rs.getString("responsibility"),
                            rs.getString("departmentName")
                    );
                    list.add(emp);
                }
            } catch (SQLException ex) {
                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
            }
            String[] columnName = {"empID", "Firstname",
                "Lastname", "Email", "Phone", "Address",
                "TazkiraID", "Salary", "Photo", "Responsibility", "Dept"};
            Object[][] rows = new Object[list.size()][11];

            for (int i = 0; i < list.size(); i++) {
                employee_ currentItem = list.get(i);
                rows[i][0] = currentItem.getEmpID();
                rows[i][1] = currentItem.getFirstname();
                rows[i][2] = currentItem.getLastname();
                rows[i][3] = currentItem.getEmail_address();
                rows[i][4] = currentItem.getPhone();
                rows[i][5] = currentItem.getAddress();
                rows[i][6] = currentItem.getTazkiraID();
                rows[i][7] = currentItem.getSalary();
                if (currentItem.getPhoto() != null) {
                    ImageIcon image = new ImageIcon(new ImageIcon(currentItem.
                            getPhoto()).getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH));
                    rows[i][8] = image;
                } else {
                    rows[i][8] = null;
                }
                //rows[i][7] = currentItem.getPhoto();
                rows[i][9] = currentItem.getReponsibility();
                rows[i][10] = currentItem.getDepartment_id();

            }

            emp_modeling_table model = new emp_modeling_table(rows, columnName);
            jt.setModel(model);
            jt.setRowHeight(120);
            jt.getColumnModel().getColumn(8).setPreferredWidth(150);
            //return list;

        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end

    //insert new employee
    public void addNewEmployee(
            String firstName,
            String lastName,
            String email,
            String phone,
            String address,
            String tazkiraID,
            Double Salary,
            InputStream photo,
            String responsibility,
            String dept
    ) {

        try {
            //get the dept id from the table
            String queryGetDeptId = "SELECT id FROM department WHERE departmentName="
                    + "'" + dept + "'";

            Statement st_dID = con.createStatement();

            ResultSet rs_dID = st_dID.executeQuery(queryGetDeptId);

            int deptID = 0;

            while (rs_dID.next()) {
                deptID = rs_dID.getInt("id");
            }

            final String INSERT_QUERY = "INSERT INTO `employees`"
                    + "(`emp_id`, `Firstname`, `Lastname`, `email`, `phone`, "
                    + "`address`, `tazkera_id`, `salary`,`photo`, `responsibility`, "
                    + "`department_id_fk`) VALUES (null,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(INSERT_QUERY);
            pst.setString(1, firstName);
            pst.setString(2, lastName);
            pst.setString(3, email);
            pst.setString(4, phone);
            pst.setString(5, address);
            pst.setString(6, tazkiraID);
            pst.setDouble(7, Salary);
            pst.setBlob(8, photo);
            pst.setString(9, responsibility);
            pst.setInt(10, deptID);

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {

                // Show success message when data is inserted
                JOptionPane.showMessageDialog(null, "Record saved successfully!");
                employee e = new employee();

                populateJTable_emp(e.jTable_employee, "vw_emp_details");

            } else {
                // Show error message when data insertion fails
                JOptionPane.showMessageDialog(null, "Failed to save the record!");
            }
        } // end of the function
        catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end

    //load the dept to combobox
    public void loadDepartment(JComboBox<String> c) {
        try {
            String query = "SELECT departmentName FROM department";

            // Establish the connection and create a PreparedStatement
            try (PreparedStatement ps = con.prepareStatement(query)) {
                // Execute the query
                try (ResultSet rs = ps.executeQuery()) {
                    // Clear existing items in the JComboBox
                    //c.removeAllItems();

                    while (rs.next()) {
                        c.addItem(rs.getString("departmentName"));
                    }
                }
            }
        } catch (SQLException ex) {
            // Properly handle and log any SQL exceptions
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
    }// end of the function
    
    
    //search for the employee record ID
    public ArrayList<employee_> populateJTable(JTable jt, String vw, int ID) {
        ArrayList<employee_> list = new ArrayList<>();

        try {
            String query = "SELECT* FROM " + vw +"WHERE emp_id='"+ID+"'";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            try {

                while (rs.next()) {
                    employee_ emp;
                    emp = new employee_(
                            rs.getInt("emp_id"),
                            rs.getString("Firstname"),
                            rs.getString("Lastname"),
                            rs.getString("address"),
                            rs.getString("phone"),
                            rs.getString("address"),
                            rs.getString("tazkera_id"),
                            rs.getDouble("salary"),
                            rs.getBytes("photo"),
                            rs.getString("responsibility"),
                            rs.getString("departmentName")
                    );
                    list.add(emp);
                }
            } catch (SQLException ex) {
                Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
            }
            String[] columnName = {"empID", "Firstname",
                "Lastname", "Email", "Phone", "Address",
                "TazkiraID", "Salary", "Photo", "Responsibility", "Dept"};
            Object[][] rows = new Object[list.size()][11];

            for (int i = 0; i < list.size(); i++) {
                employee_ currentItem = list.get(i);
                rows[i][0] = currentItem.getEmpID();
                rows[i][1] = currentItem.getFirstname();
                rows[i][2] = currentItem.getLastname();
                rows[i][3] = currentItem.getEmail_address();
                rows[i][4] = currentItem.getPhone();
                rows[i][5] = currentItem.getAddress();
                rows[i][6] = currentItem.getTazkiraID();
                rows[i][7] = currentItem.getSalary();
                if (currentItem.getPhoto() != null) {
                    ImageIcon image = new ImageIcon(new ImageIcon(currentItem.
                            getPhoto()).getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH));
                    rows[i][8] = image;
                } else {
                    rows[i][8] = null;
                }
                //rows[i][7] = currentItem.getPhoto();
                rows[i][9] = currentItem.getReponsibility();
                rows[i][10] = currentItem.getDepartment_id();

            }

            emp_modeling_table model = new emp_modeling_table(rows, columnName);
            jt.setModel(model);
            jt.setRowHeight(120);
            jt.getColumnModel().getColumn(8).setPreferredWidth(150);
            //return list;

        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end


    //get the salary total
    protected void salaryTotal(Double x){
    
          try {
            String query = "SELECT SUM(salary) FROM `vw_emp_details`";

            Statement st;

            st = con.createStatement();

            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {

                    x= rs.getDouble("SUM(salary)");
  
            };
            //con.close();
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
       
    
        
    }//end


    

    protected void sum_sales(String customerName){
                try {
            String query = "SELECT SUM(TotalAmount) "
                    + "AS `sales Total` FROM sale_details_view "
                    + "WHERE FirstName='"+customerName+"'";

            Statement st;

            st = con.createStatement();

            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {

                    rs.getInt("sales Total");
  
            };

            

            //con.close();
        } catch (SQLException ex) {
            Logger.getLogger(functions.class.getName()).log(Level.SEVERE, null, ex);
        }
       
    
    }//end
    //                          TEST FUNCTIONS                 
    //###################################################################################################
    //                          TEST FUNCTIONS                 
    //                          TEST FUNCTIONS                 
    public void test() {
        String a = "EDRISE";
        System.out.print(a.toLowerCase());

    }
    // #####################    END OF THE CLASS    ##################### 

}
