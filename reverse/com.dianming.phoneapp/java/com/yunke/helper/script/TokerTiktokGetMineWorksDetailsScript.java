package com.yunke.helper.script;
public final class TokerTiktokGetMineWorksDetailsScript {
    public static final com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript a;
    private static String b;
    private static boolean c;
    private static com.yunke.repository.model.TokerExecuteUserModel d;
    private static java.util.List e;
    private static String f;
    private static boolean g;
    private static int h;
    private static long i;
    public static final int j;

    static TokerTiktokGetMineWorksDetailsScript()
    {
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a = new com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript();
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.b = "";
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.e = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.f = "";
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.j = 8;
        return;
    }

    private TokerTiktokGetMineWorksDetailsScript()
    {
        return;
    }

    private final void A(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean C(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript p0, String p1, Boolean p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "";
        }
        if ((p4 & 2) != 0) {
            p2 = Boolean.FALSE;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.B(p1, p2, p3);
    }

    private final boolean D(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        if (p6 != null) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.b = p6;
        }
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.g = 0;
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.d()) {
                if (!p7) {
                    com.yunke.helper.utils.AppUtils.a.u();
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中...");
                }
                boolean v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                boolean v7_5 = com.yunke.helper.utils.AppUtils.a.i(v1_1);
                String v2_2 = new StringBuilder();
                v2_2.append("appVersion:");
                v2_2.append(v7_5);
                com.yunke.util.LogUtils.a.c(v2_2.toString());
                boolean v1_4 = new StringBuilder();
                v1_4.append("已装版本：抖音V");
                v1_4.append(v7_5);
                this.u(v1_4.toString());
                this.u("通过检查");
                this.u("启动抖音中，请稍等...");
                if (!this.d()) {
                    boolean v7_10 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v7_10.h();
                    if (!this.d()) {
                        if (v7_10.p()) {
                            if (!this.d()) {
                                this.u("进入首页...");
                                com.yunke.rpa.api.By.a.P0(5000);
                                if (!this.d()) {
                                    if (!this.l()) {
                                        if (v7_10.p()) {
                                            if (!this.l()) {
                                                return 0;
                                            }
                                        } else {
                                            this.u("未找到主界面...");
                                            return 0;
                                        }
                                    }
                                    boolean v7_13 = this.m();
                                    boolean v1_15 = com.yunke.helper.script.Script.a.n();
                                    String v2_7 = new StringBuilder();
                                    v2_7.append("taskState=");
                                    v2_7.append(v7_13);
                                    com.yunke.util.j.a(v1_15, v2_7.toString());
                                    this.s();
                                    if (!this.d()) {
                                        if ((p6 != null) && (p6.length() != 0)) {
                                            this.t(p6, v7_13);
                                        }
                                        return v7_13;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            this.u("未找到主界面...");
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            this.u("未安装抖音...");
            return 0;
        }
    }

    static synthetic boolean E(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.D(p1, p2);
    }

    private final String F(String p2, int p3)
    {
        if (p2.length() > p3) {
            p2 = p2.substring(0, p3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return p2;
    }

    public static final synthetic Object a(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z(p1);
    }

    private final void b(com.yunke.repository.model.TokerWorksDetailModel p7)
    {
        java.util.List v0_0 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.e;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_8 = v0_0.iterator();
            while (v0_8.hasNext()) {
                int v2_0 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a;
                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0.F(((com.yunke.repository.model.TokerWorksDetailModel) v0_8.next()).getName(), 10), v2_0.F(p7.getName(), 10))) {
                    return;
                }
            }
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7.getPublishDate(), "作者")) {
            p7.setPublishDate("");
        }
        if (kotlin.text.StringsKt.startsWith$default(p7.getPublishDate(), "抖音号", 0, 2, 0)) {
            p7.setPublishDate("");
        }
        if (!android.text.TextUtils.isEmpty(p7.getPublishDate())) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.e.add(p7);
        }
        return;
    }

    private final String c(String p3)
    {
        String v0_4 = java.security.MessageDigest.getInstance("MD5");
        String v3_3 = p3.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "this as java.lang.String).getBytes(charset)");
        String v3_2 = new java.math.BigInteger(1, v0_4.digest(v3_3)).toString(16);
        while (v3_2.length() < 32) {
            String v0_7 = new StringBuilder();
            v0_7.append("0");
            v0_7.append(v3_2);
            v3_2 = v0_7.toString();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "md5");
        return v3_2;
    }

    private final boolean d()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.h;
            if (v2_1 == null) {
                com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.h = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                if (com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.b.length() > 0) {
                    this.t(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.b, 1);
                }
            }
        }
        return v1;
    }

    private final boolean e()
    {
        if (!this.d()) {
            int v5_1;
            String v2_2 = com.yunke.rpa.api.By.a;
            v2_2.P0(800);
            com.yunke.rpa.uni.UiObject v0_6 = v2_2.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(5000);
            com.yunke.helper.script.Script v10 = com.yunke.helper.script.Script.a;
            com.yunke.rpa.uni.UiObject v3_4 = v10.n();
            int v4_7 = 0;
            if (v0_6 == null) {
                v5_1 = 0;
            } else {
                v5_1 = Integer.valueOf(v0_6.size());
            }
            int v6_2 = new StringBuilder();
            v6_2.append("findVideo rvArray ");
            v6_2.append(v5_1);
            com.yunke.util.j.a(v3_4, v6_2.toString());
            if (!this.d()) {
                int v5_4;
                com.yunke.rpa.uni.UiObject v3_6 = v10.n();
                if (v0_6 != null) {
                    v5_4 = 0;
                } else {
                    v5_4 = 1;
                }
                com.yunke.util.j.a(v3_6, String.valueOf(v5_4));
                if ((v0_6 != null) && (!v0_6.isEmpty())) {
                    v4_7 = ((com.yunke.rpa.uni.UiObject) v0_6.get(0));
                }
                if (v4_7 != 0) {
                    com.yunke.rpa.uni.UiObject v0_8 = v4_7.p();
                    if (v0_8 >= 1) {
                        com.yunke.rpa.uni.UiObject v3_9 = v4_7.o(0);
                        if (v3_9 != null) {
                            int v5_9;
                            if (v3_9.N(v2_2.R0("加入挑战")) == null) {
                                v5_9 = 0;
                            } else {
                                if (v0_8 >= 2) {
                                    v3_9 = v4_7.o(1);
                                    if (v3_9 != null) {
                                        v5_9 = 1;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            }
                            if (v3_9.N(v2_2.D("私密作品")) != null) {
                                com.yunke.rpa.uni.UiObject v3_10 = (v5_9 + 1);
                                if (v0_8 >= (v5_9 + 2)) {
                                    com.yunke.rpa.uni.UiObject v0_10 = v4_7.o(v3_10);
                                    if (v0_10 != null) {
                                        v5_9 = v3_10;
                                        v3_9 = v0_10;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            }
                            this.u("进入作品列表");
                            com.yunke.rpa.uni.UiObject v0_13 = v10.n();
                            String v1_11 = new StringBuilder();
                            v1_11.append("进入作品列表--");
                            v1_11.append(v5_9);
                            com.yunke.util.j.a(v0_13, v1_11.toString());
                            int v4_6 = (((v3_9.l().bottom - v3_9.l().top) / 2) + v3_9.l().top);
                            com.yunke.rpa.uni.UiObject v3_2 = (v3_9.l().left + ((v3_9.l().right - v3_9.l().left) / 2));
                            com.yunke.rpa.api.By.t0(v2_2, v3_2, v4_6, 0, 0, 8, 0);
                            com.yunke.rpa.uni.UiObject v0_5 = v10.n();
                            String v1_7 = new StringBuilder();
                            v1_7.append("进入作品列表2==");
                            v1_7.append(v3_2);
                            v1_7.append("---");
                            v1_7.append(v4_6);
                            com.yunke.util.j.a(v0_5, v1_7.toString());
                            return 1;
                        } else {
                            return 0;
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
            return 0;
        }
    }

    private final boolean f(com.yunke.rpa.uni.UiObject p7)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        if (v0.R0("双列视图").P(1000) != null) {
            com.yunke.helper.accessibility.n.k1(p7.l().top, p7.l().right, 300, Boolean.FALSE, Boolean.FALSE);
            v0.P0(1000);
        }
        return 1;
    }

    private final com.yunke.rpa.uni.UiObject g()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_2 = v0_0.H().m("android.widget.TextView").n0("作品").v("作品").w0(1).P(1000);
        if (v1_2 != null) {
            return v1_2;
        } else {
            return v0_0.H().m("android.widget.TextView").n0("作品").w0(1).P(1000);
        }
    }

    private final void i(com.yunke.repository.model.TokerWorksDetailModel p12)
    {
        String v0_1 = new java.util.ArrayList();
        String v1_2 = com.yunke.rpa.api.By.a;
        String v2_1 = v1_2.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(2000);
        if (v2_1 != null) {
            String v2_3 = v2_1.o(0);
            if (v2_3 != null) {
                String v1_3 = v2_3.I(v1_2.q("android.widget.TextView"));
                String v2_4 = v1_3.size();
                int v5_0 = 0;
                while (v5_0 < v2_4) {
                    v0_1.add(((com.yunke.rpa.uni.UiObject) v1_3.get(v5_0)).Q0());
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), ((com.yunke.rpa.uni.UiObject) v1_3.get(v5_0)).Q0());
                    v5_0++;
                }
            }
        }
        p12.setNameOther("");
        if ((v0_1.size() > 3) && (!v0_1.isEmpty())) {
            String v2_8 = v0_1.iterator();
            while (v2_8.hasNext()) {
                if (kotlin.text.StringsKt.contains$default(((String) v2_8.next()), "作者", 0, 2, 0)) {
                    String v2_11 = ((String) v0_1.get(2));
                    String v0_10 = ((String) v0_1.get(1));
                    if ((!android.text.TextUtils.isEmpty(p12.getName())) || ((android.text.TextUtils.isEmpty(v0_10)) || (!kotlin.text.StringsKt.contains$default(v0_10, "作者", 0, 2, 0)))) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.F(p12.getName(), 10), this.F(v2_11, 10))) {
                            String v0_16;
                            if (!kotlin.text.StringsKt.contains$default(v2_11, "发布了作品", 0, 2, 0)) {
                                v0_16 = v2_11;
                            } else {
                                v0_16 = "";
                            }
                            p12.setName(this.v(v0_16));
                            p12.setPublishDate(this.h(v2_11));
                        }
                    } else {
                        String v0_19 = this.h(v2_11);
                        if ((!kotlin.text.StringsKt.contains$default(v0_19, "回复", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_19, "分享", 0, 2, 0))) {
                            String v3_0;
                            if (!kotlin.text.StringsKt.contains$default(v2_11, "发布了作品", 0, 2, 0)) {
                                v3_0 = v2_11;
                            } else {
                                v3_0 = "";
                            }
                            p12.setName(this.v(v3_0));
                            p12.setPublishDate(v0_19);
                        }
                    }
                    p12.setNameOther(v2_11);
                }
            }
            if (v0_1.size() > 3) {
                String v2_2 = v0_1.get(0);
                String v3_2 = v0_1.get(1);
                String v0_2 = v0_1.get(2);
                String v6_1 = new StringBuilder();
                v6_1.append(v2_2);
                v6_1.append(v3_2);
                v6_1.append(v0_2);
                p12.setNameOther(v6_1.toString());
            }
        }
        if (kotlin.text.StringsKt.contains$default(p12.getPublishDate(), "回复", 0, 2, 0)) {
            p12.setPublishDate("");
            p12.setName("");
        }
        com.yunke.rpa.api.By v12_1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.h(v12_1, 0, 0, 2, 0);
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回222");
        v12_1.P0(1000);
        return;
    }

    private final com.yunke.repository.db.table.TokerTiktokAvatarModel k(String p5)
    {
        Object v1_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
        java.util.Iterator v0_4 = com.yunke.repository.db.AppDB.Companion.get(v1_0).getAppAvatarDao().queryAvatarPathByTiktokId();
        Object v2_0 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && ((v0_4 != null) && (!v0_4.isEmpty()))) {
            java.util.Iterator v0_1 = v0_4.iterator();
            while (v0_1.hasNext()) {
                Object v1_4 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_4).getTiktokId(), p5)) {
                    v2_0 = v1_4;
                    break;
                }
            }
            v2_0 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v2_0);
        }
        return v2_0;
    }

    private final boolean l()
    {
        okhttp3.MultipartBody$Part$Companion v10_16;
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        String v1_5 = com.yunke.rpa.api.By.a;
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_13 = com.yunke.rpa.uni.BySelector.Q(v1_5.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme"), 0, 1, 0);
        String v7_4 = com.yunke.helper.script.Script.a;
        String v8_1 = v7_4.n();
        String v9_7 = 0;
        if (v2_13 == null) {
            v10_16 = 0;
        } else {
            v10_16 = 1;
        }
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_28;
        if (v2_13 == null) {
            v2_28 = 0;
        } else {
            com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_24 = v2_13.u0();
            if (v2_24 == null) {
            } else {
                v2_28 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v2_24, 0, 0, 2, 0));
            }
        }
        okhttp3.RequestBody$Companion v14_14;
        int v12_3 = new StringBuilder();
        v12_3.append("mineNode!=null ");
        v12_3.append(v10_16);
        v12_3.append(" click=");
        v12_3.append(v2_28);
        com.yunke.util.j.a(v8_1, v12_3.toString());
        v1_5.P0(2500);
        this.o();
        String v8_18 = v1_5.q("ImageView").w("用户头像").P(3000);
        okhttp3.MultipartBody$Part$Companion v10_35 = v7_4.n();
        if (v8_18 == null) {
            v14_14 = 0;
        } else {
            v14_14 = 1;
        }
        okhttp3.MediaType$Companion v15_6;
        if (v8_18 == null) {
            v15_6 = 0;
        } else {
            v15_6 = v8_18.l();
        }
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_0;
        java.util.Date v3_24 = new StringBuilder();
        v3_24.append("userAvatarNode!=null ");
        v3_24.append(v14_14);
        v3_24.append(" bounds=");
        v3_24.append(v15_6);
        com.yunke.util.j.a(v10_35, v3_24.toString());
        if (v8_18 != null) {
            v2_0 = 1;
        } else {
            java.util.Date v3_0;
            v8_18 = v1_5.q("ImageView").v("添加头像").P(3000);
            com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_76 = v7_4.n();
            if (v8_18 == null) {
                v3_0 = 0;
            } else {
                v3_0 = 1;
            }
            okhttp3.MultipartBody$Part$Companion v10_0;
            if (v8_18 == null) {
                v10_0 = 0;
            } else {
                v10_0 = v8_18.l();
            }
            okhttp3.MediaType$Companion v15_1 = new StringBuilder();
            v15_1.append("userAvatarNode!=null ");
            v15_1.append(v3_0);
            v15_1.append(" bounds=");
            v15_1.append(v10_0);
            v15_1.append(" 添加头像");
            com.yunke.util.j.a(v2_76, v15_1.toString());
            v2_0 = 0;
        }
        if (v8_18 != null) {
            String v7_0;
            String v1_4 = com.yunke.rpa.uni.BySelector.G(v1_5.n(v8_18.l().right, v8_18.l().top, com.blankj.utilcode.util.g1.d(), v8_18.l().bottom).m("TextView"), 0, 1, 0);
            com.yunke.repository.db.AppDB$Companion v4_2 = v7_4.n();
            if (v1_4 == null) {
                v7_0 = 0;
            } else {
                v7_0 = 1;
            }
            okhttp3.MultipartBody$Part$Companion v10_3;
            if (v1_4 == null) {
                v10_3 = 0;
            } else {
                v10_3 = Integer.valueOf(v1_4.size());
            }
            okhttp3.RequestBody$Companion v14_3 = new StringBuilder();
            v14_3.append("tvArray!=null ");
            v14_3.append(v7_0);
            v14_3.append(" size=");
            v14_3.append(v10_3);
            com.yunke.util.j.a(v4_2, v14_3.toString());
            if ((v1_4 != null) && (!v1_4.isEmpty())) {
                com.yunke.repository.db.AppDB$Companion v4_4 = v1_4.size();
                okhttp3.RequestBody$Companion v14_4 = "";
                okhttp3.MediaType$Companion v15_3 = "";
                okhttp3.MultipartBody$Part$Companion v10_5 = 0;
                while (v10_5 < v4_4) {
                    if (!this.d()) {
                        String v13_19 = com.yunke.helper.script.Script.a.n();
                        com.yunke.repository.model.TokerExecuteUserModel v6_35 = ((com.yunke.rpa.uni.UiObject) v1_4.get(v10_5)).Q0();
                        String v9_24 = new StringBuilder();
                        v9_24.append("tvArray[");
                        v9_24.append(v10_5);
                        v9_24.append("] ");
                        v9_24.append(v6_35);
                        v9_24.append(" ");
                        com.yunke.util.j.a(v13_19, v9_24.toString());
                        if (v10_5 == null) {
                            v14_4 = ((com.yunke.rpa.uni.UiObject) v1_4.get(v10_5)).Q0();
                        } else {
                            if (v10_5 == 1) {
                                com.yunke.repository.model.TokerExecuteUserModel v6_41 = ((com.yunke.rpa.uni.UiObject) v1_4.get(v10_5)).Q0();
                                if ((v6_41.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v6_41, "抖音号", 0, 2, 0))) {
                                    v15_3 = "";
                                } else {
                                    com.yunke.repository.model.TokerExecuteUserModel v6_42 = v6_41.substring(4);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_42, "this as java.lang.String).substring(startIndex)");
                                    v15_3 = kotlin.text.StringsKt.trim(v6_42).toString();
                                }
                            }
                        }
                        v10_5++;
                        v9_7 = 0;
                    } else {
                        return v9_7;
                    }
                }
                String v1_6 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v1_6 = 0;
                }
                v1_6.setNickName(v14_4);
                String v1_7 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                if (v1_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v1_7 = 0;
                }
                int v11_2;
                v1_7.setThirdUserId(v15_3);
                String v1_8 = com.yunke.rpa.api.By.a;
                com.yunke.repository.model.TokerExecuteUserModel v6_2 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("获赞"), 0, 1, 0);
                String v13_2 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("互关"), 0, 1, 0);
                long v16_0 = v2_0;
                int v17_0 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("关注"), 0, 1, 0);
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_9 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("粉丝"), 0, 1, 0);
                if (v6_2 == null) {
                    v11_2 = 0;
                } else {
                    com.yunke.repository.model.TokerExecuteUserModel v6_3 = v6_2.u0();
                    if (v6_3 == null) {
                    } else {
                        v11_2 = v6_3.I(v1_8.q("TextView"));
                    }
                }
                com.yunke.repository.model.TokerExecuteUserModel v6_5;
                if (v13_2 == null) {
                    v6_5 = 0;
                } else {
                    com.yunke.repository.model.TokerExecuteUserModel v6_4 = v13_2.u0();
                    if (v6_4 == null) {
                    } else {
                        v6_5 = v6_4.I(v1_8.q("TextView"));
                    }
                }
                String v9_6;
                if (v17_0 == 0) {
                    v9_6 = 0;
                } else {
                    String v9_5 = v17_0.u0();
                    if (v9_5 == null) {
                    } else {
                        v9_6 = v9_5.I(v1_8.q("TextView"));
                    }
                }
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_12;
                if (v2_9 == null) {
                    v2_12 = 0;
                } else {
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_11 = v2_9.u0();
                    if (v2_11 == null) {
                    } else {
                        v2_12 = v2_11.I(v1_8.q("TextView"));
                    }
                }
                if ((v11_2 != 0) && (v11_2.size() == 2)) {
                    okhttp3.MultipartBody$Part$Companion v10_11 = String.valueOf(((com.yunke.rpa.uni.UiObject) v11_2.get(0)).getText());
                    int v11_5 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                    if (v11_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_5 = 0;
                    }
                    v11_5.setLike(v10_11);
                }
                if ((v6_5 != null) && (v6_5.size() == 2)) {
                    com.yunke.repository.model.TokerExecuteUserModel v6_9 = String.valueOf(((com.yunke.rpa.uni.UiObject) v6_5.get(0)).getText());
                    int v11_6 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                    if (v11_6 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_6 = 0;
                    }
                    v11_6.setFriends(v6_9);
                }
                if ((v9_6 != null) && (v9_6.size() == 2)) {
                    com.yunke.repository.model.TokerExecuteUserModel v6_14 = String.valueOf(((com.yunke.rpa.uni.UiObject) v9_6.get(0)).getText());
                    int v11_7 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                    if (v11_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_7 = 0;
                    }
                    v11_7.setFollowing(v6_14);
                }
                if ((v2_12 != null) && (v2_12.size() == 2)) {
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_17 = String.valueOf(((com.yunke.rpa.uni.UiObject) v2_12.get(0)).getText());
                    int v11_8 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                    if (v11_8 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_8 = 0;
                    }
                    v11_8.setFollower(v2_17);
                }
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_19 = com.yunke.helper.script.Script.a.n();
                int v11_9 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                if (v11_9 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_9 = 0;
                }
                com.yunke.repository.model.TokerExecuteUserModel v6_16 = v11_9.getLike();
                int v11_10 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                if (v11_10 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_10 = 0;
                }
                String v9_8 = v11_10.getFriends();
                int v11_11 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                if (v11_11 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_11 = 0;
                }
                okhttp3.MultipartBody$Part$Companion v10_17 = v11_11.getFollowing();
                int v11_12 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                if (v11_12 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_12 = 0;
                }
                int v11_15;
                int v11_13 = v11_12.getFollower();
                String v13_8 = new StringBuilder();
                v13_8.append("个人信息标签  ");
                v13_8.append(v6_16);
                v13_8.append("---");
                v13_8.append(v9_8);
                v13_8.append("--- ");
                v13_8.append(v10_17);
                v13_8.append("---");
                v13_8.append(v11_13);
                com.yunke.util.j.a(v2_19, v13_8.toString());
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_23 = v1_8.q("LinearLayout").V("com.ss.android.ugc.aweme:id/qno").P(3000);
                if (v2_23 == null) {
                    v11_15 = 0;
                } else {
                    v11_15 = v2_23.I(v1_8.q("TextView"));
                }
                if ((v11_15 != 0) && (v11_15.size() > 0)) {
                    String v1_11 = v11_15.size();
                    java.util.Date v3_9 = "";
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_25 = 0;
                    while (v2_25 < v1_11) {
                        com.yunke.repository.model.TokerExecuteUserModel v6_33 = String.valueOf(((com.yunke.rpa.uni.UiObject) v11_15.get(v2_25)).getText());
                        if (v2_25 != null) {
                            if (!kotlin.text.StringsKt.contains$default(v6_33, "添加", 0, 2, 0)) {
                                if (!android.text.TextUtils.isEmpty(v3_9)) {
                                    String v9_21 = new StringBuilder();
                                    v9_21.append(v3_9);
                                    v9_21.append(",");
                                    v9_21.append(v6_33);
                                    v3_9 = v9_21.toString();
                                } else {
                                    v3_9 = v6_33;
                                }
                            }
                        } else {
                            String v13_16;
                            okhttp3.MultipartBody$Part$Companion v10_38 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                            if (v10_38 != null) {
                                v13_16 = v10_38;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                v13_16 = 0;
                            }
                            if (kotlin.text.StringsKt.contains$default(v6_33, "添加", 0, 2, 0)) {
                                v6_33 = "";
                            }
                            v13_16.setSign(v6_33);
                        }
                        v2_25++;
                    }
                    int v11_16 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                    if (v11_16 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_16 = 0;
                    }
                    v11_16.setLabels(v3_9);
                }
                if (!this.d()) {
                    int v17_1;
                    String v1_13 = this.k(v15_3);
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_27 = com.yunke.helper.script.Script.a;
                    java.util.Date v3_10 = v2_27.n();
                    String v5_2 = com.yunke.util.GsonUtils.a.d(v1_13);
                    com.yunke.repository.model.TokerExecuteUserModel v6_21 = new StringBuilder();
                    v6_21.append("tiktokAvatarModel==");
                    v6_21.append(v5_2);
                    com.yunke.util.j.a(v3_10, v6_21.toString());
                    if ((v1_13 != null) || (v16_0 == 0)) {
                        if (v1_13 == null) {
                            v17_1 = 1;
                        } else {
                            if (v1_13.getUrl().length() != 0) {
                                com.yunke.repository.model.TokerExecuteUserModel v6_23;
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_30 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                                if (v2_30 != null) {
                                    v6_23 = v2_30;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                    v6_23 = 0;
                                }
                                v6_23.setAvatar(v1_13.getUrl());
                            } else {
                                com.yunke.repository.db.AppDB$Companion v4_9 = new java.io.File(v1_13.getImgPath());
                                com.yunke.repository.db.AppDB$Companion v4_13 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v4_9.getName(), okhttp3.RequestBody.Companion.create(v4_9, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_31 = v2_27.n();
                                String v5_7 = com.blankj.utilcode.util.k0.v(v4_13.body());
                                com.yunke.repository.model.TokerExecuteUserModel v6_25 = new StringBuilder();
                                v6_25.append("uploadAvatar ");
                                v6_25.append(v5_7);
                                v6_25.append(" ");
                                com.yunke.util.j.a(v2_31, v6_25.toString());
                                if (v4_13.body() == null) {
                                } else {
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_37;
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_34 = ((com.yunke.entity.YunkeDataEntity) v4_13.body());
                                    if (v2_34 == null) {
                                        v2_37 = 0;
                                    } else {
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_36 = ((com.yunke.common.net.entity.FileEntity) v2_34.getData());
                                        if (v2_36 == null) {
                                        } else {
                                            v2_37 = v2_36.getFilePath();
                                        }
                                    }
                                    String v7_9;
                                    if (v2_37 != null) {
                                        v7_9 = v2_37;
                                    } else {
                                        v7_9 = "";
                                    }
                                    if (v7_9.length() <= 0) {
                                    } else {
                                        com.yunke.repository.model.TokerExecuteUserModel v6_26;
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_39 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                                        if (v2_39 != null) {
                                            v6_26 = v2_39;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                            v6_26 = 0;
                                        }
                                        v6_26.setAvatar(v7_9);
                                        java.util.Date v3_14 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "mContext");
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_42 = com.yunke.repository.db.AppDB.Companion.get(v3_14).getAppAvatarDao();
                                        v1_13.setUrl(v7_9);
                                        v1_13.setUploadTime(new java.util.Date());
                                        v2_42.updateAvatar(v1_13);
                                    }
                                }
                            }
                        }
                    } else {
                        String v1_15 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                        v1_15.setTiktokId(v15_3);
                        v1_15.setCreateTime(new java.util.Date());
                        void v0_1 = this.A(0);
                        Thread.sleep(1000);
                        try {
                            long v16_3;
                            okhttp3.RequestBody$Companion v14_12;
                            com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_47 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_47, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                            com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v2_47);
                            okhttp3.MultipartBody$Part$Companion v10_25 = com.yunke.rpa.api.By.a;
                            v10_25.P0(1500);
                            String v13_14 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v2_47);
                        } catch (Exception) {
                            v16_3 = "";
                            v14_12 = v8_18;
                            v13_14 = 0;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取头像图片报错");
                            com.yunke.rpa.api.By.a.P0(1500);
                            com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_52 = com.yunke.helper.script.Script.a;
                            String v7_15 = v2_52.n();
                            String v8_6 = new StringBuilder();
                            v8_6.append("image!=null ");
                            v8_6.append(0);
                            v8_6.append(" ");
                            com.yunke.util.j.a(v7_15, v8_6.toString());
                            void v0_2 = v0_1.A(1);
                            if ((v13_14 == null) || (v1_15.getTiktokId().length() <= 0)) {
                                v0_2.A(1);
                                v17_1 = 1;
                            } else {
                                String v7_26;
                                String v7_20 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                okhttp3.MultipartBody$Part$Companion v10_29 = new StringBuilder();
                                v10_29.append(v7_20);
                                v10_29.append(java.io.File.separator);
                                v10_29.append("tiktok");
                                String v7_22 = v10_29.toString();
                                String v8_11 = v2_52.n();
                                okhttp3.MultipartBody$Part$Companion v10_30 = com.blankj.utilcode.util.h0.l(v7_22);
                                String v18 = v2_52;
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_55 = new StringBuilder();
                                v2_55.append("ScreenCaptureManager xxxx=");
                                v2_55.append(v10_30);
                                v2_55.append(" rootBitmap!=null ");
                                v2_55.append(1);
                                com.yunke.util.j.a(v8_11, v2_55.toString());
                                com.yunke.repository.db.AppDB$Companion v4_20 = new StringBuilder();
                                v4_20.append(v15_3);
                                v4_20.append(".webp");
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_58 = new java.io.File(v7_22, v4_20.toString());
                                com.yunke.repository.db.AppDB$Companion v4_25 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v13_14, v14_12.l().left, v14_12.l().top, v14_12.l().width(), v14_12.l().height()));
                                if (android.os.Build$VERSION.SDK_INT < 30) {
                                    v7_26 = android.graphics.Bitmap$CompressFormat.WEBP;
                                } else {
                                    v7_26 = com.yunke.helper.script.i.a();
                                }
                                com.yunke.repository.db.AppDB$Companion v4_26 = com.blankj.utilcode.util.l0.u0(v4_25, v2_58, v7_26);
                                String v7_27 = v18.n();
                                String v8_19 = new StringBuilder();
                                v8_19.append("ScreenCaptureManager saveAvatar ");
                                v8_19.append(v4_26);
                                com.yunke.util.j.a(v7_27, v8_19.toString());
                                if (v4_26 == null) {
                                } else {
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_67;
                                    com.yunke.repository.db.AppDB$Companion v4_27 = v2_58.getAbsolutePath();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_27, "avatarFile.absolutePath");
                                    v1_15.setImgPath(v4_27);
                                    com.yunke.repository.db.AppDB$Companion v4_28 = com.yunke.repository.db.AppDB.Companion;
                                    String v7_29 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_29, "mContext");
                                    v4_28.get(v7_29).getAppAvatarDao().insertAvatar(v1_15);
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_62 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v2_58.getName(), okhttp3.RequestBody.Companion.create(v2_58, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                    String v5_10 = v18.n();
                                    com.yunke.repository.model.TokerExecuteUserModel v6_28 = com.blankj.utilcode.util.k0.v(v2_62.body());
                                    String v7_36 = new StringBuilder();
                                    v7_36.append("uploadAvatar ");
                                    v7_36.append(v6_28);
                                    v7_36.append(" ");
                                    com.yunke.util.j.a(v5_10, v7_36.toString());
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_64 = ((com.yunke.entity.YunkeDataEntity) v2_62.body());
                                    if (v2_64 == null) {
                                        v2_67 = 0;
                                    } else {
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_66 = ((com.yunke.common.net.entity.FileEntity) v2_64.getData());
                                        if (v2_66 == null) {
                                        } else {
                                            v2_67 = v2_66.getFilePath();
                                        }
                                    }
                                    String v7_37;
                                    if (v2_67 != null) {
                                        v7_37 = v2_67;
                                    } else {
                                        v7_37 = v16_3;
                                    }
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_68 = v18.n();
                                    java.util.Date v3_19 = new StringBuilder();
                                    v3_19.append("uploadAvatar fileUrl ");
                                    v3_19.append(v7_37);
                                    v3_19.append(" ");
                                    com.yunke.util.j.a(v2_68, v3_19.toString());
                                    if (v7_37.length() <= 0) {
                                    } else {
                                        com.yunke.repository.model.TokerExecuteUserModel v6_29;
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_70 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                                        if (v2_70 != null) {
                                            v6_29 = v2_70;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                            v6_29 = 0;
                                        }
                                        v6_29.setAvatar(v7_37);
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_71 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_71, "mContext");
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_73 = v4_28.get(v2_71).getAppAvatarDao();
                                        v1_15.setUrl(v7_37);
                                        v1_15.setUploadTime(new java.util.Date());
                                        v2_73.updateAvatar(v1_15);
                                    }
                                }
                            }
                        } catch (Exception) {
                        }
                        if (v13_14 != null) {
                            v16_3 = "";
                            v14_12 = v8_18;
                        } else {
                            v16_3 = "";
                            v14_12 = v8_18;
                            v10_25.P0(3500);
                            v13_14 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v2_47);
                        }
                    }
                    return v17_1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean m()
    {
        this.u("进入我的页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入我的页");
        boolean v0_2 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(1000);
        if (v0_2) {
            int v2 = 0;
            while (v2 < 4) {
                com.yunke.helper.accessibility.n.v1(v0_2, Boolean.FALSE);
                com.yunke.rpa.api.By.a.P0(800);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                v2++;
            }
            if ((this.e()) || (this.e())) {
                return this.r();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void n(com.yunke.repository.model.TokerWorksDetailModel p14)
    {
        java.util.List v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_3 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_3 = 0;
        }
        int v1_0 = v1_3.getNickName();
        int v4_1 = new StringBuilder();
        v4_1.append("getWorksDetails0===");
        v4_1.append(v1_0);
        com.yunke.util.j.a(v0_2, v4_1.toString());
        java.util.List v0_1 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v0_1 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_1.getNickName())) {
            java.util.List v0_5 = com.yunke.rpa.api.By.a;
            int v1_2 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                v1_2 = 0;
            }
            int v1_6 = v0_5.S0(v1_2.getNickName()).P(1000);
            if (v1_6 != 0) {
                int v1_7 = v1_6.u0();
                if (v1_7 != 0) {
                    java.util.List v0_7 = v1_7.I(v0_5.q("android.widget.TextView"));
                    if ((v0_7 != null) && (!v0_7.isEmpty())) {
                        int v1_9 = v0_7.size();
                        int v5_1 = 0;
                        boolean v6_5 = 0;
                        while (v5_1 < v1_9) {
                            boolean v7_5 = ((com.yunke.rpa.uni.UiObject) v0_7.get(v5_1)).Q0();
                            if (!android.text.TextUtils.isEmpty(v7_5)) {
                                if (v5_1 == 0) {
                                    String v9_8 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
                                    if (v9_8 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                        v9_8 = 0;
                                    }
                                    if (!kotlin.text.StringsKt.contains$default(v7_5, v9_8.getNickName(), 0, 2, 0)) {
                                        break;
                                    }
                                }
                                if (v5_1 != 1) {
                                    if (v5_1 != 2) {
                                        if ((!v6_5) && ((v5_1 == 3) && (!android.text.TextUtils.isEmpty(p14.getName())))) {
                                            String v9_15 = p14.getName();
                                            StringBuilder v11_3 = new StringBuilder();
                                            v11_3.append(v9_15);
                                            v11_3.append(v7_5);
                                            p14.setName(v11_3.toString());
                                        }
                                    } else {
                                        if ((!android.text.TextUtils.isEmpty(v7_5)) && (!kotlin.text.StringsKt.contains$default(v7_5, "发布了作品", 0, 2, 0))) {
                                            boolean v6_3 = v7_5;
                                        } else {
                                            v6_3 = "";
                                        }
                                        p14.setName(v6_3);
                                        v6_5 = android.text.TextUtils.isEmpty(p14.getName());
                                    }
                                } else {
                                    p14.setPublishDate(kotlin.text.StringsKt.trim(this.w(v7_5, kotlin.collections.CollectionsKt.listOf("·"))).toString());
                                }
                                String v9_6 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v11_1 = new StringBuilder();
                                v11_1.append("getWorksDetails3===");
                                v11_1.append(v7_5);
                                com.yunke.util.j.a(v9_6, v11_1.toString());
                                if (kotlin.text.StringsKt.contains$default(p14.getPublishDate(), "回复", 0, 2, 0)) {
                                    p14.setPublishDate("");
                                    p14.setName("");
                                }
                            }
                            v5_1++;
                        }
                    }
                }
            }
        }
        return;
    }

    private final void q()
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未在作品页，先下滑忽略当前内容");
        com.yunke.helper.accessibility.n.j1((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() / 3), (com.blankj.utilcode.util.g1.c() + -350), 300);
        com.yunke.rpa.api.By.a.P0(1200);
        return;
    }

    private final boolean r()
    {
        void v0_0 = this;
        while (!v0_0.d()) {
            void v0_2 = v0_0.u("获取作品信息");
            String v1_19 = com.yunke.rpa.api.By.a;
            v1_19.P0(1000);
            com.yunke.rpa.uni.UiObject v5_1 = new com.yunke.repository.model.TokerWorksDetailModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
            v1_19.P0(1000);
            void v0_1 = v0_2.n(v5_1);
            int v7_1 = 1;
            if (v1_19.R0("暂时没有更多了").w0(1).P(1000) == null) {
                com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.g = 0;
                v5_1.setLink("");
                com.yunke.helper.script.Script v10_12 = com.yunke.rpa.uni.BySelector.Q(v1_19.q("LinearLayout").r(1).w("点赞").w0(v7_1), 0, 1, 0);
                String v13_1 = "0";
                if (v10_12 != null) {
                    com.yunke.helper.script.Script v10_14;
                    String v16 = "赞";
                    String v18 = "按钮";
                    String v14_6 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                    com.yunke.helper.script.Script v10_13 = v10_12.F();
                    if (v10_13 == null) {
                        v10_14 = "0";
                    } else {
                        v10_14 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.w(v10_13, v14_6);
                        if (v10_14 == null) {
                        }
                    }
                    String v14_8;
                    if (!android.text.TextUtils.isEmpty(v10_14)) {
                        v14_8 = v10_14;
                    } else {
                        v14_8 = "0";
                    }
                    v5_1.setLikeStr(v14_8);
                    String v14_10 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v15_5 = new StringBuilder();
                    v15_5.append("likeNumber===");
                    v15_5.append(v10_14);
                    com.yunke.util.j.a(v14_10, v15_5.toString());
                }
                StringBuilder v3_32 = com.yunke.rpa.uni.BySelector.Q(v1_19.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                if (v3_32 != null) {
                    StringBuilder v4_2;
                    StringBuilder v4_1 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "评论", "按钮"}));
                    com.yunke.helper.script.Script v10_1 = v3_32.F();
                    if (v10_1 == null) {
                        v4_2 = "0";
                    } else {
                        v4_2 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.w(v10_1, v4_1);
                        if (v4_2 == null) {
                        }
                    }
                    com.yunke.helper.script.Script v10_3;
                    if (!android.text.TextUtils.isEmpty(v4_2)) {
                        v10_3 = v4_2;
                    } else {
                        v10_3 = "0";
                    }
                    v5_1.setCommentStr(v10_3);
                    com.yunke.helper.script.Script v10_4 = com.yunke.helper.script.Script.a;
                    String v14_2 = v10_4.n();
                    StringBuilder v15_2 = new StringBuilder();
                    v15_2.append("commentNumber===");
                    v15_2.append(v4_2);
                    com.yunke.util.j.a(v14_2, v15_2.toString());
                    com.yunke.rpa.uni.UiObject.s0(v3_32, 0, 0, 2, 0);
                    v1_19.P0(1000);
                    if ((android.text.TextUtils.isEmpty(v5_1.getCommentStr())) || (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getCommentStr(), "0"))) {
                        com.yunke.rpa.api.By.h(v1_19, 0, 0, 2, 0);
                        com.yunke.util.j.a(v10_4.n(), "返回111");
                        v1_19.P0(1000);
                    }
                    com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.i(v5_1);
                }
                void v2_6 = com.yunke.rpa.uni.BySelector.Q(v1_19.q("LinearLayout").r(1).w("收藏").w0(v7_1), 0, 1, 0);
                if (v2_6 != 0) {
                    void v2_8;
                    String v22 = "按钮";
                    StringBuilder v3_10 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                    void v2_7 = v2_6.F();
                    if (v2_7 == 0) {
                        v2_8 = "0";
                    } else {
                        v2_8 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.w(v2_7, v3_10);
                        if (v2_8 == 0) {
                        }
                    }
                    StringBuilder v3_12;
                    if (!android.text.TextUtils.isEmpty(v2_8)) {
                        v3_12 = v2_8;
                    } else {
                        v3_12 = "0";
                    }
                    v5_1.setCollectionStr(v3_12);
                    StringBuilder v3_14 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v4_6 = new StringBuilder();
                    v4_6.append("followerNumber===");
                    v4_6.append(v2_8);
                    com.yunke.util.j.a(v3_14, v4_6.toString());
                }
                StringBuilder v3_17 = com.yunke.rpa.uni.BySelector.Q(v1_19.T0("浏览").w0(v7_1), 0, v7_1, 0);
                if (v3_17 == null) {
                    String v1_3 = v1_19.T0("浏览").w0(1).P(3000);
                    if (v1_3 != null) {
                        String v1_5 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.w(v1_3.Q0(), kotlin.collections.CollectionsKt.listOf("浏览"));
                        if (!android.text.TextUtils.isEmpty(v1_5)) {
                            v13_1 = v1_5;
                        }
                        v5_1.setBrowseStr(v13_1);
                        void v2_14 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v3_20 = new StringBuilder();
                        v3_20.append("workSLookNumber===");
                        v3_20.append(v1_5);
                        com.yunke.util.j.a(v2_14, v3_20.toString());
                    }
                } else {
                    String v1_8 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.w(v3_17.Q0(), kotlin.collections.CollectionsKt.listOf("浏览"));
                    if (!android.text.TextUtils.isEmpty(v1_8)) {
                        v13_1 = v1_8;
                    }
                    v5_1.setBrowseStr(v13_1);
                    void v2_18 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v3_23 = new StringBuilder();
                    v3_23.append("workSLookNumber===");
                    v3_23.append(v1_8);
                    com.yunke.util.j.a(v2_18, v3_23.toString());
                }
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), String.valueOf(com.yunke.util.GsonUtils.a.d(v5_1)));
                String v1_12 = v5_1.getNameOther();
                void v2_22 = v5_1.getPublishDate();
                StringBuilder v3_24 = v5_1.getBrowseStr();
                StringBuilder v4_8 = v5_1.getCommentStr();
                String v6_4 = v5_1.getCollectionStr();
                StringBuilder v8_3 = new StringBuilder();
                v8_3.append(v1_12);
                v8_3.append(v2_22);
                v8_3.append(v3_24);
                v8_3.append(v4_8);
                v8_3.append(v6_4);
                String v1_13 = v8_3.toString();
                if ((android.text.TextUtils.isEmpty(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.f)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_13, com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.f))) {
                    com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.f = v1_13;
                    String v1_14 = v5_1.getName();
                    if (!android.text.TextUtils.isEmpty(v1_14)) {
                        v5_1.setWorkId(v0_1.c(v1_14));
                        v0_1 = v0_1.b(v5_1);
                    }
                    v0_0 = v0_1.x();
                } else {
                    return 1;
                }
            } else {
                com.yunke.rpa.uni.UiObject v5_2 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v5_2.n(), "没有更多了");
                if (v0_1.g() == null) {
                    if (!com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.g) {
                        if (v1_19.z("缩小评论区").w0(1).P(1000) != null) {
                            com.yunke.rpa.api.By.h(v1_19, 0, 0, 2, 0);
                            v1_19.P0(1000);
                        }
                        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.g = 1;
                        v0_0 = v0_1.q();
                    } else {
                        com.yunke.util.j.a(v5_2.n(), "再次提示没有更多了，结束当前循环");
                        return 1;
                    }
                } else {
                    com.yunke.util.j.a(v5_2.n(), "当前已在作品页，直接结束");
                    return 1;
                }
            }
        }
        return 0;
    }

    private final void s()
    {
        String v2_0 = 0;
        String v0_3 = new com.yunke.repository.model.TokerWorksDetailsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v0_3.setWorks(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.e);
        v0_3.setSource(1);
        String v1_2 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_2 = 0;
        }
        v0_3.setThirdUserId(v1_2.getThirdUserId());
        String v1_4 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_4 = 0;
        }
        v0_3.setNickName(v1_4.getNickName());
        String v1_7 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_7 = 0;
        }
        v0_3.setAvatar(v1_7.getAvatar());
        String v1_9 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_9 = 0;
        }
        v0_3.setLike(v1_9.getLike());
        String v1_11 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_11 = 0;
        }
        v0_3.setFollowing(v1_11.getFollowing());
        String v1_13 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_13 = 0;
        }
        v0_3.setFollower(v1_13.getFollower());
        String v1_15 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_15 = 0;
        }
        v0_3.setFriends(v1_15.getFriends());
        String v1_17 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_17 = 0;
        }
        v0_3.setSign(v1_17.getSign());
        String v1_19 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.d;
        if (v1_19 != null) {
            v2_0 = v1_19;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
        }
        v0_3.setLabels(v2_0.getLabels());
        String v1_23 = com.yunke.common.net.d.witchNewWxz().s(v0_3).execute();
        String v2_2 = com.yunke.helper.script.Script.a.n();
        String v0_4 = com.blankj.utilcode.util.k0.v(v0_3);
        String v1_25 = com.yunke.util.GsonUtils.a.d(v1_23.body());
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("提交单个记录task result ");
        v3_0.append(v0_4);
        v3_0.append("----");
        v3_0.append(v1_25);
        com.yunke.util.j.a(v2_2, v3_0.toString());
        return;
    }

    private final void t(String p4, boolean p5)
    {
        android.app.Application v5_1;
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("---getResult--result:");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        if (!this.d()) {
            v5_1 = 3;
        } else {
            v5_1 = -1;
        }
        android.app.Application v4_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v5_1));
        android.content.Intent v0_4 = new android.content.Intent();
        v0_4.putExtra("type", 2);
        v0_4.putExtra("body", v4_3);
        v0_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_4);
        return;
    }

    private final void u(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.i) > 1000) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.i = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String v(String p7)
    {
        String v7_2 = kotlin.text.StringsKt.lastIndexOf$default(p7, " ", 0, 0, 6, 0);
        if (v7_2 == -1) {
            return p7;
        } else {
            String v7_1 = p7.substring(0, v7_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "this as java.lang.String…ing(startIndex, endIndex)");
            return v7_1;
        }
    }

    private final String w(String p7, java.util.List p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Iterator v8_1 = p8.iterator();
            String v0_1 = p7;
            while (v8_1.hasNext()) {
                v0_1 = kotlin.text.StringsKt.replace$default(v0_1, ((String) v8_1.next()), "", 0, 4, 0);
            }
            return v0_1;
        } else {
            return "";
        }
    }

    private final void x()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.M0(v0, 0, 0, 2, 0);
        v0.P0(1500);
        return;
    }

    private final void y()
    {
        if (!this.d()) {
            int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) v6) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), v6, 1500, 0, 0, 64, 0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向上滚动");
            return;
        } else {
            return;
        }
    }

    private final Object z(kotlin.coroutines.Continuation p14)
    {
        if (!this.d()) {
            int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) v6) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), v6, 1500, 0, 0, 64, 0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向上滚动");
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final boolean B(String p2, Boolean p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.e.clear();
        if (p3) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.c = p3.booleanValue();
        }
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_MINE_WORKS");
        int v2_1 = this.D(p2, p4);
        if (this.d()) {
            v2_1 = 0;
        }
        return v2_1;
    }

    public final String h(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        String v8_4 = kotlin.text.StringsKt.lastIndexOf$default(p8, " ", 0, 0, 6, 0);
        if (v8_4 == -1) {
            return "";
        } else {
            String v8_3 = p8.substring((v8_4 + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "this as java.lang.String).substring(startIndex)");
            return v8_3;
        }
    }

    public final String j()
    {
        String v9_3;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        String v2_0 = 1;
        long v1_1 = com.yunke.rpa.uni.BySelector.Q(v0.A("更多，按钮").r(1).w0(1), 0, 1, 0);
        int v6_0 = com.yunke.helper.script.Script.a;
        void v7_0 = v6_0.n();
        if (v1_1 == 0) {
            v9_3 = 0;
        } else {
            v9_3 = 1;
        }
        String v10_0;
        if (v1_1 == 0) {
            v10_0 = 0;
        } else {
            v10_0 = v1_1.F();
        }
        long v1_8;
        if (v1_1 == 0) {
            v1_8 = 0;
        } else {
            v1_8 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_1, 0, 0, 2, 0));
        }
        String v14_0;
        int v12_5 = new StringBuilder();
        v12_5.append("shareNode ");
        v12_5.append(v9_3);
        v12_5.append("  desc=");
        v12_5.append(v10_0);
        v12_5.append(" click=");
        v12_5.append(v1_8);
        com.yunke.util.j.a(v7_0, v12_5.toString());
        v0.P0(1000);
        void v7_2 = this.u("准备获取作品链接");
        v0.P0(1000);
        int v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").n0("分享链接").w0(v2_0), 0, 1, 0);
        String v13_2 = v6_0.n();
        if (v12_0 == 0) {
            v14_0 = 0;
        } else {
            v14_0 = 1;
        }
        int v15_0;
        if (v12_0 == 0) {
            v15_0 = 0;
        } else {
            v15_0 = v12_0.Q0();
        }
        String v9_9 = new StringBuilder();
        v9_9.append("copyLinkNode ");
        v9_9.append(v14_0);
        v9_9.append("  text=");
        v9_9.append(v15_0);
        com.yunke.util.j.a(v13_2, v9_9.toString());
        if (v12_0 == 0) {
            int v15_1;
            v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").n0("分享至").w0(v2_0), 0, v2_0, 0);
            String v13_4 = v6_0.n();
            if (v12_0 == 0) {
                v15_1 = 0;
            } else {
                v15_1 = 1;
            }
            StringBuilder v8_0;
            if (v12_0 == 0) {
                v8_0 = 0;
            } else {
                v8_0 = v12_0.Q0();
            }
            int v11_1 = new StringBuilder();
            v11_1.append("copyLinkNode1 ");
            v11_1.append(v15_1);
            v11_1.append("  text=");
            v11_1.append(v8_0);
            com.yunke.util.j.a(v13_4, v11_1.toString());
        }
        if (v12_0 == 0) {
            long v4_0;
            v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").r0("分享到").w0(v2_0), 0, v2_0, 0);
            String v3_0 = v6_0.n();
            if (v12_0 == 0) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            StringBuilder v8_5;
            if (v12_0 == 0) {
                v8_5 = 0;
            } else {
                v8_5 = v12_0.Q0();
            }
            int v11_4 = new StringBuilder();
            v11_4.append("copyLinkNode1 ");
            v11_4.append(v4_0);
            v11_4.append("  text=");
            v11_4.append(v8_5);
            com.yunke.util.j.a(v3_0, v11_4.toString());
        }
        long v4_2 = "";
        if (!v7_2.d()) {
            StringBuilder v8_6;
            String v3_2 = v6_0.n();
            if (v12_0 == 0) {
                v8_6 = 0;
            } else {
                v8_6 = 1;
            }
            String v9_1;
            if (v12_0 == 0) {
                v9_1 = 0;
            } else {
                String v9_0 = v12_0.u0();
                if (v9_0 == null) {
                } else {
                    v9_1 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v9_0, 0, 0, 2, 0));
                }
            }
            int v11_7 = new StringBuilder();
            v11_7.append("copyLinkNode ");
            v11_7.append(v8_6);
            v11_7.append("  click=");
            v11_7.append(v9_1);
            com.yunke.util.j.a(v3_2, v11_7.toString());
            v0.P0(2500);
            long v1_4 = v0.q("TextView").o0("https").P(2000);
            String v3_4 = v6_0.n();
            if (v1_4 == 0) {
                v2_0 = 0;
            }
            int v6_1;
            if (v1_4 == 0) {
                v6_1 = 0;
            } else {
                v6_1 = v1_4.Q0();
            }
            StringBuilder v8_13 = new StringBuilder();
            v8_13.append("videoShareLinkNode ");
            v8_13.append(v2_0);
            v8_13.append("  ");
            v8_13.append(v6_1);
            com.yunke.util.j.a(v3_4, v8_13.toString());
            if (v1_4 == 0) {
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                v0.P0(1000);
                return "";
            } else {
                long v1_6 = v1_4.Q0();
                if (v1_6 != 0) {
                    v4_2 = v1_6;
                }
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                v0.P0(1500);
                return v4_2;
            }
        } else {
            return "";
        }
    }

    public final void o()
    {
        com.yunke.rpa.api.By v1_0 = 0;
        while (!this.d()) {
            v1_0++;
            this.y();
            com.yunke.rpa.api.By.a.P0(700);
            if (v1_0 >= 5) {
                break;
            }
        }
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        if ((v1_1.q("android.widget.SeekBar").w0(1).P(2000) != null) && (v1_1.R0("更换背景").w0(1).P(1500) != null)) {
            com.yunke.rpa.uni.UiObject v2_13 = v1_1.z("关闭").w0(1).P(1500);
            if (v2_13 != null) {
                if ((!v2_13.isEnabled()) || (!v2_13.isClickable())) {
                    com.yunke.rpa.uni.UiObject.s0(v2_13, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v2_13, 0, 0, 2, 0);
                }
                v1_1.P0(1500);
            }
        }
        return;
    }

    public final Object p(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript$a)) {
            v0_3 = new com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript$a(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript$a) p14);
            Object v1_2 = ((com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript$a) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript$a) p14).e = (v1_2 - -2147483648);
            }
        }
        boolean v2_2;
        Object v10_1;
        Object v14_7;
        Object v14_6 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_6);
                v14_7 = this;
                v2_2 = 0;
                if (!v14_7.d()) {
                    v2_2++;
                    v0_3.a = v14_7;
                    v0_3.b = v2_2;
                    v0_3.e = 1;
                    if (v14_7.z(v0_3) != v1_1) {
                        v10_1 = v14_7;
                        v0_3.a = v10_1;
                        v0_3.b = v2_2;
                        v0_3.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(700, v0_3) != v1_1) {
                            v14_7 = v10_1;
                            if (v2_2 < 5) {
                            } else {
                                Object v14_11 = com.yunke.rpa.api.By.a.q("android.widget.SeekBar").w0(1);
                                v0_3.a = 0;
                                v0_3.e = 3;
                                v14_6 = v14_11.l0(2000, v0_3);
                                if (v14_6 != v1_1) {
                                    if (((com.yunke.rpa.uni.UiObject) v14_6) == null) {
                                    } else {
                                        Object v14_15 = com.yunke.rpa.api.By.a.R0("更换背景").w0(1);
                                        v0_3.e = 4;
                                        v14_6 = v14_15.l0(1500, v0_3);
                                        if (v14_6 != v1_1) {
                                            if (((com.yunke.rpa.uni.UiObject) v14_6) == null) {
                                            } else {
                                                Object v14_19 = com.yunke.rpa.api.By.a.z("关闭").w0(1);
                                                v0_3.e = 5;
                                                v14_6 = v14_19.l0(1500, v0_3);
                                                if (v14_6 != v1_1) {
                                                    Object v14_20 = ((com.yunke.rpa.uni.UiObject) v14_6);
                                                    if (v14_20 == null) {
                                                    } else {
                                                        if ((!v14_20.isEnabled()) || (!v14_20.isClickable())) {
                                                            com.yunke.rpa.uni.UiObject.s0(v14_20, 0, 0, 2, 0);
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject.u(v14_20, 0, 0, 2, 0);
                                                        }
                                                        v0_3.e = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) != v1_1) {
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                }
            case 1:
                v2_2 = v0_3.b;
                v10_1 = ((com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 2:
                v2_2 = v0_3.b;
                v10_1 = ((com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }
}
