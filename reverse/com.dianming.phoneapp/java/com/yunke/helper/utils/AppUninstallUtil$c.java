package com.yunke.helper.utils;
final class AppUninstallUtil$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic java.util.List c;
    final synthetic String d;
    final synthetic android.content.Context e;

    AppUninstallUtil$c(java.util.List p1, String p2, android.content.Context p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.utils.AppUninstallUtil$c v0_1 = new com.yunke.helper.utils.AppUninstallUtil$c(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AppUninstallUtil$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_14;
        String v0_7;
        String v0_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_11 = this.a;
        String v4_0 = 1;
        try {
            if (v2_11 == null) {
                kotlin.ResultKt.throwOnFailure(p20);
                String v5_0 = ((kotlinx.coroutines.CoroutineScope) this.b);
                com.yunke.util.j.a("AppUninstallUtil", "开始异步卸载其他应用");
                com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_1 = this.c;
                String v6_4 = this.d;
                int v11_1 = new java.util.ArrayList();
                com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_4 = v2_1.iterator();
                while (v2_4.hasNext()) {
                    int v7_6 = v2_4.next();
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v7_6).h(), v6_4)) {
                        v11_1.add(v7_6);
                    }
                }
                if (!v11_1.isEmpty()) {
                    com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_10 = v11_1.size();
                    String v6_13 = new StringBuilder();
                    v6_13.append("需要卸载的应用数量: ");
                    v6_13.append(v2_10);
                    com.yunke.util.j.a("AppUninstallUtil", v6_13.toString());
                    com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_13 = this.e;
                    java.util.ArrayList v12_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_1, 10));
                    java.util.Iterator v13_0 = v11_1.iterator();
                    while (v13_0.hasNext()) {
                        v12_1.add(kotlinx.coroutines.BuildersKt.async$default(v5_0, 0, 0, new com.yunke.helper.utils.AppUninstallUtil$c$a(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) v13_0.next()), v2_13, 0), 3, 0));
                    }
                    this.b = v11_1;
                    this.a = 1;
                    v2_14 = kotlinx.coroutines.AwaitKt.awaitAll(v12_1, this);
                    if (v2_14 != v0_6) {
                        v0_7 = v11_1;
                    } else {
                        return v0_6;
                    }
                } else {
                    return new com.yunke.helper.utils.AppUninstallUtil$UninstallResult(1, "没有需要卸载的应用", 0, 0, 12, 0);
                }
            } else {
                if (v2_11 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_7 = ((java.util.List) this.b);
                    kotlin.ResultKt.throwOnFailure(p20);
                    v2_14 = p20;
                }
            }
        } catch (String v0_4) {
            String v0_5 = v0_4.getMessage();
            com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_6 = new StringBuilder();
            v2_6.append("异步卸载过程中发生异常: ");
            v2_6.append(v0_5);
            int v7_1 = v2_6.toString();
            com.yunke.util.j.a("AppUninstallUtil", v7_1);
            return new com.yunke.helper.utils.AppUninstallUtil$UninstallResult(0, v7_1, 0, 0, 12, 0);
        }
        int v7_0;
        com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_17 = ((java.util.List) v2_14);
        if ((v2_17 == null) || (!v2_17.isEmpty())) {
            String v6_0 = v2_17.iterator();
            v7_0 = 0;
            while (v6_0.hasNext()) {
                if (((Boolean) v6_0.next()).booleanValue()) {
                    v7_0++;
                    if (v7_0 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v7_0 = 0;
        }
        if ((v2_17 == null) || (!v2_17.isEmpty())) {
            String v6_2 = v2_17.iterator();
            int v8_4 = 0;
            while (v6_2.hasNext()) {
                if (!((Boolean) v6_2.next()).booleanValue()) {
                    v8_4++;
                    if (v8_4 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v8_4 = 0;
        }
        if ((v2_17 == null) || (!v2_17.isEmpty())) {
            com.yunke.helper.utils.AppUninstallUtil$UninstallResult v2_2 = v2_17.iterator();
            while (v2_2.hasNext()) {
                if (!((Boolean) v2_2.next()).booleanValue()) {
                    v4_0 = 0;
                    break;
                }
            }
        } else {
        }
        String v0_2;
        if (v4_0 == null) {
            String v0_1 = new StringBuilder();
            v0_1.append("部分应用卸载操作执行失败 (成功: ");
            v0_1.append(v7_0);
            v0_1.append(", 失败: ");
            v0_1.append(v8_4);
            v0_1.append(")");
            v0_2 = v0_1.toString();
        } else {
            String v0_3 = v0_7.size();
            String v5_4 = new StringBuilder();
            v5_4.append("所有应用卸载操作执行成功 (");
            v5_4.append(v7_0);
            v5_4.append("/");
            v5_4.append(v0_3);
            v5_4.append(")");
            v0_2 = v5_4.toString();
        }
        com.yunke.util.j.a("AppUninstallUtil", v0_2);
        return new com.yunke.helper.utils.AppUninstallUtil$UninstallResult(v4_0, v0_2, v7_0, v8_4);
    }
}
