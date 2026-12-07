package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$11$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity c;

    HomeTaskDetailsActivity$initLiveData$11$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$11$1 v0_1 = new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$11$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$11$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p4);
                com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v4_10 = ((kotlinx.coroutines.CoroutineScope) this.b);
                this.b = v4_10;
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(30000, this) != v0_0) {
                    v0_1 = v4_10;
                    kotlinx.coroutines.CoroutineScopeKt.ensureActive(v0_1);
                    com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v4_4 = com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.O(this.c);
                    if (v4_4 != null) {
                        v4_4.t();
                    }
                    if (!com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.L(this.c)) {
                        com.yunke.common.util.a.b(this.c, "生成超时");
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                    kotlin.ResultKt.throwOnFailure(p4);
                }
            }
        } catch (java.util.concurrent.CancellationException) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
