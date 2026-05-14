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
 * Servlet implementation class ViewClassServlet
 */
@WebServlet("/ViewClassServlet")
public class ViewClassServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewClassServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		ClassDAO classDao = new ClassDAO();
        List<ClassModel1> classList = classDao.getAllClasses();

        DepartmentDAO deptDao = new DepartmentDAO();
        List<Department> deptList = deptDao.getAllDepartments();

        request.setAttribute("classList", classList);
        request.setAttribute("deptList", deptList);

        RequestDispatcher rd = request.getRequestDispatcher("jsp/manageClass.jsp");
        rd.forward(request, response);
	}

	

}
