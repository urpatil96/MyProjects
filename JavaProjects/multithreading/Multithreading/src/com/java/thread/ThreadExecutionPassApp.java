package com.java.thread;

class Thread7 extends Thread { 
	public void run() {
		Thread.yield();
		for(int i = 0; i < 200; i++) {
			System.out.println(Thread.currentThread().getName() + ", i = "+i);
		}
	}
}

class Thread8 extends Thread { 
	public void run() {
		for(int i = 0; i < 200; i++) {
			System.out.println(Thread.currentThread().getName() + ", i = "+i);
		}
	}
}

public class ThreadExecutionPassApp {

	public static void main(String[] args) {
		Thread7 thread7 = new Thread7();
		thread7.start();
		
		Thread8 thread8 = new Thread8();
		thread8.start();
	}
	
}
