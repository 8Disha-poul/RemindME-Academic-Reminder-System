package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;
import dao.SubjectDAO;
import model.Subject;

/**
 * Servlet implementation class EditSubjectServlet
 */
@WebServlet("/EditSubjectServlet")
public class EditSubjectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditSubjectServlet() {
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

        SubjectDAO sdao = new SubjectDAO();
        Subject subject = sdao.getSubjectById(id);

        ClassDAO cdao = new ClassDAO();
        request.setAttribute("classList", cdao.getAllClasses());

        request.setAttribute("subject", subject);

        request.getRequestDispatcher("jsp/updateSubject.jsp")
               .forward(request, response);
	}

	

}
