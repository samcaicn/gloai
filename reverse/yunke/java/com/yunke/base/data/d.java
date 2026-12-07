package com.yunke.base.data;
public final class d {
    public static final com.yunke.base.data.d a;
    public static final android.net.Uri b;
    public static volatile com.yunke.base.model.UserInfo c;
    public static volatile com.yunke.base.model.UserInfo d;
    public static volatile String e;

    static d()
    {
        com.yunke.base.data.d.a = new com.yunke.base.data.d();
        com.yunke.base.data.d.b = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
        return;
    }

    private d()
    {
        return;
    }

    public static synthetic void D(com.yunke.base.data.d p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.C(p1, p2);
        return;
    }

    public final void A(String p17, String p18, String p19, String p20, String p21, String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "userId");
        com.yunke.base.model.UserInfo v1_0 = new com.yunke.base.model.UserInfo(p17, p18, 0, p20, p21, p22, p19, (System.currentTimeMillis() + 604800000), "sms", 4, 0);
        com.yunke.base.data.d.d = v1_0;
        com.yunke.base.data.d.e = "sms";
        this.B("sms");
        com.yunke.base.network.protocol.a.a.a();
        y.d v0_6 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
        v0_6.c().a("base_self_user_info", v1_0, 604800000);
        v0_6.h().remove("base_self_user_info");
        return;
    }

    public final void B(String p3)
    {
        try {
            Exception v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        } catch (Exception v2_1) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.t(v2_1, "保存登录账号来源失败", v0_1);
            return;
        }
        if (p3 != null) {
            v2_4.putString("base_active_login_source", p3);
            return;
        } else {
            v2_4.remove("base_active_login_source");
            return;
        }
    }

    public final void C(String p2, String p3)
    {
        if (p3 != null) {
            Exception v1_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "workbench")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "sms")) {
                    return;
                } else {
                    v1_3 = "base_session_id_sms";
                }
            } else {
                v1_3 = "base_session_id_workbench";
            }
            try {
                Object[] v3_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
            } catch (Exception v1_4) {
                Object[] v3_6 = new Object[0];
                timber.log.Timber.a.t(v1_4, "保存登录会话代次失败", v3_6);
            }
            if (p2 != null) {
                if (!kotlin.text.StringsKt__StringsKt.W(p2)) {
                    v3_4.putString(v1_3, p2);
                    return;
                } else {
                }
            }
            v3_4.remove(v1_3);
            return;
        } else {
            p3 = com.yunke.base.data.d.e;
            if (p3 != null) {
            } else {
                p3 = this.z();
                if (p3 != null) {
                }
            }
        }
        return;
    }

    public final void E(String p17, String p18, String p19, String p20)
    {
        com.yunke.base.model.UserInfo v1_0 = com.yunke.base.data.d.e;
        if (v1_0 == null) {
            v1_0 = this.z();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "workbench")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "sms")) {
                y.d v2_0 = com.yunke.base.data.d.d;
                if (v2_0 != null) {
                    String v9_0;
                    if (p17 != null) {
                        v9_0 = p17;
                    } else {
                        v9_0 = v2_0.getUserName();
                    }
                    int v6_0;
                    if (p18 != null) {
                        v6_0 = p18;
                    } else {
                        v6_0 = v2_0.getPhone();
                    }
                    String v7_0;
                    if (p19 != null) {
                        v7_0 = p19;
                    } else {
                        v7_0 = v2_0.getCompany();
                    }
                    String v8_0;
                    if (p20 != null) {
                        v8_0 = p20;
                    } else {
                        v8_0 = v2_0.getCompanyName();
                    }
                    com.yunke.base.model.UserInfo v1_6 = com.yunke.base.model.UserInfo.copy$default(v2_0, 0, 0, 0, v6_0, v7_0, v8_0, v9_0, 0, 0, 391, 0);
                    com.yunke.base.data.d.d = v1_6;
                    this.y(com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c(), "base_self_user_info", v1_6);
                }
            }
        } else {
            String v3_2 = com.yunke.base.data.d.c;
            if (v3_2 != null) {
                long v10_1;
                if (p17 != null) {
                    v10_1 = p17;
                } else {
                    v10_1 = v3_2.getUserName();
                }
                String v7_1;
                if (p18 != null) {
                    v7_1 = p18;
                } else {
                    v7_1 = v3_2.getPhone();
                }
                String v8_1;
                if (p19 != null) {
                    v8_1 = p19;
                } else {
                    v8_1 = v3_2.getCompany();
                }
                String v9_1;
                if (p20 != null) {
                    v9_1 = p20;
                } else {
                    v9_1 = v3_2.getCompanyName();
                }
                com.yunke.base.model.UserInfo v1_11 = com.yunke.base.model.UserInfo.copy$default(v3_2, 0, 0, 0, v7_1, v8_1, v9_1, v10_1, 0, 0, 391, 0);
                com.yunke.base.data.d.c = v1_11;
                this.y(com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h(), "base_user_info", v1_11);
                return;
            }
        }
        return;
    }

    public final void a()
    {
        try {
            Exception v3_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
            v3_4.remove("base_session_id_workbench");
            v3_4.remove("base_session_id_sms");
            return;
        } catch (Exception v3_1) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.t(v3_1, "清除登录会话代次失败", v1_1);
            return;
        }
    }

    public final void b()
    {
        com.yunke.base.data.d.c = 0;
        com.yunke.base.data.d.d = 0;
        com.yunke.base.data.d.e = 0;
        this.B(0);
        com.yunke.base.network.protocol.a.a.a();
        y.d v2_5 = com.yunke.base.YKAppContext.Companion;
        v2_5.getContext().getStorageManager().h().remove("base_user_info");
        v2_5.getContext().getStorageManager().c().remove("base_self_user_info");
        v2_5.getContext().getStorageManager().h().remove("base_self_user_info");
        return;
    }

    public final void c()
    {
        com.yunke.base.data.d.c = 0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.base.data.d.e, "workbench")) {
            com.yunke.base.data.d.e = 0;
        }
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().remove("base_user_info");
        return;
    }

    public final String d()
    {
        this.i();
        String v2_1 = com.yunke.base.data.d.e;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "workbench")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "sms")) {
                String v2_2 = com.yunke.base.data.d.d;
                if (v2_2 != null) {
                    return v2_2.getUserId();
                }
            }
            return 0;
        } else {
            String v2_4 = com.yunke.base.data.d.c;
            if (v2_4 == null) {
                return 0;
            } else {
                return v2_4.getUserId();
            }
        }
    }

    public final com.yunke.base.model.UserInfo e(String p2)
    {
        return ((com.yunke.base.model.UserInfo) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d(p2, com.yunke.base.model.UserInfo));
    }

    public final String f()
    {
        try {
            return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().b("base_active_login_source");
        } catch (int v3_1) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.t(v3_1, "读取登录账号来源失败", v1_1);
            return 0;
        }
    }

    public final com.yunke.base.model.UserInfo g()
    {
        int v0_0 = com.yunke.base.data.d.d;
        if (v0_0 == 0) {
            try {
                int v1_1 = ((com.yunke.base.model.UserInfo) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().d("base_self_user_info", com.yunke.base.model.UserInfo));
            } catch (int v1_2) {
                Object[] v3_2 = new Object[0];
                timber.log.Timber.a.t(v1_2, "读取短信登录信息失败", v3_2);
                v1_1 = 0;
            }
            if (v1_1 == 0) {
                com.yunke.base.model.UserInfo v5_1 = this.x();
                if (v5_1 != null) {
                    com.yunke.base.data.d.d = v5_1;
                    return v5_1;
                } else {
                    return 0;
                }
            } else {
                com.yunke.base.data.d.d = v1_1;
                return v1_1;
            }
        } else {
            return v0_0;
        }
    }

    public final String h()
    {
        Exception v4_2;
        this.i();
        Exception v4_1 = com.yunke.base.data.d.e;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "workbench")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "sms")) {
                v4_2 = "base_session_id_sms";
                try {
                    return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().b(v4_2);
                } catch (Exception v4_4) {
                    Object[] v2_1 = new Object[0];
                    timber.log.Timber.a.t(v4_4, "读取登录会话代次失败", v2_1);
                }
            }
        } else {
            v4_2 = "base_session_id_workbench";
        }
        return 0;
    }

    public final String i()
    {
        return this.j(0);
    }

    public final String j(boolean p5)
    {
        String v1 = 0;
        if (this.r()) {
            int v0_3 = this.z();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "sms")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "workbench")) {
                    boolean v5_1 = this.k(p5);
                    if ((v5_1) && (v5_1.length() != 0)) {
                        com.yunke.base.data.d.e = "workbench";
                        return v5_1;
                    } else {
                        String v4_1 = this.g();
                        if ((v4_1 == null) || (v4_1.isExpires())) {
                            com.yunke.base.data.d.e = 0;
                            return 0;
                        } else {
                            com.yunke.base.data.d.e = "sms";
                            return v4_1.getToken();
                        }
                    }
                } else {
                    String v4_3 = this.k(p5);
                    if ((v4_3 != null) && (v4_3.length() != 0)) {
                        v1 = "workbench";
                    }
                    com.yunke.base.data.d.e = v1;
                    return v4_3;
                }
            } else {
                String v4_4 = this.g();
                if ((v4_4 == null) || (v4_4.isExpires())) {
                    com.yunke.base.data.d.e = 0;
                    return 0;
                } else {
                    com.yunke.base.data.d.e = "sms";
                    return v4_4.getToken();
                }
            }
        } else {
            com.yunke.base.data.d.e = 0;
            return 0;
        }
    }

    public final String k(boolean p19)
    {
        String v3_3 = 0;
        if (!p19) {
            if (com.yunke.base.data.d.c != null) {
                Throwable v0_31 = com.yunke.base.data.d.c;
                if ((v0_31 != null) && (!v0_31.isExpires())) {
                    Throwable v0_22 = com.yunke.base.data.d.c;
                    if (v0_22 == null) {
                        return 0;
                    } else {
                        return v0_22.getToken();
                    }
                }
            }
            Throwable v0_25 = ((com.yunke.base.model.UserInfo) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("base_user_info", com.yunke.base.model.UserInfo));
            if ((v0_25 != null) && (!v0_25.isExpires())) {
                com.yunke.base.data.d.c = v0_25;
                return v0_25.getToken();
            }
        }
        Throwable v0_29 = com.yunke.base.YKAppContext.Companion;
        String v9 = "COMPANY";
        String v11 = "COMPANYNAME";
        String v5_5 = v0_29.getContext().getContentResolver().query(com.yunke.base.data.d.b.buildUpon().appendQueryParameter("limit", "1").build(), new String[] {"TOKEN", "NAME"}), 0, 0, 0);
        if (v5_5 != null) {
            try {
                if (v5_5.moveToFirst()) {
                    String v8_1 = v5_5.getString(v5_5.getColumnIndexOrThrow("TOKEN"));
                    String v9_1 = v5_5.getString(v5_5.getColumnIndexOrThrow("ID"));
                    String v12 = v5_5.getString(v5_5.getColumnIndexOrThrow("COMPANY"));
                    v11 = v5_5.getString(v5_5.getColumnIndexOrThrow("PHONE"));
                    String v13_1 = v5_5.getString(v5_5.getColumnIndexOrThrow("COMPANYNAME"));
                    String v10_1 = v5_5.getString(v5_5.getColumnIndexOrThrow("HEAD_URL"));
                    String v14 = v5_5.getString(v5_5.getColumnIndexOrThrow("NAME"));
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_1);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
                    v3_3 = 17200000;
                    try {
                        com.yunke.base.data.d.c = new com.yunke.base.model.UserInfo(v8_1, v9_1, v10_1, v11, v12, v13_1, v14, (System.currentTimeMillis() + 17200000), "workbench");
                        Throwable v0_2 = v0_29.getContext().getStorageManager().h();
                        Object[] v6_0 = com.yunke.base.data.d.c;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_0);
                        v0_2.a("base_user_info", v6_0, 17200000);
                        String v3_1 = new StringBuilder();
                        v3_1.append("获取TOKEN成功:");
                        v3_1.append(v9_1);
                        Object[] v6_1 = new Object[0];
                        timber.log.Timber.a.a(v3_1.toString(), v6_1);
                        v3_3 = 0;
                    } catch (Throwable v0_5) {
                        v3_3 = 0;
                    }
                    kotlin.io.b.a(v5_5, 0);
                    return v8_1;
                } else {
                    com.yunke.base.model.UserInfo v7_2 = new Object[0];
                    timber.log.Timber.a.r("工作台未登录，清除工作台缓存", v7_2);
                    com.yunke.base.data.d.a.c();
                    kotlin.io.b.a(v5_5, 0);
                    return 0;
                }
            } catch (Throwable v0_5) {
            }
            int v4_2 = v0_5;
            try {
                throw v4_2;
            } catch (Throwable v0_9) {
                kotlin.io.b.a(v5_5, v4_2);
                throw v0_9;
            }
        } else {
            Object[] v6_3 = new Object[0];
            timber.log.Timber.a.r("获取用户信息失败cursor = null", v6_3);
            if (com.yunke.base.data.d.c == null) {
                com.yunke.base.data.d.c = this.e("base_user_info");
            }
            Throwable v0_14 = com.yunke.base.data.d.c;
            if (v0_14 == null) {
                return 0;
            } else {
                return v0_14.getToken();
            }
        }
    }

    public final com.yunke.base.model.UserInfo l()
    {
        boolean v0_0 = this.z();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "sms")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "workbench")) {
                boolean v0_1 = com.yunke.base.data.d.e;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "workbench")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "sms")) {
                        boolean v0_3 = com.yunke.base.data.d.d;
                        if (v0_3) {
                            return v0_3;
                        }
                    }
                } else {
                    boolean v0_4 = com.yunke.base.data.d.c;
                    if (v0_4) {
                        return v0_4;
                    }
                }
                boolean v0_5 = this.m();
                if (!v0_5) {
                    com.yunke.base.model.UserInfo v4_1 = this.g();
                    if ((v4_1 == null) || (v4_1.isExpires())) {
                        return 0;
                    } else {
                        return v4_1;
                    }
                } else {
                    return v0_5;
                }
            } else {
                return this.m();
            }
        } else {
            com.yunke.base.model.UserInfo v4_3 = this.g();
            if ((v4_3 == null) || (v4_3.isExpires())) {
                return 0;
            } else {
                return v4_3;
            }
        }
    }

    public final com.yunke.base.model.UserInfo m()
    {
        com.yunke.base.model.UserInfo v0_0 = com.yunke.base.data.d.c;
        if (v0_0 == null) {
            v0_0 = this.e("base_user_info");
        }
        if ((v0_0 == null) || (v0_0.isExpires())) {
            return 0;
        } else {
            return v0_0;
        }
    }

    public final com.yunke.base.model.UserInfo n(boolean p1)
    {
        String v1_1 = this.k(p1);
        if ((v1_1 != null) && (v1_1.length() != 0)) {
            String v1_3 = com.yunke.base.data.d.c;
            if (v1_3 != null) {
                return v1_3;
            } else {
                return this.e("base_user_info");
            }
        } else {
            return 0;
        }
    }

    public final boolean o()
    {
        if (com.yunke.base.data.d.d == null) {
            try {
                String v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
            } catch (String v4_1) {
                Object[] v3_2 = new Object[0];
                timber.log.Timber.a.t(v4_1, "读取手机号登录记录失败", v3_2);
                return 0;
            }
            if ((v2_4.c().b("base_self_user_info") == null) && (v2_4.h().b("base_self_user_info") == null)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final void p()
    {
        String v3_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
        y.d v4 = v3_3.c();
        String v5_0 = v4.b("base_login_confirmed");
        String v6 = "1";
        if (v5_0 == null) {
            if ((v3_3.h().b("base_user_info") != null) || (v4.b("base_self_user_info") != null)) {
                Object[] v7_6 = 1;
            } else {
                if (v3_3.h().b("base_self_user_info") == null) {
                    v7_6 = 0;
                } else {
                }
            }
            if (v7_6 == null) {
                v6 = "0";
            } else {
            }
            v4.putString("base_login_confirmed", v6);
            timber.log.Timber.a.k("初始化登录确认标记, hasLogin=%s", new Object[] {Boolean.valueOf(v7_6)}));
            return;
        } else {
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_0, "1")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(this.z(), "sms")) || (this.g() == null))) {
                return;
            } else {
                v4.putString("base_login_confirmed", "1");
                String v1_2 = new Object[0];
                timber.log.Timber.a.k("补记登录确认标记（存在手机号登录记录）", v1_2);
                return;
            }
        }
    }

    public final void q()
    {
        this.b();
        this.a();
        try {
            com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putString("base_login_confirmed", "0");
            return;
        } catch (Exception v3_1) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v3_1, "清除登录确认标记失败", v1_2);
            return;
        }
    }

    public final boolean r()
    {
        try {
            return kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().b("base_login_confirmed"), "1");
        } catch (Exception v4_2) {
            Object[] v3 = new Object[0];
            timber.log.Timber.a.t(v4_2, "读取登录确认标记失败", v3);
            return 0;
        }
    }

    public final boolean s()
    {
        boolean v0_0 = this.z();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "sms")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "workbench")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.base.data.d.e, "workbench")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.base.data.d.e, "sms")) {
                        boolean v5_1 = this.g();
                        if ((!v5_1) || (v5_1.isExpires())) {
                            return 0;
                        } else {
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final boolean t()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.z(), "sms");
    }

    public final void u()
    {
        com.yunke.base.data.d.d = 0;
        com.yunke.base.data.d.e = 0;
        this.B(0);
        this.a();
        com.yunke.base.network.protocol.a.a.a();
        y.d v2_1 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
        v2_1.c().remove("base_self_user_info");
        v2_1.h().remove("base_self_user_info");
        v2_1.c().putString("base_login_confirmed", "0");
        return;
    }

    public final void v()
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putString("base_login_confirmed", "1");
        return;
    }

    public final void w()
    {
        this.B("workbench");
        com.yunke.base.data.d.e = "workbench";
        return;
    }

    public final com.yunke.base.model.UserInfo x()
    {
        String v3_1 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
        Object[] v4_2 = v3_1.h();
        try {
            Exception v0_0 = v4_2.b("base_self_user_info");
        } catch (Exception v0_1) {
            String v3_0 = new Object[0];
            timber.log.Timber.a.t(v0_1, "读取旧版手机号登录信息失败", v3_0);
            return 0;
        }
        if (v0_0 != null) {
            String v7_0 = y.e.a();
            try {
                Exception v0_4 = ((com.yunke.base.data.d$a) v7_0.b(v0_0, com.yunke.base.data.d$a));
            } catch (Exception v0_5) {
                long v9_0 = new Object[0];
                timber.log.Timber.a.t(v0_5, "解析旧版手机号登录信息失败", v9_0);
                v0_4 = 0;
            }
            Object[] v8_2;
            if (v0_4 == null) {
                v8_2 = 0;
            } else {
                v8_2 = v0_4.b();
            }
            long v11_1;
            if (v0_4 != null) {
                v11_1 = (v0_4.a() - (System.currentTimeMillis() - v0_4.c()));
            } else {
                v11_1 = 0;
            }
            Exception v0_7;
            if (v8_2 == null) {
                v0_7 = 0;
                Exception v1_2 = v0_7;
            } else {
                try {
                    v0_7 = ((com.yunke.base.model.UserInfo) v7_0.b(v8_2, com.yunke.base.model.UserInfo));
                } catch (Exception v0_10) {
                    Object[] v8_3 = new Object[0];
                    timber.log.Timber.a.t(v0_10, "解析旧版手机号登录信息失败", v8_3);
                    v1_2 = 0;
                }
            }
            try {
                v4_2.remove("base_self_user_info");
            } catch (Exception v0_11) {
                Object[] v8_4 = new Object[0];
                timber.log.Timber.a.t(v0_11, "删除旧版手机号登录信息失败", v8_4);
            }
            if ((v1_2 == null) || (v11_1 <= 0)) {
                return 0;
            } else {
                try {
                    v3_1.c().a("base_self_user_info", v1_2, v11_1);
                    String v3_2 = new Object[0];
                    timber.log.Timber.a.k("迁移旧版手机号登录信息到 commonStorage", v3_2);
                } catch (Exception v0_15) {
                    Object[] v4_1 = new Object[0];
                    timber.log.Timber.a.t(v0_15, "迁移手机号登录信息失败", v4_1);
                }
                return v1_2;
            }
        } else {
            return 0;
        }
    }

    public final void y(y.d p5, String p6, com.yunke.base.model.UserInfo p7)
    {
        p5.a(p6, p7, kotlin.ranges.a.e((p7.getExpires() - System.currentTimeMillis()), 60000));
        return;
    }

    public final String z()
    {
        String v0_0 = this.f();
        if (v0_0 == null) {
            if (!this.o()) {
                return 0;
            } else {
                this.B("sms");
                return "sms";
            }
        } else {
            return v0_0;
        }
    }
}
