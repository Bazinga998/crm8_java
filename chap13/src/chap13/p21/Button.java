package chap13.p21;

//이벤트 처리용 UI Button 클래스
public class Button {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private OnClickListener ocl;

	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Button() {
		this(null);
	}
	
	
	public Button(OnClickListener ocl) {
		super();
		this.ocl = ocl;
	}

	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public OnClickListener getOcl() {
		return ocl;
	}


	public void setOcl(OnClickListener ocl) {
		this.ocl = ocl;
	}

	public void click() {
		//부모.onClick -> 자식객체에 있는 오버라이딩된 onClick() 함수 실행
		this.ocl.onClick();
	}
	
	//정적멤버인터페이스
	public static interface OnClickListener {
		public abstract void onClick();
	}
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	
	//이너인터페이스(정적 이너인터페이스)
	}