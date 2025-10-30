package h1;

public class H1_main 
{
	static int z = 30;
	public static void main(String[]args) 
	{
		System.out.println("Der Wert von z beträgt "+z);
		while(1==1) 
		{
			if(z>10) 
			{
				z=z-10;
				System.out.println("Der neue Wert von z beträgt "+z);
				break;
			}
			else 
			{
				break;
			}
		}
	}
}
