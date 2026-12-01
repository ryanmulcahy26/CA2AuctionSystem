package org.example.campsitemanagementsystem;

import java.io.Serializable;

public class Bidder implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer identifier;
    private String name;
    private String address;
    private String dateOfBirth;
    private String email;
    private String phoneNumber;
    private RapidHashSC<Bid> bids;
    private String password;

    public Bidder(Integer identifier, String name, String address, String dateOfBirth, String email, String phoneNumber, String password){

        this.password = password;
        this.identifier=identifier;
        this.name=name;
        this.address=address;
        this.dateOfBirth=dateOfBirth;
        this.email=email;
        this.phoneNumber=phoneNumber;
        this.bids = new RapidHashSC<>(16);

    }

    public Integer getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Integer identifier) {
        this.identifier = identifier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public RapidHashSC<Bid> getBids() {
        return bids;
    }



    public void setBids(RapidHashSC<Bid> Bids) {
        this.bids = bids;
    }

    public void addBid(Bid bid, Integer key){
        bids.add(bid, key);
    }

    public void removeBid(Integer key){
        bids.remove(key);
    }

    public String getAddress(){
        return address;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void setAddress(String address){
        this.address=address;
    }

    public String toString(){
        return "Bidder ID: "+identifier+", Name: "+name+", Address: "+address+", Date of Birth: "+dateOfBirth+", Email: "+email+", Phone Number "+phoneNumber;
    }


}
