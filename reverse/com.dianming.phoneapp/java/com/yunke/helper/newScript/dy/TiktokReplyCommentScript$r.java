package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$r extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    TiktokReplyCommentScript$r(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$r(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$r) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        int v2 = 1;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            Boolean v5_2 = com.yunke.repository.db.AppDB.Companion.get(v1_2).getTiktokReplyCommentHistoryDao();
            String v1_0 = this.b;
            this.a = 1;
            p5 = v5_2.countByKey(v1_0, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        if (((Number) p5).intValue() <= 0) {
            v2 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2);
    }
}
