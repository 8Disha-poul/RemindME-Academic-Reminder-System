package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ClassDAO;
import dao.StudentDAO;

/**
 * Servlet implementation class ViewStudentServlet
 */
@WebServlet("/ViewStudentServlet")
public class ViewStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		StudentDAO sdao = new StudentDAO();
        ClassDAO cdao = new ClassDAO();

        List<model.ClassModel1> classList = cdao.getAllClasses();
        request.setAttribute("classList", classList);

        // 🔥 get selected class (default = 1)
        String classIdParam = request.getParameter("classId");
        int classId = (classIdParam != null) ? Integer.parseInt(classIdParam) : 1;

        List<model.Student> studentList = sdao.getStudentsByClass(classId);

        request.setAttribute("studentList", studentList);
        request.setAttribute("selectedClassId", classId);
        String success=request.getParameter("success");
        request.setAttribute("success", success);
        String error=request.getParameter("error");
        request.setAttribute("error", error);

        request.getRequestDispatcher("jsp/manageStudent.jsp")
               .forward(request, response);
	}

	

}
