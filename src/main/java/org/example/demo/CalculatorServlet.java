package org.example.demo;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(name = "calculatorServlet", value = "/calculator")
public class CalculatorServlet extends HttpServlet {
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
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Calculator</h1>");
        out.println("<form method=\"post\" action=\"calculator\">");
        out.println("  a: <input type=\"text\" name=\"a\" />");
        out.println("  b: <input type=\"text\" name=\"b\" /><br/>");
        out.println("  <select name=\"op\">");
        out.println("    <option value=\"add\">Add</option>");
        out.println("    <option value=\"sub\">Subtract</option>");
        out.println("    <option value=\"mul\">Multiply</option>");
        out.println("    <option value=\"div\">Divide</option>");
        out.println("    <option value=\"pow\">Power (a^b)</option>");
        out.println("    <option value=\"percent\">Percent (a% of b)</option>");
        out.println("  </select>");
        out.println("  <br/><br/>");
        out.println("  <input type=\"submit\" value=\"Calculate\" />");
        out.println("</form>");
        out.println("<p><a href=\"index.jsp\">Back</a></p>");
        out.println("</body></html>");
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        String aStr = request.getParameter("a");
        String bStr = request.getParameter("b");
        String op = request.getParameter("op");
        Double a = parseDoubleOrNull(aStr);
        Double b = parseDoubleOrNull(bStr);
        out.println("<html><body>");
        out.println("<h1>Calculator Result</h1>");
        if (a == null || b == null) {
            out.println("<p style=\"color:red\">Please provide two valid numbers.</p>");
        } else {
            Double result = null;
            String error = null;
            switch (op == null ? "add" : op) {
                case "add": result = a + b; break;
                case "sub": result = a - b; break;
                case "mul": result = a * b; break;
                case "div":
                    if (b == 0) error = "Division by zero";
                    else result = a / b;
                    break;
                case "pow": result = Math.pow(a, b); break;
                case "percent": result = a / 100.0 * b; break;
                default: result = a + b;
            }
            if (error != null) {
                out.println("<p style=\"color:red\">Error: " + error + "</p>");
            } else {
                DecimalFormat df = new DecimalFormat("0.######");
                out.println("<p>Inputs: a=" + a + ", b=" + b + "</p>");
                out.println("<p>Operation: " + op + "</p>");
                out.println("<p>Result: <input type=\"text\" value=\"" + df.format(result) + "\" readonly style=\"font-weight:bold;color:green;\" /></p>");
            }
        }
        out.println("<p><a href=\"calculator\">Calculate again</a></p>");
        out.println("<p><a href=\"index.jsp\">Back</a></p>");
        out.println("</body></html>");
    }
}
