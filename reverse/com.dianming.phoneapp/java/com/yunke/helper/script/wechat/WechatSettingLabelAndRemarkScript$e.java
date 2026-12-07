package com.yunke.helper.script.wechat;
final class WechatSettingLabelAndRemarkScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WechatSettingLabelAndRemarkScript$e(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$e(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("微信", 0);
                this.a = 2;
                if (kotlinx.coroutines.DelayKt.delay(1800, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
