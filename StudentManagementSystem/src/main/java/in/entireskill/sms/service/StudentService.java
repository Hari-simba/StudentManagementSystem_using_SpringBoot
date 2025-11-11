package in.entireskill.sms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.entireskill.sms.model.Student; import in.entireskill.sms.repository.StudentRepository;

@Service


public class StudentService { 
	private final StudentRepository studentRepository;


public StudentService(StudentRepository studentRepository) {
	this.studentRepository = studentRepository;
}


public Student addStudent (Student student) {
	return studentRepository.save(student);
}
public List<Student> getAllStudents(){
	return studentRepository.findAll();
}

public Optional<Student> getStudentById(Long id){
	return studentRepository.findById(id);
	
}

public Student updateStudent(Long id,Student studentDetails) {
	Optional<Student> avaliableStudent = studentRepository.findById(id);
	if(avaliableStudent.isPresent()) {
		Student existingStudent = avaliableStudent.get();
		existingStudent.setName(studentDetails.getName());
		existingStudent.setEmail(studentDetails.getEmail());
		existingStudent.setAge(studentDetails.getAge());
		return studentRepository.save(existingStudent);
	}else {
		throw new RuntimeException("Student Not Found with Id:"+id);
	}
}


public void deleteStudent(Long id) {
	if(studentRepository.existsById(id)) {
		studentRepository.deleteById(id);
}else {
	throw new RuntimeException("Student Not Found With Id:"+id);
}
}
}