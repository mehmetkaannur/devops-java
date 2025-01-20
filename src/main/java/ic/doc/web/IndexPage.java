package ic.doc.web;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class IndexPage implements Page {

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        String htmlTemplate = "<!DOCTYPE html>" +
        "<html lang=\"en\">" +
        "<head>" +
            "<meta charset=\"UTF-8\">" +
            "<title>Welcome</title>" +
        "</head>" +
        "<body>" +
            "<h1>Welcome Jason!!!!</h1>" +
            "<form action=\"/\" method=\"GET\">" +
                "<label for=\"query\">Enter your query in the box below:</label><br>" +
                "<input type=\"text\" id=\"query\" name=\"q\" required><br><br>" +
        
                "<label for=\"format\">Choose output format:</label><br>" +
                    "<input type=\"radio\" id=\"html\" name=\"format\" value=\"html\" checked>" +
                    "<label for=\"html\">HTML</label><br>" +
                    
                    "<input type=\"radio\" id=\"markdown\" name=\"format\" value=\"markdown\">" +
                    "<label for=\"markdown\">Markdown</label><br>" +

                    "<input type=\"radio\" id=\"pdf\" name=\"format\" value=\"pdf\">" +
                    "<label for=\"pdf\">PDF</label><br><br>" +
        
                "<button type=\"submit\">Submit</button>" +
            "</form>" +
        "</body>" +
        "</html>";

        resp.getWriter().write(htmlTemplate);
    }
}
