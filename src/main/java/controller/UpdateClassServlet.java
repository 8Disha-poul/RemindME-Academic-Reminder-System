package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;

/**
 * Servlet implementation class UpdateClassServlet
 */
@WebServlet("/UpdateClassServlet")
public class UpdateClassServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateClassServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        //String email = request.getParameter("email");
        int deptId = Integer.parseInt(request.getParameter("deptId"));

        ClassDAO dao = new  ClassDAO();
        boolean status = dao.updateClass(id, name,deptId);

        if(status) {
            response.sendRedirect("ViewClassServlet?success=updated");
        } else {
            response.sendRedirect("ViewClassServlet?error=1");
        }
        
	}

}
