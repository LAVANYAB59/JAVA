package com.auction.auction;

import com.auction.item.AuctionItem;
import com.auction.bid.Bid;
import java.util.ArrayList;
import java.util.List;

public class Auction {
    private AuctionItem item;
    private List<Bid> bids = new ArrayList<>();

    public Auction(AuctionItem item) { 
    	this.item = item;
    	}

    public void placeBid(Bid bid) {
        Bid highest = getHighestBid();
        if (highest == null || bid.getAmount() > highest.getAmount()) {
            bids.add(bid);
            System.out.println("Bid accepted: " + bid.getAmount());
        } else {
            System.out.println("Bid must be higher than current highest bid!");
        }
    }

    public void closeAuction() {
        Bid highest = getHighestBid();
        if (highest != null) {
            System.out.println("Auction closed! Winner: " + highest.getBidder().getName()
                    + " with bid " + highest.getAmount());
        } else {
            System.out.println("No bids placed. Auction closed with no winner.");
        }
    }

    private Bid getHighestBid() {
        if (bids.isEmpty()) return null;
        Bid highest = bids.get(0);
        for (Bid b : bids) {
            if (b.getAmount() > highest.getAmount()) {
                highest = b;
            }
        }
        return highest;
    }
}
