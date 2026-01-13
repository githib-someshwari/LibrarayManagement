package com.pack1;

public class Person 
{
	String name;
	Person()
	{
		this("Abdul kalam sir");
		this.display();
	}
	Person(String name)
	{
		this.name=name;
	}
	void display()
	{
		System.out.println("person name is="+name);
	}
	public static void main(String[] args) 
	{
		new Person();		
	}
	
}
