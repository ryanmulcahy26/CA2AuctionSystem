package org.example.auctionsystem;

import java.io.Serializable;

public class AuctionLot implements Serializable, HasId{

    private static final long serialVersionUID = 1L;

    private Integer identifier;
    private String name;
    private String address;
    private Integer yearOfOrigin;
    private String type;
    private String description;
    private Double size;
    //image
    private Double askingPrice;
    private RapidHashSC<Bid> bids;
    private String dateOfListing;
    private boolean isSold;
    private String dateOfSale;
    private Double finalPrice;
    private Bid currentBid;


    public AuctionLot(Integer identifier, String name, String address, Integer yearOfOrigin, String type, Double size, Double askingPrice, String dateOfListing, Bid currentBid){
        this.identifier=identifier;
        this.name=name;
        this.address=address;
        this.yearOfOrigin=yearOfOrigin;
        this.type=type;
        this.size=size;
        this.askingPrice=askingPrice;
        this.bids = new RapidHashSC<>(16);
        this.dateOfListing=dateOfListing;
        this.currentBid=currentBid;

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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public Integer getYearOfOrigin() {
        return yearOfOrigin;
    }

    public void setYearOfOrigin(Integer yearOfOrigin) {
        this.yearOfOrigin = yearOfOrigin;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getSize() {
        return size;
    }

    public void setSize(Double size) {
        this.size = size;
    }

    public Double getAskingPrice() {
        return askingPrice;
    }

    public void setAskingPrice(Double askingPrice) {
        this.askingPrice = askingPrice;
    }

    public RapidHashSC<Bid> getBids() {
        return bids;
    }

    public void addBid(Bid newBid, Integer key){
        bids.add(newBid, key);
    }

    public void setBids(RapidHashSC<Bid> bids) {
        bids = bids;
    }

    public void removeBid(Integer key){
        bids.remove(key);
    }

    public void deleteAllBids(){

    }



    public String getDateOfListing() {
        return dateOfListing;
    }

    public void setDateOfListing(String dateOfListing) {
        this.dateOfListing = dateOfListing;
    }

    public boolean isSold() {
        return isSold;
    }

    public void setSold(boolean sold) {
        isSold = sold;
    }

    public String getDateOfSale() {
        return dateOfSale;
    }

    public Double getFinalPrice() {
        return finalPrice;
    }

    public Bid getCurrentBid() {
        return currentBid;
    }

    public void setCurrentBid(Bid currentBid) {
        this.currentBid = currentBid;
    }

    public void setFinalPrice(Double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public void setDateOfSale(String dateOfSale) {
        this.dateOfSale = dateOfSale;
    }

    public String toString() {
        return "AuctionLot{" +
                "identifier=" + identifier +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", yearOfOrigin=" + yearOfOrigin +
                ", type='" + type + '\'' +
                ", size=" + size +
                ", askingPrice=" + askingPrice +
                ", Bids=" + bids +
                ", dateOfListing='" + dateOfListing + '\'' +
                ", isSold=" + isSold +
                ", dateOfSale='" + dateOfSale + '\'' +
                ", finalPrice=" + finalPrice +
                ", currentBid=" + currentBid +
                '}';
    }
}
