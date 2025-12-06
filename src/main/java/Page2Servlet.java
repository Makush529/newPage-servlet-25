import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/page1")
public class Page2Servlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ServletContext context = getServletContext();
        context.getRequestDispatcher("/page1.html").forward(req,resp);
        //resp.setContentType("text/html");
        //resp.getWriter().write("<html><body><h1>Page 2</h1><a href=\"/page1\"><button>Go to Page 1</button></a></body></html>");
    }
}