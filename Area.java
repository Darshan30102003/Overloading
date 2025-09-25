package com.overloading;

public class Area {
void area(int l,int b)
{
	int area=l*b;
System.out.println(area);	
}
public static void main(String[] args) {
	Area a = new Area();
	a.area(2, 3);
	
}
}
