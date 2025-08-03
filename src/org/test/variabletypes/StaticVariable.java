package org.test.variabletypes;

public class StaticVariable 
{
	//static variable
		public static int a = 50;
		private void sample() 
		{
			a=100;
			System.out.println("In method A value : "+a);
		}
		public static void main(String[] args) 
		{
			StaticVariable s = new StaticVariable();
			System.out.println("A before calling : "+s.a);
			s.sample();
			System.out.println(+s.a);
			
			StaticVariable s1 = new StaticVariable();
			System.out.println(s1.a);
			s1.sample();
			System.out.println(s1.a);
			System.out.println("A after calling : "+s1.a);
			
		}
	}
