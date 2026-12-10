
package com.taskmanage.utils;

import java.util.logging.Logger;

public class LoggerUtil {

    public static Logger getLogger(Class<?> className) {
        return Logger.getLogger(className.getName());
    }
}
