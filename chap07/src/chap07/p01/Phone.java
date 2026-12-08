package chap07.p01;

public class Phone {
	// 멤버변수 (휴대폰)
	String brand;
	String model;
	int battery;
	boolean powerOn;
	
	//디폴트 생성자: 디생
	public Phone() {
		System.out.println("디폴트 생성자");
	}
	
	// 매개변수 있는 생성자: 매생
	public Phone(String brand, String model, int battery, boolean powerOn) {
		super();
		System.out.println("매개변수 있는 생성자");
		this.brand = brand;
		this.model = model;
		this.battery = battery;
		this.powerOn = powerOn;
	}

	// 멤버함수 (getter, setter)
	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public int getBattery() {
		return battery;
	}

	public void setBattery(int battery) {
		this.battery = battery;
	}

	public boolean isPowerOn() {
		return powerOn;
	}

	public void setPowerOn(boolean powerOn) {
		this.powerOn = powerOn;
	}

	// 멤버함수 (계산: 배터리 사용량, 전원 꺼짐 / 저장소 사용량)
	public void useBattery(int use) {
		battery = battery - use;
		if (battery <= 0) {
			battery = 0;
			powerOn = false;
		}
	}

	@Override
	public String toString() {
		return "Phone [brand=" + brand + ", model=" + model + ", battery=" + battery + ", powerOn=" + powerOn + "]";
	}
	
}
