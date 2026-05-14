package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.SubjectDAO;

/**
 * Servlet implementation class UpdateSubjectServlet
 */
@WebServlet("/UpdateSubjectServlet")
public class UpdateSubjectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateSubjectServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String subn=request.getParameter("name");
		int sid=Integer.parseInt(request.getParameter("id"));
		int cid=Integer.parseInt(request.getParameter("classId"));
		
		 SubjectDAO dao = new SubjectDAO();

	        boolean status = dao.updateSubject(sid, subn, cid);

	        if(status)
	            response.sendRedirect("ViewSubjectServlet?success=updated");
	        else
	            response.sendRedirect("jsp/updateSubject.jsp?error=1");
		
	}

}
