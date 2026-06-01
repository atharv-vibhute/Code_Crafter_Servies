// Third Program 

package Day_16;

abstract class ATM_Details {
abstract	void show(int Account_Number, int Account_Balance);
}

class BOM extends ATM_Details { 
	void show(int Account_Number, int Account_Balance) {
		System.out.println("BOM Bank");
		System.out.println("Account Number is " + Account_Number);
		System.out.println("Account Balance is " + Account_Balance);
	}
}

public class Bank_ATM extends BOM {
	static int Account_Pin = 1111;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BOM Object = new BOM();
		int entered_pin = 1111;
		
		if(Account_Pin  == entered_pin) {
			Object.show(964575852, 69);
		}
		
	}

}
