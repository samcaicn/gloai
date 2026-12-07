package com.yunke.taskmanager.other;
public class ExceptionUtils {
    static String TAG = "ExceptionUtils";
    private static com.yunke.taskmanager.iface.IException exceptionHandler;

    static ExceptionUtils()
    {
        return;
    }

    public ExceptionUtils()
    {
        return;
    }

    public static void printStackTrace(Throwable p4)
    {
        boolean v0_0 = com.yunke.taskmanager.other.ExceptionUtils.exceptionHandler;
        if (!v0_0) {
            if ((p4 != null) && (p4.getMessage() != null)) {
                Object[] v1_1 = new Object[1];
                v1_1[0] = p4.getMessage();
                com.yunke.taskmanager.other.TMLog.d(com.yunke.taskmanager.other.ExceptionUtils.TAG, v1_1);
            }
            if ((p4 != null) && (com.yunke.taskmanager.other.TMLog.isDebug())) {
                p4.printStackTrace();
            }
            return;
        } else {
            v0_0.printStackTrace(p4);
            return;
        }
    }

    public static void setExceptionHandler(com.yunke.taskmanager.iface.IException p0)
    {
        com.yunke.taskmanager.other.ExceptionUtils.exceptionHandler = p0;
        return;
    }
}
