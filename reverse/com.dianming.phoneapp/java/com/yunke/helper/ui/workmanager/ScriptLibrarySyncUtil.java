package com.yunke.helper.ui.workmanager;
public final class ScriptLibrarySyncUtil {
    public static final com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil a = None;
    private static final long b = 1800000;
    private static final long c = 300000;
    public static final int d;

    static ScriptLibrarySyncUtil()
    {
        com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a = new com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil();
        return;
    }

    private ScriptLibrarySyncUtil()
    {
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil p0, android.content.Context p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.d(p1, p2);
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil p0, android.content.Context p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.g(p1, p2);
        return;
    }

    public final boolean a(android.content.Context p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        if (!android.text.TextUtils.isEmpty(com.yunke.login.l0.C().userId)) {
            String v4_0 = com.yunke.common.utils.b0.f("key_script_library_last_sync_time", 0);
            if (v4_0 != 0) {
                long v6;
                String v11_4 = com.yunke.common.utils.b0.b("key_script_library_last_sync_interrupted", 0);
                if (v11_4 == null) {
                    v6 = 1800000;
                } else {
                    v6 = 300000;
                }
                String v11_5;
                if (v11_4 == null) {
                    v11_5 = "30min";
                } else {
                    v11_5 = "5min(重试)";
                }
                long v8_1 = (System.currentTimeMillis() - v4_0);
                if (v8_1 >= v6) {
                    long v8_2 = (v8_1 / ((long) 1000));
                    StringBuilder v0_2 = new StringBuilder();
                    v0_2.append("---ScriptLibrarySyncUtil---距上次同步 ");
                    v0_2.append(v8_2);
                    v0_2.append("s，可以同步（阈值 ");
                    v0_2.append(v11_5);
                    v0_2.append("）");
                    com.yunke.util.j.c("ScriptLibrary", v0_2.toString());
                    return 1;
                } else {
                    long v8_3 = (v8_1 / ((long) 1000));
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("---ScriptLibrarySyncUtil---距上次同步 ");
                    v2_4.append(v8_3);
                    v2_4.append("s，不足 ");
                    v2_4.append(v11_5);
                    v2_4.append("，跳过");
                    com.yunke.util.j.c("ScriptLibrary", v2_4.toString());
                    return 0;
                }
            } else {
                com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncUtil---从未同步过，可以同步");
                return 1;
            }
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncUtil---用户ID为空，不能同步");
            return 0;
        }
    }

    public final void b(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.d(p2, 0);
        return;
    }

    public final void c(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        if (com.yunke.common.utils.b0.b("key_script_library_last_sync_interrupted", 0)) {
            com.yunke.common.utils.b0.p("key_script_library_last_sync_interrupted", 0);
            com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncUtil---同步正常完成，清除中断标志");
        }
        return;
    }

    public final void d(android.content.Context p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        if (p7 == null) {
            p7 = com.yunke.login.l0.C().userId;
        }
        if (!android.text.TextUtils.isEmpty(p7)) {
            try {
                String v6_2 = com.yunke.repository.db.AppDB.Companion.get(p6).getScriptLibraryDao();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "targetUserId");
                String v6_3 = v6_2.deleteAllUserData(p7);
                String v0_5 = ((Number) v6_3.component1()).intValue();
                int v2_2 = ((Number) v6_3.component2()).intValue();
                String v6_6 = ((Number) v6_3.component3()).intValue();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("---ScriptLibrarySyncUtil---清空用户数据完成，userId=");
                v3_1.append(p7);
                v3_1.append(", 删除内容数=");
                v3_1.append(v0_5);
                v3_1.append(", 删除关键词数=");
                v3_1.append(v2_2);
                v3_1.append(", 删除组数=");
                v3_1.append(v6_6);
                com.yunke.util.j.c("ScriptLibrary", v3_1.toString());
                return;
            } catch (String v6_8) {
                String v6_9 = v6_8.getMessage();
                StringBuilder v7_6 = new StringBuilder();
                v7_6.append("---ScriptLibrarySyncUtil---清空用户数据异常：");
                v7_6.append(v6_9);
                com.yunke.util.j.c("ScriptLibrary", v7_6.toString());
                return;
            }
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncUtil---用户ID为空，无法清空数据");
            return;
        }
    }

    public final void f(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.common.utils.b0.p("key_script_library_last_sync_interrupted", 1);
        com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncUtil---标记同步中断，下次间隔降为 5 分钟");
        return;
    }

    public final void g(android.content.Context p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            boolean v1_4 = new StringBuilder();
            v1_4.append("---ScriptLibrarySyncUtil---账号切换，开始清理数据userid=");
            v1_4.append(p5);
            com.yunke.util.j.a("清空话术库数据库", v1_4.toString());
        } catch (Exception) {
            return;
        }
        if (android.text.TextUtils.isEmpty(p5)) {
            String v5_2 = com.yunke.login.l0.C().userId;
            if (!android.text.TextUtils.isEmpty(v5_2)) {
                this.d(p4, v5_2);
            }
        } else {
            this.d(p4, p5);
        }
        this.j(p4);
        com.yunke.util.j.a("清空话术库数据库", "---ScriptLibrarySyncUtil---账号切换清理完成");
        return;
    }

    public final void i(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        String v0_2 = System.currentTimeMillis();
        com.yunke.common.utils.b0.r("key_script_library_last_sync_time", v0_2);
        String v3_3 = com.yunke.common.utils.e.K(v0_2);
        String v0_4 = new StringBuilder();
        v0_4.append("---ScriptLibrarySyncUtil---记录同步时间：");
        v0_4.append(v3_3);
        com.yunke.util.j.c("ScriptLibrary", v0_4.toString());
        return;
    }

    public final void j(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.common.utils.b0.r("key_script_library_last_sync_time", 0);
        com.yunke.common.utils.b0.p("key_script_library_last_sync_interrupted", 0);
        com.yunke.util.j.c("ScriptLibrary", "---ScriptLibrarySyncUtil---重置同步时间");
        return;
    }

    public final void k(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        if (com.yunke.login.l0.C().userId != null) {
            android.content.Intent v0_12 = com.yunke.login.l0.C().userId;
            Class v1_1 = com.yunke.repository.db.AppDB.Companion.get(p4).getScriptLibraryDao();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "userId");
            if (v1_1.getScriptLibraryCount(v0_12) <= 0) {
                com.yunke.util.j.c("ScriptLibrary", "---数据库中没有数据，开始同步");
                this.i(p4);
                p4.startService(new android.content.Intent(p4, com.yunke.helper.service.ScriptLibrarySyncService));
            } else {
                if (this.a(p4)) {
                    com.yunke.util.j.c("ScriptLibrary", "---当前有数据且间隔已满 30 分钟，开始同步");
                    this.i(p4);
                    p4.startService(new android.content.Intent(p4, com.yunke.helper.service.ScriptLibrarySyncService));
                    return;
                } else {
                    com.yunke.util.j.c("ScriptLibrary", "---当前有数据且距上次同步不足 30 分钟，不用去同步");
                    return;
                }
            }
        }
        return;
    }
}
