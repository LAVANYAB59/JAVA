package com.auction.main;

import com.auction.seller.Seller;
import com.auction.bidder.Bidder;
import com.auction.item.AuctionItem;
import com.auction.bid.Bid;
import com.auction.auction.Auction;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create seller and item
        System.out.print("Enter seller name: ");
        Seller seller = new Seller(sc.nextLine());

        System.out.print("Enter item name: ");
        AuctionItem item = new AuctionItem(sc.nextLine(), seller);

        Auction auction = new Auction(item);
        System.out.println("Auction started for: " + item.getName());

       
        while (true) {
            System.out.println("\n1. Place Bid");
            System.out.println("2. Close Auction");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) {
                System.out.print("Enter bidder name: ");
                String bidderName = sc.nextLine();
                Bidder bidder = new Bidder(bidderName);

                System.out.print("Enter bid amount: ");
                double amount = sc.nextDouble();
                sc.nextLine(); 

                auction.placeBid(new Bid(amount, bidder));
            } else if (choice == 2) {
                auction.closeAuction();
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
