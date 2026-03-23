package io.pragra.springjdbcnov.common;

public interface SqlQueries {
    String getAllStudents = "select * from Student";
    String saveStudent = "insert into STUDENT values (?,?,?)";
    String firstNameClause = "where FIRST_NAME = ?";



}
