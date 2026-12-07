package com.yunke.helper.autoTask;
public final class AiOpenUtil {
    public static final com.yunke.helper.autoTask.AiOpenUtil a;
    private static long b;
    private static final java.util.concurrent.atomic.AtomicBoolean c;
    public static final int d;

    static AiOpenUtil()
    {
        com.yunke.helper.autoTask.AiOpenUtil.a = new com.yunke.helper.autoTask.AiOpenUtil();
        com.yunke.helper.autoTask.AiOpenUtil.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.autoTask.AiOpenUtil.d = 8;
        return;
    }

    private AiOpenUtil()
    {
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean a()
    {
        return com.yunke.helper.autoTask.AiOpenUtil.c;
    }

    public static synthetic Object i(com.yunke.helper.autoTask.AiOpenUtil p0, android.content.Context p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.h(p1, p2, p3);
    }

    private final boolean j()
    {
        if ((System.currentTimeMillis() - com.yunke.helper.autoTask.AiOpenUtil.b) >= 6000) {
            if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                String v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
                if (!android.text.TextUtils.isEmpty(v0_5)) {
                    String v0_7 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                    if (v0_7 == null) {
                        com.yunke.util.j.a("AutoTaskQueueService--Ai", "没有启动托管");
                    } else {
                        if ((v0_7.g() != null) && (com.yunke.helper.UiApp.mContext != null)) {
                            Class v3_3 = v0_7.g();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
                            if (v3_3.booleanValue()) {
                                String v0_10 = v0_7.f();
                                if ((v0_10 == null) || (com.yunke.common.utils.e.u(v0_10.getWorkStart(), v0_10.getWorkEnd()))) {
                                    com.yunke.util.j.a("AutoTaskQueueService--Ai", "启动托管");
                                    com.yunke.util.TaskAutoManager.a.v(0);
                                    android.content.Intent v2_7 = new android.content.Intent();
                                    v2_7.putExtra("type", "startTask");
                                    v2_7.putExtra("isFromMqtt", 0);
                                    v2_7.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                                    com.yunke.helper.UiApp.mContext.startService(v2_7);
                                    return 1;
                                } else {
                                    com.yunke.util.j.a("AutoTaskQueueService--Ai", "超出执行时间范围");
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final void b(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.autoTask.AiOpenUtil$a(p8, 0), 3, 0);
        return;
    }

    public final void c()
    {
        com.yunke.util.j.d("---checkFileEx------");
        if ((com.yunke.common.utils.b0.b("key_motorola", 0)) && (com.yunke.helper.autoTask.AiOpenUtil.c.compareAndSet(0, 1))) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.autoTask.AiOpenUtil$b(0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final long d()
    {
        return com.yunke.helper.autoTask.AiOpenUtil.b;
    }

    public final Object e(android.content.Context p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.AiOpenUtil$c(p4, 0), p5);
    }

    public final Object f(android.content.Context p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.AiOpenUtil$d(p4, 0), p5);
    }

    public final Object g(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.AiOpenUtil$e(0), p4);
    }

    public final Object h(android.content.Context p6, boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.autoTask.AiOpenUtil$f v0_2;
        if (!(p8 instanceof com.yunke.helper.autoTask.AiOpenUtil$f)) {
            v0_2 = new com.yunke.helper.autoTask.AiOpenUtil$f(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiOpenUtil$f) p8);
            Object v1_2 = ((com.yunke.helper.autoTask.AiOpenUtil$f) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiOpenUtil$f) p8).c = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.CoroutineDispatcher v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.autoTask.AiOpenUtil$g v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                kotlinx.coroutines.CoroutineDispatcher v8_2 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.autoTask.AiOpenUtil$g v2_2 = new com.yunke.helper.autoTask.AiOpenUtil$g(p7, p6, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v8_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object k(kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.task.TaskId v0_3;
        if (!(p5 instanceof com.yunke.helper.autoTask.AiOpenUtil$h)) {
            v0_3 = new com.yunke.helper.autoTask.AiOpenUtil$h(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.autoTask.AiOpenUtil$h) p5);
            Object v1_2 = ((com.yunke.helper.autoTask.AiOpenUtil$h) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiOpenUtil$h) p5).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            v5_1 = this.g(v0_3);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.helper.task.TaskId.get().isDBTLive = ((Boolean) v5_1).booleanValue();
        return kotlin.Unit.INSTANCE;
    }

    public final Object l(android.content.Context p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.autoTask.AiOpenUtil$i)) {
            v0_2 = new com.yunke.helper.autoTask.AiOpenUtil$i(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiOpenUtil$i) p7);
            Object v1_2 = ((com.yunke.helper.autoTask.AiOpenUtil$i) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiOpenUtil$i) p7).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.autoTask.AiOpenUtil$j v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                com.yunke.util.j.d("---ssssssssss---scrollUnlockDevice");
                StringBuilder v7_3 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.autoTask.AiOpenUtil$j v2_2 = new com.yunke.helper.autoTask.AiOpenUtil$j(p6, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v7_3, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (String v6_4) {
            String v6_5 = v6_4.getMessage();
            StringBuilder v7_6 = new StringBuilder();
            v7_6.append("---解锁异常--");
            v7_6.append(v6_5);
            com.yunke.util.j.d(v7_6.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void m(long p1)
    {
        com.yunke.helper.autoTask.AiOpenUtil.b = p1;
        return;
    }

    public final void n(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.j.d("---启动透明Activity解锁---");
        StringBuilder v0_5 = new android.content.Intent(p4, com.yunke.helper.ui.UnlockTransparentActivity);
        v0_5.addFlags(268435456);
        v0_5.addFlags(67108864);
        if (android.os.Build$VERSION.SDK_INT >= 29) {
            v0_5.addFlags(32768);
        }
        p4.startActivity(v0_5);
        return;
    }
}
