package Exception;

public class Bank {
	void atmBanking() {
		System.out.println("Connection established to bank server");
		Atm atm = new Atm();
		try {
			atm.collectInput();
			atm.validate();
			
		}
		catch(BankValidationException e) {
			System.out.println("You entered a wrong pin. you are left with 2 more attempts.");
			try {
				atm.collectInput();
				atm.validate();
				
			}
			catch(Exception f) {
				System.out.println("You entered a wrong pin. you left with 1 more attempts.");
				try {
					atm.collectInput();
					atm.validate();
				}
				catch(Exception g) {
					System.out.println("You entered a wrong pin. you finshed all attempts. You card is blocked. Contact Bank");
				}
			}
		}
		System.out.println("Connection terminated from bank server");
	}

}
