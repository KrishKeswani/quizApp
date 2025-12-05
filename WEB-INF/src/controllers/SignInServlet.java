package controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import models.Teacher;
import models.User;

@WebServlet("/signin.do")
public class SignInServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        HttpSession session = req.getSession();

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String desg = req.getParameter("drop_down");

        String nextPage = "index.html";

        if(desg.equals("User")){
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            if(user.signIn()){
                session.setAttribute("user", user);
                nextPage = "Udash.jsp";
            }
        
        }else{
            Teacher teacher = new Teacher();
            teacher.setEmail(email);
            teacher.setPassword(password);
            if(teacher.signIn()){
                session.setAttribute("teacher", teacher);
                nextPage = "Tdash.jsp";
            }
        }

        req.getRequestDispatcher(nextPage).forward(req, res);
    }
}
