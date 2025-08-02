package Bank.Impl_Service;

import java.util.Scanner;

import Bank.InterFace_ServiceProvider.RBI;
import Bank.Model.Account;

public class HDFC implements RBI
{
	
	static
	{
		System.out.println("----------***** Welcome To HDFC Bank *****----------");
	}
	static
	{
		System.out.println("----------*****----------------------*****----------");
	}
	
	Account ac=null;
	Scanner sc=new Scanner(System.in);
	
	@Override
	public void CreateAccount() 
	{
		System.out.println("------------------------------");
		System.out.println("Account Opening Section");
		System.out.println("******************************");
		System.out.println();
		ac=new Account();
		System.out.println("Enter Account Number To Register : ");
		int acno=sc.nextInt();
		ac.setAcno(acno);
		
		System.out.println("Enter Your Name : ");
		ac.setName(sc.next()+sc.nextLine());
		
		System.out.println("Enter Your Address : ");
		ac.setAddress(sc.next());
		
		System.out.println("Enter Your Aadhar No : ");
		ac.setAadharNo(sc.nextLong());
		
		System.out.println("Enter Your Pan No : ");
		ac.setPanNo(sc.next());
		
		System.out.println("Enter Your Mobile No : ");
		ac.setMobileNo(sc.nextLong());
		
		System.out.println("Enter Your Gander :");
		ac.setGender(sc.next());
		
		System.out.println("Enter Your Opening Balance :");
		ac.setBalance(sc.nextDouble());
		
		System.out.println();
		System.out.println("Your Account Has Been Created SuccessFully.....!");
		System.out.println();
				
	}

	@Override
	public void ViewAccountDetails() 
	{
		if(ac!=null)
		{
			System.out.println("ACCOUNT Details are as Follows : ");
			System.out.println("*********************************");
			System.out.println();
			
			System.out.println("Account Number : "+ac.getAcno());
			System.out.println("Account Holder Name : "+ac.getName());
			System.out.println("Address : "+ac.getAddress());
			System.out.println("AadharNo : "+ac.getAadharNo());
			System.out.println("PANNO : "+ac.getPanNo());
			System.out.println("MobileNO : "+ac.getMobileNo());
			System.out.println("Gender : "+ac.getGender());
			System.out.println("Balance : "+ac.getBalance());
			System.out.println();
			System.out.println("*************************************");
			System.out.println();
				
		}
		else 
		{
			System.out.println();
			System.out.println("Please create Account First , then Come Back !");
			System.out.println();
		}

	
	}

	@Override
	public void DepositeMoney() 
	{
		if(ac!=null)
		{	
			double avbal = ac.getBalance();
			System.out.println("Deposite Counter");
			
			System.out.println("Enter Amount to deposite : ");
			int damo = sc.nextInt();
			
			if(damo>=100 && damo<=10000)
			{
				
				double newBalance = avbal+damo;
			
			ac.setBalance(newBalance);
			System.out.println("==============================================");
			System.out.println("Ammount has been deposited SuccessFully...!");
			System.out.println("==============================================");
			}
			else 
			{
			System.out.println();
			System.out.println("Please enter Amount Between 100 to 10,000 ");
			System.out.println();
			}
		}
	
	}

	@Override
	public void WithdrawlMoney() 
	{
		System.out.println("Withdrawl Money Counter");
		if(ac!=null)
		{	
			double avbal = ac.getBalance();
			
			System.out.println("Enter Amount to Withdrawl Money : ");
			int wm = sc.nextInt();
			
			if(wm>=100 && wm<=100000)
			{
				double newBalance = avbal-wm;
			
			ac.setBalance(newBalance);
			System.out.println("Ammount has been Withdrawl SuccessFully...!");
			System.out.println();
			}
			else 
			{
			System.out.println();
			System.out.println("Please enter Amount Between 100 to 10,000 ");
			System.out.println();
			}
		}
	}

	@Override
	public void ShowBalance() 
	{
		System.out.println("Balance Releted page");
		if(ac==null)
		{
			System.out.println("Account Does Not Exited, Create Account first........");
		}
		else
		{
			System.out.println();
			System.out.println("Account Holder Name : " + ac.getName());
			System.out.println("Account Balance IS :"+ ac.getBalance());
			System.out.println();
		}

	}
		
	@Override
	public void UpdateMobieNumber()
	{
		System.out.println("Account releted updates");
		if(ac==null)
		{
			System.out.println();
			System.out.println("Create Account Frist To Update Mobile No....");
			System.out.println();
			
		}
		else
		{
			System.out.println("Previous Mob No : " +ac.getMobileNo());
			System.out.println("Enter New Mob No : ");
			long mob=sc.nextLong();
			ac.setMobileNo(mob);
			System.out.println("Your New Mobile No : "+ac.getMobileNo());
			System.out.println();
			System.out.println("Mobile number updated SuccessFully........");
			System.out.println();
		}
	}
		

	@Override
	public void updateAddress()
	{
		System.out.println("Account releted updates");
		
		if(ac==null)
		{
			System.out.println();
			System.out.println("Create Account Frist To Update Mobile No....");
			System.out.println();
			
		}
		else
		{
			System.out.println("Previous Address Is  : " +ac.getAddress());
			System.out.println("Enter New Address Here : ");
			long mob=sc.nextLong();
			ac.setMobileNo(mob);
			System.out.println("Your New Address Is : "+ac.getAddress());
			System.out.println();
			System.out.println("Address updated SuccessFully........");
			System.out.println();
		}
		
	}
	

}
