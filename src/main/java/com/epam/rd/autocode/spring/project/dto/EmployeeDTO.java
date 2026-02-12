package com.epam.rd.autocode.spring.project.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class EmployeeDTO {

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password must not be blank")
    private String password;

    @NotBlank(message = "Name must not be blank")
    private String name;

    @NotNull(message = "Birth date must not be null")
    private LocalDate birthDate;

    @NotBlank(message = "Phone must not be blank")
    private String phone;

    public EmployeeDTO() {}

    public EmployeeDTO(String email,
                       String password,
                       String name,
                       LocalDate birthDate,
                       String phone) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.birthDate = birthDate;
        this.phone = phone;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
