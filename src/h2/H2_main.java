package h2;

public class H2_main 
{	static int i,j,k,min,max;
	public static void main(String[]args) 
	{
		i = 1;
		k = 2;
		j = 3;
		if(i<k && i<j) 
		{
			min = i;
		}
		if(j<i && j<k) 
		{
			min = j;
		}
		if(k<i && k<j) 
		{
			min = k;
		}
		if(i>k && i>j) 
		{
			max = i;
		}
		if(j>i && j>k) 
		{
			max = j;
		}
		if(k>i && k>j) 
		{
			max = k;
		}
		System.out.println("Das Maximum ist "+max);
		System.out.println("Das Minimum ist "+min);
	}
}
