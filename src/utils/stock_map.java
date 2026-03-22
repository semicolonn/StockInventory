package utils;

import java.util.Date;

public class stock_map {

    int stock_id;
    String product_name;
    Date date_;
    int qty;
    double unit_price;
    String branch_code;

    //first type constructor
    public stock_map(
            int stockId,
            String productName,
            Date date,
            int qty_,
            double unitPrice,
            String branchID_code) {
        
        this.stock_id = stockId;
        this.product_name = productName;
        this.date_ = date;
        this.qty = qty_;
        this.unit_price = unitPrice;
        this.branch_code = branchID_code;

    }

    //second type constructor
    public stock_map(
            String productName,
            Date date,
            int qty_,
            double unitPrice,
            String branchID_code) {

        this.product_name = productName;
        this.date_ = date;
        this.qty = qty_;
        this.unit_price = unitPrice;
        this.branch_code = branchID_code;

    }

    public int getStock_id() {
        return stock_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public Date getDate_() {
        return date_;
    }

    public int getQty() {
        return qty;
    }

    public double getUnit_price() {
        return unit_price;
    }

    public String getBranch_code() {
        return branch_code;
    }

    public void setStock_id(int stock_id) {
        this.stock_id = stock_id;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setDate_(Date date_) {
        this.date_ = date_;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public void setUnit_price(double unit_price) {
        this.unit_price = unit_price;
    }

    public void setBranch_code(String branch_code) {
        this.branch_code = branch_code;
    }

}
