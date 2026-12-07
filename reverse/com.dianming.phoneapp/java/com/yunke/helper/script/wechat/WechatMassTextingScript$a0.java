package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$a0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript b;

    WechatMassTextingScript$a0(com.yunke.helper.script.wechat.WechatMassTextingScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(4, p2);
        return;
    }

    public final Object a(int p1, int p2, Integer p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.wechat.WechatMassTextingScript$a0(this.b, p4).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((Number) p1).intValue(), ((Number) p2).intValue(), ((Integer) p3), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p14);
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {new com.yunke.helper.newScript.core.ScriptStep$Logic("累积选择标签直到达上限或全部完成", new com.yunke.helper.script.wechat.WechatMassTextingScript$a0$a(this.b, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("点击选中按钮进入发送页", new com.yunke.helper.script.wechat.WechatMassTextingScript$a0$b(this.b, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("发送本批内容", new com.yunke.helper.script.wechat.WechatMassTextingScript$a0$c(this.b, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("返回新建群发页", new com.yunke.helper.script.wechat.WechatMassTextingScript$a0$d(this.b, 0), 0, 0, 0, 0, 60, 0)}));
        }
    }
}
