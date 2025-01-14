package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class IndexPage implements Page {

    private final String templatePath = "index.html";

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");

        try {
            String filePath = Paths.get(
                getClass().getClassLoader().getResource(templatePath).toURI()
            ).toString();

            System.out.println("filepath: " + filePath);

            String htmlTemplate = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);

            resp.getWriter().write(htmlTemplate);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        } catch (FileSystemNotFoundException e) {
            String currentDir = Paths.get("").toAbsolutePath().toString();
            String filePath = Paths.get(currentDir, "src", "main", "resources", 
                            templatePath).toString();
            System.out.println("filepath: " + filePath);

            String htmlTemplate = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);

            resp.getWriter().write(htmlTemplate);                
        }
    }
}
