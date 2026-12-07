package com.yunke.helper.script.tiktok;
final class TokerTiktokVideoScript$p extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScript c;

    TokerTiktokVideoScript$p(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(4, p2);
        return;
    }

    public final Object a(com.yunke.repository.model.TokerExecuteVideoModel p1, int p2, Integer p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$p v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$p(this.c, p4);
        v2_1.b = p1;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((com.yunke.repository.model.TokerExecuteVideoModel) p1), ((Number) p2).intValue(), ((Integer) p3), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p22)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p22);
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {new com.yunke.helper.newScript.core.ScriptStep$Logic("处理评论区", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$p$a(this.c, ((com.yunke.repository.model.TokerExecuteVideoModel) this.b), 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("滑动到下一个视频", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$p$b(this.c, 0), 0, 0, 0, 0, 60, 0)}));
        }
    }
}
