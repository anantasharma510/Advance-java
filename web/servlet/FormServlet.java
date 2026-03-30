import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class FormServlet extends HttpServlet {

    private void processRequest(HttpServletRequest request, HttpServletResponse response, String method)
            throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String name = request.getParameter("name");
        String age = request.getParameter("age");

        out.println("<h2>" + method + " Method Data</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Age: " + age);
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        processRequest(request, response, "GET");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        processRequest(request, response, "POST");
    }
}
