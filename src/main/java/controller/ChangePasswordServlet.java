package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import dao.AdminDAO;
import dao.ProfessorDAO;
import dao.StudentDAO;

/**
 * Servlet implementation class ChangePasswordServlet
 */
@WebServlet("/ChangePasswordServlet")
public class ChangePasswordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChangePasswordServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String newPass = request.getParameter("newPassword");
        String confirmPass = request.getParameter("confirmPassword");

        if(!newPass.equals(confirmPass)) {
            response.sendRedirect("jsp/changePassword.jsp?error=1");
            return;
        }

        HttpSession session = request.getSession();

        String hashed = BCrypt.hashpw(newPass, BCrypt.gensalt());

        boolean status = false;

        // 🔥 Detect role
        if(session.getAttribute("profId") != null) {

            int id = (int) session.getAttribute("profId");
            ProfessorDAO dao = new ProfessorDAO();
            status = dao.updatePassword(id, hashed);

            response.sendRedirect("jsp/professorDashboard.jsp");

        } 
        else if(session.getAttribute("studentId") != null) {

            int id = (int) session.getAttribute("studentId");
            StudentDAO dao = new StudentDAO();
            status = dao.updatePassword(id, hashed);

            response.sendRedirect("StudentDashboardServlet");

        } 
        String email = request.getParameter("email");

        if(email != null) {
            AdminDAO dao = new AdminDAO();
            status = dao.updatePassword(email, hashed);

            if(status) {
                response.sendRedirect("jsp/adminLogin.jsp?reset=success");
            } else {
                response.sendRedirect("jsp/changePassword.jsp?err=1");
            }
            return;
        }

    }
}
