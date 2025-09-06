package com.orangehrm.genericscripts;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RunnerTest extends BasePage
{
	@Test
	public void testcase()
	{
		db.PimBtn();
		pim.addEmpBtn();
		pim.enterFnTf("EMP1_firstName");
		pim.enterMnTf("EMP1_middleName");
		pim.enterLnTf("EMP1_lastName");
		pim.saveBtn();
		Assert.fail();
		
		System.out.println("Runner");
		
	}
}
