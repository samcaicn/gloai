package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$m extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.dy.TiktokReplyCommentScript c;

    TiktokReplyCommentScript$m(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(4, p2);
        return;
    }

    public final Object a(String p1, int p2, Integer p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript$m v2_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$m(this.c, p4);
        v2_1.b = p1;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((String) p1), ((Number) p2).intValue(), ((Integer) p3), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p10);
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic("进入主页匹配视频回复评论", new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$m$a(this.c, ((String) this.b), 0), 0, 0, 0, 0, 60, 0));
        }
    }
}
