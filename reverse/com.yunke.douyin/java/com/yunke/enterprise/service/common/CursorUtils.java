package com.yunke.enterprise.service.common;
public class CursorUtils {
    private static final String TAG = "CursorUtils";

    public CursorUtils()
    {
        return;
    }

    public static int getInt(android.database.Cursor p5, String p6)
    {
        if (p5 != 0) {
            try {
                int v3 = p5.getColumnIndex(p6);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", new StringBuilder("getInt columnName: ").append(p6).append(" index: ").append(v3).toString());
            } catch (int v5_2) {
                com.elvishew.xlog.XLog$Log.e("CursorUtils", new StringBuilder("getInt err: ").append(v5_2).toString(), v5_2);
                return -1;
            }
            if (v3 >= 0) {
                return p5.getInt(v3);
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public static long getLong(android.database.Cursor p6, String p7)
    {
        if (p6 != 0) {
            try {
                int v4 = p6.getColumnIndex(p7);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", new StringBuilder("getLong columnName: ").append(p7).append(" index: ").append(v4).toString());
            } catch (long v6_2) {
                com.elvishew.xlog.XLog$Log.e("CursorUtils", new StringBuilder("getInt err: ").append(v6_2).toString(), v6_2);
                return -1;
            }
            if (v4 >= 0) {
                return p6.getLong(v4);
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    public static String getString(android.database.Cursor p5, String p6)
    {
        if (p5 != null) {
            try {
                int v3 = p5.getColumnIndex(p6);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", new StringBuilder("getString columnName: ").append(p6).append(" index: ").append(v3).toString());
            } catch (String v5_2) {
                com.elvishew.xlog.XLog$Log.e("CursorUtils", new StringBuilder("getInt err: ").append(v5_2).toString(), v5_2);
                return "";
            }
            if (v3 >= 0) {
                return p5.getString(v3);
            } else {
                return "";
            }
        } else {
            return "";
        }
    }
}
