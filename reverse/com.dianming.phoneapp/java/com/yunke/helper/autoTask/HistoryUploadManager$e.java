package com.yunke.helper.autoTask;
final class HistoryUploadManager$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic long b;
    final synthetic String c;
    final synthetic String d;
    final synthetic String e;

    HistoryUploadManager$e(long p1, String p3, String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.autoTask.HistoryUploadManager$e(this.b, this.c, this.d, this.e, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.HistoryUploadManager$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            String v4_1 = this.b;
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(v4_1, this) != v0_0) {
                String v1_0 = this.c;
                String v3_0 = this.d;
                String v4_0 = this.e;
                this.a = 2;
                if (com.yunke.helper.autoTask.HistoryUploadManager.a(com.yunke.helper.autoTask.HistoryUploadManager.a, v1_0, v3_0, v4_0, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
