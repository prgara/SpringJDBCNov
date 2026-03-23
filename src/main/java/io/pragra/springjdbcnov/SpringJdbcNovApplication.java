package io.pragra.springjdbcnov;

import io.pragra.springjdbcnov.entity.Employee;
import io.pragra.springjdbcnov.entity.StudentEntity;
import io.pragra.springjdbcnov.repo.EmployeeRepo;
import io.pragra.springjdbcnov.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringJdbcNovApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringJdbcNovApplication.class, args);
        StudentRepo bean = context.getBean(StudentRepo.class);

        StudentEntity student = StudentEntity.builder()
                .id(10)
                .firstName("John")
                .lastName("Wick").
                build();
//        bean.saveStudent(student);
        bean.getAllStudent().forEach(System.out::println);





        EmployeeRepo employeeRepo = context.getBean(EmployeeRepo.class);
        Employee employee = Employee.builder().id(1L).name("Sham").dept("HR").salary(200000.0).build();
        employeeRepo.save(employee);


















    }

}
