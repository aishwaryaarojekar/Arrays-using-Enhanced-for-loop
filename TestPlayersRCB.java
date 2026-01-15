package com.tka.jan14;
import java.util.*;
public class TestPlayersRCB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner x=new Scanner(System.in);
		RCB_Players []rcb=new RCB_Players[11];
		
		rcb[0]=new RCB_Players(100, 18, 78,7096, "RCB", "Virat Kholi","Batter");
		rcb[1]=new RCB_Players(111,29,96,2940,"RCB","krunal Pandya","All-rounder");
		rcb[2]=new RCB_Players(112,34,54,6948,"RCB","Vicky Ostwal","All-rounder");
		rcb[3]=new RCB_Players(113,56,68,2324,"RCB","Satvik Deswal","Batter");
		rcb[4]=new RCB_Players(114,45,65,4567, "RCB","phil salt","wicket-keeper");
		rcb[5]=new RCB_Players(115,76,97,3428,"RCB","jacob bethell","All-rounder");
		rcb[6]=new RCB_Players(116,96,29,790,"RCB","Rajat patidar","Batter");
		rcb[7]=new RCB_Players(117,94,69,690,"RCB","Jitest Sharma","wicket- keeper");
		rcb[8]=new RCB_Players(118,38,96,1232,"RCB","Venkatesh Iyer","All-rounder");
		rcb[9]=new RCB_Players(119,65,56,3234,"RCB","Yash Dayal","Bowlers");
		rcb[10]=new RCB_Players(120,32,34,3482,"RCB","Suyash Sharma","Bowlers");
		//rcb[11]=new Players_RCB();//if we don't pass any value then it will print default value of data type
		
		String specialitys;
		int runs;
		int wickets,jno;
		
		System.out.print("enter the players speciality to get details: ");
		specialitys=x.next();
		
		for(RCB_Players r:rcb) {
			if(r. getSpecality().equals(specialitys)) {
				System.out.println(r);
			}else {
				System.out.println("No such Players details are avaliable!!");
			}
		}
		
		System.out.print("enter the  runs of player to get details: ");
		runs=x.nextInt();
		
		for(RCB_Players r:rcb) {
			if(r. getRuns()==runs) {
				System.out.println(r);
			}else {
				System.out.println("No such Players details are avaliable!!");
			}
		}
		
		System.out.print("enter the  wickets no  of player to get details: ");
		wickets=x.nextInt();
		
		for(RCB_Players r:rcb) {
			if(r. getWickets()==wickets) {
				System.out.println(r);
			}else {
				System.out.println("No such Players details are avaliable!!");
			}
		}
		
		System.out.print("enter the jersey no of players to get details: ");
		jno=x.nextInt();
		
		for(RCB_Players r:rcb) {
			if(r. getJno()==jno) {
				System.out.println(r);
			}else {
				System.out.println("No such Players details are avaliable!!");
			}
		}
		x.close();
	}
}
