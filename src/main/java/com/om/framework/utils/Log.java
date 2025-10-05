package com.om.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

public class Log {
    private static final Logger Log = LogManager.getLogger(Log.class);
    
    public static void startTestCase(String testCaseName) {
        ThreadContext.put("testcase", testCaseName);
        Log.info("=====================================");
        Log.info("Test Case: " + testCaseName + " - STARTED");
        Log.info("=====================================");
    }
    
    public static void endTestCase(String testCaseName) {
        Log.info("=====================================");
        Log.info("Test Case: " + testCaseName + " - ENDED");
        Log.info("=====================================");
        ThreadContext.remove("testcase");
    }
    
    public static void info(String message) {
        Log.info(message);
    }
    
    public static void warn(String message) {
        Log.warn(message);
    }
    
    public static void error(String message) {
        Log.error(message);
    }
    
    public static void fatal(String message) {
        Log.fatal(message);
    }
    
    public static void debug(String message) {
        Log.debug(message);
    }
    
    public static void trace(String message) {
        Log.trace(message);
    }
}