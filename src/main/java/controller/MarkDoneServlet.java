package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.StudentTaskDAO;

/**
 * Servlet implementation class MarkDoneServlet
 */
@WebServlet("/MarkDoneServlet")
public class MarkDoneServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MarkDoneServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		int taskId = Integer.parseInt(request.getParameter("taskId"));
        int studId = Integer.parseInt(request.getParameter("studId"));

        StudentTaskDAO dao = new StudentTaskDAO();

        dao.markCompleted(taskId, studId);
        dao.stopReminder(taskId, studId);

        response.setContentType("text/html");
        response.getWriter().println(
            "<body><h2 style='color:green;align:center;'>Task marked as completed!</h2></body>"
        );
	}

	

}
