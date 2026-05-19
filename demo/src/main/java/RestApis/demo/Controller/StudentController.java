package RestApis.demo.Controller;

import RestApis.demo.Repository.StudentRepository;
import RestApis.demo.Repository.students;
import RestApis.demo.Service.StudentService;
import RestApis.demo.dto.AddStudentRequestDto;
import RestApis.demo.dto.StudentDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController//@RestController = @Controller + @ResponseBody,
// used for building REST APIs that return data instead of views.
@RequiredArgsConstructor // removed @Autowired — using clean constructor injection via Lombok
public class StudentController {


    private final StudentService studentservice;//dependency injection

//    public StudentController(StudentService studentservice) {
//    this.studentservice = studentservice;//Spring creates StudentController and GIVES it the service
//    }

    @GetMapping("/student")
    public List<StudentDto> getStudent(){//First the controller method getStudent() is invoked,
        // then it calls the service layer method.
        return studentservice.getAllStudents();
    }

    @GetMapping("/student/{id}")
    public StudentDto getStudentById(@PathVariable Long id){//from getmaaping id is passed in long that is done by pathvariable and
        //First the controller method getStudentById() is invoked, then it calls the service layer method.
        return studentservice.getStudentById(id);
    }

    @PostMapping("/student")
    public ResponseEntity<StudentDto> createNewStudent
            (@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        //                  ↑
                   // @Valid tells Spring: "before calling this method,
                    // run all validation annotations on AddStudentRequestDto"
                    // If validation fails → automatically returns 400 Bad Request
        return ResponseEntity.status(HttpStatus.CREATED).
                body(studentservice.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentservice.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDto> updateStudent
            (@PathVariable Long id,@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
                 // @Valid here too — PUT also needs full valid data
        return ResponseEntity.ok(studentservice.updateStudent(id,addStudentRequestDto));
    }
    @PatchMapping("/student/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent
            (@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(studentservice.updatePartialStudent(id, updates));
    }
    // GET /student?name=Alice
    @GetMapping("/student/search")
    public List<StudentDto> getStudentsByName(@RequestParam String name) {
//                                         ↑
//                              @RequestParam extracts ?name=Alice from URL
        return studentservice.getStudentsByName(name);
    }

    // GET /student/email?email=alice@gmail.com
    @GetMapping("/student/email")
    public StudentDto getStudentByEmail(@RequestParam String email) {
        return studentservice.getStudentByEmail(email);
    }



}
