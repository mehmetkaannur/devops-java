package ic.doc;
import java.util.Map;
import java.util.HashMap;

public class QueryProcessor {

    private final Map<String, String> queryResponses;

    public QueryProcessor() {
        queryResponses = new HashMap<>();

        queryResponses.put("shakespeare", "William Shakespeare (26 April 1564 - 23 April 1616) was an\n" +
                "English poet, playwright, and actor, widely regarded as the greatest\n" +
                "writer in the English language and the world's pre-eminent dramatist. \n");

        queryResponses.put("asimov", "Isaac Asimov (2 January 1920 - 6 April 1992) was an\n" +
                "American writer and professor of Biochemistry, famous for\n" +
                "his works of hard science fiction and popular science. \n");

        queryResponses.put("newton", "Sir Isaac Newton (25 December 1642 - 20 March 1727) was an\n" +
                "English mathematician, physicist, astronomer, and author, widely recognized\n" +
                "as one of the greatest mathematicians and most influential scientists of all time. \n");

        queryResponses.put("einstein", "Albert Einstein (14 March 1879 - 18 April 1955) was a\n" +
                "German-born theoretical physicist, widely acknowledged to be one of the greatest\n" +
                "physicists of all time, known for developing the theory of relativity. \n");

        queryResponses.put("darwin", "Charles Darwin (12 February 1809 - 19 April 1882) was an\n" +
                "English naturalist, geologist and biologist, best known for his contributions\n" +
                "to the science of evolution. \n");
    }

    public String process(String query) {
        StringBuilder results = new StringBuilder();

        for (Map.Entry<String, String> entry : queryResponses.entrySet()) {
            if (query.toLowerCase().contains(entry.getKey())) {
                results.append(entry.getValue());
                results.append(System.lineSeparator());
                return results.toString();
            }
        }
        
        return results.toString();
    }
}
