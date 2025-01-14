package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class IndexPage implements Page {

    private final String templatePath = "index.html";

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");

        String currentDir = Paths.get("").toAbsolutePath().toString();
        String filePath = Paths.get(currentDir, "src", "main", "java", 
                          this.getClass().getPackage().getName().replace(".", "/"),
                          "templates", templatePath).toString();

        String htmlTemplate = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);

        resp.getWriter().write(htmlTemplate);
    }
}
