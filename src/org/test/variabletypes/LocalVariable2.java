package org.test.variabletypes;

public class LocalVariable2 
{
	private void samplemethod() 
	{
		//Local variable
		String s="Willem";
		System.out.println("Local variable Name is : "+s);
	}
	public static void main(String[] args) 
	{
		String s = "Mark Antony";
		System.out.println("Main method Employee : "+s);
		LocalVariable2 l = new LocalVariable2();
		l.samplemethod();
	}
}



