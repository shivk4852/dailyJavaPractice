package TopPrograms;

public class CheckNumberPelindrome {
	
	public static void main(String []args)
	{
		int originalNum=121;
		int num=originalNum;
		int newNum=0;
		while(num!=0)
		{
			newNum=newNum*10+num%10;
			num=num/10;
		}
		if(originalNum==newNum)
		{
			System.out.println("Number is Pelindrome :"+newNum);
		}
		else
		{

			System.out.println("Number is not Pelindrome");
		}
	}

}
