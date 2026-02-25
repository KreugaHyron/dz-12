package org.example.demo;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(name = "numbersServlet", value = "/numbers")
public class NumbersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Numbers: max / min / average</h1>");
        out.println("<form method=\"post\" action=\"numbers\">\n" +
                "  Number 1: <input type=\"text\" name=\"n1\" /><br/>\n" +
                "  Number 2: <input type=\"text\" name=\"n2\" /><br/>\n" +
                "  Number 3: <input type=\"text\" name=\"n3\" /><br/>\n" +
                "  <br/>\n" +
                "  <input type=\"radio\" name=\"op\" value=\"max\" checked /> Max\n" +
                "  <input type=\"radio\" name=\"op\" value=\"min\" /> Min\n" +
                "  <input type=\"radio\" name=\"op\" value=\"avg\" /> Average\n" +
                "  <br/><br/>\n" +
                "  <input type=\"submit\" value=\"Calculate\" />\n" +
                "</form>");
        out.println("<p><a href=\"index.jsp\">Back</a></p>");
        out.println("</body></html>");
    }
    private Double parseDoubleOrNull(String s) {
        if (s == null) return null;
        s = s.trim();
        if (s.isEmpty()) return null;
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        String n1s = request.getParameter("n1");
        String n2s = request.getParameter("n2");
        String n3s = request.getParameter("n3");
        String op = request.getParameter("op");
        Double n1 = parseDoubleOrNull(n1s);
        Double n2 = parseDoubleOrNull(n2s);
        Double n3 = parseDoubleOrNull(n3s);
        List<Double> values = new ArrayList<>();
        if (n1 != null) values.add(n1);
        if (n2 != null) values.add(n2);
        if (n3 != null) values.add(n3);
        out.println("<html><body>");
        out.println("<h1>Result</h1>");
        out.println("<p>Inputs:</p>");
        out.println("<ul>");
        out.println("<li>Number 1: " + (n1 == null ? "(invalid or empty)" : n1) + "</li>");
        out.println("<li>Number 2: " + (n2 == null ? "(invalid or empty)" : n2) + "</li>");
        out.println("<li>Number 3: " + (n3 == null ? "(invalid or empty)" : n3) + "</li>");
        out.println("</ul>");
        if (values.isEmpty()) {
            out.println("<p style=\"color:red\">No valid numbers provided.</p>");
        } else {
            Double result = null;
            switch (op == null ? "max" : op) {
                case "max":
                    result = Collections.max(values);
                    break;
                case "min":
                    result = Collections.min(values);
                    break;
                case "avg":
                    double sum = 0.0;
                    for (Double v : values) sum += v;
                    result = sum / values.size();
                    break;
                default:
                    result = Collections.max(values);
            }
            out.println("<p>Operation: " + (op == null ? "max" : op) + "</p>");
            out.println("<p>Result: <input type=\"text\" value=\"" + result + "\" readonly style=\"font-weight:bold;color:blue;\" /></p>");
        }
        out.println("<p><a href=\"numbers\">Try again</a></p>");
        out.println("<p><a href=\"index.jsp\">Back</a></p>");
        out.println("</body></html>");
    }
}
