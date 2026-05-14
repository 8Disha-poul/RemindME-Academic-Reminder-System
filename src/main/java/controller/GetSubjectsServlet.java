package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.SubjectDAO;
import model.Subject;

/**
 * Servlet implementation class GetSubjectsServlet
 */
@WebServlet("/GetSubjectsServlet")
public class GetSubjectsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GetSubjectsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		int classId = Integer.parseInt(request.getParameter("classId"));
		
		System.out.println(classId);

        SubjectDAO dao = new SubjectDAO();
        List<Subject> list = dao.getSubjectsByClass(classId);
        
        //Subject s=new Subject();

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        PrintWriter out = response.getWriter();
        //System.out.println(new Gson().toJson(list));

        out.print("[");

        for(int i = 0; i < list.size(); i++) {

            Subject s = list.get(i);

            String name = s.getSubName().replace("\"", "\\\"");
            
            out.print("{\"subId\":" + s.getSubId() +
                    ",\"subName\":\"" + name + "\"}");

            if(i < list.size() - 1) {
                out.print(",");
            }
        }

        out.print("]");
	}

	

}
