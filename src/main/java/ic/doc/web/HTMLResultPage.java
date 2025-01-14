package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class HTMLResultPage implements Page {

    private final String query;
    private final String answer;

    public HTMLResultPage(String query, String answer) {
        this.query = query;
        this.answer = answer;
    }

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");

        String htmlTemplate = "<!DOCTYPE html>" +
        "<html lang=\"en\">" +
        "<head>" +
            "<meta charset=\"UTF-8\">" +
            "<title>${query}</title>" +
        "</head>" +
        "<body>" +
            "<h1>${query}</h1>" +
            "<p>${answer}</p>" +
            "<p><a href=\"/\">Back to Search Page</a></p>" +
        "</body>" +
        "</html>";

        String htmlContent = htmlTemplate
        .replace("${query}", query)
        .replace("${answer}", (answer == null || answer.isEmpty())
                ? "Sorry, we didn't understand <em>" + query + "</em>"
                : answer.replace("\n", "<br>"));
        resp.getWriter().write(htmlContent);
    }
}
