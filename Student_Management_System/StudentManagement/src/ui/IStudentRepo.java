package ui;
import java.util.List;
import models.Student;
public interface IStudentRepo {
	void addStudent(Student student);
    List<Student> viewStudents();
    Student searchById(int id);
    boolean updateStudent(int id, String name, int age, String course, double marks);

    boolean deleteStudent(int id);
}
