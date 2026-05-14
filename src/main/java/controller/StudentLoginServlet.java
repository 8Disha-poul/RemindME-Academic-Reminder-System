package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import dao.ProfessorDAO;
import dao.StudentDAO;
import model.Professor;
import model.Student;

/**
 * Servlet implementation class StudentLoginServlet
 */
@WebServlet("/StudentLoginServlet")
public class StudentLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentLoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		String email = request.getParameter("email").trim().toLowerCase();
		String pass=request.getParameter("password");
		
		StudentDAO dao = new StudentDAO();
		Student stud = dao.getStudentByEmail(email);

		if(stud != null && BCrypt.checkpw(pass, stud.getPassword())) {

		    HttpSession session = request.getSession();
		    session.setAttribute("student", stud.getStudName());
		    session.setAttribute("studentId", stud.getStudId());

		    
		    if(stud.getIsFirstLogin() == 1) {
		        response.sendRedirect("jsp/changePassword.jsp");
		    } else {
		        response.sendRedirect("StudentDashboardServlet");
		    }

		} else {
		    response.sendRedirect("jsp/studentLogin.jsp?error=1");
		}
	}

}
