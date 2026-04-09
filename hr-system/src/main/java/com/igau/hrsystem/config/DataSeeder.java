package com.igau.hrsystem.config;

import com.igau.hrsystem.model.Department;
import com.igau.hrsystem.model.Employee;
import com.igau.hrsystem.model.User;
import com.igau.hrsystem.repository.DepartmentRepository;
import com.igau.hrsystem.repository.EmployeeRepository;
import com.igau.hrsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedDepartments();
        seedSampleEmployee();
    }

    private void seedAdmin() {
        if (!userRepository.existsByEmail("admin@hrsystem.com")) {
            userRepository.save(User.builder()
                    .name("Administrator")
                    .email("admin@hrsystem.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(User.Role.ADMIN)
                    .build());
            log.info("Admin created: admin@hrsystem.com / admin123");
        }

        if (!userRepository.existsByEmail("hr@hrsystem.com")) {
            userRepository.save(User.builder()
                    .name("HR Manager")
                    .email("hr@hrsystem.com")
                    .password(passwordEncoder.encode("hr123456"))
                    .role(User.Role.HR_MANAGER)
                    .build());
            log.info("HR Manager created: hr@hrsystem.com / hr123456");
        }
    }

    private void seedDepartments() {
        if (departmentRepository.count() == 0) {
            departmentRepository.save(Department.builder().name("Engineering").description("Software Engineering Team").managerName("John Doe").build());
            departmentRepository.save(Department.builder().name("Human Resources").description("HR Department").managerName("Jane Smith").build());
            departmentRepository.save(Department.builder().name("Finance").description("Finance & Accounting").managerName("Bob Johnson").build());
            departmentRepository.save(Department.builder().name("Marketing").description("Marketing & Sales").managerName("Alice Brown").build());
            log.info("Sample departments created");
        }
    }

    private void seedSampleEmployee() {
        if (employeeRepository.count() == 0) {
            Department dept = departmentRepository.findByName("Engineering").orElse(null);
            if (dept != null) {
                employeeRepository.save(Employee.builder()
                        .employeeCode("EMP-001")
                        .firstName("Budi")
                        .lastName("Santoso")
                        .email("budi@hrsystem.com")
                        .phone("081234567890")
                        .jobTitle("Senior Backend Developer")
                        .salary(new BigDecimal("15000000"))
                        .hireDate(LocalDate.of(2022, 1, 15))
                        .gender(Employee.Gender.MALE)
                        .department(dept)
                        .build());
                log.info("Sample employee created");
            }
        }
    }
}
