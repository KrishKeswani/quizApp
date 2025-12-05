package models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Quiz {

    private Integer quizId;
    private Integer teacherId;
    private String name;

    public boolean save(){
        boolean flag = false;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz_app?user=root&password=1234");

            String query = "insert into quizes (teacher_Id, name) value (?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, teacherId);
            ps.setString(2, name);

            int count = ps.executeUpdate();

            if(count == 1){
                flag = true;
            }

        }catch(SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }

        return flag;
    }

    public Integer getQuizId(){
        return quizId;
    }
    public void setQuizId(Integer quizId){
        this.quizId = quizId;
    }
    public Integer getTeacherId(){
        return teacherId; 
    }
    public void setTeacherId(Integer teacherId){
        this.teacherId = teacherId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
