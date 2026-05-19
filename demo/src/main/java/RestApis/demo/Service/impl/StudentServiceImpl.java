package RestApis.demo.Service.impl;

import RestApis.demo.Repository.StudentRepository;
import RestApis.demo.Repository.students;
import RestApis.demo.Service.StudentService;
import RestApis.demo.dto.AddStudentRequestDto;
import RestApis.demo.dto.StudentDto;
import RestApis.demo.exceptions.BadRequestException;
import RestApis.demo.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    // ── helper method ──────────────────────────────────────────────
    // instead of writing findById + orElseThrow in every method
    // we extract it into one private helper method
    // DRY principle — Don't Repeat Yourself
    // whenever student is not found → throws ResourceNotFoundException
    // → GlobalExceptionHandler catches it → returns 404 automatically
    private students findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id
                        // earlier we used IllegalArgumentException which is generic java exception
                        // ResourceNotFoundException is our custom exception
                        // → always maps to 404 in GlobalExceptionHandler
                ));
    }
    // ───────────────────────────────────────────────────────────────

    // This method fetches all student entities from the database, converts them into DTOs using ModelMapper,
    // and returns them as a list.
    @Override // method is implementing a method defined in an interface
    public List<StudentDto> getAllStudents() {
        // Fetch data from DB
        List<students> studentList = studentRepository.findAll();
        return studentList.stream()
                // .stream() converts list into a stream so we can process each element
                // .map() transforms each students entity into StudentDto using ModelMapper
                // .toList() collects the result back into a list
                .map(Students -> modelMapper.map(Students, StudentDto.class))
                .toList();
    }

    @Override // method is implementing a method defined in an interface
    public StudentDto getStudentById(Long id) {
        // findStudentById is our private helper method
        // if student not found → ResourceNotFoundException → 404
        // no more orElseThrow repeated here — helper handles it
        students Students = findStudentById(id);
        return modelMapper.map(Students, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        // Step 1 — map incoming DTO to students entity
        // ModelMapper copies name and email from DTO → entity
        // id is not in DTO so it stays null — DB will assign it
        students newStudent = modelMapper.map(addStudentRequestDto, students.class);

        // Step 2 — save to DB
        // Hibernate runs INSERT INTO students(name, email) VALUES(...)
        // DB assigns id automatically because of @GeneratedValue
        students students = studentRepository.save(newStudent);

        // Step 3 — map saved entity (now has DB assigned id) back to DTO
        // and return to controller
        return modelMapper.map(students, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        // findStudentById checks if student exists
        // if not found → ResourceNotFoundException → 404
        // no need for existsById check anymore — helper handles it
        findStudentById(id);

        // if we reach here student exists → safe to delete
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        // PUT — full update, all fields get replaced
        // Step 1 — find existing student or throw 404
        students Students = findStudentById(id);

        // Step 2 — ModelMapper overwrites ALL fields in existing entity
        // with values from request DTO
        modelMapper.map(addStudentRequestDto, Students);

        // Step 3 — save updated entity
        // Hibernate runs UPDATE because entity already has an id
        Students = studentRepository.save(Students);

        return modelMapper.map(Students, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        // PATCH — partial update, only fields sent by client get updated
        // Step 1 — find existing student or throw 404
        students Students = findStudentById(id);

        // Step 2 — iterate over the map sent by client
        // e.g. client sends {"name": "Alice"} → only name gets updated
        // email stays unchanged
        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    Students.setName((String) value);
                    break;
                case "email":
                    Students.setEmail((String) value);
                    break;
                default:
                    // client sent a field that doesn't exist on students entity
                    // earlier we used IllegalArgumentException — generic, wrong
                    // BadRequestException is our custom exception
                    // → always maps to 400 in GlobalExceptionHandler
                    throw new BadRequestException(
                            "Field '" + field + "' is not supported for update"
                    );
            }
        });

        // Step 3 — save and return updated student as DTO
        students savedStudents = studentRepository.save(Students);
        return modelMapper.map(savedStudents, StudentDto.class);


    }
    @Override
    public List<StudentDto> getStudentsByName(String name) {
        // Spring generates: SELECT * FROM students WHERE name = ?
        List<students> studentList = studentRepository.findByName(name);
        return studentList.stream()
                .map(s -> modelMapper.map(s, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentByEmail(String email) {
        students student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with email: " + email));
        return modelMapper.map(student, StudentDto.class);
    }
}