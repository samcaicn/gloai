package com.yunke.home.data;
final class NewAiRepository$businessChatStream$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlinx.coroutines.channels.p $$this$callbackFlow;
    final synthetic retrofit2.Call $call;
    int label;

    public NewAiRepository$businessChatStream$1$1(retrofit2.Call p1, kotlinx.coroutines.channels.p p2, kotlin.coroutines.c p3)
    {
        this.$call = p1;
        this.$$this$callbackFlow = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.NewAiRepository$businessChatStream$1$1(this.$call, this.$$this$callbackFlow, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$businessChatStream$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository$businessChatStream$1$1$a v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p5);
            kotlinx.coroutines.flow.c v5_10 = this.$call.execute();
            if (v5_10.isSuccessful()) {
                kotlinx.coroutines.flow.c v5_2 = ((okhttp3.ResponseBody) v5_10.body());
                if (v5_2 != null) {
                    kotlinx.coroutines.flow.c v5_3 = com.yunke.home.data.BusinessChatStreamParser.a.b(v5_2);
                    com.yunke.home.data.NewAiRepository$businessChatStream$1$1$a v1_4 = new com.yunke.home.data.NewAiRepository$businessChatStream$1$1$a(this.$$this$callbackFlow);
                    this.label = 1;
                    if (v5_3.collect(v1_4, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    this.$$this$callbackFlow.trySend-JP2dKIU(new com.yunke.home.data.b$b("empty body"));
                    return kotlin.l.a;
                }
            } else {
                Object v4_4 = this.$$this$callbackFlow;
                kotlinx.coroutines.flow.c v5_6 = v5_10.code();
                com.yunke.home.data.NewAiRepository$businessChatStream$1$1$a v1_6 = new StringBuilder();
                v1_6.append("HTTP ");
                v1_6.append(v5_6);
                v4_4.trySend-JP2dKIU(new com.yunke.home.data.b$b(v1_6.toString()));
                return kotlin.l.a;
            }
        } else {
            if (v1_3 != 1) {
                Object v4_6 = new IllegalStateException;
                v4_6("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_6;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
