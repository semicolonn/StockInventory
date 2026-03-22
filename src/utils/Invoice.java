package utils;

import java.util.Date;


//this class is created for the getting data to the Table for invoices
public class Invoice {

    private int sales_id;
    private String firstName;
    private Date order_date;
    private String product_name;
    private int qty;
    private double unitPrice;
    private double totalAmount;
    private String payment_status;
    private String user;

    public Invoice(int saleId, String first_name, Date orderDate,
            String productName, int quantity, double unitPrice, double total_amount,
            String paymentStatus, String User) {
        this.sales_id= saleId;
        this.firstName=first_name;
        this.order_date=orderDate;
        this.product_name=productName;
        this.qty=quantity;
        this.unitPrice=unitPrice;
        this.totalAmount=total_amount;
        this.payment_status=paymentStatus;
        this.user=User;
        
    }

    public int getSales_id() {
        return sales_id;
    }

    public String getFirstName() {
        return firstName;
    }

    public Date getOrder_date() {
        return order_date;
    }

    public String getProduct_name() {
        return product_name;
    }

    public int getQty() {
        return qty;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPayment_status() {
        return payment_status;
    }

    public String getUser() {
        return user;
    }

    public void setSales_id(int sales_id) {
        this.sales_id = sales_id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setOrder_date(Date order_date) {
        this.order_date = order_date;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public void setUser(String user) {
        this.user = user;
    }

}
