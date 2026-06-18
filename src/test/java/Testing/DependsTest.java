package Testing;

import org.testng.annotations.Test;
public class DependsTest {
		@Test (dependsOnMethods= {"openBrowser"})
		public void SignIn() {
			System.out.println("Sign In Page");
		}
		@Test
		public void openBrowser() {
			System.out.println("Login to Open Browser");
		}
		@Test (dependsOnMethods= {"SignIn"})
		public void ViewAccount() {
			System.out.println("Checking the Account Balance");
		}
	}

