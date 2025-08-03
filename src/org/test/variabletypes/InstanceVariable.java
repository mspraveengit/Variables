package org.test.variabletypes;

public class InstanceVariable 
{
	//instance variable
	public int a = 50;
	private void sample() 
	{
		a=100;
		System.out.println("In method A value : "+a);
	}
	public static void main(String[] args) 
	{
		InstanceVariable i = new InstanceVariable();
		System.out.println("A before calling : "+i.a);
		i.sample();
		System.out.println(+i.a);
		
		InstanceVariable i1 = new InstanceVariable();
		System.out.println(i1.a);
		i1.sample();
		System.out.println(i1.a);
		System.out.println("A after calling : "+i1.a);
		
	}
}

