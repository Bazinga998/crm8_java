package chap06.p07;

public class Bank {

	//멤버변수
	String name;
	String no;
	int balance;
	int inMoney;
	int outMoney;
	
	//멤버함수 (getter, setter)
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNo() {
		return no;
	}
	public void setNo(String no) {
		this.no = no;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public int getInMoney() {
		return inMoney;
	}
	public void setInMoney(int inMoney) {
		this.inMoney = inMoney;
	}
	public int getOutMoney() {
		return outMoney;
	}
	public void setOutMoney(int outMoney) {
		this.outMoney = outMoney;
	}
	
  // 멤버함수 (계산: 입금 후 잔액, 출금 후 잔액, 최종 잔액)
	public int total() {
		return balance + inMoney - outMoney;
	}
	
}
