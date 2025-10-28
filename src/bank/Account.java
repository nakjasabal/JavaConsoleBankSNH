package bank;

public class Account {
	//멤버변수sdsds
	String accNumber; //계좌번호(String형), 
	String name; //이름(String형), 
	int balance; //잔액(int형)
	
	//생성자
	public Account(String accNumber, String name, int balance) {
		super();
		this.accNumber = accNumber;
		this.name = name;
		this.balance = balance;
	}	
}
