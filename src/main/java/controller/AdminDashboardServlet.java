package controller;

import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.AdminDashboardDAO;

/**
 * Servlet implementation class AdminDashboardServlet
 */
@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminDashboardServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		 AdminDashboardDAO dao = new AdminDashboardDAO();

	        // counts
	        request.setAttribute("studentCount", dao.getStudentCount());
	        request.setAttribute("professorCount", dao.getProfessorCount());
	        request.setAttribute("departmentCount", dao.getDepartmentCount());

	        // chart
	        Map<String, int[]> stats = dao.getTaskStats();
	        request.setAttribute("stats", stats);

	        request.getRequestDispatcher("jsp/adminDashboard.jsp")
	               .forward(request, response);
	}

	

}
