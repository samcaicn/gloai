package com.yunke.dispatcher.api;
public class AssistLog {
    private static volatile com.yunke.dispatcher.api.AssistLog$LogCallback logCallback;

    public AssistLog()
    {
        return;
    }

    public static void info(String p1, String p2)
    {
        try {
            if (com.yunke.dispatcher.api.AssistLog.logCallback != null) {
                com.yunke.dispatcher.api.AssistLog.logCallback.info(p1, p2);
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void setLogCallback(com.yunke.dispatcher.api.AssistLog$LogCallback p0)
    {
        com.yunke.dispatcher.api.AssistLog.logCallback = p0;
        return;
    }
}
