package com.yunke.helper.account;
public final class ReadLocalConfig {
    public static final int d = 8;
    private final android.content.Context a;
    private com.yunke.helper.account.ReadLocalConfigListener b;
    private int c;

    static ReadLocalConfig()
    {
        return;
    }

    public ReadLocalConfig(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public static synthetic void a(com.yunke.helper.account.ReadLocalConfig p0, String p1)
    {
        com.yunke.helper.account.ReadLocalConfig.e(p0, p1);
        return;
    }

    private final boolean c()
    {
        com.yunke.util.LogUtils v1_0 = "";
        int v0_8 = com.yunke.common.utils.b0.h("key_miui_imei", "");
        if (v0_8 != 0) {
            v1_0 = v0_8;
        }
        try {
            if (android.text.TextUtils.isEmpty(v1_0)) {
                return 0;
            } else {
                int v0_7 = new com.yunke.common.net.entity.APPUser();
                int v7 = "COMPANY";
                String v9 = "PHONE";
                com.yunke.util.LogUtils v1_4 = this.a.getContentResolver().query(android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL"), new String[] {"ID", "HEAD_URL"}), 0, 0, 0);
                if (v1_4 != null) {
                    if (v1_4.moveToFirst()) {
                        v0_7.setUserId(v1_4.getString(v1_4.getColumnIndex("ID")));
                        v0_7.setToken(v1_4.getString(v1_4.getColumnIndex("TOKEN")));
                        v0_7.setCompanyCode(v1_4.getString(v1_4.getColumnIndex("COMPANY")));
                        v0_7.setName(v1_4.getString(v1_4.getColumnIndex("NAME")));
                        v0_7.setPhone(v1_4.getString(v1_4.getColumnIndex("PHONE")));
                    }
                    v1_4.close();
                }
                if ((android.text.TextUtils.isEmpty(v0_7.getUserId())) || (android.text.TextUtils.isEmpty(v0_7.getToken()))) {
                    com.yunke.util.LogUtils.a.c("敏感词 ReadLocalConfig checkLocalAccount 获取账户失败... ");
                } else {
                    String v3_19 = com.yunke.util.GsonUtils.a;
                    String v4_2 = v3_19.d(v0_7);
                    String v3_20 = v3_19.d(com.yunke.login.m1.a());
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("敏感词 ReadLocalConfig checkLocalAccount 本地账户不一致 将覆盖old 账户...new ");
                    v5_4.append(v4_2);
                    v5_4.append("  old=");
                    v5_4.append(v3_20);
                    com.yunke.util.LogUtils.a.c(v5_4.toString());
                    com.yunke.login.m1.d(v0_7);
                    return 1;
                }
            }
        } catch (int v0_6) {
            v0_6.getMessage();
        }
        return 0;
    }

    private static final void e(com.yunke.helper.account.ReadLocalConfig p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$localImei");
        int v0_3 = (p4.c + 1);
        p4.c = v0_3;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ReadLocalConfig 重新读取...");
        v2_1.append(p5);
        v2_1.append(" ");
        v2_1.append(v0_3);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        p4.g();
        return;
    }

    private final String f()
    {
        android.database.Cursor v0_1 = com.yunke.util.b.e();
        if (android.text.TextUtils.isEmpty(v0_1)) {
            android.database.Cursor v0_0 = this.a.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.deviceInfo/deviceInfo"), 0, 0, 0, 0);
            if ((v0_0 != null) && (v0_0.moveToNext())) {
                boolean v2_3 = v0_0.getString(v0_0.getColumnIndex("imei1"));
                boolean v3_2 = v0_0.getString(v0_0.getColumnIndex("imei2"));
                if (!v2_3) {
                    if ((!v3_2) || (android.text.TextUtils.isEmpty(v3_2))) {
                        v2_3 = "";
                    } else {
                        v2_3 = v3_2;
                    }
                } else {
                    if (!v3_2) {
                        if (android.text.TextUtils.isEmpty(v2_3)) {
                        } else {
                        }
                    } else {
                        if ((android.text.TextUtils.isEmpty(v3_2)) && (android.text.TextUtils.isEmpty(v2_3))) {
                        } else {
                            if (v2_3.compareTo(v3_2) >= 0) {
                            } else {
                            }
                        }
                    }
                }
                if (!android.text.TextUtils.isEmpty(v2_3)) {
                    v0_0.close();
                    return v2_3;
                }
            }
            if (v0_0 == null) {
                return "";
            } else {
                v0_0.close();
                return "";
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mt");
            return v0_1;
        }
    }

    private final void g()
    {
        if ((android.os.Build$VERSION.SDK_INT < 28) || (!com.yunke.helper.utils.k.c())) {
            com.yunke.util.LogUtils.a.c("ReadLocalConfig Android非9或未有企业服务...");
        } else {
            com.yunke.util.LogUtils v0_3 = com.yunke.util.LogUtils.a;
            v0_3.c("ReadLocalConfig Android9及以上 有企业服务的准备获取 Imei信息...");
            String v1_3 = com.yunke.common.utils.b0.h("key_miui_imei", "");
            if ((v1_3 == null) || (android.text.TextUtils.isEmpty(v1_3))) {
                v0_3.c("ReadLocalConfig Android9及以上 有企业服务的准备获取 获取Imei信息 本地没有...");
                String v1_5 = this.f();
                if (android.text.TextUtils.isEmpty(v1_5)) {
                    v0_3.c("ReadLocalConfig Android9及以上 有企业服务的准备获取 获取Imei信息 数据库没有...");
                } else {
                    String v3_3 = new StringBuilder();
                    v3_3.append("ReadLocalConfig Android9及以上 有企业服务的准备获取 准备获取Imei信息 数据库有... imei=");
                    v3_3.append(v1_5);
                    v0_3.c(v3_3.toString());
                    com.yunke.common.utils.b0.s("key_miui_imei", v1_5);
                    this.c();
                }
            } else {
                this.c();
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("ReadLocalConfig Android9及以上 有企业服务的准备获取 获取Imei信息 本地有...imei=");
                v2_2.append(v1_3);
                v0_3.c(v2_2.toString());
            }
        }
        this.d();
        return;
    }

    public final void b(com.yunke.helper.account.ReadLocalConfigListener p1)
    {
        this.b = p1;
        return;
    }

    public final String d()
    {
        int v1_0 = "";
        int v0_4 = com.yunke.common.utils.b0.h("key_miui_imei", "");
        if (v0_4 != 0) {
            v1_0 = v0_4;
        }
        if (!this.c()) {
            long v3_1;
            int v0_1 = new android.os.Handler();
            com.yunke.helper.account.a v2_1 = new com.yunke.helper.account.a(this, v1_0);
            int v1_1 = this.c;
            if (v1_1 != 0) {
                if (v1_1 >= 10) {
                    v3_1 = 900000;
                } else {
                    v3_1 = 120000;
                }
            } else {
                v3_1 = 1000;
            }
            v0_1.postDelayed(v2_1, v3_1);
            return 0;
        } else {
            com.yunke.helper.account.a v2_3 = com.yunke.util.GsonUtils.a.d(com.yunke.login.m1.a());
            long v3_4 = new StringBuilder();
            v3_4.append("ReadLocalConfig 已有Imei ...");
            v3_4.append(v1_0);
            v3_4.append(" user=");
            v3_4.append(v2_3);
            com.yunke.util.LogUtils.a.c(v3_4.toString());
            int v0_5 = this.b;
            if (v0_5 != 0) {
                v0_5.a(v1_0);
            }
            return v1_0;
        }
    }
}
