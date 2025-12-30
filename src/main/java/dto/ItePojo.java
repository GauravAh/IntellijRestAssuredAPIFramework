package dto;

import com.opencsv.bean.CsvBindByName;

public class ItePojo {

    @CsvBindByName(column="firstname")
    private String firstname;

    @CsvBindByName(column = "lastname")
    private String lastname;

    @CsvBindByName(column = "totalprice")
    private int totalprice;

    @CsvBindByName(column = "depositpaid")
    private boolean depositpaid;

    @CsvBindByName(column = "checkin")
    private String checkin;

    @CsvBindByName(column = "checkout")
    private String checkout;

    @CsvBindByName(column = "additionalneeds")
    private String additionalneeds;

    public String getFirstname(){
        return firstname;
    }
    public void setFirstname(String firstname){
        this.firstname=firstname;
    }

    public String getLastname(){
        return lastname;
    }
    public void setLastname(String lastname){
        this.lastname=lastname;
    }

    public int getTotalprice(){
        return totalprice;
    }
    public void setTotalprice(int totalprice){
        this.totalprice=totalprice;
    }

    public boolean getDepositpaid(){
        return depositpaid;
    }
    public void setDepositpaid(boolean depositpaid){
        this.depositpaid = depositpaid;
    }

    public String getCheckin(){
        return checkin;
    }

    public void setCheckin(String checkin){
        this.checkin = checkin;
    }

    public String getCheckout(){
        return checkout;
    }
    public void setCheckout(String checkout){
        this.checkout = checkout;
    }

    public String getAdditionalneeds(){
        return additionalneeds;
    }
    public void setAdditionalneeds(String additionalneeds){
        this.additionalneeds = additionalneeds;
    }

}
