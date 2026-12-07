package com.yunke.helper.script.aggregateChat;
final class WechatVideoAggregateChat$p extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AggregateChatModel b;

    WechatVideoAggregateChat$p(com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$p(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.WechatVideoAggregateChat$p) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            long v1_1 = this.b.getIndex();
            this.a = 1;
            if (com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("微信", v1_1, this) != v0_0) {
                this.a = 2;
                if (kotlinx.coroutines.DelayKt.delay(3000, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
