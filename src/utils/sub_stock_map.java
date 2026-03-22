package utils;

import java.util.Date;

public class sub_stock_map {

    int ts_ID;
    String productName;
    Date tf_date;
    int tf_qty;
    double unit_price;
    String user_name;
    String branch;
    String comment;

    public sub_stock_map(int ts_ID, 
            String productName, 
            Date tf_date, 
            int tf_qty, 
            double unit_price, 
            String user_name, 
            String branch, 
            String comment) {
        
        this.ts_ID = ts_ID;
        this.productName = productName;
        this.tf_date = tf_date;
        this.tf_qty = tf_qty;
        this.unit_price = unit_price;
        this.user_name = user_name;
        this.branch = branch;
        this.comment = comment;
    }

    public void setTs_ID(int ts_ID) {
        this.ts_ID = ts_ID;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setTf_date(Date tf_date) {
        this.tf_date = tf_date;
    }

    public void setTf_qty(int tf_qty) {
        this.tf_qty = tf_qty;
    }

    public void setUnit_price(double unit_price) {
        this.unit_price = unit_price;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getTs_ID() {
        return ts_ID;
    }

    public String getProductName() {
        return productName;
    }

    public Date getTf_date() {
        return tf_date;
    }

    public int getTf_qty() {
        return tf_qty;
    }

    public double getUnit_price() {
        return unit_price;
    }

    public String getUser_name() {
        return user_name;
    }

    public String getBranch() {
        return branch;
    }

    public String getComment() {
        return comment;
    }


    
    
    
}
