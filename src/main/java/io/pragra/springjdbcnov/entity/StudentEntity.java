package io.pragra.springjdbcnov.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class StudentEntity {
    @Id
    int id;
    String firstName; // FIRST_NAME
    String lastName;  // LAST_NAME

//    ddl

}
