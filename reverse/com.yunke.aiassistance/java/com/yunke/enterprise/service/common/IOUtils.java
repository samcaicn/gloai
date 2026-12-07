package com.yunke.enterprise.service.common;
public class IOUtils {

    public IOUtils()
    {
        return;
    }

    public static void closeQuietly(android.database.Cursor p1)
    {
        try {
            if ((p1 != null) && (!p1.isClosed())) {
                p1.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void closeQuietly(android.database.sqlite.SQLiteDatabase p1)
    {
        try {
            if ((p1 != null) && (p1.isOpen())) {
                p1.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void closeQuietly(java.io.Closeable p0)
    {
        try {
            if (p0 != null) {
                p0.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void closeQuietly(java.io.InputStream p0)
    {
        try {
            if (p0 != null) {
                p0.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    public static void closeQuietly(java.io.OutputStream p0)
    {
        try {
            if (p0 != null) {
                p0.close();
            }
        } catch (Throwable) {
        }
        return;
    }
}
