package com.java.thread;

/*class Thread extends java.lang.Thread {
	public void run() {
		System.out.println("My Own Thread Running");
	}
}
*/

class Thread3 extends Thread{

	
	
	@Override
	public synchronized void start() {
		// TODO Auto-generated method stub
		super.start();
		System.out.println("Starting Thread : "+Thread.currentThread().getName());
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread : "+Thread.currentThread().getName());
		System.out.println("Running Thread3 run method. ");
	}
	
}

public class ThreadStarterApp {

	public static void main(String[] args) {
		System.out.println("Thread : "+Thread.currentThread().getName());
		Thread3 thread3 = new Thread3();
		thread3.start();
		
		//thread3.start();
		//thread3.run();
	}
	
}
