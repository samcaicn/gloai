package com.yunke.helper.util;
public class d {
    public static boolean a;
    private static final com.yunke.helper.util.d b;

    static d()
    {
        com.yunke.helper.util.d.b = new com.yunke.helper.util.d();
        return;
    }

    private d()
    {
        return;
    }

    public static String a(android.content.Context p6)
    {
        java.io.ByteArrayOutputStream v0_0 = 0;
        com.yunke.helper.util.d.a = 0;
        int v1_2 = com.yunke.helper.util.d.d(p6).replace(".", "");
        try {
            int v2_1 = p6.getResources().getAssets().list("");
        } catch (java.io.IOException) {
            return 0;
        }
        while (v0_0 < v2_1.length) {
            String v4 = v2_1[v0_0];
            if ((!v4.startsWith("tiktok")) || (!v4.contains(v1_2))) {
                v0_0++;
            } else {
                String v6_3 = p6.getResources().getAssets().open(v4);
                java.io.ByteArrayOutputStream v0_2 = new java.io.ByteArrayOutputStream();
                while(true) {
                    int v1_1 = v6_3.read();
                    if (v1_1 == -1) {
                        break;
                    }
                    v0_2.write(v1_1);
                }
                v6_3.close();
                return v0_2.toString();
            }
        }
        return 0;
    }

    private static android.content.pm.PackageInfo b(android.content.Context p2)
    {
        try {
            return p2.getPackageManager().getPackageInfo("com.ss.android.ugc.aweme", 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public static int c(android.content.Context p0)
    {
        int v0_1 = com.yunke.helper.util.d.b(p0);
        if (v0_1 != 0) {
            return v0_1.versionCode;
        } else {
            return 0;
        }
    }

    public static String d(android.content.Context p0)
    {
        String v0_1 = com.yunke.helper.util.d.b(p0);
        if (v0_1 != null) {
            return v0_1.versionName;
        } else {
            return "";
        }
    }

    public static boolean e()
    {
        int v0_2 = com.yunke.helper.a0.n().p().a().getPackageManager().getInstalledPackages(128).iterator();
        while (v0_2.hasNext()) {
            if ("com.ss.android.ugc.aweme".equals(((android.content.pm.PackageInfo) v0_2.next()).packageName)) {
                return 1;
            }
        }
        return 0;
    }

    public static com.yunke.helper.util.d f()
    {
        return com.yunke.helper.util.d.b;
    }

    public static boolean g(android.content.Context p5)
    {
        int v5_2 = com.yunke.helper.util.d.a(p5);
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            try {
                String v1_3 = new org.json.JSONObject(v5_2);
                int v5_5 = v1_3.keys();
            } catch (int v5_3) {
                v5_3.toString();
                throw new IllegalArgumentException("tiktok ids json解析失败", v5_3);
            }
            while (v5_5.hasNext()) {
                reflect.Field v2_2 = ((String) v5_5.next());
                String v3_1 = new StringBuilder();
                v3_1.append("com.ss.android.ugc.aweme:id/");
                v3_1.append(v1_3.get(v2_2));
                com.yunke.helper.util.e.getDeclaredField(v2_2).set(com.yunke.helper.util.e, v3_1.toString());
            }
            com.yunke.helper.util.d.a = 1;
            return 1;
        } else {
            return 0;
        }
    }
}
