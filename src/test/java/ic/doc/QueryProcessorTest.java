package ic.doc;

import org.junit.Test;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;

public class QueryProcessorTest {

    QueryProcessor queryProcessor = new QueryProcessor();

    @Test
    public void returnsEmptyStringIfCannotProcessQuery() throws Exception {
        assertThat(queryProcessor.process("test"), is(""));
    }

    @Test
    public void knowsAboutShakespeare() throws Exception {
        assertThat(queryProcessor.process("Shakespeare"), containsString("playxwright"));
    }

    @Test
    public void knowsAboutAsimov() throws Exception {
        assertThat(queryProcessor.process("Asimov"), containsString("science fiction"));
    }

    @Test
    public void knowsAboutNewton() throws Exception {
        assertThat(queryProcessor.process("Newton"), containsString("mathematician"));
    }

    @Test
    public void knowsAboutEinstein() throws Exception {
        assertThat(queryProcessor.process("Einstein"), containsString("theory of relativity"));
    }

    @Test
    public void knowsAboutDarwin() throws Exception {
        assertThat(queryProcessor.process("Darwin"), containsString("evolution"));
    }

    @Test
    public void isNotCaseSensitive() throws Exception {
        assertThat(queryProcessor.process("sHakESpeAre"), containsString("playwright"));
    }

    @Test
    public void doesNotMatchPartialKeywords() throws Exception {
        assertThat(queryProcessor.process("shakes"), is(""));
    }
}
