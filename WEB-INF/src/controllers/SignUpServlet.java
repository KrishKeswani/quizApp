package controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import models.Teacher;
import models.User;

@WebServlet("/signup.do")
public class SignUpServlet extends HttpServlet{

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String name = req.getParameter("name");
        String desg = req.getParameter("drop_down");

        if(desg.equals("User")){
            User user = new User();
            user.setEmail(email);
            user.setName(name);
            user.setPassword(password);
            user.signUp();
            req.getRequestDispatcher("/index.html").forward(req,res);
        }else{
            Teacher teacher = new Teacher();
            teacher.setEmail(email);
            teacher.setName(name);
            teacher.setPassword(password);
            teacher.signUp();
            req.getRequestDispatcher("/index.html").forward(req,res);
        }
    }

}
