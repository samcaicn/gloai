package com.yunke.helper.script.notification;
final class WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.internal.Ref$IntRef $index;
    int label;

    WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$2(kotlin.jvm.internal.Ref$IntRef p1, kotlin.coroutines.Continuation p2)
    {
        this.$index = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$2(this.$index, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            this.label = 1;
            if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.access$sleepThree(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE, 1000, this) != v0_0) {
                long v1_3 = this.$index.element;
                this.label = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v1_3, this) != v0_0) {
                    this.label = 3;
                    if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.access$sleepThree(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE, 3000, this) == v0_0) {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p7);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p7);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
