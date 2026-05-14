package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;
import dao.TaskCategoryDAO;

/**
 * Servlet implementation class LoadAssignTaskServlet
 */
@WebServlet("/LoadAssignTaskServlet")
public class LoadAssignTaskServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoadAssignTaskServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		ClassDAO cdao = new ClassDAO();
        TaskCategoryDAO tdao = new TaskCategoryDAO();

       
        request.setAttribute("classList", cdao.getAllClasses());
        request.setAttribute("tcatList", tdao.getAllCategories());

       
        request.getRequestDispatcher("jsp/assignTask.jsp?success=load&error=no")
               .forward(request, response);
        
	}

	
}
