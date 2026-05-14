package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;

/**
 * Servlet implementation class LoadPromotePageServlet
 */
@WebServlet("/LoadPromotePageServlet")
public class LoadPromotePageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoadPromotePageServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		ClassDAO cdao = new ClassDAO();

        request.setAttribute("classList", cdao.getAllClasses());

        request.getRequestDispatcher("jsp/promoteStudents.jsp")
               .forward(request, response);
	}

}
