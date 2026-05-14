package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.mindrot.jbcrypt.BCrypt;

import dao.AdminDAO;
import dao.ProfessorDAO;
import dao.StudentDAO;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String newPass =
            request.getParameter("newPassword");

        HttpSession session =
            request.getSession();

        String email =
            (String) session.getAttribute("email");

        String role =
            (String) session.getAttribute("role");

        String hashed =
            BCrypt.hashpw(newPass,
                          BCrypt.gensalt());

        boolean status = false;

        if(role.equals("admin")) {

            AdminDAO dao = new AdminDAO();
            status =
                dao.updatePassword(email, hashed);

        } else if(role.equals("professor")) {

            ProfessorDAO dao =
                new ProfessorDAO();

            status =
                dao.updatePasswordByEmail(
                    email,
                    hashed
                );

        } else {

            StudentDAO dao =
                new StudentDAO();

            status =
                dao.updatePasswordByEmail(
                    email,
                    hashed
                );
        }

        session.removeAttribute("otp");

        response.sendRedirect(
            "jsp/index.jsp?reset=success"
        );
    }
}