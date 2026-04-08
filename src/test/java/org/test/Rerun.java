package org.test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Rerun {

     @Test
	 private void Testcase1() {
	 System.out.println("testcase1");
	 }
	
     @Test(retryAnalyzer = Failed.class)
	 private void Testcase2() {
	 Assert.assertTrue(false);
	 System.out.println("testcase2");
		}
		
      @Test
      private void Testcase3() {
	  System.out.println("testcase3");
}
	 
      @Test(retryAnalyzer = Failed.class)
      private void Testcase4() {
	  Assert.assertTrue(false); 
	  System.out.println("testcase4");

}
	
	
	
	
	
	
	
	
	
}

