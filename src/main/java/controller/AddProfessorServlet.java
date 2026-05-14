package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProfessorDAO;
import org.mindrot.jbcrypt.BCrypt;
import util.EmailUtility;
/**
 * Servlet implementation class AddProfessorServlet
 */
@WebServlet("/AddProfessorServlet")
public class AddProfessorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddProfessorServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String email=request.getParameter("email");
		String name=request.getParameter("name");
		String pass="prof#123";
		int deptid=Integer.parseInt(request.getParameter("deptId"));
		
		String hashpass=BCrypt.hashpw(pass,BCrypt.gensalt() );
		
		ProfessorDAO dao=new ProfessorDAO();
		boolean status=dao.addProfessor(email,name,hashpass,deptid);
		if(status) {
		String subject = "Your Account Created";

		String message = "Hello " + name + ",\n\n"
		        + "Your account has been created.\n"
		        + "Email: " + email + "\n"
		        + "Temporary Password: " + pass + "\n\n"
		        + "Please login and change your password.\n\n"
		        + "Thanks.";

		EmailUtility.sendEmail(email, subject, message);
		 response.sendRedirect("ViewProfessorServlet?success=added");
		}
		 else {
			 response.sendRedirect("ViewProfessorServlet?error=1");
			}
		
		//response.sendRedirect("ViewProfessorServlet");
}

}
