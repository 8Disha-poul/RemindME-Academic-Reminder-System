package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;
import dao.StudentDAO;

/**
 * Servlet implementation class PromoteStudentsServlet
 */
@WebServlet("/PromoteStudentsServlet")
public class PromoteStudentsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PromoteStudentsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		int classId = Integer.parseInt(request.getParameter("classId"));

        ClassDAO cdao = new ClassDAO();
        StudentDAO sdao = new StudentDAO();

        Integer nextClassId = cdao.getNextClassId(classId);

        sdao.promoteStudents(classId, nextClassId);

        response.sendRedirect("LoadPromotePageServlet?msg=success");
	}

}
