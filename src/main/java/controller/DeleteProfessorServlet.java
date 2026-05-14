package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProfessorDAO;

/**
 * Servlet implementation class DeleteProfessorServlet
 */
@WebServlet("/DeleteProfessorServlet")
public class DeleteProfessorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteProfessorServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		int id = Integer.parseInt(request.getParameter("id"));

        ProfessorDAO dao = new ProfessorDAO();
        boolean status = dao.deleteProfessor(id);

        if(status) {
            response.sendRedirect("ViewProfessorServlet?success=deleted");
        } else {
            response.sendRedirect("ViewProfessorServlet?error=1");
        }
	}

	

}
