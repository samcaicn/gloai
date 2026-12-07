package com.yunke.helper.script.growupnew;
final class TiktokGrowSearchVideoScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    TiktokGrowSearchVideoScript$c(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.growupnew.TiktokGrowSearchVideoScript$c(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.growupnew.TiktokGrowSearchVideoScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p8);
            com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
            if (this.b != null) {
                this.a = 2;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, this) != v0_0) {
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", this.b.getIndex());
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                this.a = 1;
                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, this) != v0_0) {
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
                    return kotlin.Unit.INSTANCE;
                }
            }
            return v0_0;
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p8);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
