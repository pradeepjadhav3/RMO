package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtils {

    // Initializing Log4j2 Logger
    private static final Logger logger = LogManager.getLogger(LoggerUtils.class);

    // Info level logs
    public static void info(String message) {
        logger.info(message);
    }

    // Warning level logs
    public static void warn(String message) {
        logger.warn(message);
    }

    // Error level logs
    public static void error(String message) {
        logger.error(message);
    }

    // Debug level logs (optional)
    public static void debug(String message) {
        logger.debug(message);
    }

    // Fatal logs (optional)
    public static void fatal(String message) {
        logger.fatal(message);
    }
}
