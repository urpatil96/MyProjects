package com.java.thread;

public class StartOverride extends Thread {

	public void Start() {
		for (int i = 0; i < 10; i++) {
			System.out.println("User Thread Start");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StartOverride override = new StartOverride();
		override.start();
		for(int i=0;i<10;i++) {
			System.out.println("Main Thread");
		}
	}

}
