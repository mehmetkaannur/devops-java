package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class QueryResultPage implements Page {

    private final String query;
    private final String answer;

    public QueryResultPage(String query, String answer) {
        this.query = query;
        this.answer = answer;
    }

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain");
        resp.setHeader("Content-Disposition", "attachment; filename=\"response.md\"");

        try (PrintWriter writer = resp.getWriter()) {
            if (answer == null || answer.isEmpty()) {
                String markdownContent = "# Query: " + query + "\n\nNo result found for your query.";
                writer.println(markdownContent);
            } else {
                String markdownContent = "# Query: " + query + "\n\n" + answer;
                writer.println(markdownContent);
            }
        }
    }
}
