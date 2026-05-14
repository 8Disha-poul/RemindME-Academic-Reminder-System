package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DepartmentDAO;

import java.util.*;

/**
 * Servlet implementation class ViewDepartmentServlet
 */
@WebServlet("/ViewDepartmentServlet")
public class ViewDepartmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewDepartmentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		DepartmentDAO dao=new DepartmentDAO();
		
		List<model.Department> dept=dao.getAllDepartments();
		
		request.setAttribute("deptlist", dept);
		
		RequestDispatcher rd=request.getRequestDispatcher("jsp/manageDepartment.jsp");
		rd.forward(request, response);
		
	}

	

}
