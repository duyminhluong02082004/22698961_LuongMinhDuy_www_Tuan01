package iuh.fit.se.tuan01;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
//import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet(name = "userServlet", urlPatterns = {"/user"})
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Tạo object User
        User user = new User("Lương Minh Duy", "22698961");

        // Set kiểu dữ liệu trả về là JSON
        response.setContentType("application/json;charset=UTF-8");

        // Dùng Jackson chuyển object -> JSON
        ObjectMapper mapper = new ObjectMapper();
        String jsonString = mapper.writeValueAsString(user);

        // Gửi JSON về client
        response.getWriter().write(jsonString);
    }
}
