package com.java.thread;

public class Test1 extends Thread {

	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("This is User Thread");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test1 test1 = new Test1();
		test1.start(); // This is Start method of Thread class and call to user thread also register to
						// thread scheduler
		for (int i = 0; i < 5; i++) {
			System.out.println("This is main class thread");
		}

	}

}
