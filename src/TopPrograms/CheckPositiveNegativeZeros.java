package TopPrograms;

import java.util.Scanner;

public class CheckPositiveNegativeZeros {
	
	public static void main (String []args )
	{
		Scanner sc= new Scanner(System.in);
	    System.out.println("Please enter the numbers");
	    int num=sc.nextInt();
	   // String value=  num>0?"Positive":num<0?"Negative":"Zero";
	    if(num>0)
	    {
	    	System.out.println("Number is Positive");
	    }
	    else if(num<0)
	    {
	    	System.out.println("Number is Negative");
	    }
	    else
	    {
	    	System.out.println("Number is Zero");
	    }
	    
		sc.close();
	}
      
}
