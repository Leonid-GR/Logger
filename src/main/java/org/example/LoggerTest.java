package org.example;

import org.junit.jupiter.api.Test;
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
}
