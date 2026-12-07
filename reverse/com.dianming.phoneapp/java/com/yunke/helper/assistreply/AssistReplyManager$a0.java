package com.yunke.helper.assistreply;
final class AssistReplyManager$a0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;

    AssistReplyManager$a0(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.assistreply.AssistReplyManager$a0 v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$a0(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$a0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.yunke.helper.assistreply.AssistReplyManager v8_17;
        com.yunke.helper.assistreply.session.StartChecker v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v1_1 = this.a;
        com.yunke.helper.assistreply.session.StartCheckResult$Proceed v4_0 = 0;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                this.b = ((kotlinx.coroutines.CoroutineScope) this.b);
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(300, this) != v0_0) {
                    com.yunke.helper.assistreply.AssistReplyManager v8_5;
                    com.yunke.helper.assistreply.AssistReplyManager v8_4 = com.yunke.helper.assistreply.AssistReplyManager.l();
                    if (v8_4 == null) {
                        v8_5 = 0;
                    } else {
                        v8_5 = v8_4.p();
                    }
                    if (v8_5 == com.yunke.helper.assistreply.session.AssistSessionState.d) {
                        try {
                            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().X();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (com.yunke.helper.assistreply.AssistReplyManager v8_9) {
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_9));
                        }
                        com.yunke.helper.assistreply.AssistReplyManager v8_12 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                        this.b = 0;
                        this.a = 2;
                        p8 = v8_12.S(this);
                        if (p8 != v0_0) {
                            v8_17 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) p8));
                            if (kotlin.Result.isFailure-impl(v8_17)) {
                                v8_17 = 0;
                            }
                            com.yunke.helper.assistreply.session.StartChecker v0_4;
                            com.yunke.helper.assistreply.AssistReplyManager v8_19 = ((com.yunke.helper.accessibility.chatdetect.ChatPageInfo) v8_17);
                            com.yunke.helper.assistreply.session.StartChecker v0_3 = com.yunke.helper.assistreply.AssistReplyManager.l();
                            if (v0_3 == null) {
                                v0_4 = 0;
                            } else {
                                v0_4 = v0_3.p();
                            }
                            if (v0_4 == com.yunke.helper.assistreply.session.AssistSessionState.d) {
                                if (v8_19 != null) {
                                    com.yunke.helper.assistreply.session.StartChecker v0_5 = com.yunke.helper.assistreply.AssistReplyManager.g();
                                    if (v0_5 != null) {
                                        com.yunke.helper.assistreply.session.StartChecker v0_6 = v0_5.e();
                                        if (v0_6 != null) {
                                            v0_6.e(v8_19.j());
                                        }
                                    }
                                }
                                if (v8_19 != null) {
                                    v4_0 = com.yunke.helper.assistreply.AssistReplyManager.m().a(v8_19);
                                }
                                if ((v4_0 instanceof com.yunke.helper.assistreply.session.StartCheckResult$Proceed)) {
                                    com.yunke.util.j.d("AssistReply [CHECK] 重测解锁 WAIT_FOR_BOTTOM（主动探测）");
                                    com.yunke.helper.assistreply.AssistReplyManager.d(com.yunke.helper.assistreply.AssistReplyManager.a, ((com.yunke.helper.assistreply.session.StartCheckResult$Proceed) v4_0));
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return v0_0;
                        }
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.ResultKt.throwOnFailure(p8);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p8);
                    }
                }
            }
        } catch (com.yunke.helper.assistreply.AssistReplyManager v8_15) {
            v8_17 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_15));
        }
        return kotlin.Unit.INSTANCE;
    }
}
