package io.pragra.springjdbcnov.repo;

import io.pragra.springjdbcnov.common.SqlQueries;
import io.pragra.springjdbcnov.entity.StudentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.awt.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@Scope(value = "prototype")
public class StudentRepo {

    @Autowired
    JdbcTemplate jdbcTemplate;


    public List<StudentEntity> getAllStudent() {
        StringBuilder sql = new StringBuilder(SqlQueries.getAllStudents);
//        String sql = "select * from Student where ";
        // Result set
//        RowMapper<StudentEntity> mapper = new RowMapper<StudentEntity>() {
//            @Override
//            public StudentEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
//                StudentEntity entity = new StudentEntity();
//                entity.setId(rs.getInt(1));
//                entity.setFirstName(rs.getString(2));
//                entity.setLastName(rs.getString(3));
//                return entity;
//            }
//        };


// BeanPropertyRowMapper
//        List<StudentEntity> query = jdbcTemplate.query(sql, mapper);
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(StudentEntity.class));
//        return query;
    }


    public void saveStudent(StudentEntity student) {
        String sql = SqlQueries.saveStudent;
        int update = jdbcTemplate.update(sql, student.getId(), student.getFirstName(), student.getLastName());
        System.out.println("Rows affected : " + update);
    }

}
