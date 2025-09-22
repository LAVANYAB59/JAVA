package com.auction.bid;

import com.auction.bidder.Bidder;

public class Bid {
    private double amount;
    private Bidder bidder;

    public Bid(double amount, Bidder bidder) {
        this.amount = amount;
        this.bidder = bidder;
    }

    public double getAmount() { 
    	return amount; 
    	}
    public Bidder getBidder() { 
    	return bidder; 
    	}
}
