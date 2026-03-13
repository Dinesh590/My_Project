package orangehrm.testcases;

import orangehrm.library.LoginPage;
import utils.AppUtils;

public class AdminLoginTestwithInvalidData {

	public static void main(String[] args) {
		
		AppUtils.launchApp(("http:\\orangehrm.qedgetech.com"));
		
		LoginPage lp = new LoginPage();
		lp.login("Admin123", "Qedge123!@#");
		boolean res = lp.isErrMsgDisplayed();
		if (res) {
			System.out.println("system displyed appropriate error message");
		}else {
			System.out.println("system not displyed appropriate error message");
		}
		AppUtils.closeApp();

	}

}
