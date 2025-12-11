package Hibernate.SMS;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="students")
public class Student {

	@Id
	@GeneratedValue(strategy=jakarta.persistence.GenerationType.IDENTITY)
    int id;
	@Column
    String name;
	@Column
    int cgpa;
	@Column
    String gender;
	@Column
    String email;
public Student(String name, int cgpa, String gender, String email) {
	super();
	this.name = name;
	this.cgpa = cgpa;
	this.gender = gender;
	this.email = email;
}
@Override
public int hashCode() {
	return Objects.hash(email, gender, id, cgpa, name);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Student other = (Student) obj;
	return Objects.equals(email, other.email) && Objects.equals(gender, other.gender) && id == other.id
			&& cgpa == other.cgpa && Objects.equals(name, other.name);
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}

public void setCgpa(int cgpa) {
	this.cgpa= cgpa;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public Student(int id, String name, int cgpa, String gender, String email) {
	super();
	this.id = id;
	this.name = name;
	this.cgpa = cgpa;
	this.gender = gender;
	this.email = email;
}
public Student() {
	super();
	// TODO Auto-generated constructor stub
}
public int getCgpa() {
    return cgpa;
}
@Override
public String toString() {
    return "Student [id=" + id + ", name=" + name + ", cgpa=" + cgpa + ", gender=" + gender + ", email=" + email + "]";
}

}