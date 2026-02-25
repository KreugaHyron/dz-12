package org.example.demo;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet(name = "textStatsServlet", value = "/text-stats")
public class TextStatsServlet extends HttpServlet {
    private static final String LATIN_VOWELS = "aeiouyAEIOUY";
    private static final String CYRILLIC_VOWELS = "аеєиіїоуюяАЕЄИІЇОУЮЯ";
    private boolean isVowel(char c) {
        return LATIN_VOWELS.indexOf(c) >= 0 || CYRILLIC_VOWELS.indexOf(c) >= 0;
    }
    private boolean isPunctuation(char c) {
        return "\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200A\u2026".indexOf(c) >= 0
                || ".,;:!?()[]{}\"'«»—-–…".indexOf(c) >= 0
                || Character.getType(c) == Character.OTHER_PUNCTUATION
                || Character.getType(c) == Character.DASH_PUNCTUATION
                || Character.getType(c) == Character.END_PUNCTUATION
                || Character.getType(c) == Character.START_PUNCTUATION;
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Text Statistics</h1>");
        out.println("<form method=\"post\" action=\"text-stats\">\n" +
                "  <textarea name=\"text\" rows=\"8\" cols=\"60\"></textarea><br/>\n" +
                "  <input type=\"submit\" value=\"Analyze\" />\n" +
                "</form>");
        out.println("<p><a href=\"index.jsp\">Back</a></p>");
        out.println("</body></html>");
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        String text = request.getParameter("text");
        if (text == null) text = "";
        List<Character> vowelsList = new ArrayList<>();
        List<Character> consonantsList = new ArrayList<>();
        List<Character> punctList = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                if (isVowel(c)) vowelsList.add(c);
                else consonantsList.add(c);
            } else if (isPunctuation(c)) {
                punctList.add(c);
            }
        }
        Set<Character> vowelsUnique = new LinkedHashSet<>(vowelsList);
        Set<Character> consUnique = new LinkedHashSet<>(consonantsList);
        Set<Character> punctUnique = new LinkedHashSet<>(punctList);
        out.println("<html><body>");
        out.println("<h1>Text Analysis Result</h1>");
        out.println("<p>Total characters: " + text.length() + "</p>");
        out.println("<h3>Vowels</h3>");
        out.println("<p>Count: " + vowelsList.size() + "</p>");
        out.println("<p>List: " + (vowelsList.isEmpty() ? "(none)" : joinChars(vowelsList)) + "</p>");
        out.println("<p>Distinct: " + (vowelsUnique.isEmpty() ? "(none)" : joinChars(vowelsUnique)) + "</p>");
        out.println("<h3>Consonants</h3>");
        out.println("<p>Count: " + consonantsList.size() + "</p>");
        out.println("<p>List: " + (consonantsList.isEmpty() ? "(none)" : joinChars(consonantsList)) + "</p>");
        out.println("<p>Distinct: " + (consUnique.isEmpty() ? "(none)" : joinChars(consUnique)) + "</p>");
        out.println("<h3>Punctuation</h3>");
        out.println("<p>Count: " + punctList.size() + "</p>");
        out.println("<p>List: " + (punctList.isEmpty() ? "(none)" : joinChars(punctList)) + "</p>");
        out.println("<p>Distinct: " + (punctUnique.isEmpty() ? "(none)" : joinChars(punctUnique)) + "</p>");
        out.println("<p><a href=\"text-stats\">Analyze another text</a></p>");
        out.println("<p><a href=\"index.jsp\">Back</a></p>");
        out.println("</body></html>");
    }
    private String joinChars(Iterable<Character> chars) {
        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(c);
        }
        return sb.toString();
    }
}

