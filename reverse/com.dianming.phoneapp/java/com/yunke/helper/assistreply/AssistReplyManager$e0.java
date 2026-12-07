package com.yunke.helper.assistreply;
final class AssistReplyManager$e0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    long b;
    int c;
    private synthetic Object d;

    AssistReplyManager$e0(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.assistreply.AssistReplyManager$e0 v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$e0(p3);
        v0_1.d = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$e0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p19)
    {
        String v11_4;
        String v9_0;
        String v11_9;
        String v9_2;
        long v12_4;
        Throwable v0_14;
        Throwable v0_0;
        Throwable v0_11;
        long v12_3;
        String v10_0;
        String v9_5;
        long v12_5;
        Throwable v0_21;
        String v2_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v0_22 = this.c;
        try {
            if (v0_22 == null) {
                kotlin.ResultKt.throwOnFailure(p19);
                v0_0 = ((kotlinx.coroutines.CoroutineScope) this.d);
                v9_0 = 0;
                String v10_11;
                if (((com.yunke.helper.assistreply.model.AssistUiState) com.yunke.helper.assistreply.AssistReplyManager.n().getValue()).k() != com.yunke.helper.assistreply.session.AssistSessionState.i) {
                    v10_11 = 2000;
                } else {
                    v10_11 = 5000;
                }
                this.d = v0_0;
                this.a = v9_0;
                this.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(v10_11, this) != v2_0) {
                    String v10_13 = com.yunke.helper.assistreply.AssistReplyManager.l();
                    if (v10_13 != null) {
                        if (!com.yunke.helper.assistreply.AssistReplyManager.a.Y().contains(v10_13.p())) {
                            if ((v9_0 % 5) != 0) {
                                String v9_1 = v0_0;
                                String v10_6 = (v9_0 + 1);
                                try {
                                    Throwable v0_5 = kotlin.Result.constructor-impl(com.dianming.phoneapp.MyAccessibilityService.Companion.b());
                                } catch (Throwable v0_6) {
                                    v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
                                }
                                if (kotlin.Result.isFailure-impl(v0_5)) {
                                    v0_5 = 0;
                                }
                                if (v0_5 != null) {
                                    String v11_3 = android.os.SystemClock.elapsedRealtime();
                                    try {
                                        Throwable v0_9 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                                        this.d = v9_1;
                                        this.a = v10_6;
                                        this.b = v11_3;
                                        this.c = 3;
                                        v0_11 = v0_9.W(this);
                                    } catch (Throwable v0_12) {
                                        v12_4 = v9_1;
                                        v11_4 = v10_6;
                                        v9_2 = v11_3;
                                        v0_14 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_12));
                                        if (kotlin.Result.isFailure-impl(v0_14)) {
                                            v0_14 = 0;
                                        }
                                        Throwable v0_16 = ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v0_14);
                                        long v14_1 = (android.os.SystemClock.elapsedRealtime() - v9_2);
                                        this.d = v12_4;
                                        this.a = v11_4;
                                        this.c = 4;
                                        if (com.yunke.helper.assistreply.AssistReplyManager.p(com.yunke.helper.assistreply.AssistReplyManager.a, v0_16, v14_1, this) != v2_0) {
                                            v9_0 = v11_4;
                                            v0_0 = v12_4;
                                        }
                                    }
                                    if (v0_11 != v2_0) {
                                        v12_4 = v9_1;
                                        v11_4 = v10_6;
                                        v9_2 = v11_3;
                                        v0_14 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v0_11));
                                    }
                                } else {
                                    com.yunke.helper.assistreply.AssistReplyManager.E((com.yunke.helper.assistreply.AssistReplyManager.f() + 1));
                                    if (com.yunke.helper.assistreply.AssistReplyManager.f() < 3) {
                                        v0_0 = v9_1;
                                        v9_0 = v10_6;
                                    } else {
                                        com.yunke.helper.assistreply.AssistReplyManager.o(com.yunke.helper.assistreply.AssistReplyManager.a, "无障碍服务停止", "辅助已结束");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            } else {
                                v10_0 = android.os.SystemClock.elapsedRealtime();
                                long v12_7 = com.yunke.helper.assistreply.AssistReplyManager.i();
                                if (v12_7 == 0) {
                                    v12_3 = 0;
                                    com.yunke.helper.assistreply.AssistReplyManager v13_1 = (android.os.SystemClock.elapsedRealtime() - v10_0);
                                    if (v13_1 > 100) {
                                        String v10_4 = new StringBuilder();
                                        v10_4.append("AssistReply [Probe] 权限快查=");
                                        v10_4.append(v13_1);
                                        v10_4.append("ms（>100 AppOps binder 慢）");
                                        com.yunke.util.j.d(v10_4.toString());
                                    }
                                    if (v12_3 == 0) {
                                    } else {
                                        com.yunke.helper.assistreply.AssistReplyManager.o(com.yunke.helper.assistreply.AssistReplyManager.a, "悬浮窗权限回收", "悬浮窗权限被收回，辅助已结束");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    com.yunke.helper.assistreply.AssistReplyManager v13_4 = kotlinx.coroutines.Dispatchers.getIO();
                                    long v14_3 = new com.yunke.helper.assistreply.AssistReplyManager$e0$a(v12_7, 0);
                                    this.d = v0_0;
                                    this.a = v9_0;
                                    this.b = v10_0;
                                    this.c = 2;
                                    v12_5 = kotlinx.coroutines.BuildersKt.withContext(v13_4, v14_3, this);
                                    if (v12_5 != v2_0) {
                                        v11_9 = v0_0;
                                        v0_21 = v9_0;
                                        v9_5 = v10_0;
                                        v9_0 = v0_21;
                                        v0_0 = v11_9;
                                        v10_0 = v9_5;
                                        if ((((Boolean) v12_5).booleanValue() ^ 1) != 1) {
                                        } else {
                                            v12_3 = 1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (v0_22 == 1) {
                    Throwable v0_10 = this.a;
                    String v9_4 = ((kotlinx.coroutines.CoroutineScope) this.d);
                    kotlin.ResultKt.throwOnFailure(p19);
                    v9_0 = v0_10;
                    v0_0 = v9_4;
                } else {
                    if (v0_22 == 2) {
                        v9_5 = this.b;
                        v0_21 = this.a;
                        v11_9 = ((kotlinx.coroutines.CoroutineScope) this.d);
                        kotlin.ResultKt.throwOnFailure(p19);
                        v12_5 = p19;
                    } else {
                        if (v0_22 == 3) {
                            v9_2 = this.b;
                            v11_4 = this.a;
                            v12_4 = ((kotlinx.coroutines.CoroutineScope) this.d);
                            kotlin.ResultKt.throwOnFailure(p19);
                            v0_11 = p19;
                        } else {
                            if (v0_22 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                Throwable v0_26 = this.a;
                                String v9_7 = ((kotlinx.coroutines.CoroutineScope) this.d);
                                kotlin.ResultKt.throwOnFailure(p19);
                                v9_0 = v0_26;
                                v0_0 = v9_7;
                            }
                        }
                    }
                }
            }
        } catch (Throwable v0_12) {
        }
        return v2_0;
    }
}
