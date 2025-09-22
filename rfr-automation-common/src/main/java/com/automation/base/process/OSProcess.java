package com.automation.base.process;

import com.automation.base.os.OSType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.Scanner;

public class OSProcess {
    private static final Logger log = LoggerFactory.getLogger(OSProcess.class);


    public OSProcess() {
    }


    public static void executeCommand(final OSType osType, final String... commands) {
        for(String command : commands) {
            switch (osType) {
                case MAC_OS:
                    executeCommandInMac(command);
                    break;
                default:
                    log.info("Disable OS proxy settings not required");
            }
        }


    }


    public static String executeCommandWithOutput(final OSType osType, final String... commands) throws IOException {
        String output = null;


        for(String command : commands) {
            switch (osType) {
                case MAC_OS:
                    output = executeCommandInMacWithOutput(command);
                    break;
                default:
                    log.info("Disable OS proxy settings not required");
            }
        }


        return output;
    }


    private static void executeCommandInMac(String command) {
        try {
            Runtime.getRuntime().exec(command);
        } catch (Exception ex) {
            log.warn("Error to execute command: ", ex.getMessage());
        }


    }


    private static String executeCommandInMacWithOutput(String command) throws IOException {
        Scanner s = (new Scanner(Runtime.getRuntime().exec(command).getInputStream())).useDelimiter("\\A");
        return s.hasNext() ? s.next() : "";
    }
}




