package com.yunke.util;
public class b {
    private static volatile String a = "";
    private static volatile boolean b = True;
    private static final Object c;

    static b()
    {
        com.yunke.util.b.c = new Object();
        return;
    }

    public b()
    {
        return;
    }

    public static void a()
    {
        com.yunke.util.b.a = "";
        com.yunke.util.b.b = 1;
        return;
    }

    private static void b(java.io.Closeable p2)
    {
        if (p2 != null) {
            try {
                p2.close();
                return;
            } catch (String v2_2) {
                String v0_2 = new StringBuilder();
                v0_2.append("关闭资源失败: ");
                v0_2.append(v2_2);
                com.yunke.util.j.c("imei======", v0_2.toString());
            }
        }
        return;
    }

    public static com.yunke.common.net.entity.APPUser c()
    {
        int v0_2 = com.yunke.common.utils.b0.h("key_dxz_login_user_info", "");
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            String v1_3 = com.blankj.utilcode.util.n0.w(v0_2, "userId");
            String v2_1 = com.blankj.utilcode.util.n0.w(v0_2, "userCompanyId");
            int v0_1 = com.blankj.utilcode.util.n0.w(v0_2, "token");
            String v4_1 = new StringBuilder();
            v4_1.append("userid ");
            v4_1.append(v1_3);
            v4_1.append(" userCompanyId ");
            v4_1.append(v2_1);
            v4_1.append(" token ");
            v4_1.append(v0_1);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            if ((!android.text.TextUtils.isEmpty(v1_3)) && ((!android.text.TextUtils.isEmpty(v2_1)) && (!android.text.TextUtils.isEmpty(v0_1)))) {
                com.yunke.common.net.entity.APPUser v3_6 = new com.yunke.common.net.entity.APPUser();
                v3_6.setUserId(v1_3);
                v3_6.setToken(v0_1);
                v3_6.setCompanyCode(v2_1);
                return v3_6;
            }
        }
        return 0;
    }

    public static String d(android.content.Context p5)
    {
        try {
            String v1_0;
            String v5_5 = p5.getContentResolver().call(android.net.Uri.parse("content://com.dzs.provider"), "getLoginInfo", 0, 0);
        } catch (Exception) {
            return "";
        }
        if (v5_5 == null) {
            v1_0 = "";
        } else {
            v1_0 = v5_5.getString("loginInfo");
        }
        String v5_2;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("getLoginInfo getLoginAccount!=null ");
        if (v5_5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        v3_1.append(v5_2);
        v3_1.append(" loginInfo=");
        v3_1.append(v1_0);
        com.yunke.util.j.c("getDzsLoginInfo", v3_1.toString());
        return v1_0;
    }

    public static String e()
    {
        if (com.yunke.util.b.b) {
            if (android.text.TextUtils.isEmpty(com.yunke.util.b.a)) {
                if (android.text.TextUtils.isEmpty(com.yunke.util.b.a)) {
                    String v1_0 = com.yunke.util.b.f();
                    com.yunke.util.j.c("imei======json", v1_0);
                    if (!android.text.TextUtils.isEmpty(v1_0)) {
                        String v1_2 = ((com.google.gson.JsonObject) new com.google.gson.Gson().fromJson(v1_0, com.google.gson.JsonObject));
                        if (v1_2 != null) {
                            String v1_3;
                            if (!v1_2.has("imei")) {
                                v1_3 = "";
                            } else {
                                v1_3 = v1_2.get("imei").getAsString();
                            }
                            if (!android.text.TextUtils.isEmpty(v1_3)) {
                                com.yunke.util.b.a = v1_3;
                                return v1_3;
                            } else {
                                return "";
                            }
                        } else {
                            return "";
                        }
                    } else {
                        com.yunke.util.b.b = 0;
                        return "";
                    }
                } else {
                    return com.yunke.util.b.a;
                }
            } else {
                com.yunke.util.j.c("imei======getImei", com.yunke.util.b.a);
                return com.yunke.util.b.a;
            }
        } else {
            com.yunke.util.j.c("imei======", "获取失败，不在获取");
            return com.yunke.util.b.a;
        }
    }

    public static String f()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStorageDirectory());
        v0_1.append("/.yunke_log/imei.json");
        String v0_14 = v0_1.toString();
        Throwable v1_0 = new StringBuilder();
        StringBuilder v2_1 = new java.io.File(v0_14);
        String v3_1 = new StringBuilder();
        v3_1.append("读取文件路径: ");
        v3_1.append(v0_14);
        com.yunke.util.j.c("imei======", v3_1.toString());
        if (v2_1.exists()) {
            try {
                java.io.IOException v6_1 = new java.io.BufferedReader(new java.io.FileReader(v2_1));
                try {
                    while(true) {
                        String v0_7 = v6_1.readLine();
                        v1_0.append(v0_7);
                    }
                    com.yunke.util.b.b(v6_1);
                    if ((!android.text.TextUtils.isEmpty(v1_0)) && (v1_0.length() != 0)) {
                        return v1_0.toString();
                    } else {
                        com.yunke.util.b.b = 0;
                        return "";
                    }
                } catch (String v0_6) {
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("读取文件失败: ");
                    v2_4.append(v0_6.getMessage());
                    com.yunke.util.j.c("imei======", v2_4.toString());
                    com.yunke.util.b.b = 0;
                }
                if (v0_7 != null) {
                }
            } catch (StringBuilder v2_2) {
                v6_1 = 0;
                v0_6 = v2_2;
            } catch (Throwable v1_2) {
                v6_1 = 0;
                String v0_5 = v1_2;
                com.yunke.util.b.b(v6_1);
                throw v0_5;
            } catch (String v0_5) {
            }
        } else {
            com.yunke.util.j.c("imei======", "当前文件不存在，直接return");
            com.yunke.util.b.b = 0;
            return "";
        }
    }

    private static String g(android.content.ContentResolver p4, android.net.Uri p5, int p6)
    {
        try {
            StringBuilder v1_3 = new android.os.Bundle();
            v1_3.putInt("slot_id", p6);
            String v4_5 = p4.call(p5, "getIMEI", 0, v1_3);
        } catch (String v4_1) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("Failed to get IMEI for slot_id ");
            v1_2.append(p6);
            v1_2.append(": ");
            v1_2.append(v4_1.getMessage());
            com.yunke.util.LogUtils.a.c(v1_2.toString());
            return "";
        }
        if (v4_5 == null) {
            return "";
        } else {
            return v4_5.getString("imei", "");
        }
    }

    private static String h(String p4, String p5)
    {
        try {
            String v4_4 = String.valueOf(Math.min(Long.parseLong(p4), Long.parseLong(p5)));
            return v4_4;
        } catch (NumberFormatException) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("Invalid IMEI format: imeiSIM1=");
            v1_1.append(v4_4);
            v1_1.append(", imeiSIM2=");
            v1_1.append(p5);
            com.yunke.util.LogUtils.a.c(v1_1.toString());
            return "";
        }
    }

    public static String i(android.content.Context p5)
    {
        com.yunke.util.j.c("wxz", "获取企业服务IMEI");
        String v5_1 = p5.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "getIMEI", 0, 0);
        if (v5_1 != null) {
            String v5_2 = v5_1.getString("imei", "");
            if (android.text.TextUtils.isEmpty(v5_2)) {
                com.yunke.util.j.c("wxz", "获取企业服务IMEI异常---imei == null");
            }
            String v1_5 = new StringBuilder();
            v1_5.append("企业服务IMEI获取正常: ");
            v1_5.append(v5_2);
            com.yunke.util.j.c("wxz", v1_5.toString());
            return v5_2;
        } else {
            com.yunke.util.j.c("wxz", "获取企业服务IMEI异常---result == null");
            return "";
        }
    }

    public static String j(android.content.Context p7)
    {
        String v1_0 = com.yunke.util.LogUtils.a;
        v1_0.c("---getWorkModelImei---");
        StringBuilder v2_6 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
        String v7_9 = p7.getContentResolver();
        String v3_0 = v7_9.call(v2_6, "getPhoneMode", 0, 0);
        if (v3_0 != null) {
            if (v3_0.getBoolean("isCompanyMode", 0)) {
                String v3_4;
                String v3_3 = v7_9.call(v2_6, "getLoginInfo", 0, 0);
                if (v3_3 == null) {
                    v3_4 = "";
                } else {
                    v3_4 = v3_3.getString("loginInfo", "");
                }
                if (!android.text.TextUtils.isEmpty(v3_4)) {
                    String v4_3 = com.yunke.util.b.g(v7_9, v2_6, 0);
                    String v7_1 = com.yunke.util.b.g(v7_9, v2_6, 1);
                    if (!android.text.TextUtils.isEmpty(v4_3)) {
                        if (!android.text.TextUtils.isEmpty(v7_1)) {
                            String v7_2 = com.yunke.util.b.h(v4_3, v7_1);
                            if (android.text.TextUtils.isEmpty(v7_2)) {
                                return "";
                            } else {
                                com.yunke.common.utils.b0.s("key_work_model_login_info", v3_4);
                                return v7_2;
                            }
                        } else {
                        }
                    }
                    StringBuilder v2_5 = new StringBuilder();
                    v2_5.append("IMEI retrieval failed. imeiSIM1: ");
                    v2_5.append(v4_3);
                    v2_5.append(", imeiSIM2: ");
                    v2_5.append(v7_1);
                    v1_0.c(v2_5.toString());
                    return "";
                } else {
                    v1_0.c("getLoginInfo returned empty or null.");
                    return "";
                }
            } else {
            }
        }
        v1_0.c("getPhoneMode failed or not in company mode.");
        return "";
    }
}
