package com.yunke.helper.utils;
final class AppUninstallUsageExample$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;
    final synthetic kotlin.jvm.functions.Function2 c;

    AppUninstallUsageExample$a(android.content.Context p1, kotlin.jvm.functions.Function2 p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.utils.AppUninstallUsageExample$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AppUninstallUsageExample$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.a) {
            case 0:
                kotlin.ResultKt.throwOnFailure(p11);
                com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_5 = System.currentTimeMillis();
                if ((v4_5 - com.yunke.helper.utils.AppUninstallUsageExample.a()) >= 300000) {
                    com.yunke.util.j.a("AppUninstallUsageExample", "应用启动时检查其他应用");
                    if (com.yunke.helper.utils.k.d(this.b)) {
                        com.yunke.helper.utils.AppUninstallUsageExample.b(v4_5);
                        Object v11_34 = com.yunke.helper.utils.AppUninstallUtil.a.e(this.b);
                        if (v11_34.size() > 1) {
                            if (!v11_34.isEmpty()) {
                                com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_18 = v11_34.iterator();
                                while (v4_18.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v4_18.next()).h(), "")) {
                                        com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_19 = v11_34.size();
                                        android.content.Context v5_11 = new StringBuilder();
                                        v5_11.append("发现 ");
                                        v5_11.append(v4_19);
                                        v5_11.append(" 个已安装的管理应用，开始执行卸载");
                                        com.yunke.util.j.a("AppUninstallUsageExample", v5_11.toString());
                                        Object v11_35 = v11_34.iterator();
                                        while (v11_35.hasNext()) {
                                            com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_26 = ((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v11_35.next());
                                            android.content.Context v5_13 = v4_26.f();
                                            com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_27 = v4_26.h();
                                            kotlin.jvm.functions.Function2 v6_7 = new StringBuilder();
                                            v6_7.append("应用: ");
                                            v6_7.append(v5_13);
                                            v6_7.append(", 包名: ");
                                            v6_7.append(v4_27);
                                            com.yunke.util.j.a("AppUninstallUsageExample", v6_7.toString());
                                        }
                                        Object v11_36 = kotlinx.coroutines.Dispatchers.getMain();
                                        com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_24 = new com.yunke.helper.utils.AppUninstallUsageExample$a$e(this.b, "", this.c, 0);
                                        this.a = 5;
                                        if (kotlinx.coroutines.BuildersKt.withContext(v11_36, v4_24, this) != v0_0) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                }
                            } else {
                            }
                            Object v11_2 = new StringBuilder();
                            v11_2.append("指定保留的应用包名 ");
                            v11_2.append("");
                            v11_2.append(" 未安装，无法执行卸载");
                            Object v11_3 = v11_2.toString();
                            com.yunke.util.j.a("AppUninstallUsageExample", v11_3);
                            int v1_1 = kotlinx.coroutines.Dispatchers.getMain();
                            com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_2 = new com.yunke.helper.utils.AppUninstallUsageExample$a$d(this.c, v11_3, 0);
                            this.a = 4;
                            if (kotlinx.coroutines.BuildersKt.withContext(v1_1, v4_2, this) != v0_0) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a("AppUninstallUsageExample", "只安装了一个或没有管理的应用，无需卸载");
                            int v1_2 = kotlinx.coroutines.Dispatchers.getMain();
                            com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_4 = new com.yunke.helper.utils.AppUninstallUsageExample$a$c(this.c, "只安装了一个或没有管理的应用，无需卸载", 0);
                            this.a = 3;
                            if (kotlinx.coroutines.BuildersKt.withContext(v1_2, v4_4, this) != v0_0) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                            }
                        }
                    } else {
                        com.yunke.util.j.a("AppUninstallUsageExample", "非工作手机环境，跳过卸载检查");
                        int v1_3 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_7 = new com.yunke.helper.utils.AppUninstallUsageExample$a$b(this.c, "非工作手机环境，跳过卸载检查", 0);
                        this.a = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v1_3, v4_7, this) != v0_0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                        }
                    }
                } else {
                    long v8_1 = ((300000 - (v4_5 - com.yunke.helper.utils.AppUninstallUsageExample.a())) / ((long) 1000));
                    Object v11_17 = new StringBuilder();
                    v11_17.append("距离上次调用未满5分钟，剩余 ");
                    v11_17.append(v8_1);
                    v11_17.append(" 秒，跳过本次检查");
                    Object v11_18 = v11_17.toString();
                    com.yunke.util.j.a("AppUninstallUsageExample", v11_18);
                    com.yunke.helper.utils.AppUninstallUsageExample$a$e v4_12 = kotlinx.coroutines.Dispatchers.getMain();
                    android.content.Context v5_4 = new com.yunke.helper.utils.AppUninstallUsageExample$a$a(this.c, v11_18, 0);
                    this.a = 1;
                    if (kotlinx.coroutines.BuildersKt.withContext(v4_12, v5_4, this) != v0_0) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(p11);
                return kotlin.Unit.INSTANCE;
            case 2:
                kotlin.ResultKt.throwOnFailure(p11);
                return kotlin.Unit.INSTANCE;
            case 3:
                kotlin.ResultKt.throwOnFailure(p11);
                return kotlin.Unit.INSTANCE;
            case 4:
                kotlin.ResultKt.throwOnFailure(p11);
                return kotlin.Unit.INSTANCE;
            case 5:
                kotlin.ResultKt.throwOnFailure(p11);
                return kotlin.Unit.INSTANCE;
            case 6:
                kotlin.ResultKt.throwOnFailure(p11);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_0;
    }
}
