package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$w extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    TiktokReplyCommentScript$w(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$w(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$w) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                StringBuilder v1_6 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "mContext");
                kotlin.Unit v5_2 = com.yunke.repository.db.AppDB.Companion.get(v1_6).getTiktokReplyCommentHistoryDao();
                this.a = 1;
                p5 = v5_2.deleteOlderThan(90, this);
                if (p5 != v0_0) {
                    kotlin.Unit v5_6 = ((Number) p5).intValue();
                    if (v5_6 > null) {
                        String v0_5 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v1_5 = new StringBuilder();
                        v1_5.append("清理过期回复历史 ");
                        v1_5.append(v5_6);
                        v1_5.append(" 条");
                        com.yunke.util.j.a(v0_5, v1_5.toString());
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (kotlin.Unit v5_7) {
            String v0_3 = com.yunke.helper.script.Script.a.n();
            kotlin.Unit v5_8 = v5_7.getMessage();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("清理回复历史异常：");
            v1_3.append(v5_8);
            com.yunke.util.j.a(v0_3, v1_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
