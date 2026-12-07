package com.yunke.common.utils;
public class d0 {
    public static final String a = "com.yunke.enterprisep";
    public static boolean b = False;
    public static android.content.SharedPreferences c;
    public static android.content.SharedPreferences d;
    public static com.tencent.mmkv.MMKV e;
    public static com.tencent.mmkv.MMKV f;

    static d0()
    {
        return;
    }

    public d0()
    {
        return;
    }

    public static synthetic boolean a(java.io.File p4)
    {
        if (p4.length() <= 209715200) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void b(android.content.Context p4)
    {
        if (com.yunke.common.utils.d0.c == null) {
            com.yunke.common.utils.d0.c = p4.getSharedPreferences("yunke_helper", 0);
        }
        if (com.yunke.common.utils.d0.e == null) {
            com.yunke.common.utils.d0.e = com.tencent.mmkv.MMKV.mmkvWithID("yunke_helper", 2);
        }
        com.yunke.common.utils.d0.e.importFromSharedPreferences(com.yunke.common.utils.d0.c);
        com.yunke.common.utils.d0.c.edit().clear().apply();
        if (com.yunke.common.utils.d0.d == null) {
            com.yunke.common.utils.d0.d = p4.getSharedPreferences("saveDates", 0);
        }
        if (com.yunke.common.utils.d0.f == null) {
            com.yunke.common.utils.d0.f = com.tencent.mmkv.MMKV.mmkvWithID("saveDates", 2);
        }
        com.yunke.common.utils.d0.f.importFromSharedPreferences(com.yunke.common.utils.d0.d);
        com.yunke.common.utils.d0.d.edit().clear().apply();
        return;
    }

    public static void c(boolean p7)
    {
        if ((p7 != null) || (com.yunke.common.utils.b0.b("key_privacy_agreement", 0))) {
            com.elvishew.xlog.b v7_3 = new com.elvishew.xlog.b$a().E(-2147483648).N("wxz").t();
            com.elvishew.xlog.printer.a v2_2 = new com.elvishew.xlog.printer.a(1);
            com.elvishew.xlog.printer.c[] v4_1 = new StringBuilder();
            v4_1.append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
            String v5_2 = java.io.File.separator;
            v4_1.append(v5_2);
            v4_1.append("Android");
            v4_1.append(v5_2);
            v4_1.append("yunke");
            v4_1.append(v5_2);
            v4_1.append("com.yunke.info");
            v4_1.append(v5_2);
            v4_1.append("yunke_helper_execute");
            v4_1.append(v5_2);
            com.elvishew.xlog.printer.file.a v3_7 = new com.elvishew.xlog.printer.file.a$a(v4_1.toString()).a(new com.yunke.common.utils.c0()).d(new com.yunke.common.utils.d0$a()).a(new com.yunke.util.k(52428800)).c(new l0.b(1073741824)).g(new com.elvishew.xlog.flattener.a()).b();
            com.yunke.util.LogUtils.a.c("-----XLog.init---");
            com.elvishew.xlog.printer.c[] v4_15 = new com.elvishew.xlog.printer.c[2];
            v4_15[0] = v3_7;
            v4_15[1] = v2_2;
            com.elvishew.xlog.g.H(v7_3, v4_15);
            return;
        } else {
            return;
        }
    }
}
