package com.auction.item;

import com.auction.seller.Seller;

public class AuctionItem {
    private String name;
    private Seller seller;

    public AuctionItem(String name, Seller seller) {
        this.name = name;
        this.seller = seller;
    }

    public String getName() { 
    	return name;
    	}
    public Seller getSeller() { 
    	return seller; 
    	}
}
