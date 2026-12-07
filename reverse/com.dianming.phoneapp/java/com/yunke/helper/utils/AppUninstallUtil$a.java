package com.yunke.helper.utils;
final class AppUninstallUtil$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic android.content.Context c;
    final synthetic String d;
    final synthetic kotlin.jvm.functions.Function2 e;

    AppUninstallUtil$a(java.util.List p1, android.content.Context p2, String p3, kotlin.jvm.functions.Function2 p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.utils.AppUninstallUtil$a(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AppUninstallUtil$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.MainCoroutineDispatcher v1_7 = this.a;
        int v6 = 1;
        if (v1_7 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            Object v12_1 = this.b;
            if (v12_1 == null) {
                v12_1 = com.yunke.helper.utils.AppUninstallUtil.a.e(this.c);
            }
            kotlinx.coroutines.MainCoroutineDispatcher v1_6 = this.d;
            if ((v12_1 == null) || (!v12_1.isEmpty())) {
                com.yunke.helper.utils.AppUninstallUtil$a$b v7_2 = v12_1.iterator();
                while (v7_2.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v7_2.next()).h(), v1_6)) {
                        int v9;
                        kotlinx.coroutines.MainCoroutineDispatcher v1_8 = this.d;
                        if ((v12_1 == null) || (!v12_1.isEmpty())) {
                            kotlin.jvm.functions.Function2 v8_6 = v12_1.iterator();
                            v9 = 0;
                            while (v8_6.hasNext()) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v8_6.next()).h(), v1_8)) {
                                    v9++;
                                    if (v9 < 0) {
                                        kotlin.collections.CollectionsKt.throwCountOverflow();
                                    }
                                }
                                kotlinx.coroutines.MainCoroutineDispatcher v1_15 = this.d;
                                com.yunke.helper.utils.AppUninstallUtil$a$a v3_6 = new StringBuilder();
                                v3_6.append("指定保留的应用包名 ");
                                v3_6.append(v1_15);
                                v3_6.append(" 未安装，无需卸载");
                                com.yunke.util.j.a("AppUninstallUtil", v3_6.toString());
                                kotlinx.coroutines.MainCoroutineDispatcher v1_0 = kotlinx.coroutines.Dispatchers.getMain();
                                com.yunke.helper.utils.AppUninstallUtil$a$a v3_1 = new com.yunke.helper.utils.AppUninstallUtil$a$a(this.e, v12_1, 0);
                                this.a = 1;
                                if (kotlinx.coroutines.BuildersKt.withContext(v1_0, v3_1, this) != v0_0) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v0_0;
                                }
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            v9 = 0;
                        }
                        if (v9 <= 0) {
                            v6 = 0;
                        } else {
                        }
                        kotlinx.coroutines.MainCoroutineDispatcher v1_9 = v12_1.size();
                        com.yunke.helper.utils.AppUninstallUtil$a$b v7_4 = this.d;
                        kotlin.jvm.functions.Function2 v8_8 = new StringBuilder();
                        v8_8.append("检查卸载需求 - 已安装管理应用数量: ");
                        v8_8.append(v1_9);
                        v8_8.append(", 保留应用: ");
                        v8_8.append(v7_4);
                        v8_8.append(", 需要卸载其他应用数量: ");
                        v8_8.append(v9);
                        v8_8.append(", 需要卸载: ");
                        v8_8.append(v6);
                        com.yunke.util.j.a("AppUninstallUtil", v8_8.toString());
                        kotlinx.coroutines.MainCoroutineDispatcher v1_14 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.utils.AppUninstallUtil$a$b v7_6 = new com.yunke.helper.utils.AppUninstallUtil$a$b(this.e, v6, v12_1, 0);
                        this.a = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v1_14, v7_6, this) != v0_0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v0_0;
                        }
                    }
                }
            } else {
            }
        } else {
            if (v1_7 == 1) {
                kotlin.ResultKt.throwOnFailure(p12);
                return kotlin.Unit.INSTANCE;
            } else {
                if (v1_7 == 2) {
                    kotlin.ResultKt.throwOnFailure(p12);
                } else {
                    if (v1_7 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p12);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
