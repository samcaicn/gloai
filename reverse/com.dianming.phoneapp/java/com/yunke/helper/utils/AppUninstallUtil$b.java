package com.yunke.helper.utils;
final class AppUninstallUtil$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic android.content.Context c;
    final synthetic kotlin.jvm.functions.Function2 d;

    AppUninstallUtil$b(String p1, android.content.Context p2, kotlin.jvm.functions.Function2 p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.utils.AppUninstallUtil$b(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AppUninstallUtil$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.utils.AppUninstallUtil v1_7 = this.a;
        if (v1_7 == null) {
            kotlin.ResultKt.throwOnFailure(p15);
            Object v15_2 = this.b;
            com.yunke.helper.utils.AppUninstallUtil v1_2 = new StringBuilder();
            v1_2.append("开始检查需要卸载的其他应用，保留包名: ");
            v1_2.append(v15_2);
            com.yunke.util.j.a("AppUninstallUtil", v1_2.toString());
            Object v15_18 = com.yunke.helper.utils.AppUninstallUtil.a.e(this.c);
            if (v15_18.size() > 1) {
                com.yunke.helper.utils.AppUninstallUtil v1_10 = v15_18.size();
                String v6_6 = new StringBuilder();
                v6_6.append("发现 ");
                v6_6.append(v1_10);
                v6_6.append(" 个已安装的管理应用");
                com.yunke.util.j.a("AppUninstallUtil", v6_6.toString());
                com.yunke.helper.utils.AppUninstallUtil v1_13 = v15_18.iterator();
                while (v1_13.hasNext()) {
                    String v6_1 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v1_13.next());
                    String v9_0 = v6_1.f();
                    boolean v10_0 = v6_1.h();
                    java.util.Date v11_1 = new java.util.Date(v6_1.g());
                    String v6_3 = new StringBuilder();
                    v6_3.append("应用: ");
                    v6_3.append(v9_0);
                    v6_3.append(", 包名: ");
                    v6_3.append(v10_0);
                    v6_3.append(", 安装时间: ");
                    v6_3.append(v11_1);
                    com.yunke.util.j.a("AppUninstallUtil", v6_3.toString());
                }
                com.yunke.helper.utils.AppUninstallUtil v1_14 = this.b;
                String v6_8 = v15_18.iterator();
                while (v6_8.hasNext()) {
                    String v9_6 = v6_8.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v9_6).h(), v1_14)) {
                    }
                    String v9_7 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v9_6);
                    if (v9_7 != null) {
                        com.yunke.helper.utils.AppUninstallUtil v1_15 = v9_7.f();
                        android.content.Context v5_2 = v9_7.h();
                        String v6_10 = new StringBuilder();
                        v6_10.append("将保留应用: ");
                        v6_10.append(v1_15);
                        v6_10.append(" (");
                        v6_10.append(v5_2);
                        v6_10.append(")");
                        com.yunke.util.j.a("AppUninstallUtil", v6_10.toString());
                        android.content.Context v5_3 = this.c;
                        String v6_12 = this.b;
                        this.a = 3;
                        p15 = com.yunke.helper.utils.AppUninstallUtil.b(com.yunke.helper.utils.AppUninstallUtil.a, v5_3, v6_12, v15_18, this);
                        if (p15 != v0_0) {
                            com.yunke.helper.utils.AppUninstallUtil v1_3 = kotlinx.coroutines.Dispatchers.getMain();
                            kotlin.jvm.functions.Function2 v4_3 = new com.yunke.helper.utils.AppUninstallUtil$b$c(this.d, ((com.yunke.helper.utils.AppUninstallUtil$UninstallResult) p15), 0);
                            this.a = 4;
                            if (kotlinx.coroutines.BuildersKt.withContext(v1_3, v4_3, this) == v0_0) {
                                return v0_0;
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        Object v15_19 = this.b;
                        com.yunke.helper.utils.AppUninstallUtil v1_21 = new StringBuilder();
                        v1_21.append("指定保留的应用包名 ");
                        v1_21.append(v15_19);
                        v1_21.append(" 未找到，操作终止");
                        Object v15_21 = v1_21.toString();
                        com.yunke.util.j.a("AppUninstallUtil", v15_21);
                        com.yunke.helper.utils.AppUninstallUtil v1_22 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.utils.AppUninstallUtil$b$b v3_1 = new com.yunke.helper.utils.AppUninstallUtil$b$b(this.d, v15_21, 0);
                        this.a = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v1_22, v3_1, this) != v0_0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v0_0;
                        }
                    }
                }
                v9_6 = 0;
            } else {
                com.yunke.util.j.a("AppUninstallUtil", "只安装了一个或没有管理的应用，无需卸载");
                com.yunke.helper.utils.AppUninstallUtil v1_1 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.helper.utils.AppUninstallUtil$b$b v3_3 = new com.yunke.helper.utils.AppUninstallUtil$b$a(this.d, "只安装了一个或没有管理的应用，无需卸载", 0);
                this.a = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v1_1, v3_3, this) != v0_0) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v0_0;
                }
            }
        } else {
            if (v1_7 == 1) {
                kotlin.ResultKt.throwOnFailure(p15);
                return kotlin.Unit.INSTANCE;
            } else {
                if (v1_7 == 2) {
                    kotlin.ResultKt.throwOnFailure(p15);
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (v1_7 == 3) {
                        kotlin.ResultKt.throwOnFailure(p15);
                    } else {
                        if (v1_7 == 4) {
                            kotlin.ResultKt.throwOnFailure(p15);
                        } else {
                            if (v1_7 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p15);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
