package com.java.thread;

class Counter{
	private int i;
	
	public Counter() {
		// TODO Auto-generated constructor stub
	}

	public Counter(int val) {
		super();
		i = val;
	}
	
	public synchronized void increment() {
		i++;
		System.out.println("Incremented to: "+i);
	}
	
	public synchronized void decrement() {
		i--;
		System.out.println("Decremented to: "+i);
	}
	
	public int getCounterVal() {
		return i;
	}
}

class IncrementorThread implements Runnable{

	private Counter counter;
	
	public IncrementorThread() {
		// TODO Auto-generated constructor stub
	}
	
	public IncrementorThread(Counter counter) {
		// TODO Auto-generated constructor stub
		this.counter = counter;
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i = 0; i < 10000; i++)
			counter.increment();
	}
}

class DecrementorThread implements Runnable{

	private Counter counter;
	
	public DecrementorThread() {
		// TODO Auto-generated constructor stub
	}
	
	public DecrementorThread(Counter counter) {
		// TODO Auto-generated constructor stub
		this.counter = counter;
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i = 0; i < 10000; i++)
			counter.decrement();
	}
}

public class ThreadRunProblems {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		int i = 0;
		Counter counter = new Counter(i);
		IncrementorThread incrementorThread = new IncrementorThread(counter);
		DecrementorThread decrementorThread = new DecrementorThread(counter);
		
		Thread incrementingThread = new Thread(incrementorThread);
		Thread decrementingThread = new Thread(decrementorThread);
		incrementingThread.start();
		//incrementingThread.join();
		decrementingThread.start();
		//decrementingThread.join();
		Thread.sleep(1000);
		System.out.println("Counter : "+counter.getCounterVal());
	}

}
