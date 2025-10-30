package h3;

public class H3_main 
{ static int i,j,k;
	public static void main(String[]args) 
	{
		i = 30;
		j = 60;
		k = -10;
		if(Ausdruck1(i,j)==true && Ausdruck2(i)==false && Ausdruck3(j)==false) 
		{
			k = 1;
			System.out.println("Der Wert von k ist "+ k);
		}
		else if(Ausdruck1(i,j)==true && Ausdruck2(i)==true && Ausdruck3(j)==false) 
		{
			k = 2;
			System.out.println("Der Wert von k ist "+ k);
		}
		else if(Ausdruck1(i,j)==true && Ausdruck2(i)==true && Ausdruck3(j)==true) 
		{
			k = 3;
			System.out.println("Der Wert von k ist "+ k);
		}
		else if(Ausdruck1(i,j)==false && Ausdruck2(i)==false && Ausdruck3(j)==false) 
		{
			k = 4;
			System.out.println("Der Wert von k ist "+ k);
		}
		else 
		{
			k = -10;
			System.out.println("Der Wert von k ist "+ k);
		}
	}
	static boolean Ausdruck1(int x, int y) 
	{
		if(x>y) 
		{
			return true;
			
		}
		else
		{
			return false;
		}
	}
	static boolean Ausdruck2(int x)
	{
		if(x>200) 
		{
			return true;
		}
		else 
		{
			return false;
		}
	}
	static boolean Ausdruck3(int x) 
	{
		if(x>100) 
		{
			return true;
		}
		else 
		{
			return false;
		}
	}
	}