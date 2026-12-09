package com.Labs;

import java.util.Scanner;

class Menu{
	int mId;
	String mname;
	String mtype;
	int mprice;
	
	Menu(int mId, String mname, String mtype, int mprice){
		this.mId = mId;
		this.mname = mname;
		this.mtype = mtype;
		this.mprice = mprice;	
	}
}

public class Restaurant {
	int totalBill = 0;
	boolean orderPlaced = false;
	Scanner sc= new Scanner(System.in);
	public static void main(String[] args) {
		int ch;
   System.out.println("========== RESTAURANT MANAGEMENT SYSTEM ==========");
   
		Restaurant r = new Restaurant();
//	    r.dispfoodmenu();
		
	    do {
	    	System.out.println("Press1 Display Food Menu");
			System.out.println("Press2 Place Food Order");
			System.out.println("Press3 Calculate Total Bill");
			System.out.println("Press4 Apply Discount");
			System.out.println("Press5 Cancel Order");
			System.out.println("Press6 Exit");
			System.out.println("Enter Your Choice:");
			ch=r.sc.nextInt();
			switch(ch) {
			case 1:
				r.dispfoodmenu();
				break;
			case	 2:
				r.placefoodorder();
				break;
			case 3:
				r.calculatetotalbill();
				break;
			case 4:
				r.applydiscount();
				break;
			case 5:
				r.cancelorder(); 
				break;
			case 6:
				System.out.println("Thank you for visiting :)");
			}
	    }while(ch!=6);
		

	}
	
	void dispfoodmenu() {
		
		Menu m = new Menu(1,"Pizza","veg",150);
		Menu m2 = new Menu(2, "Burger", "veg", 100);
		Menu m3 = new Menu(3, "Pasta", "veg", 180);
		Menu m4 = new Menu(4,"Chicken chilli","non-veg",250);
		Menu m5 = new Menu(5, "Sandwich", "veg", 100);
		Menu m6 = new Menu(6, "Dosa", "veg", 200);
		Menu m7 = new Menu(7, "Triple-rice", "non-veg", 200);
		
		System.out.println(m.mId+ " "+m.mname+ " "+m.mtype+" "+m.mprice);
		System.out.println(m2.mId + " " + m2.mname + " " + m2.mtype + " " + m2.mprice);
		System.out.println(m3.mId + " " + m3.mname + " " + m3.mtype + " " + m3.mprice);
		System.out.println(m4.mId + " " + m4.mname + " " + m4.mtype + " " + m4.mprice);
		System.out.println(m5.mId + " " + m5.mname + " " + m5.mtype + " " + m5.mprice);
		System.out.println(m6.mId + " " + m6.mname + " " + m6.mtype + " " + m6.mprice);
		System.out.println(m7.mId + " " + m7.mname + " " + m7.mtype + " " + m7.mprice);
		}
	void placefoodorder() {
	    System.out.println("Enter food item ID:");
	    int id = sc.nextInt();
        System.out.println("Enter quantity:");
	    int quantity = sc.nextInt();
	    int price = 0;

	    if (id == 1) {
	        price = 150;
	    } else if (id == 2) {
	        price = 100;
	    } else if (id == 3) {
	        price = 180;
	    } else if (id == 4) {
	        price = 250;
	    } else if (id == 5) {
	        price = 100;
	    } else if (id == 6) {
	        price = 200;
	    } else if (id == 7) {
	        price = 200;
	    } else {
	        System.out.println("Invalid food item ID");
	        return;
	    }

	    if (quantity <= 0) {
	        System.out.println("Invalid quantity");
	        return;
	    }

	    totalBill += price * quantity;
	    orderPlaced = true;
        System.out.println("Item added to order.");
	}
	void calculatetotalbill() {
		if (orderPlaced) {
	        System.out.println("Total Bill: " + totalBill);
	    } else {
	        System.out.println("No order has been placed yet.");
	    }
	}
	
	void applydiscount() {
		 if (orderPlaced) {
		        double discount = totalBill * 0.10;
		        double finalBill = totalBill - discount;

		        System.out.println("Discount: " + discount);
		        System.out.println("Final Bill: " + finalBill);
		    } else {
		        System.out.println("Please place an order first.");
		    }
	}
	void cancelorder() {
		 if (orderPlaced) {
		        totalBill = 0;
		        orderPlaced = false;
		        System.out.println("Order cancelled.");
		    } else {
		        System.out.println("No order to cancel.");
		    }
	}
}
