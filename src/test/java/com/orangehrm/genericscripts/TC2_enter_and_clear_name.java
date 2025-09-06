package com.orangehrm.genericscripts;

import org.testng.annotations.Test;

public class TC2_enter_and_clear_name extends BasePage {
	@Test
	public void TC2()
	{
		db.PimBtn();
		pim.addEmpBtn();
		pim.enterFnTf("name");
		pim.clearFnTf();
		pim.enterMnTf("middleName");
		pim.clearMnTf();
		pim.enterLnTf("lastName");
		pim.clearLnTf();
	}

}
