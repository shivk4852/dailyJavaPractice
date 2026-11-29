package TopPrograms;

public class CountDigits {
	public static void main (String[]args)
	{
		int n=1283678;
		int count=0;
		while(n!=0)
		{
			n=n/10;
			count++;
		}
		System.out.println("Count of Number :"+count);
}

}
