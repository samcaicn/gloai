package com.yunke.helper.utils;
public final class AppUninstallUtil {
    public static final com.yunke.helper.utils.AppUninstallUtil a = None;
    private static final String b = "AppUninstallUtil";
    private static final String[] c;
    public static final int d;

    static AppUninstallUtil()
    {
        com.yunke.helper.utils.AppUninstallUtil.a = new com.yunke.helper.utils.AppUninstallUtil();
        String v3 = "com.wxz.jd";
        String v5 = "com.yk.zxy";
        String v7 = "com.market.cloudhub";
        com.yunke.helper.utils.AppUninstallUtil.c = new String[] {"com.yunke.helper", "com.novo.ai"});
        com.yunke.helper.utils.AppUninstallUtil.d = 8;
        return;
    }

    private AppUninstallUtil()
    {
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.utils.AppUninstallUtil p0, android.content.Context p1, String p2, String p3)
    {
        return p0.n(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.helper.utils.AppUninstallUtil p0, android.content.Context p1, String p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return p0.s(p1, p2, p3, p4);
    }

    private final long g(android.content.pm.PackageInfo p8)
    {
        long v0_0 = p8.firstInstallTime;
        StringBuilder v2_0 = p8.lastUpdateTime;
        if (v0_0 <= 315532800000) {
            if (v2_0 <= 315532800000) {
                com.yunke.util.j.a("AppUninstallUtil", "安装时间均异常，使用当前时间作为备选");
                return System.currentTimeMillis();
            } else {
                String v8_2 = new java.util.Date(v0_0);
                long v0_3 = new java.util.Date(v2_0);
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("firstInstallTime异常(");
                v1_1.append(v8_2);
                v1_1.append(")，使用lastUpdateTime: ");
                v1_1.append(v0_3);
                com.yunke.util.j.a("AppUninstallUtil", v1_1.toString());
                return v2_0;
            }
        } else {
            String v8_7 = new java.util.Date(v0_0);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("使用firstInstallTime: ");
            v2_2.append(v8_7);
            com.yunke.util.j.a("AppUninstallUtil", v2_2.toString());
            return v0_0;
        }
    }

    public static synthetic void k(com.yunke.helper.utils.AppUninstallUtil p1, android.content.Context p2, String p3, java.util.List p4, kotlin.jvm.functions.Function2 p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.j(p2, p3, p4, p5);
        return;
    }

    public static synthetic boolean m(com.yunke.helper.utils.AppUninstallUtil p0, android.content.Context p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.l(p1, p2, p3);
    }

    private final boolean n(android.content.Context p7, String p8, String p9)
    {
        String v4_6 = new StringBuilder();
        v4_6.append("开始卸载应用: ");
        v4_6.append(p9);
        v4_6.append(" (");
        v4_6.append(p8);
        v4_6.append(")");
        com.yunke.util.j.a("AppUninstallUtil", v4_6.toString());
        if (com.yunke.helper.utils.k.f()) {
            com.yunke.util.WorkPhonePermissionsUtil.a.f(p7, p8);
            String v7_2 = new StringBuilder();
            v7_2.append("已发送卸载请求: ");
            v7_2.append(p9);
            v7_2.append(" (");
            v7_2.append(p8);
            v7_2.append(")");
            com.yunke.util.j.a("AppUninstallUtil", v7_2.toString());
            return 1;
        } else {
            com.yunke.util.j.a("AppUninstallUtil", "非工作手机环境，无法使用工作手机卸载方式");
            return 0;
        }
    }

    public static synthetic void r(com.yunke.helper.utils.AppUninstallUtil p0, android.content.Context p1, String p2, kotlin.jvm.functions.Function2 p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.p(p1, p2, p3);
        return;
    }

    private final Object s(android.content.Context p4, String p5, java.util.List p6, kotlin.coroutines.Continuation p7)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.utils.AppUninstallUtil$c(p6, p5, p4, 0), p7);
    }

    public final com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo c(android.content.Context p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "packageName");
        try {
            int v5_10 = p5.getPackageManager();
            String v1_6 = v5_10.getPackageInfo(p6, 0);
            int v5_2 = v5_10.getApplicationLabel(v1_6.applicationInfo).toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "packageInfo");
            return new com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo(p6, this.g(v1_6), v5_2);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            int v5_7 = new StringBuilder();
            v5_7.append("应用未安装: ");
            v5_7.append(p6);
            com.yunke.util.j.a("AppUninstallUtil", v5_7.toString());
            return 0;
        } catch (int v5_3) {
            int v5_4 = v5_3.getMessage();
            StringBuilder v6_2 = new StringBuilder();
            v6_2.append("获取应用信息时发生异常: ");
            v6_2.append(v5_4);
            com.yunke.util.j.a("AppUninstallUtil", v6_2.toString());
            return 0;
        }
    }

    public final String d(android.content.Context p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        String v11_4 = this.e(p11);
        if (!v11_4.isEmpty()) {
            String v11_1 = kotlin.collections.CollectionsKt.sortedWith(v11_4, new com.yunke.helper.utils.AppUninstallUtil$getInstalledAppsInfo$$inlined$sortedBy$1());
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("已安装的管理应用 (按安装时间排序):");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "append(value)");
            v2_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "append(\'\\n\')");
            String v11_2 = v11_1.iterator();
            int v4_0 = 0;
            while (v11_2.hasNext()) {
                StringBuilder v5_1 = v11_2.next();
                int v6 = (v4_0 + 1);
                if (v4_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                StringBuilder v5_2 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v5_1);
                int v4_1 = v5_2.f();
                String v7_0 = v5_2.h();
                StringBuilder v8_1 = new StringBuilder();
                v8_1.append(v6);
                v8_1.append(". ");
                v8_1.append(v4_1);
                v8_1.append(" (");
                v8_1.append(v7_0);
                v8_1.append(")");
                v2_2.append(v8_1.toString());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "append(value)");
                v2_2.append(10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "append(\'\\n\')");
                int v4_6 = new java.util.Date(v5_2.g());
                StringBuilder v5_4 = new StringBuilder();
                v5_4.append("   安装时间: ");
                v5_4.append(v4_6);
                v2_2.append(v5_4.toString());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "append(value)");
                v2_2.append(10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "append(\'\\n\')");
                v4_0 = v6;
            }
            String v11_3 = v2_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "StringBuilder().apply(builderAction).toString()");
            return v11_3;
        } else {
            return "未发现已安装的管理应用";
        }
    }

    public final java.util.List e(android.content.Context p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        android.content.pm.PackageManager v12_1 = p12.getPackageManager();
        String[] v2 = com.yunke.helper.utils.AppUninstallUtil.c;
        int v3 = v2.length;
        int v5 = 0;
        while (v5 < v3) {
            String v6_0 = v2[v5];
            try {
                StringBuilder v7_0 = v12_1.getPackageInfo(v6_0, 0);
                String v8_2 = v12_1.getApplicationLabel(v7_0.applicationInfo).toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "packageInfo");
                v1_2.add(new com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo(v6_0, com.yunke.helper.utils.AppUninstallUtil.a.g(v7_0), v8_2));
                StringBuilder v7_4 = new StringBuilder();
                v7_4.append("发现已安装的管理应用: ");
                v7_4.append(v8_2);
                v7_4.append(" (");
                v7_4.append(v6_0);
                v7_4.append(")");
                com.yunke.util.j.a("AppUninstallUtil", v7_4.toString());
            } catch (android.content.pm.PackageManager$NameNotFoundException) {
                StringBuilder v7_7 = new StringBuilder();
                v7_7.append("应用未安装: ");
                v7_7.append(v6_0);
                com.yunke.util.j.a("AppUninstallUtil", v7_7.toString());
            }
            v5++;
        }
        return v1_2;
    }

    public final String[] f()
    {
        return ((String[]) com.yunke.helper.utils.AppUninstallUtil.c.clone());
    }

    public final boolean h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return kotlin.collections.ArraysKt.contains(com.yunke.helper.utils.AppUninstallUtil.c, p2);
    }

    public final boolean i(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            String v6_7 = this.e(p6);
            int v3_0 = 1;
        } catch (String v6_1) {
            String v6_2 = v6_1.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("检查卸载需求时发生异常: ");
            v2_1.append(v6_2);
            com.yunke.util.j.a("AppUninstallUtil", v2_1.toString());
            return 0;
        }
        if (v6_7.size() <= 1) {
            v3_0 = 0;
        } else {
        }
        String v6_4 = v6_7.size();
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("检查卸载需求 - 已安装管理应用数量: ");
        v2_3.append(v6_4);
        v2_3.append(", 需要卸载: ");
        v2_3.append(v3_0);
        com.yunke.util.j.a("AppUninstallUtil", v2_3.toString());
        return v3_0;
    }

    public final void j(android.content.Context p9, String p10, java.util.List p11, kotlin.jvm.functions.Function2 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "keepPackageName");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.utils.AppUninstallUtil$a(p11, p9, p10, p12, 0), 3, 0);
        return;
    }

    public final boolean l(android.content.Context p6, String p7, java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "keepPackageName");
        if (p8 == null) {
            p8 = this.e(p6);
        }
        if ((p8 == null) || (!p8.isEmpty())) {
            int v6_2 = p8.iterator();
            while (v6_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v6_2.next()).h(), p7)) {
                    if ((p8 == null) || (!p8.isEmpty())) {
                        int v6_4 = p8.iterator();
                        int v2_5 = 0;
                        while (v6_4.hasNext()) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v6_4.next()).h(), p7)) {
                                v2_5++;
                                if (v2_5 < 0) {
                                    kotlin.collections.CollectionsKt.throwCountOverflow();
                                }
                            }
                            int v6_10 = new StringBuilder();
                            v6_10.append("指定保留的应用包名 ");
                            v6_10.append(p7);
                            v6_10.append(" 未安装，无需卸载");
                            com.yunke.util.j.a("AppUninstallUtil", v6_10.toString());
                            return 0;
                        }
                    } else {
                        v2_5 = 0;
                    }
                    int v6_5;
                    if (v2_5 <= 0) {
                        v6_5 = 0;
                    } else {
                        v6_5 = 1;
                    }
                    String v8_1 = p8.size();
                    StringBuilder v3_6 = new StringBuilder();
                    v3_6.append("检查卸载需求 - 已安装管理应用数量: ");
                    v3_6.append(v8_1);
                    v3_6.append(", 保留应用: ");
                    v3_6.append(p7);
                    v3_6.append(", 需要卸载其他应用数量: ");
                    v3_6.append(v2_5);
                    v3_6.append(", 需要卸载: ");
                    v3_6.append(v6_5);
                    com.yunke.util.j.a("AppUninstallUtil", v3_6.toString());
                    return v6_5;
                }
            }
        } else {
        }
        v6_10 = new StringBuilder();
        v6_10.append("指定保留的应用包名 ");
        v6_10.append(p7);
        v6_10.append(" 未安装，无需卸载");
        com.yunke.util.j.a("AppUninstallUtil", v6_10.toString());
        return 0;
    }

    public final boolean o(android.content.Context p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "context");
        com.yunke.util.j.a("AppUninstallUtil", "开始检查需要卸载的早期应用");
        String v2_10 = this.e(p14);
        int v4_0 = 1;
        if (v2_10.size() > 1) {
            StringBuilder v3_3 = kotlin.collections.CollectionsKt.sortedWith(v2_10, new com.yunke.helper.utils.AppUninstallUtil$uninstallEarlierApps$$inlined$sortedBy$1());
            String v2_2 = v2_10.size();
            int v5_4 = new StringBuilder();
            v5_4.append("发现 ");
            v5_4.append(v2_2);
            v5_4.append(" 个已安装的管理应用");
            com.yunke.util.j.a("AppUninstallUtil", v5_4.toString());
            String v2_5 = v3_3.iterator();
            while (v2_5.hasNext()) {
                int v5_9 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v2_5.next());
                StringBuilder v6_0 = v5_9.f();
                String v7_0 = v5_9.h();
                com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo v8_1 = new java.util.Date(v5_9.g());
                int v5_1 = new StringBuilder();
                v5_1.append("应用: ");
                v5_1.append(v6_0);
                v5_1.append(", 包名: ");
                v5_1.append(v7_0);
                v5_1.append(", 安装时间: ");
                v5_1.append(v8_1);
                com.yunke.util.j.a("AppUninstallUtil", v5_1.toString());
            }
            String v2_7 = (v3_3.size() - 1);
            int v5_6 = 0;
            while (v5_6 < v2_7) {
                com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo v8_3 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v3_3.get(v5_6));
                String v9_2 = v8_3.f();
                String v10 = v8_3.h();
                StringBuilder v11_1 = new StringBuilder();
                v11_1.append("准备卸载早期安装的应用: ");
                v11_1.append(v9_2);
                v11_1.append(" (");
                v11_1.append(v10);
                v11_1.append(")");
                com.yunke.util.j.a("AppUninstallUtil", v11_1.toString());
                if (!this.n(p14, v8_3.h(), v8_3.f())) {
                    int v4_1 = v8_3.f();
                    StringBuilder v6_9 = new StringBuilder();
                    v6_9.append("卸载应用失败: ");
                    v6_9.append(v4_1);
                    com.yunke.util.j.a("AppUninstallUtil", v6_9.toString());
                    v4_0 = 0;
                }
                v5_6++;
            }
            String v14_6 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) kotlin.collections.CollectionsKt.last(v3_3));
            String v2_9 = v14_6.f();
            String v14_7 = v14_6.h();
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("保留最新安装的应用: ");
            v3_5.append(v2_9);
            v3_5.append(" (");
            v3_5.append(v14_7);
            v3_5.append(")");
            com.yunke.util.j.a("AppUninstallUtil", v3_5.toString());
            return v4_0;
        } else {
            com.yunke.util.j.a("AppUninstallUtil", "只安装了一个或没有管理的应用，无需卸载");
            return 1;
        }
    }

    public final void p(android.content.Context p8, String p9, kotlin.jvm.functions.Function2 p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "keepPackageName");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.utils.AppUninstallUtil$b(p9, p8, p10, 0), 3, 0);
        return;
    }

    public final boolean q(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "keepPackageName");
        try {
            this.p(p2, p3, 0);
            return 1;
        } catch (int v2_5) {
            int v2_1 = v2_5.getMessage();
            String v3_2 = new StringBuilder();
            v3_2.append("启动卸载流程时发生异常: ");
            v3_2.append(v2_1);
            com.yunke.util.j.a("AppUninstallUtil", v3_2.toString());
            return 0;
        }
    }
}
