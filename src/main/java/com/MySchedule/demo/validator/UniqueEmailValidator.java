package com.MySchedule.demo.validator;


import com.MySchedule.demo.annotation.UniqueEmail;
import com.MySchedule.demo.repository.UserRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {


    private final UserRepository userRepository;

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email == null || email.isEmpty()) {
            return true; // Để @NotBlank hoặc @Email xử lý trường hợp này
        }
        return !userRepository.findByEmail(email).isPresent();
    }
}