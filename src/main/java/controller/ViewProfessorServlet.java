package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DepartmentDAO;
import dao.ProfessorDAO;

/**
 * Servlet implementation class ViewProfessorServlet
 */
@WebServlet("/ViewProfessorServlet")
public class ViewProfessorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewProfessorServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		ProfessorDAO dao=new ProfessorDAO();
		List<model.Professor>proflist=dao.getAllProfessors();
		
		DepartmentDAO dod=new DepartmentDAO();
		List<model.Department>deptlist=dod.getAllDepartments();
		
		request.setAttribute("deptlist", deptlist);
		request.setAttribute("proflist", proflist);
		
		RequestDispatcher rd=request.getRequestDispatcher("jsp/manageProfessor.jsp");
		rd.forward(request, response);
		
	}

	

}
