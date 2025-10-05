package com.luv2code.crudDemo;

import com.luv2code.crudDemo.dao.StudentDAO;
import com.luv2code.crudDemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.sql.SQLOutput;
import java.util.List;

import static com.luv2code.crudDemo.dao.StudentDAO.*;

@SpringBootApplication
public class CrudDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudDemoApplication.class, args);
	}

    @Bean
    public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
        return runner -> {
//            createStudent(studentDAO);

            createMultipleStudents(studentDAO);

//            readStudent(studentDAO);

//            queryForStudent(studentDAO);

//            queryForStudentByLastName(studentDAO);

//            updateStudent(studentDAO);

//            deleteStudent(studentDAO);

//            deleteAllStudents(studentDAO);
        };

    }


    private void deleteAllStudents(StudentDAO studentDAO) {
        System.out.println("Deleting All Students....");
        int numRowsDeleted = studentDAO.deleteAll();
        System.out.println("Deleted Rows Count : " + numRowsDeleted);
    }

    private void deleteStudent(StudentDAO studentDAO) {

        int studentId = 1;
        System.out.println("Deleting student id: " + studentId);
        studentDAO.delete(studentId);
    }

    private void updateStudent(StudentDAO studentDAO) {
        // retrieve student based on the id: primary key
        int studentId = 1;
        System.out.println("Getting student id: " +studentId);
        Student myStudent = studentDAO.findById(studentId);

        // change the first name to "Scooby"
        System.out.println("Update student:  ....");
        myStudent.setFirstName("Scooby");

        // update the student
        studentDAO.update(myStudent);

        // display the updated student
        System.out.println("Updated student: " +myStudent);

    }

    private void queryForStudentByLastName(StudentDAO studentDAO) {
        List<Student> theStudent = studentDAO.findByLastName("Duck");

        for(Student temp: theStudent) {
            System.out.println(temp);
        }

    }

    private void queryForStudent(StudentDAO studentDAO) {
        List<Student> theStudent = studentDAO.findAll();

        for(Student temp: theStudent) {
            System.out.println(temp);
        }
    }

    private void readStudent(StudentDAO studentDAO) {

        // create a student object
        System.out.println("Creating new student object..");
        Student tempStudent = new Student("Daffy", "Duck", "daffy@duck.com");

        // save the student
        System.out.println("Saving the student..");
        studentDAO.save(tempStudent);

        // display id of the saved student
        int theId = tempStudent.getId();
        System.out.println("Saved student id: "+ theId);

        // retrieve student based on the id: primary key
        System.out.println("Retrieving student with id: ");
        Student myStudent = studentDAO.findById(theId);

        // display student
        System.out.println("Found the student: "+ myStudent);
    }

    private void createMultipleStudents(StudentDAO studentDAO) {
        // create the student object
        System.out.println("Creating new student object..");
        Student tempStudent = new Student("Paul", "Doe", "paul@gmail.com");
        Student tempStudent1 = new Student("John", "Duck", "duck@gmail.com");
        Student tempStudent2 = new Student("Kaif", "Ansari", "kaif@gmail.com");
        Student tempStudent3 = new Student("Salman", "Khan", "salman@gmail.com");

        // save the student object
        System.out.println("Saving the student");
        studentDAO.save(tempStudent);
        studentDAO.save(tempStudent1);
        studentDAO.save(tempStudent2);
        studentDAO.save(tempStudent3);
    }

    private void createStudent(StudentDAO studentDAO) {
        // create the student object
        System.out.println("Creating new student object..");
        Student tempStudent = new Student("Paul", "Doe", "paul@gmail.com");

        // save the student object
        System.out.println("Saving the student");
        studentDAO.save(tempStudent);

        // Display the id of the save student
        System.out.println("Saved student. Generated id: " + tempStudent.getId());
    }


}
