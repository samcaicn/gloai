package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$n extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.newScript.dy.TiktokReplyCommentScript b;

    TiktokReplyCommentScript$n(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final Object a(String p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$n) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$n(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((String) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_4 = this.b;
            this.a = 1;
            if (com.yunke.helper.newScript.dy.TiktokReplyCommentScript.d0(v4_4, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
