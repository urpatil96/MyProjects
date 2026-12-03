package com.java.thread;

class Thread9 implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("In run method of Thread9 class.");
	}
	
}

public class DeamonThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread thread = new Thread(new Thread9());
		thread.setDaemon(true);
		thread.start();
		
	}

}
