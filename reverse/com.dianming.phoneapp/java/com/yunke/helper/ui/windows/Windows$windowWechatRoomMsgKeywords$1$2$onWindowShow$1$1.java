package com.yunke.helper.ui.windows;
final class Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.hjq.window.n b;
    final synthetic com.yunke.repository.db.table.WechatRoomMsgModel c;

    Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1(com.hjq.window.n p1, com.yunke.repository.db.table.WechatRoomMsgModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            this.b.j();
            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1$1(this.c, 0), "微信群@消息", com.yunke.helper.ui.windows.Windows$windowWechatRoomMsgKeywords$1$2$onWindowShow$1$1$2.a);
            return kotlin.Unit.INSTANCE;
        }
    }
}
