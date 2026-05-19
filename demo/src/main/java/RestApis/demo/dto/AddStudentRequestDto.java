package RestApis.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddStudentRequestDto {
    @NotBlank(message = "Name cannot be blank")
    // @NotBlank checks 3 things:
    // 1. not null
    // 2. not empty string ""
    // 3. not just spaces "   "
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    // @Size checks the length of the string
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email must be a valid email address")
    // @Email checks format — must have @ and a domain like "alice@gmail.com"
    private String email;
}