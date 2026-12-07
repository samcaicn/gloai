package com.yunke.helper.script.wework;
final class WeWorkSendMessageFromSearchScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WeWorkSendMessageFromSearchScript$e(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$e(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动企业微信中");
            com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                this.a = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("企业微信", 0, this) == v0_0) {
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
