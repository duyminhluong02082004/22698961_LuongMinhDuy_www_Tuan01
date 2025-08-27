package iuh.fit.se.tuan01;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "registrationServlet", urlPatterns = {"/register"})
public class RegistrationForm extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Lấy dữ liệu từ form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String gender = request.getParameter("gender");
        String major = request.getParameter("major");
        String shortBio = request.getParameter("shortBio");

        // Checkbox có thể chọn nhiều => getParameterValues
        String[] hobbies = request.getParameterValues("hobby");

        // Bắt đầu in HTML response
        out.println("<html><head><title>Kết quả đăng ký</title></head><body>");
        out.println("<h2>Thông tin bạn đã nhập:</h2>");
        out.println("<p><b>Họ tên:</b> " + name + "</p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Giới tính:</b> " + gender + "</p>");

        // In checkbox
        out.println("<p><b>Sở thích:</b> ");
        if (hobbies != null) {
            for (String h : hobbies) {
                out.print(h + " ");
            }
        } else {
            out.print("Không chọn");
        }
        out.println("</p>");

        out.println("<p><b>Ngành học:</b> " + major + "</p>");
        out.println("<p><b>Giới thiệu:</b> " + shortBio + "</p>");

        out.println("<p><i>(Mật khẩu sẽ không hiển thị vì lý do bảo mật)</i></p>");
        out.println("</body></html>");
    }

    // Nếu người dùng gửi GET request thì chuyển về form đăng ký
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("registration.html");
    }
}

