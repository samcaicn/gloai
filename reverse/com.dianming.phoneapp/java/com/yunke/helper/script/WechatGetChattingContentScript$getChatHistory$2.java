package com.yunke.helper.script;
final class WechatGetChattingContentScript$getChatHistory$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    WechatGetChattingContentScript$getChatHistory$2(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.WechatGetChattingContentScript$getChatHistory$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.WechatGetChattingContentScript$getChatHistory$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            String v0_12 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "mContext");
            int v4_3 = com.yunke.repository.db.AppDB.Companion.get(v0_12).getGptChatHistoryDao().getChatHistory(com.yunke.helper.script.WechatGetChattingContentScript.b(), this.b);
            if (android.text.TextUtils.isEmpty(v4_3)) {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前首次，没有数据--");
                return kotlin.Unit.INSTANCE;
            } else {
                String v0_8 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v4_3, new com.yunke.helper.script.WechatGetChattingContentScript$getChatHistory$2$1$type$1().getType()));
                if (v0_8 == null) {
                    return 0;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "fromJson<ArrayList<GptChatRecords>>(it, type)");
                    com.yunke.helper.script.WechatGetChattingContentScript.c(v0_8);
                    String v0_11 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_6 = new StringBuilder();
                    v1_6.append("---lastChatList成功赋值--");
                    v1_6.append(v4_3);
                    com.yunke.util.j.c(v0_11, v1_6.toString());
                    return kotlin.Unit.INSTANCE;
                }
            }
        }
    }
}
