package Method;

class BankAccount{
	private double balance;
	public double getbalance() {
		return balance;
	}
	public void deposite(double amt) {
		if(amt>0) {
			balance+=amt;
			System.out.println("Amt Deposited");
		}
	}
	public void withdraw(double amt) {
		if(amt>0&&amt<=balance) {
			balance-=amt;
			System.out.println("withdraw Successful");
		}else {
			System.out.println("no balance");
		}
	}
	
}
public class Encupulation {
	

	public static void main(String[] args) {
		BankAccount p=new BankAccount();
		p.deposite(1000);
        p.withdraw(500);
        System.out.println(p.getbalance());
	}

}
