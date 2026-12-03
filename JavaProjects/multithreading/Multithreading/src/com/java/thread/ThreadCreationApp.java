package com.java.thread;

class Thread1 extends Thread {

	public Thread1() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Thread1(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		System.out.println("Running Thread1 run method ");
	}
	
}

class Thread2 implements Runnable{
		
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Running Thread2 run method");
	}
	
}

public class ThreadCreationApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Thread.currentThread().getName());
		//Creating Thread using extends Thread approach
		Thread1 thread1 = new Thread1();
		thread1.start();
		
		//Creating Thread using implements Runnable approach
		Thread thread2 = new Thread(new Thread2());
		thread2.start();
		
		//Approach 3: By Lambda
		Runnable runnable1 = () -> {
			System.out.println("My Custom Runnable 1 thread running. ");
		};
		Thread thread3 = new Thread(runnable1);
		thread3.start();
		
		//Approach4 :Without lambda, using anonymous class
		Runnable runnable2 = new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				System.out.println("My Custom Runnable 2 thread running. ");
			}
		};
		Thread thread4 = new Thread(runnable2);
		thread4.start();
	}

}
