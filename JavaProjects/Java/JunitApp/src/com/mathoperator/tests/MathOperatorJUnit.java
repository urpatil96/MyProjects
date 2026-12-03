package com.mathoperator.tests;

import org.junit.Assert;
import org.junit.Test;

import com.mathoperator.src.MathOperator;

public class MathOperatorJUnit {

	private MathOperator mathOp = new MathOperator();
	
	@Test
	public void addition() {
		Assert.assertEquals(50, mathOp.add(20, 30));
	}
	
	
	/*
	 * @Test public void substract() { Assert.assertEquals(20, mathOp.subtract(40,
	 * 10)); }
	 */
	  
	  @Test public void multiple() {
		  Assert.assertEquals(600, mathOp.multiple(20, 30));
	  }
	  
	  @Test public void division() {
		  Assert.assertEquals(2, mathOp.division(40, 20));
	  }
	  
	  @Test public void substract() {
		  Assert.assertEquals(20.0, mathOp.substract(40.0, 20.0));
	  }
	 

}
