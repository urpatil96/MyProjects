package com.java.thread;

public class RunOverride extends Thread{

	public void run() {
		for(int i=0;i<10;i++)
			System.out.println("0-arg user thread");
		run(10);
	}
	public void run(int a) {
		for(int i=0;i<10;i++)
			System.out.println("1-arg user thread");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RunOverride override = new RunOverride();
		override.start();
		for(int i=0; i<10;i++) {
			System.out.println("Main Thread");
		}
			
	}

}
