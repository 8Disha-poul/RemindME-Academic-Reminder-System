package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import dao.ProfessorDAO;
import model.Professor;

/**
 * Servlet implementation class ProfessorLoginServlet
 */
@WebServlet("/ProfessorLoginServlet")
public class ProfessorLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProfessorLoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		String email = request.getParameter("email").trim().toLowerCase();
		String pass=request.getParameter("password");
		
		ProfessorDAO dao = new ProfessorDAO();
		Professor prof = dao.getProfessorByEmail(email);

		if(prof != null && BCrypt.checkpw(pass, prof.getPassword())) {

		    HttpSession session = request.getSession();
		    session.setAttribute("professor", prof.getProfName());
		    session.setAttribute("profId", prof.getProfId());

		    
		    if(prof.getIsFirstLogin() == 1) {
		        response.sendRedirect("jsp/changePassword.jsp");
		    } else {
		        response.sendRedirect("jsp/professorDashboard.jsp");
		    }

		} else {
		    response.sendRedirect("jsp/professorLogin.jsp?error=1");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
