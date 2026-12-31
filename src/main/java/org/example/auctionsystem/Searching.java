package org.example.auctionsystem;

public class Searching {

    // checks search box against value
    private static boolean matches(String value, String searchText){
        if (searchText == null || searchText.isBlank()) return true;
        if (value == null) return false;
        return value.toLowerCase().contains(searchText.trim().toLowerCase());
    }

    //new list of lots that match search boxes
    public static LinkedList<AuctionLot> searchLots(LinkedList<AuctionLot> lots, String name, String type, Integer year, String description){
        LinkedList<AuctionLot> results = new LinkedList<>();
        Node<AuctionLot> current = lots.getHead();
        while(current != null){
            AuctionLot lot = current.getData();
            if(matches(lot.getName(), name)
            && matches(lot.getType(), type)
            && matches(lot.getDescription(), description)
            && (year == null || year.equals(lot.getYearOfOrigin()))){
                results.add(lot);
            }
            current = current.getNext();
        }
        return results;
    }

    //returns a list of bidders that match search boxes
    public static LinkedList<Bidder> searchBidders(LinkedList<Bidder> bidders, String name, String address){
        LinkedList<Bidder> results = new LinkedList<>();
        Node<Bidder> current = bidders.getHead();
        while (current != null){
            Bidder bidder = current.getData();
            if(matches(bidder.getName(), name) && matches(bidder.getAddress(), address)){
                results.add(bidder);
            }
            current = current.getNext();
        }
        return results;
    }
}

