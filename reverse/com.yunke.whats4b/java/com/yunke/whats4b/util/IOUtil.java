package com.yunke.whats4b.util;
public class IOUtil {

    public IOUtil()
    {
        return;
    }

    public static varargs void close(java.io.Closeable[] p3)
    {
        if (p3 != null) {
            int v0 = p3.length;
            int v1 = 0;
            while (v1 < v0) {
                java.io.Closeable v2 = p3[v1];
                if (v2 != null) {
                    v2.close();
                }
                v1++;
            }
        }
        return;
    }

    public static varargs void closeQuietly(java.io.Closeable[] p2)
    {
        try {
            com.yunke.whats4b.util.IOUtil.close(p2);
        } catch (Exception v2_1) {
            com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("closeQuietly caught > ").append(v2_1.toString()).toString(), v2_1);
        }
        return;
    }
}
