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
import model.Department;
import model.Professor;

/**
 * Servlet implementation class UpdateProfessorServlet
 */
@WebServlet("/UpdateProfessorServlet")
public class UpdateProfessorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateProfessorServlet() {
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
	        Professor p = dao.getProfessorById(id);

	        DepartmentDAO deptDao = new DepartmentDAO();
	        List<Department> deptList = deptDao.getAllDepartments();

	        request.setAttribute("prof", p);
	        request.setAttribute("deptList", deptList);

	        RequestDispatcher rd = request.getRequestDispatcher("jsp/updateProfessor.jsp");
	        rd.forward(request, response);
	}

	

}
