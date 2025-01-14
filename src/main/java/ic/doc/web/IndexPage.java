package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class IndexPage implements Page {

    private final String templatePath = "templates/index.html";

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");

        String htmlTemplate = new String(Files.readAllBytes(Paths.get(templatePath)));

        resp.getWriter().write(htmlTemplate);
    }
}
