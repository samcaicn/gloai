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
                StringBuilder v4_1 = new StringBuilder("getInt columnName: ");
                v4_1.append(p6);
                v4_1.append(" index: ");
                v4_1.append(v3);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", v4_1.toString());
            } catch (int v5_2) {
                String v6_3 = new StringBuilder("getInt err: ");
                v6_3.append(v5_2);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", v6_3.toString(), v5_2);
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
                StringBuilder v5_1 = new StringBuilder("getLong columnName: ");
                v5_1.append(p7);
                v5_1.append(" index: ");
                v5_1.append(v4);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", v5_1.toString());
            } catch (long v6_2) {
                String v7_3 = new StringBuilder("getInt err: ");
                v7_3.append(v6_2);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", v7_3.toString(), v6_2);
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
                StringBuilder v4_1 = new StringBuilder("getString columnName: ");
                v4_1.append(p6);
                v4_1.append(" index: ");
                v4_1.append(v3);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", v4_1.toString());
            } catch (String v5_2) {
                String v6_3 = new StringBuilder("getInt err: ");
                v6_3.append(v5_2);
                com.elvishew.xlog.XLog$Log.e("CursorUtils", v6_3.toString(), v5_2);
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
