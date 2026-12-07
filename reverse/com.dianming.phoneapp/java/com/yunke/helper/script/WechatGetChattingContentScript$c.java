package com.yunke.helper.script;
final class WechatGetChattingContentScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;

    WechatGetChattingContentScript$c(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.WechatGetChattingContentScript$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.WechatGetChattingContentScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            String v0_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "mContext");
            IllegalStateException v4_2 = com.yunke.repository.db.AppDB.Companion.get(v0_4).getGptChatHistoryDao();
            String v0_2 = new com.yunke.repository.db.table.GptChatHistoryModel();
            String v2 = this.c;
            v0_2.setId(this.b);
            v0_2.setChat(v2);
            v0_2.setUserId(com.yunke.helper.script.WechatGetChattingContentScript.b());
            v0_2.setUpdateDate(new java.util.Date());
            v4_2.chatHistoryInsert(v0_2);
            return kotlin.Unit.INSTANCE;
        }
    }
}
