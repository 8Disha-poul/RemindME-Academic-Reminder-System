package controller;

import java.io.IOException;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.AdminDAO;
import dao.ProfessorDAO;
import dao.StudentDAO;
import util.EmailUtility;

@WebServlet("/SendOtpServlet")
public class SendOtpServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String role = request.getParameter("role");

        boolean exists = false;

        if(role.equals("admin")) {

            AdminDAO dao = new AdminDAO();
            exists = dao.checkEmail(email);

        } else if(role.equals("professor")) {

            ProfessorDAO dao = new ProfessorDAO();
            exists = dao.checkEmail(email);

        } else {

            StudentDAO dao = new StudentDAO();
            exists = dao.checkEmail(email);
        }

        if(!exists) {

            response.sendRedirect(
                "jsp/forgotPassword.jsp?error=1"
            );

            return;
        }

        int otp =
            100000 + new Random().nextInt(900000);

        HttpSession session =
            request.getSession();

        session.setAttribute("otp", otp);
        session.setAttribute("email", email);
        session.setAttribute("role", role);

        String message =
            "Your OTP for password reset is : "
            + otp;

        EmailUtility.sendEmail(
            email,
            "Password Reset OTP",
            message
        );

        response.sendRedirect(
            "jsp/verifyOtp.jsp"
        );
    }
}