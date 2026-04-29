package com.project.studentapp.repository;

import java.sql.PreparedStatement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.project.studentapp.model.Student;

@Repository
public class StudentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public Student save(Student student) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO students (name, email, course) VALUES (?, ?, ?)",
                new String[] {"id"}
            );
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            return ps;
        }, keyHolder);
        student.setId(keyHolder.getKey().intValue());
        return student;
    }

    private RowMapper<Student> studentRowMapper = (rs, rowNum) -> {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setName(rs.getString("name"));
        student.setEmail(rs.getString("email"));
        student.setCourse(rs.getString("course"));
        return student;
    };

    public List<Student> findAll() {
        String sql = "SELECT id, name, email, course FROM students";
        return jdbcTemplate.query(sql, studentRowMapper);
    }

    public Student findById(Integer id) {
        String sql = "SELECT id, name, email, course FROM students WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, studentRowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    public Student update(Student student, Integer id) {
        String sql = "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getCourse(), id);
        if (rows > 0) {
            student.setId(id);
            return student;
        }
        return null;
    }

    public void deleteById(Integer id) {
        String sql = "DELETE FROM students WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
