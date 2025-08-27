package iuh.fit.se.tuan01;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class ParamServlet extends HttpServlet {

    private String course; // init-param

    @Override
    public void init() throws ServletException {
        // Lấy init-param (cấu hình riêng servlet này)
        course = getServletConfig().getInitParameter("course");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Lấy context-param (cấu hình toàn app)
        ServletContext context = getServletContext();
        String university = context.getInitParameter("university");

        out.println("<html><body>");
        out.println("<h2>Thông tin Servlet với init-param & context-param</h2>");
        out.println("<p>University (context-param): " + university + "</p>");
        out.println("<p>Course (init-param): " + course + "</p>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Ví dụ: lấy dữ liệu từ form POST
        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");

        out.println("<html><body>");
        out.println("<h2>Dữ liệu nhận qua POST</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Student ID: " + studentId + "</p>");
        out.println("</body></html>");
    }
}

