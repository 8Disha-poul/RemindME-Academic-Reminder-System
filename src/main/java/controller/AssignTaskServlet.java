package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ReminderDAO;
import dao.StudentDAO;
import dao.StudentTaskDAO;
import dao.TaskDAO;
import model.Student;

/**
 * Servlet implementation class AssignTaskServlet
 */
@WebServlet("/AssignTaskServlet")
public class AssignTaskServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AssignTaskServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		 int classId = Integer.parseInt(request.getParameter("classId"));
	        int subId = Integer.parseInt(request.getParameter("subId"));
	        int tcatId = Integer.parseInt(request.getParameter("tcatId"));
	        String deadline = request.getParameter("deadline");
	        String starttime = request.getParameter("starttime");
	        
	        HttpSession session = request.getSession();
	        int profId = (int) session.getAttribute("profId");

	        TaskDAO tdao = new TaskDAO();

	        // ✅ 1. Insert Task
	        int taskId = tdao.insertTask(subId, tcatId, classId, deadline, profId,starttime);

	        // ✅ 2. Get students of class
	        StudentDAO sdao = new StudentDAO();
	        List<Student> students = sdao.getStudentsByClass(classId);

	        StudentTaskDAO stdao = new StudentTaskDAO();
	        ReminderDAO rdao = new ReminderDAO();
	        
	        if(taskId == 0) {
	            
	        	response.sendRedirect("jsp/assignTask.jsp?error=yes");
	            return;
	        }

	        for(Student s : students) {

	            int studId = s.getStudId();

	            // ✅ 3. Insert into student_task
	            stdao.assignTask(taskId, studId);

	            // ✅ 4. Insert into reminder
	            rdao.createReminder(studId, taskId);
	        }

	        response.sendRedirect("jsp/professorDashboard.jsp?task=assigned");
	        
	}

}
