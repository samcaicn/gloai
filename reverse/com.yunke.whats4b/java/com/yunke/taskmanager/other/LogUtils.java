package com.yunke.taskmanager.other;
public class LogUtils {

    public LogUtils()
    {
        return;
    }

    public static String getTMCallInfo(String p10, String p11)
    {
        StackTraceElement[] v0_2 = new Throwable().getStackTrace();
        if (v0_2 == null) {
            return "";
        } else {
            StringBuilder v1_1 = new StringBuilder();
            StackTraceElement v2 = 0;
            int v3 = v0_2.length;
            int v5 = 0;
            while (v5 < v3) {
                StringBuilder v7_0 = v0_2[v5];
                if (!String.valueOf(v7_0).contains(p11)) {
                    if ((!String.valueOf(v7_0).startsWith("android.")) && ((!String.valueOf(v7_0).startsWith("java.")) && (!String.valueOf(v7_0).startsWith("com.android.")))) {
                        v1_1.append(v7_0).append(10);
                    }
                } else {
                    v2 = v7_0;
                }
                v5++;
            }
            v1_1.insert(0, 10);
            v1_1.insert(0, v2);
            v1_1.insert(0, " ");
            v1_1.insert(0, p10);
            return v1_1.toString();
        }
    }
}
