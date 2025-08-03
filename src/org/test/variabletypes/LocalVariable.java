package org.test.variabletypes;

public class LocalVariable 
{
	private void samplemethod() 
	{
	//Local variable
	 int a=50;
	 System.out.println("A is in method:"+a);
	}
	
	public static void main(String[] args) 
	{
		int a=1000;
		System.out.println("Main method A value:"+a);
		LocalVariable l = new LocalVariable();
		l.samplemethod();
	}
}



