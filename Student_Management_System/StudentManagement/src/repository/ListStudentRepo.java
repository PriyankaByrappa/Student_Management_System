package repository;
import java.util.*;
import models.Student;
import ui.IStudentRepo;
public class ListStudentRepo implements IStudentRepo {
	 private List<Student> students= new ArrayList<>();
	 @Override
	 public void addStudent(Student student)
	 {
		 students.add(student);
	 }
	 @Override
	 public List<Student> viewStudents()
	 {
		 return students;
	 }
	 @Override
	 public Student searchById(int id) {
	        for (Student student : students) {
	            if (student.getId() == id) {
	                return student;
	            }
	        }
	        return null; // student not found
	    }
	 @Override
	 public boolean deleteStudent(int id) {
	     Student student = searchById(id);
	     if (student != null) {
	         students.remove(student);
	         return true;
	     }
	     return false;
	 }

	 public boolean updateStudent(int id, String name, int age, String course, double marks) {
	     Student student = searchById(id);
	     if (student != null) {
	         student.setName(name);
	         student.setAge(age);
	         student.setCourse(course);
	         student.setMarks(marks);
	         return true;
	     }
	     return false;
	 }


	 
	 

}
