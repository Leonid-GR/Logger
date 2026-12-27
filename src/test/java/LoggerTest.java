import org.example.Logger;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class LoggerTest {

    @Test
    public void testSingleton() {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        assertSame(logger1, logger2);
    }
    @Test
    public void testMultipleInstances() {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        Logger logger3 = Logger.getInstance();

        assertSame(logger1, logger2);
        assertSame(logger2, logger3);
    }
    @Test
    public void testInstanceNotNull() {
        Logger logger = Logger.getInstance();

        assertNotNull(logger);
    }
    @Test
    public void testLogMessage() {
        Logger logger = Logger.getInstance();

        assertDoesNotThrow(() ->
                logger.log("Тестове повідомлення"));
    }
    @Test
    public void testMultipleMessages() {
        Logger logger = Logger.getInstance();

        assertDoesNotThrow(() -> {
            logger.log("Перше повідомлення");
            logger.log("Друге повідомлення");
            logger.log("Третє повідомлення");
        });
    }
    @Test
    public void testLogOutput() {
        Logger logger = Logger.getInstance();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            logger.log("Перевірка логування");

            assertTrue(output.toString()
                    .contains("Перевірка логування"));
        } finally {
            System.setOut(original);
        }
    }
    @Test
    public void testSharedLogHistory() {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Повідомлення 1");
        logger2.log("Повідомлення 2");

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        PrintStream original = System.out;
        System.setOut(new PrintStream(output));

        try {
            logger2.showLogs();

            String result = output.toString();

            assertTrue(result.contains("Повідомлення 1"));
            assertTrue(result.contains("Повідомлення 2"));
        } finally {
            System.setOut(original);
        }
    }
}
