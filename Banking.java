package neha1.java;
import java.util.Scanner;
import java.util.Random;
public class Banking {
private int balance;

public void deposit ( double amount )
{
	if(amount>0)
	{
		balance+=amount;
		System.out.println("updated balance after deposition="+"   "+balance);
	}
	else
	{
		System.out.println("Amount should not be less than 0:");
	}
}
public void withdraw(double amount)
{
	if(amount>0&&amount<=balance)
	{
		balance-=amount;
		System.out.println("after withdrawal="+"   "+balance);
	}
	else
	{
		System.out.println("Insufficient Balance");
	}
}
public void Transfer(Banking toaccount,double amount)
{
	if(amount<=balance)
	{
		Random rand=new Random();
		int otp=1000+rand.nextInt(9000);
		System.out.println("your otp is"+otp);
		System.out.println("Enter otp to confirm transfer");
		Scanner sc=new Scanner(System.in);
		int enteredotp=sc.nextInt();
		if(enteredotp==otp)
		{
			this.balance-=amount;
			toaccount.balance+=amount;
			System.out.println("====Money Transferred===:"+ " your blance:"+balance);
		}
	}
		else
		{
			System.out.println("Insufficient balance:");
		}
		
	
}
}

	
		
	


