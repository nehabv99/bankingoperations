package neha1.java;

import java.util.Scanner;

public class implementsBanking {
	public static void main(String[] args) {
		String createdaccountno="sbi908";
		String createdpswd="2345";
		String useraccountno;
		String userpswd;
		Banking obj=new Banking();
		Scanner sc=new Scanner(System.in);
	
		System.out.println("Enter the user Bankaccount no:");
		useraccountno=sc.next();
		System.out.println("Enter the user password");
		userpswd=sc.next();
		if(createdaccountno.equals(useraccountno)&&createdpswd.equals(userpswd))
		{
			System.out.println("======Welcome=======");
			while(true)
			{
		
		System.out.println("1  DEPOSIT 2  WITHDRAW  3  TRANSFER  4  LOGOUT");
		System.out.println("choose one:");
		int choice=sc.nextInt();
		switch(choice)
		{
		case 1:System.out.println("Enter the amount to be deposited:");
		double Amount=sc.nextDouble();
		obj.deposit(Amount);
		break;
		case 2:System.out.println("Enter the amount to  withdraw:");
		double withdrawamount=sc.nextDouble();
		obj.withdraw(withdrawamount);
		break;
		case 3:System.out.println("enter the amount to TRANSFER");
		Banking obj2=new Banking();
		double transferamount=sc.nextDouble();
		obj.Transfer(obj2,transferamount);
		break;
		case 4:System.out.println("LOGOUT");
		break;
		case 5:sc.close();
		return;
		default:System.out.println("Invalid choice");
		}
		}
	}
		else
		{
		
			System.out.println("Invalid Credentials");
		}	
}
}

