package com.foodwaste.foodsavier;

public class user {

    String foodname, quantity,donarname,address, mobile;


    public user(){}
    public user(String foodname, String quantity, String donarname, String address, String mobile) {
        this.foodname = foodname;
        this.quantity = quantity;
        this.donarname = donarname;
        this.address = address;
        this.mobile = mobile;
    }

    public String getFoodname() {
        return foodname;
    }

    public void setFoodname(String foodname) {
        this.foodname = foodname;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getDonarname() {
        return donarname;
    }

    public void setDonarname(String donarname) {
        this.donarname = donarname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
