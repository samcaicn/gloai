package com.yunke.helper.util;
public class g {
    public static boolean a;
    public static java.util.Map b;
    private static final com.yunke.helper.util.g c;

    static g()
    {
        com.yunke.helper.util.g.b = new java.util.HashMap();
        com.yunke.helper.util.g.c = new com.yunke.helper.util.g();
        return;
    }

    private g()
    {
        return;
    }

    public static int A(int p4, int p5)
    {
        return (p4 + ((int) (Math.random() * ((double) ((p5 - p4) + 1)))));
    }

    public static String B(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            com.yunke.common.net.entity.WechatInitVersionEntity v0_5 = Integer.parseInt(p6);
            if ((v0_5 < 800) || (v0_5 > 8017)) {
                if ((v0_5 < 8018) || (v0_5 > 8023)) {
                    if ((v0_5 < 8024) || (v0_5 > 8040)) {
                        if ((v0_5 < 8041) || (v0_5 > 8043)) {
                            if (v0_5 >= 8044) {
                                if (v0_5 <= 8080) {
                                    com.yunke.common.utils.b0.s("key_wechat_high_version_file", "");
                                } else {
                                    com.yunke.util.j.c("wxz", "versionNumStr > 8042： ");
                                    com.yunke.common.net.entity.WechatInitVersionEntity v0_2 = com.yunke.common.utils.b0.h("key_wechat_high_version_file", "");
                                    if (!android.text.TextUtils.isEmpty(v0_2)) {
                                        com.yunke.common.net.entity.WechatInitVersionEntity v0_4 = ((com.yunke.common.net.entity.WechatInitVersionEntity) new com.google.gson.Gson().fromJson(v0_2, com.yunke.common.net.entity.WechatInitVersionEntity));
                                        if ((v0_4 != null) && ((v0_4.getWechatVersion().equals(p6)) && (v0_4.getInitType() > 0))) {
                                            v0_4.toString();
                                            com.yunke.util.j.c("wxz", "当前版本去执行过，已经有了结果");
                                            return "8044";
                                        }
                                    }
                                    com.yunke.common.net.entity.WechatInitVersionEntity v0_7 = new com.yunke.common.net.entity.WechatInitVersionEntity();
                                    v0_7.setInitType(0);
                                    v0_7.setWechatVersion(p6);
                                    v0_7.setHighVersion(1);
                                    com.yunke.common.utils.b0.s("key_wechat_high_version_file", new com.google.gson.Gson().toJson(v0_7));
                                    v0_7.toString();
                                    String v6_6 = new StringBuilder();
                                    v6_6.append("设置了当前内容:  ");
                                    v6_6.append(v0_7);
                                    com.yunke.util.j.c("wxz", v6_6.toString());
                                }
                                return "8044";
                            }
                        } else {
                            return "8041";
                        }
                    } else {
                        return "8024";
                    }
                } else {
                    return "8023";
                }
            } else {
                return "8017";
            }
        }
        return "";
    }

    public static int C(android.content.Context p0)
    {
        int v0_1 = com.yunke.helper.util.g.y(p0);
        if (v0_1 != 0) {
            return v0_1.versionCode;
        } else {
            return 0;
        }
    }

    public static String D(android.content.Context p0)
    {
        String v0_1 = com.yunke.helper.util.g.y(p0);
        if (v0_1 != null) {
            return v0_1.versionName;
        } else {
            return "-1";
        }
    }

    public static android.content.pm.PackageInfo E(android.content.Context p2)
    {
        try {
            return p2.getPackageManager().getPackageInfo("com.tencent.wework", 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    private static void F(String p3, java.io.InputStream p4)
    {
        java.util.Map v0_1 = new java.io.ByteArrayOutputStream();
        while(true) {
            String v1_2 = p4.read();
            if (v1_2 == -1) {
                break;
            }
            v0_1.write(v1_2);
        }
        p4.close();
        java.util.Map v0_2 = new org.json.JSONObject(v0_1.toString());
        String v4_2 = new StringBuilder();
        v4_2.append("com.tencent.mm:id/");
        v4_2.append(v0_2.get("WECHAT_MAIN_VIEWPAGER_ID"));
        com.yunke.helper.util.g.b.put(v4_2.toString(), p3);
        return;
    }

    public static boolean G(String p4)
    {
        if (!com.yunke.util.TaskAutoManager.a.k()) {
            if (com.yunke.helper.a0.n().p().a() != null) {
                android.content.Context v0_8 = com.yunke.helper.a0.n().p().a().getPackageManager().getInstalledPackages(128).iterator();
                while (v0_8.hasNext()) {
                    if (p4.equals(((android.content.pm.PackageInfo) v0_8.next()).packageName)) {
                        return 1;
                    }
                }
                if (com.yunke.helper.util.g.z(com.yunke.helper.a0.n().p().a(), p4) == null) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                com.yunke.util.j.c("hasInstallApp", "当前未初始化过，没有上下文对象，直接返回异常");
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static boolean H()
    {
        try {
            if (!com.yunke.util.TaskAutoManager.a.k()) {
                android.content.pm.PackageInfo v1_4 = com.yunke.helper.a0.n().p().a().getPackageManager().getInstalledPackages(128).iterator();
                while (v1_4.hasNext()) {
                    if ("com.tencent.wework".equals(((android.content.pm.PackageInfo) v1_4.next()).packageName)) {
                        return 1;
                    }
                }
                if (com.yunke.helper.util.g.E(com.yunke.helper.a0.n().p().a()) == null) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } catch (Exception) {
            return 0;
        }
    }

    public static boolean I()
    {
        try {
            if (!com.yunke.util.TaskAutoManager.a.k()) {
                android.content.pm.PackageInfo v1_4 = com.yunke.helper.a0.n().p().a().getPackageManager().getInstalledPackages(128).iterator();
                while (v1_4.hasNext()) {
                    if ("com.tencent.mm".equals(((android.content.pm.PackageInfo) v1_4.next()).packageName)) {
                        return 1;
                    }
                }
                if (com.yunke.helper.util.g.y(com.yunke.helper.a0.n().p().a()) == null) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } catch (Exception) {
            return 0;
        }
    }

    public static com.yunke.helper.util.g J()
    {
        return com.yunke.helper.util.g.c;
    }

    public static void K(android.content.Context p5)
    {
        com.yunke.util.j.c("wxz", "initByWechatVersionInApp:");
        String v0_8 = com.yunke.helper.util.g.D(p5).replace(".", "");
        boolean v1_1 = com.yunke.helper.util.g.B(v0_8);
        int v2_0 = com.yunke.common.utils.b0.h("key_wechat_id_config_file_name", "");
        if ((android.text.TextUtils.isEmpty(v2_0)) || ((!v2_0.contains(v1_1)) || (!com.yunke.helper.util.g.O(v0_8)))) {
            com.yunke.helper.util.g.U(p5);
            if ((com.yunke.helper.util.g.b.size() == 1) && (com.yunke.helper.util.g.O(v0_8))) {
                String v0_4 = com.yunke.helper.util.g.b.values().iterator();
                if (v0_4.hasNext()) {
                    com.yunke.common.utils.b0.s("key_wechat_id_config_file_name", ((String) v0_4.next()));
                    com.yunke.helper.util.g.L(p5);
                }
            }
            return;
        } else {
            com.yunke.helper.util.g.L(p5);
            return;
        }
    }

    public static boolean L(android.content.Context p7)
    {
        java.util.Iterator v3_5 = com.yunke.common.utils.b0.h("key_wechat_id_config_file_name", "");
        int v7_3;
        String v5_1 = new java.io.File(new java.io.File(p7.getCacheDir(), "wxconfig"), v3_5);
        if (!v5_1.exists()) {
            v7_3 = p7.getResources().getAssets().open(v3_5);
        } else {
            v7_3 = new java.io.FileInputStream(v5_1);
        }
        java.util.Iterator v3_1 = new java.io.ByteArrayOutputStream();
        while(true) {
            reflect.Field v4_1 = v7_3.read();
            if (v4_1 == -1) {
                break;
            }
            v3_1.write(v4_1);
        }
        v7_3.close();
        int v7_8 = ((org.json.JSONObject) new org.json.JSONObject(v3_1.toString()).get("ids"));
        java.util.Iterator v3_4 = v7_8.keys();
        while (v3_4.hasNext()) {
            reflect.Field v4_4 = ((String) v3_4.next());
            String v5_4 = new StringBuilder();
            v5_4.append("com.tencent.mm:id/");
            v5_4.append(v7_8.get(v4_4));
            com.yunke.helper.util.WechatUI.getDeclaredField(v4_4).set(com.yunke.helper.util.WechatUI, v5_4.toString());
        }
        com.yunke.helper.util.g.a = 1;
        return 1;
    }

    public static boolean M(android.content.Context p1)
    {
        return "8.0.11".equals(com.yunke.helper.util.g.D(p1));
    }

    public static boolean N(android.content.Context p2)
    {
        int v2_5 = com.yunke.helper.util.g.D(p2).replace(".", "");
        if ((Integer.parseInt(v2_5) < 8014) || (Integer.parseInt(v2_5) > 8040)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static boolean O(String p4)
    {
        com.yunke.common.net.entity.WechatInitVersionEntity v0_3 = com.yunke.common.utils.b0.h("key_wechat_high_version_file", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.common.net.entity.WechatInitVersionEntity v0_2 = ((com.yunke.common.net.entity.WechatInitVersionEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.WechatInitVersionEntity));
            if (v0_2 != null) {
                v0_2.toString();
                if ((v0_2.getWechatVersion().equals(p4)) && (v0_2.getInitType() != 1)) {
                    v0_2.toString();
                    return 0;
                }
            }
        }
        return 1;
    }

    public static boolean P()
    {
        if ((!com.yunke.common.net.PrivateDomainAddress.a.s()) || (com.yunke.util.InjectSdkHelper.l())) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void Q(android.content.Context p1)
    {
        com.yunke.helper.util.g.R(p1, 0);
        return;
    }

    public static void R(android.content.Context p1, int p2)
    {
        com.yunke.helper.util.g.S(p1);
        com.yunke.helper.a0.n().p().r0("微信", p2);
        return;
    }

    public static void S(android.content.Context p4)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent();
            android.content.ComponentName v1_1 = new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI");
            v0_1.setAction("android.intent.action.MAIN");
            v0_1.addCategory("android.intent.category.LAUNCHER");
            v0_1.addFlags(268435456);
            v0_1.setComponent(v1_1);
        } catch (Exception) {
            return;
        }
        if (p4 != null) {
            p4.startActivity(v0_1);
            return;
        } else {
            com.yunke.helper.a0.n().p().a().startActivity(v0_1);
            return;
        }
    }

    public static void T(android.content.Context p5)
    {
        android.content.pm.PackageManager v2_2 = new android.content.Intent();
        android.content.ComponentName v3_1 = new android.content.ComponentName("com.tencent.wework", "com.tencent.wework.launch.LaunchSplashActivity");
        v2_2.setAction("android.intent.action.MAIN");
        v2_2.addCategory("android.intent.category.LAUNCHER");
        v2_2.addFlags(268435456);
        v2_2.setComponent(v3_1);
        p5.startActivity(v2_2);
        return;
    }

    public static void U(android.content.Context p8)
    {
        com.yunke.util.j.c("wxz", "resetWechatIdConfig...");
        int v0_1 = 0;
        com.yunke.helper.util.g.a = 0;
        com.yunke.common.utils.b0.s("key_wechat_id_config_file_name", "");
        com.yunke.helper.util.g.b.clear();
        String v1_3 = com.yunke.helper.util.g.B(com.yunke.helper.util.g.D(p8).replace(".", ""));
        try {
            java.util.List v2_0 = p8.getResources().getAssets().list("");
        } catch (java.io.IOException) {
            v2_0 = 0;
        }
        if (v2_0 != null) {
            java.util.List v2_1 = java.util.Arrays.asList(v2_0);
            java.io.File v3_3 = v2_1.iterator();
            while (v3_3.hasNext()) {
                int v4_4 = ((String) v3_3.next());
                if (v4_4.contains(v1_3)) {
                    try {
                        com.yunke.helper.util.g.F(v4_4, p8.getResources().getAssets().open(v4_4));
                    } catch (int v4_5) {
                        v4_5.getMessage();
                    }
                }
            }
            java.io.File v3_5 = new java.io.File(p8.getCacheDir(), "wxconfig");
            if (v3_5.exists()) {
                String[] v8_3 = v3_5.list();
                if (v8_3 != null) {
                    int v4_2 = v8_3.length;
                    while (v0_1 < v4_2) {
                        String v5_0 = v8_3[v0_1];
                        try {
                            if (!v2_1.contains(v5_0)) {
                                if (v5_0.contains(v1_3)) {
                                    com.yunke.helper.util.g.F(v5_0, new java.io.FileInputStream(new java.io.File(v3_5, v5_0)));
                                }
                            } else {
                                new java.io.File(v3_5, v5_0).delete();
                            }
                            v0_1++;
                        } catch (Exception) {
                        }
                    }
                }
            }
        }
        return;
    }

    public static boolean a(android.content.Context p1)
    {
        return "8.0.10".equals(com.yunke.helper.util.g.D(p1));
    }

    public static boolean b(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8011) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean c(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8014) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean d(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8015) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean e(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8016) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean f(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8018) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean g(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8020) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean h(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8022) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean i(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8023) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean j(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8024) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean k(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8025) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean l(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8030) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean m(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8035) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean n(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8037) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean o(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8041) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean p(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8044) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean q(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8045) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean r(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8049) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean s(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 8056) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean t(android.content.Context p1)
    {
        if (com.yunke.helper.util.g.C(p1) < 1880) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean u(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 806) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean v(android.content.Context p2)
    {
        if (Integer.parseInt(com.yunke.helper.util.g.D(p2).replace(".", "")) < 807) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean w(android.content.Context p1)
    {
        return "8.0.9".equals(com.yunke.helper.util.g.D(p1));
    }

    public static String x(String p3, String p4)
    {
        String v3_6 = p3.substring(p3.indexOf("<msg>"));
        org.xmlpull.v1.XmlPullParser v0_3 = org.xmlpull.v1.XmlPullParserFactory.newInstance();
        v0_3.setNamespaceAware(1);
        org.xmlpull.v1.XmlPullParser v0_1 = v0_3.newPullParser();
        v0_1.setInput(new java.io.StringReader(v3_6));
        String v3_1 = v0_1.getEventType();
        while (v3_1 != 1) {
            if ((v3_1 != 2) || (!v0_1.getName().equals(p4))) {
                v3_1 = v0_1.next();
            } else {
                v0_1.nextToken();
                return v0_1.getText();
            }
        }
        return "";
    }

    private static android.content.pm.PackageInfo y(android.content.Context p2)
    {
        try {
            return p2.getPackageManager().getPackageInfo("com.tencent.mm", 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    private static android.content.pm.PackageInfo z(android.content.Context p1, String p2)
    {
        try {
            return p1.getPackageManager().getPackageInfo(p2, 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }
}
