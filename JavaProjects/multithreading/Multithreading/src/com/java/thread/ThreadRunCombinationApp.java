package com.java.thread;

class Thread4 extends Thread { 
	public void run() {
		for(int i = 0; i < 20; i++) {
			System.out.println(Thread.currentThread().getName() + ", i = "+i);
		}
	}
}

class Thread5 extends Thread { 
	public void run() {
		for(int i = 0; i < 20; i++) {
			System.out.println(Thread.currentThread().getName() + ", i = "+i);
		}
	}
}

public class ThreadRunCombinationApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread4 thread4 = new Thread4();
		//thread4.setPriority(Thread.MIN_PRIORITY);
		thread4.start();
		
		
		Thread5 thread5 = new Thread5();
		//thread5.setPriority(Thread.MAX_PRIORITY);
		thread5.start();
	}

}
