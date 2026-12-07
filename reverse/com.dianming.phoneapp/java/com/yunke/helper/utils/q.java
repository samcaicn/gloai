package com.yunke.helper.utils;
public class q {
    private static final String a = "q";
    private static reflect.Method b;
    private static com.yunke.helper.utils.q c;

    static q()
    {
        return;
    }

    private q()
    {
        com.yunke.helper.utils.q.b = this.d(this.b("android.os.SystemProperties"));
        return;
    }

    private Class b(String p2)
    {
        try {
            int v2_1 = Class.forName(p2);
            return v2_1;
        } catch (ClassLoader v0_0) {
            v0_0.getMessage();
            try {
                return ClassLoader.getSystemClassLoader().loadClass(v2_1);
            } catch (int v2_2) {
                v2_2.getMessage();
                return 0;
            }
        }
    }

    public static com.yunke.helper.utils.q c()
    {
        if (com.yunke.helper.utils.q.c == null) {
            if (com.yunke.helper.utils.q.c == null) {
                com.yunke.helper.utils.q.c = new com.yunke.helper.utils.q();
            }
        }
        return com.yunke.helper.utils.q.c;
    }

    private reflect.Method d(Class p4)
    {
        if (p4 != null) {
            try {
                return p4.getMethod("get", new Class[] {String}));
            } catch (Exception v4_2) {
                v4_2.getMessage();
            }
        }
        return 0;
    }

    public final String a(String p4)
    {
        if (p4 != null) {
            try {
                reflect.Method v1 = com.yunke.helper.utils.q.b;
                String v2_0 = 0;
            } catch (Exception) {
                return "";
            }
            if (v1 != null) {
                v2_0 = v1.invoke(0, new Object[] {p4}));
            }
            String v2_1 = ((String) v2_0);
            if (v2_1 == null) {
                return "";
            } else {
                return v2_1.trim();
            }
        } else {
            return "";
        }
    }
}
