package models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Teacher {

    private Integer teacherId;
    private String name;
    private String email;
    private String password;
    private Quiz quize;
    
    public boolean createQuiz(){
        boolean flag = false;
        return flag;
    }
    
    // ######### SignIn  #############
    public boolean signIn(){
        
        boolean flag = false;
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz_app?user=root&password=1234");
            String query = "select teacher_id,name from teachers where email=? and password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                teacherId = rs.getInt("teacher_id");
                name = rs.getString("name");
                flag = true;
            }
            
            con.close();
        }catch(SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return flag;
    }
    
    public boolean signUp(){
        boolean flag = false;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz_app?user=root&password=1234");
            
            String query = "insert into teachers (name,email,password) value (?,?,?)";
            
            PreparedStatement pst = con.prepareStatement(query);
            
            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, password);
            
            int count = pst.executeUpdate();
            
            if(count == 1)
                flag = true;
            
            con.close();
        } catch(SQLException|ClassNotFoundException e) {
            e.printStackTrace();
        }
        
        return flag;
    }
    
    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
    }

    public Quiz getQuize() {
        return quize;
    }

    public void setQuize(Quiz quizes) {
        this.quize = quizes;
    }
    public Integer getUserId() {
        return teacherId;
    }
    public void setUserId(Integer userId) {
        this.teacherId = userId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}
