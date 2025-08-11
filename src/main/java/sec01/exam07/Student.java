package sec01.exam07;

public class Student {
	public String sno;
	public String name;
	public String gender;
	
	public Student(String sno, String name, String gender) {
		super();
		this.sno = sno;
		this.name = name;
		this.gender = gender;
	}
	@Override
	public int hashCode() {
		return sno.hashCode();
	}
	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Student) {
			Student student = (Student) obj;
			if (sno.equals(student.sno) && sno.equals(student.name)) {
				return true;
			}
		}
		return false;
	}
	
	@Override
	public String toString() {
		return "Student [sno=" + sno + ", name=" + name + ", gender=" + gender + "]";
	}
	
}
