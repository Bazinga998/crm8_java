package exampleTest.chap09.model;

import java.util.Objects;

public class Music {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private String title;
	private String singer;
	
	//생성자(디생,매생,this)
	public Music() {
		this(null, null);
	}

	public Music(String title, String singer) {
		super();
		this.title = title;
		this.singer = singer;
	}

	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}

	@Override
	public String toString() {
		return "[" + title + ", " + singer + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(this.title, this.singer);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Music)) {
			return false;
		}
		Music music = (Music)obj;
		return this.title.equals(music.title) && this.singer.equals(music.singer); 
	}
	
	public int compareTo(Music m) {
		int result = this.title.compareTo(m.title);
		if (result != 0) {
			return result;																//1차정렬
		}
		return this.singer.compareTo(m.singer);					//2차정렬
	}
	
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	//이너인터페이스(정적 이너인터페이스)
}
