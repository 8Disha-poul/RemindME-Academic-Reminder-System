package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;
import dao.DepartmentDAO;
import model.ClassModel1;
import model.Department;

/**
 * Servlet implementation class EditClassServlet
 */
@WebServlet("/EditClassServlet")
public class EditClassServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditClassServlet() {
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

		ClassDAO dao = new ClassDAO();
        ClassModel1 c = dao.getClassById(id);

        DepartmentDAO deptDao = new DepartmentDAO();
        List<Department> deptList = deptDao.getAllDepartments();

        request.setAttribute("class", c);
        request.setAttribute("deptList", deptList);

        RequestDispatcher rd = request.getRequestDispatcher("jsp/updateClass.jsp");
        rd.forward(request, response);
	}

	

}
