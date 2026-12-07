package com.yunke.helper.util;
public class i {
    public static boolean a;
    private static final com.yunke.helper.util.i b;

    static i()
    {
        com.yunke.helper.util.i.b = new com.yunke.helper.util.i();
        return;
    }

    private i()
    {
        return;
    }

    public static boolean a(android.content.Context p1)
    {
        if (com.yunke.helper.util.i.h(p1) < 17946) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean b(android.content.Context p1)
    {
        if (com.yunke.helper.util.i.h(p1) < 16688) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean c(android.content.Context p3)
    {
        int v3_1 = com.yunke.helper.util.i.i(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            if (Integer.parseInt(v3_1.replace(".", "")) < 400) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean d(android.content.Context p3)
    {
        int v3_1 = com.yunke.helper.util.i.i(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            if (Integer.parseInt(v3_1.replace(".", "")) < 402) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean e(android.content.Context p3)
    {
        int v3_1 = com.yunke.helper.util.i.i(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            if (Integer.parseInt(v3_1.replace(".", "")) < 403) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static String f(android.content.Context p6)
    {
        java.io.ByteArrayOutputStream v0_0 = 0;
        com.yunke.helper.util.i.a = 0;
        int v1_1 = com.yunke.helper.util.i.i(p6);
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            com.yunke.common.utils.b0.s("key_wework_version", v1_1);
        }
        int v1_0 = v1_1.replace(".", "");
        try {
            int v2_2 = p6.getResources().getAssets().list("");
        } catch (java.io.IOException) {
            return 0;
        }
        while (v0_0 < v2_2.length) {
            String v4 = v2_2[v0_0];
            if ((!v4.startsWith("wework")) || (!v4.contains(v1_0))) {
                v0_0++;
            } else {
                String v6_3 = p6.getResources().getAssets().open(v4);
                java.io.ByteArrayOutputStream v0_2 = new java.io.ByteArrayOutputStream();
                while(true) {
                    int v1_2 = v6_3.read();
                    if (v1_2 == -1) {
                        break;
                    }
                    v0_2.write(v1_2);
                }
                v6_3.close();
                return v0_2.toString();
            }
        }
        return 0;
    }

    private static android.content.pm.PackageInfo g(android.content.Context p2)
    {
        try {
            return p2.getPackageManager().getPackageInfo("com.tencent.wework", 0);
        } catch (Exception) {
            return 0;
        }
    }

    public static int h(android.content.Context p0)
    {
        int v0_1 = com.yunke.helper.util.i.g(p0);
        if (v0_1 != 0) {
            return v0_1.versionCode;
        } else {
            return 0;
        }
    }

    public static String i(android.content.Context p1)
    {
        String v1_1 = com.yunke.helper.util.i.g(p1);
        if (v1_1 != null) {
            return v1_1.versionName;
        } else {
            com.yunke.helper.action.WechatCurrentActivity.j().i = 0;
            return "";
        }
    }

    public static boolean j()
    {
        int v0_2 = com.yunke.helper.a0.n().p().a().getPackageManager().getInstalledPackages(128).iterator();
        while (v0_2.hasNext()) {
            if ("com.tencent.wework".equals(((android.content.pm.PackageInfo) v0_2.next()).packageName)) {
                return 1;
            }
        }
        if (com.yunke.helper.util.i.g(com.yunke.helper.a0.n().p().a()) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static com.yunke.helper.util.i k()
    {
        return com.yunke.helper.util.i.b;
    }

    public static boolean l(android.content.Context p5)
    {
        int v5_2 = com.yunke.helper.util.i.f(p5);
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            try {
                String v1_3 = new org.json.JSONObject(v5_2);
                int v5_5 = v1_3.keys();
            } catch (int v5_3) {
                v5_3.toString();
                throw new IllegalArgumentException("wework ids json解析失败", v5_3);
            }
            while (v5_5.hasNext()) {
                reflect.Field v2_2 = ((String) v5_5.next());
                String v3_1 = new StringBuilder();
                v3_1.append("com.tencent.wework:id/");
                v3_1.append(v1_3.get(v2_2));
                com.yunke.helper.util.WeworkUI.getDeclaredField(v2_2).set(com.yunke.helper.util.WeworkUI, v3_1.toString());
            }
            com.yunke.helper.util.i.a = 1;
            return 1;
        } else {
            return 0;
        }
    }

    public static boolean m(android.content.Context p1)
    {
        return "4.0.0".equals(com.yunke.helper.util.i.i(p1));
    }

    public static boolean n(android.content.Context p3)
    {
        int v3_1 = com.yunke.helper.util.i.i(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            if (Integer.parseInt(v3_1.replace(".", "")) < 406) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }
}
