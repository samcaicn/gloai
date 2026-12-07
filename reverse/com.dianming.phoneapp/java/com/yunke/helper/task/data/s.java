package com.yunke.helper.task.data;
public class s {
    private static String a;

    public s()
    {
        return;
    }

    public static String a(String p6)
    {
        String v1_0 = "";
        if (!android.text.TextUtils.isEmpty(p6)) {
            if ((!p6.contains("{备注}")) && (!p6.contains("{特殊备注}"))) {
                return p6;
            } else {
                String v2_1 = com.yunke.helper.task.data.s.a;
                if (!android.text.TextUtils.isEmpty(v2_1)) {
                    if ((v2_1.contains("@")) && (!v2_1.endsWith("@"))) {
                        v1_0 = v2_1.substring((v2_1.lastIndexOf("@") + 1));
                    }
                    return p6.replace("{备注}", v2_1).replace("{特殊备注}", v1_0);
                }
            }
        }
        return "";
    }

    public static String b()
    {
        return com.yunke.helper.task.data.s.a;
    }

    public static void c()
    {
        com.yunke.helper.task.data.s.a = "";
        return;
    }

    public static void d(String p0)
    {
        com.yunke.helper.task.data.s.a = p0;
        return;
    }
}
