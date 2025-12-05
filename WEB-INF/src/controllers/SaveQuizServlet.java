package controllers;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import models.Quiz;
import models.Teacher;

@WebServlet("/savequiz.do")
public class SaveQuizServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res){

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher)session.getAttribute("teacher");

        String name = req.getParameter("name");
        
        Quiz quiz = new Quiz();
        quiz.setName(name);
        quiz.setTeacherId(teacher.getTeacherId());
        quiz.save();
       
        teacher.setQuize(quiz);
        // teacher.saveQuiz();
        
    }
}
