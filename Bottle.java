package com.overloading;

public class Bottle {
	String capacity = "2l";
	int price = 20;
	public static void main(String[] args) {
		Bottle b = new Bottle();
		System.out.println(b.capacity);
		System.out.println(b.price);
		Bottle b1 = new Bottle();
		b1.price = 60;
		b1.capacity = "4l";
		System.out.println(b1.capacity);
		System.out.println(b1.price);
	}

}
