package controllerUser;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/client/verifyOtp")
public class VerifyOTPServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String otp = request.getParameter("otp");

        HttpSession session = request.getSession();
        String storedOtp = (String) session.getAttribute("otp");
        Long otpTimestamp = (Long) session.getAttribute("otp_timestamp");
        Integer otpAttempts = (Integer) session.getAttribute("otp_attempts");

        if (storedOtp == null || otpTimestamp == null || otpAttempts == null) {
            request.setAttribute("error", "Không có phiên giao dịch hợp lệ. Vui lòng yêu cầu lại OTP!");
            request.getRequestDispatcher("/client/forgotPassword.jsp").forward(request, response);
            return;
        }

        int MAX_ATTEMPTS = 5;
        if (otpAttempts >= MAX_ATTEMPTS) {
            session.removeAttribute("otp");
            request.setAttribute("error", "Nhập sai quá nhiều lần. Mã OTP đã bị hủy để bảo mật!");
            request.getRequestDispatcher("/client/forgotPassword.jsp").forward(request, response);
            return;
        }

        long EXPIRATION_TIME = 5 * 60 * 1000;
        if (System.currentTimeMillis() - otpTimestamp > EXPIRATION_TIME) {
            session.removeAttribute("otp");
            request.setAttribute("error", "Mã OTP đã hết hạn sau 5 phút. Vui lòng yêu cầu mã mới!");
            request.getRequestDispatcher("/client/forgotPassword.jsp").forward(request, response);
            return;
        }

        if (storedOtp.equals(otp)) {
            session.setAttribute("isOtpVerified", true);
            session.removeAttribute("otp");
            session.removeAttribute("otp_timestamp");
            session.removeAttribute("otp_attempts");

            response.sendRedirect(request.getContextPath() + "/client/resetPassword.jsp");
        } else {
            otpAttempts++;
            session.setAttribute("otp_attempts", otpAttempts);

            int attemptsLeft = MAX_ATTEMPTS - otpAttempts;
            if (attemptsLeft > 0) {
                request.setAttribute("error", "Mã OTP sai! Bạn còn " + attemptsLeft + " lần thử.");
                request.getRequestDispatcher("/client/verifyOTP.jsp").forward(request, response);
            } else {
                session.removeAttribute("otp");
                request.setAttribute("error", "Nhập sai quá 5 lần. OTP đã bị hủy!");
                request.getRequestDispatcher("/client/forgotPassword.jsp").forward(request, response);
            }
        }
    }
}
