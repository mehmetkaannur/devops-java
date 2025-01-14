package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class HTMLResultPage implements Page {

    private final String query;
    private final String answer;
    private final String templatePath = "results.html";

    public HTMLResultPage(String query, String answer) {
        this.query = query;
        this.answer = answer;
    }

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");

        try {
            String filePath = Paths.get(
                getClass().getClassLoader().getResource(templatePath).toURI()
            ).toString();

            System.out.println("filepath: " + filePath);

            String htmlTemplate = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);

            String htmlContent = htmlTemplate
            .replace("${query}", query)
            .replace("${answer}", (answer == null || answer.isEmpty())
                    ? "Sorry, we didn't understand <em>" + query + "</em>"
                    : answer.replace("\n", "<br>"));
            resp.getWriter().write(htmlContent);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        } catch (FileSystemNotFoundException e) {
            String currentDir = Paths.get("").toAbsolutePath().toString();
            String filePath = Paths.get(currentDir, "src", "main", "resources", 
                            templatePath).toString();
            System.out.println("filepath: " + filePath);

            String htmlTemplate = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);

            String htmlContent = htmlTemplate
            .replace("${query}", query)
            .replace("${answer}", (answer == null || answer.isEmpty())
                    ? "Sorry, we didn't understand <em>" + query + "</em>"
                    : answer.replace("\n", "<br>"));
            resp.getWriter().write(htmlContent);              
        }
    }
}
