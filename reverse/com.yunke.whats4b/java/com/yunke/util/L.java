package com.yunke.util;
public class L {
    private static String className = "";
    private static boolean isDebug = False;
    private static int lineNumber;
    private static String methodName;

    static L()
    {
        return;
    }

    private L()
    {
        return;
    }

    private static String createLog(String p3)
    {
        StringBuffer v0_1 = new StringBuffer();
        v0_1.append(com.yunke.util.L.methodName);
        v0_1.append("(").append(com.yunke.util.L.className).append(":").append(com.yunke.util.L.lineNumber).append(")");
        v0_1.append(p3);
        return v0_1.toString();
    }

    public static void d(String p1)
    {
        if (com.yunke.util.L.isDebuggable()) {
            com.yunke.util.L.getMethodNames(new Throwable().getStackTrace());
            android.util.Log.d(com.yunke.util.L.className, com.yunke.util.L.createLog(p1));
            return;
        } else {
            return;
        }
    }

    public static void e(String p1)
    {
        if (com.yunke.util.L.isDebuggable()) {
            com.yunke.util.L.getMethodNames(new Throwable().getStackTrace());
            android.util.Log.e(com.yunke.util.L.className, com.yunke.util.L.createLog(p1));
            return;
        } else {
            return;
        }
    }

    private static void getMethodNames(StackTraceElement[] p2)
    {
        com.yunke.util.L.className = p2[1].getFileName();
        com.yunke.util.L.methodName = p2[1].getMethodName();
        com.yunke.util.L.lineNumber = p2[1].getLineNumber();
        return;
    }

    public static void i(String p1)
    {
        if (com.yunke.util.L.isDebuggable()) {
            com.yunke.util.L.getMethodNames(new Throwable().getStackTrace());
            android.util.Log.i(com.yunke.util.L.className, com.yunke.util.L.createLog(p1));
            return;
        } else {
            return;
        }
    }

    private static boolean isDebuggable()
    {
        return com.yunke.util.L.isDebug;
    }

    public static void setDebug(boolean p0)
    {
        com.yunke.util.L.isDebug = p0;
        return;
    }

    public static void v(String p1)
    {
        if (com.yunke.util.L.isDebuggable()) {
            com.yunke.util.L.getMethodNames(new Throwable().getStackTrace());
            android.util.Log.v(com.yunke.util.L.className, com.yunke.util.L.createLog(p1));
            return;
        } else {
            return;
        }
    }

    public static void w(String p1)
    {
        if (com.yunke.util.L.isDebuggable()) {
            com.yunke.util.L.getMethodNames(new Throwable().getStackTrace());
            android.util.Log.w(com.yunke.util.L.className, com.yunke.util.L.createLog(p1));
            return;
        } else {
            return;
        }
    }

    public static void wtf(String p1)
    {
        if (com.yunke.util.L.isDebuggable()) {
            com.yunke.util.L.getMethodNames(new Throwable().getStackTrace());
            android.util.Log.wtf(com.yunke.util.L.className, com.yunke.util.L.createLog(p1));
            return;
        } else {
            return;
        }
    }
}
