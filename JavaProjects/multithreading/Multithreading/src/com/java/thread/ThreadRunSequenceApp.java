package com.java.thread;

class Thread6 extends Thread { 
	public void run() {
		for(int i = 0; i < 200; i++) {
			System.out.println(Thread.currentThread().getName() + ", i = "+i);
		}
	}
}

public class ThreadRunSequenceApp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread6 thread6 = new Thread6();
		thread6.start();
		thread6.join();
		
		Thread.sleep(5000);
		
		thread6.sleep(5000);
		
		System.out.println("Main method ended.");
		
		
		
	}
	
	

}
