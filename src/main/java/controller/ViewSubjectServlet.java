package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;
import dao.SubjectDAO;
import model.Subject;

/**
 * Servlet implementation class ViewSubjectServlet
 */
@WebServlet("/ViewSubjectServlet")
public class ViewSubjectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewSubjectServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		SubjectDAO dao = new SubjectDAO();
        List<Subject> list = dao.getAllSubjects();

        ClassDAO cdao = new ClassDAO();
        request.setAttribute("classList", cdao.getAllClasses());

        request.setAttribute("subjectList", list);
        
        String success = request.getParameter("success");
        String error = request.getParameter("error");

        request.setAttribute("success", success);
        request.setAttribute("error", error);

        request.getRequestDispatcher("jsp/manageSubjects.jsp")
               .forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
