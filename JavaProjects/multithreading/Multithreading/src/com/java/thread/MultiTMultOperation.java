package com.java.thread;

class ThreadClass1 extends Thread{
	public void run() {
		System.out.println("first Thread");
	}
}
class ThreadClass2 extends Thread{
	public void run() {
		System.out.println("Second Thread");

	}
}
class ThreadClass3 extends Thread{
	public void run() {
		System.out.println("Third Thread");

	}
}

public class MultiTMultOperation {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ThreadClass1 t1 = new ThreadClass1();
		t1.start();
		ThreadClass2 t2 = new ThreadClass2();
		t2.start();
		ThreadClass3 t3 = new ThreadClass3();
		t3.start();
		System.out.println("Mian Thread");
	}

}
