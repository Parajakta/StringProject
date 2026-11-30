
public class ReverseProgram 
{
	public static void main(String[] args)
	
	
	
	{
		
		System.out.println("Hello Prajkata");
		String s="Prajakta";
		String rev="";
		System.out.println("Find Length" +s);
		
		for(int i=s.length()-1;i>=0;i--)
		{
			System.out.println(i);
			rev=rev+s.charAt(i);
		}
		
	}

}
