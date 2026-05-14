package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.mindrot.jbcrypt.BCrypt;

import dao.StudentDAO;
import util.EmailUtility;

/**
 * Servlet implementation class UploadStudentServlet
 */
@WebServlet("/UploadStudentServlet")
@MultipartConfig
public class UploadStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UploadStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Part filePart = request.getPart("file");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(filePart.getInputStream())
        );

        String line;
        boolean isFirst = true;

        StudentDAO dao = new StudentDAO();

        while((line = reader.readLine()) != null) {

           
            if(isFirst) {
                isFirst = false;
                continue;
            }
               
            if(line.trim().isEmpty()) continue;
            
            String[] data = line.split(",");

            if(data.length < 4) continue;
            
            for(int i = 0; i < data.length; i++) {
                data[i] = data[i].trim();
            }
            
            String name = data[0].trim();
            String email = data[1].trim();
            String phone = data[2].trim();
            int classId = Integer.parseInt(data[3].trim());

           
            String defaultPass = "stud#123";
            String hashed = BCrypt.hashpw(defaultPass, BCrypt.gensalt());

            boolean status = dao.addStudent(name, email, phone, classId, hashed);

            
            if(status) {
                String subject = "Your Account Created";

                String message = "Hello " + name + ",\n\n"
                        + "Your account has been created.\n"
                        + "Email: " + email + "\n"
                        + "Temporary Password: " + defaultPass + "\n\n"
                        + "Please login and change your password.\n\n"
                        + "Thanks.";

                EmailUtility.sendEmail(email, subject, message);
            }
        }

        response.sendRedirect("ViewStudentServlet?success=uploaded");
    }
	
	
}


