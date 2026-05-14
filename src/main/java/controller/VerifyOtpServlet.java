package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/VerifyOtpServlet")
public class VerifyOtpServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int enteredOtp =
            Integer.parseInt(
                request.getParameter("otp")
            );

        HttpSession session =
            request.getSession();

        int sessionOtp =
            (int) session.getAttribute("otp");

        if(enteredOtp == sessionOtp) {

            response.sendRedirect(
                "jsp/resetPassword.jsp"
            );

        } else {

            response.sendRedirect(
                "jsp/verifyOtp.jsp?error=1"
            );
        }
    }
}