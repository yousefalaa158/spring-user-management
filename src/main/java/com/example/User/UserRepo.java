package com.example.User;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class UserRepo {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addnewuser(User user) {

        String sql = "insert into users ( first_name, last_name, username, password, email, phone_number) values(?,?,?,?,?,?) ";
        jdbcTemplate.update(sql, user.getFirstName(), user.getLastName(), user.getUsername(), user.getPassword(), user.getEmail(), user.getPhoneNumber());
    }

    public User getuserByid(int id) {
        String sql = "SELECT * FROM users WHERE id = ? AND is_deleted = FALSE";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
    public User getUserByUsername(String username)
    {
        String sql = "SELECT * FROM users WHERE username = ? AND is_deleted = FALSE";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), username);

    }
public void updateUser(User user){
        String sql="update users set frist_name=?, last_name = ?, password = ?, email = ?, phone_number = ? WHERE id = ?";
jdbcTemplate.update(sql,user.getFirstName(),user.getLastName(),user.getPassword(), user.getEmail(), user.getPhoneNumber(), user.getId());

    }
public void deleteuser(int id){

    String sql = "UPDATE users SET is_deleted = TRUE WHERE id = ?";
    jdbcTemplate.update(sql, id);
}
public List<User> getallusers()
{
    String sql = "SELECT * FROM users WHERE is_deleted = FALSE";
    return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));

}
public User logginuser(String username,String password) {
    User user = getUserByUsername(username);
    if (username == null || !user.getPassword().equals(password)) {
        throw new RuntimeException("Invalid username or password");

    }
    return user;
}
}





