package com.seleniumexpress.springioc;

public class Airtel implements Sim {
	
	public Airtel() {
		System.out.println("Airtel constructor gets called....");
	}

	@Override
	public void calling() {
		
		System.out.println("calling using airtel sim");
		
	}

	@Override
	public void data() {
		
		System.out.println("browsing internet using airtel sim");
		
	}

}
