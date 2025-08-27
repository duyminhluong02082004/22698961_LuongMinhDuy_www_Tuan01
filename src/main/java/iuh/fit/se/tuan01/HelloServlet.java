package iuh.fit.se.tuan01;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "helloServlet", urlPatterns = {"/hello"})
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Kiểu dữ liệu trả về cho client (HTML)
        response.setContentType("text/html;charset=UTF-8");

        // Lấy luồng ghi dữ liệu về client
        PrintWriter out = response.getWriter();

        // Xuất HTML
        out.println("<html>");
        out.println("<head><title>Thông tin Sinh viên</title></head>");
        out.println("<body>");
        out.println("<h1 style='color:blue'>Xin chào, em là Lương Minh Duy</h1>");
        out.println("<p>MSSV: 22698961</p>");
        out.println("<p>Đây là response do Servlet (doGet) trả về dạng HTML</p>");
        out.println("</body>");
        out.println("</html>");
    }
}