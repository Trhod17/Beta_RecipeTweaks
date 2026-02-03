package net.recipetweaks;

import java.util.logging.Logger;

public class Log {
    private static final Logger logger = Logger.getLogger("[RecipeTweaks]");


    public static void info(String msg) {
        logger.info(msg);
    }

    public static void warn(String msg) {
        logger.warning(msg);
    }
}
