package RestApis.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //automatically make getters and setters no eed to boilerplate code
@AllArgsConstructor// makes constructor
@NoArgsConstructor
public class StudentDto {
    private long id;
    private String name;
    private String email;


}
