package org.example.campsitemanagementsystem;
import java.io.Serializable;
public class Bid implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer identifier;
    private String datePlaced;
    private Double bidAmount;
    private Integer bidderId;
    private Integer lotId;


    public Bid(Integer identifier, String datePlaced, Double bidAmount, Integer bidderId, Integer lotId ) {
        this.identifier = identifier;
        this.datePlaced = datePlaced;
        this.bidAmount = bidAmount;
        this.bidderId = bidderId;
        this.lotId = lotId;
    }

    public Integer getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Integer identifier) {
        this.identifier = identifier;
    }

    public String getDatePlaced() {
        return datePlaced;
    }

    public void setDatePlaced(String datePlaced) {
        this.datePlaced = datePlaced;
    }

    public Double getBidAmount(){
        return bidAmount;
    }

    public void setBidAmount(Double bidAmount){
        this.bidAmount=bidAmount;
    }

    public Integer getBidderId(){
        return bidderId;
    }

    public void setBidderId(Integer bidderId){
        this.bidderId=bidderId;
    }

    public Integer getLotId(){
        return lotId;
    }
    public void setLotId(Integer lotId){
        this.lotId=lotId;
    }

    public String toString(){
        return "Bid ID: "+identifier+", Date Placed: "+datePlaced+", Bid Amount: "+bidAmount+", Bidder ID: "+bidderId+", Auction Lot: "+lotId;
    }
}
