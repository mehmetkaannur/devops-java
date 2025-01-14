package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class MDResultPage implements Page {

    private final String query;
    private final String answer;

    public MDResultPage(String query, String answer) {
        this.query = query;
        this.answer = answer;
    }

    public String generateMarkdown() {
        String markdownContent;
        if (answer == null || answer.isEmpty()) {
            markdownContent = "# Query: " + query + "\n\nNo result found for your query.";
        } else {
            markdownContent = "# Query: " + query + "\n\n" + answer;
        }
        return markdownContent;
    }

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain");
        resp.setHeader("Content-Disposition", "attachment; filename=\"response.md\"");

        try (PrintWriter writer = resp.getWriter()) {
            String markdownContent = generateMarkdown();
            writer.println(markdownContent);
        }
    }
}
