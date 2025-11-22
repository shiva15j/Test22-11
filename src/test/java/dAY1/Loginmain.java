package dAY1;

public class Loginmain {
	public static void main(String[] args) throws InterruptedException {

		LoginDemo ld = new LoginDemo();

		ld.Login_Chrome();

		Thread.sleep(1000);

		ld.Login_FireFox();

		Thread.sleep(1000);

		ld.Login_Edge();

	}

}
