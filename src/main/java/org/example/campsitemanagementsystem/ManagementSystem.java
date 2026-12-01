package org.example.campsitemanagementsystem;

import java.io.*;


public class ManagementSystem {



    private static RapidHashSC<AuctionLot> auctionLots = new RapidHashSC<>(16);
    private static RapidHashSC<Bidder> bidders = new RapidHashSC<>(16);
    private static RapidHashSC<Bid> bids = new RapidHashSC<>(16);

    public ManagementSystem() {


        bids = new RapidHashSC<>(16);
        bidders = new RapidHashSC<>(16);
        auctionLots = new RapidHashSC<>(16);

    }



    public AuctionLot addAuctionLot(Integer id, String name, String address, Integer yearOfOrigin, String type, Double size, Double askingPrice,String dateOfListing,Bid currentBid){
        AuctionLot lotToAdd = new AuctionLot(id,name,address,yearOfOrigin,type,size,askingPrice,dateOfListing,currentBid);
        auctionLots.add(lotToAdd, lotToAdd.getIdentifier());
        return lotToAdd;
    }

    public Bid addBid(Integer Id, String datePlaced, Double bidAmount, Integer bidderId,Integer lotIndex){
        Bid bidToAdd = new Bid(Id, datePlaced, bidAmount, bidderId, lotIndex);
        AuctionLot chosenLot = auctionLots.get(lotIndex);
        Bidder chosenBidder = bidders.get(bidderId);
        chosenBidder.addBid(bidToAdd,bidToAdd.getIdentifier());
        chosenLot.addBid(bidToAdd, bidToAdd.getIdentifier());
        bids.add(bidToAdd,bidToAdd.getIdentifier());
        return bidToAdd;
    }


    public Bidder addBidder(Integer Id, String name, String address, String dateOfBirth, String email, String phoneNumber,String password){
        Bidder bidderToAdd = new Bidder(Id,name,address,dateOfBirth,email,phoneNumber, password);
        bidders.add(bidderToAdd, bidderToAdd.getIdentifier());
        return bidderToAdd;
    }

    public void removeBid(Integer bidToDeleteKey){
        Bid chosenBid = bids.get(bidToDeleteKey);
        AuctionLot currentLot = auctionLots.get(chosenBid.getLotId());
        Bidder currentBidder = bidders.get(chosenBid.getBidderId());
        currentBidder.removeBid(bidToDeleteKey);
        currentLot.removeBid(bidToDeleteKey);
        bids.remove(bidToDeleteKey);



    }

    public void removeAuctionLot(AuctionLot lotToRemove){
        RapidHashSC<Bid> currentBids = lotToRemove.getBids();
        LinkedList<Bid> currentLinked = currentBids.getAll();
        for(int i=0;i< currentLinked.getSize();i++){
            Bid currentBid = currentLinked.get(i);
            Integer currentKey = currentBid.getIdentifier();
            bids.remove(currentKey);
            Integer bidderKey = currentBid.getBidderId();
            Bidder currentBidder = bidders.get(bidderKey);
            currentBidder.removeBid(currentKey);
        }
        Integer lotKey = lotToRemove.getIdentifier();
        auctionLots.remove(lotKey);
    }

    public void editBid(){

    }

    public RapidHashSC<AuctionLot> getAuctionLots(){
        return auctionLots;
    }

    public RapidHashSC<Bidder> getBidders(){
        return bidders;
    }

    public RapidHashSC<Bid> getAllBids(){
        return bids;
    }

    //remove from both method


}