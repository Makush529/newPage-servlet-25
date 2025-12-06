import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/page2")
public class Page1Servlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ServletContext context = getServletContext();
        context.getRequestDispatcher("/page2.html").forward(req,resp);
        //resp.setContentType("text/html");
        //resp.getWriter().write("<html><body><h1>Page 1</h1><a href=\"/page2\"><button>Go to Page 2</button></a></body></html>");
    }
}