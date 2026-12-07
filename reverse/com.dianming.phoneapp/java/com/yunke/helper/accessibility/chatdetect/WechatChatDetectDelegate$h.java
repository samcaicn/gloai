package com.yunke.helper.accessibility.chatdetect;
final class WechatChatDetectDelegate$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic String c;
    final synthetic com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate d;

    WechatChatDetectDelegate$h(String p1, com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$h v0_1 = new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$h(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$h) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            if ((this.c.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.e(this.d)))) {
                kotlin.Unit v4_15;
                if (!this.d.C()) {
                    kotlin.Unit v4_13 = this.c.hashCode();
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_4 = new StringBuilder();
                    v0_4.append(" conv=#");
                    v0_4.append(v4_13);
                    v4_15 = v0_4.toString();
                } else {
                    kotlin.Unit v4_17 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.e(this.d);
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_5 = this.c;
                    String v1_3 = new StringBuilder();
                    v1_3.append(" ");
                    v1_3.append(v4_17);
                    v1_3.append(" -> ");
                    v1_3.append(v0_5);
                    v4_15 = v1_3.toString();
                }
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_8 = new StringBuilder();
                v0_8.append("AssistReply [Detect] [CONVERSATION] force-switch");
                v0_8.append(v4_15);
                com.yunke.util.j.d(v0_8.toString());
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.o(this.d, 0);
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.q(this.d, this.c);
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.r(this.d, this.c);
                kotlin.Unit v4_24 = 0;
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_14;
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_13 = com.dianming.phoneapp.MyAccessibilityService.Companion.b();
                if (v0_13 == null) {
                    v0_14 = 0;
                } else {
                    v0_14 = v0_13.getRootInActiveWindow();
                }
                com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_17 = kotlin.Result.constructor-impl(v0_14);
                if (!kotlin.Result.isFailure-impl(v0_17)) {
                    v4_24 = v0_17;
                }
                kotlin.Unit v4_26 = ((android.view.accessibility.AccessibilityNodeInfo) v4_24);
                if (v4_26 != null) {
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_18 = this.d;
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate v0_19 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.p(v0_18, com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.d(v0_18, v4_26));
                    if (v0_19 != null) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_19, this.c)) {
                            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.n(this.d, v4_26, this.c);
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
