package BankApp_Main;

import java.util.Scanner;

import Bank.Impl_Service.HDFC;
import Bank.InterFace_ServiceProvider.RBI;

public class BankApplication 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		RBI r=new HDFC();
		boolean flag=true;
		
		while(flag)
		{
			System.out.println("Press  :	1	to 	CREATE ACCOUNT ");
			System.out.println("Press  :  	2	to 	VIEW ACCOUNT DETAILS ");
			System.out.println("Press  :  	3	to 	DEPOSITE MONEY ");
			System.out.println("Press  :  	4	to	WITHDRAWL MONEY ");
			System.out.println("Press  :  	5	to 	SHOW BALANCE ");
			System.out.println("Press  :  	6	to 	Update Mobile Number ");
			System.out.println("Press  :  	7	to 	Update Address ");
			System.out.println("Press  :  	8	to 	Exit.... ");


			
			int ch=sc.nextInt();
			
			switch (ch)
			{
			case 1 : r.CreateAccount();
				break;
			case 2 : r.ViewAccountDetails();
				break;	
			case 3 : r.DepositeMoney();
				break;			
			case 4 : r.WithdrawlMoney();
				break;
			case 5 : r.ShowBalance();
				break;
			case 6 : r.UpdateMobieNumber();
				break;
			case 7 : r.updateAddress();
				break;
			case 8 : System.exit(ch);
				break;
			default:
				break;
			}
		}
		
	}

}
