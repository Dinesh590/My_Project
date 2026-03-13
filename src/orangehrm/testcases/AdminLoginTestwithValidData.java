package orangehrm.testcases;

import orangehrm.library.LoginPage;
import utils.AppUtils;

public class AdminLoginTestwithValidData {

	public static void main(String[] args) {
		
		AppUtils.launchApp("http:\\orangehrm.qedgetech.com");
		
		LoginPage lp = new LoginPage();
		lp.login("Admin", "Qedge123!@#");
		boolean res = lp.isAdminDisplayed();
		if (res) {
			System.out.println("Admin login Test pass");
		}else {
			System.out.println("Admin login Test fail");
		}
		lp.logout();
		AppUtils.closeApp();

	}

}
