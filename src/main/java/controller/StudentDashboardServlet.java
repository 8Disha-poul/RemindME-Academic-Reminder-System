package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.StudentTaskDAO;
import model.StudentTask;

/**
 * Servlet implementation class StudentDashboardServlet
 */
@WebServlet("/StudentDashboardServlet")
public class StudentDashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentDashboardServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		HttpSession session = request.getSession();
        int studId = (int) session.getAttribute("studentId");

        StudentTaskDAO dao = new StudentTaskDAO();
        List<StudentTask> list = dao.getTasksByStudent(studId);

        request.setAttribute("taskList", list);

        request.getRequestDispatcher("jsp/studentDashboard.jsp")
               .forward(request, response);
	}

	

}
