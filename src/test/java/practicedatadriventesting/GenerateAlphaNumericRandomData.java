package practicedatadriventesting;

public class GenerateAlphaNumericRandomData
{
	public static void main(String[] args)
	{
		int n=20;
		
		// choose a Character random from this String
		String AlphaNumericString="ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789abcdefghijklmnopqrstuvwxyz";
		
		// Create StringBuffer size of AlphaNumericString
		StringBuffer sb= new StringBuffer();
		
		for(int i=0;i<n;i++)
		{
			//generate a random number between 0 to AlphaNumericString variable length
			int index=(int) (AlphaNumericString.length()*Math.random());
			
			// add character one by one in end of sb
			sb.append(AlphaNumericString.charAt(index));
		}
		
		System.out.println(sb);
	}
}
