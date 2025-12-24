package controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.student;

@RestController
@RequestMapping("/students")
public class studentController {
	
	private List<student> studentList = new ArrayList<>();
	       @PostMapping
			public String addstudent(@RequestBody student Student) {
				studentList.add(Student);
				return "Student added successfully";
			}
			
			
			
			@GetMapping
			public List<student>getAllstudents(){
				return studentList;
			}

			@GetMapping("/{id}")
			public Object getStudentById(@PathVariable int id) {
				for(student Student :studentList) {
					if(Student.getId()==id) {
				return Student;
				}
				}
				return "Student not found";
			}
			@PutMapping("/{id}")
			public String updatestudent(@PathVariable int id,@RequestBody student updatedstudent) {
				for(student Student : studentList) {
					if(Student.getId() == id) {
						Student.setName(updatedstudent.getName());
						Student.setCourse(updatedstudent.getCourse());
						return "Student updated successfully";
					}
				}
				return "student not found";
			}
			
			@DeleteMapping("/{id}")
			public String deletestudent(@PathVariable int id) {
				Iterator<student> iterator = studentList.iterator();
				while(iterator.hasNext()) {
					student Student = iterator.next();
					if(Student.getId()==id) {
						iterator.remove();
						return"student deleted successfully";
					}
				}
				return "student not found";
				
			}
			
}
