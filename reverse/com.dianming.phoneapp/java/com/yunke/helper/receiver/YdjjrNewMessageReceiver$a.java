package com.yunke.helper.receiver;
final class YdjjrNewMessageReceiver$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.receiver.YdjjrNewMessageReceiver b;
    final synthetic String c;
    final synthetic String d;
    final synthetic String e;
    final synthetic int f;
    final synthetic String g;
    final synthetic String h;
    final synthetic long i;

    YdjjrNewMessageReceiver$a(com.yunke.helper.receiver.YdjjrNewMessageReceiver p1, String p2, String p3, String p4, int p5, String p6, String p7, long p8, kotlin.coroutines.Continuation p10)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        this.h = p7;
        this.i = p8;
        super(2, p10);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p12, kotlin.coroutines.Continuation p13)
    {
        return new com.yunke.helper.receiver.YdjjrNewMessageReceiver$a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, p13);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.receiver.YdjjrNewMessageReceiver$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.AiAnalysisHistoryChatsModel v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            kotlin.Unit v12_5 = this.b;
            com.yunke.repository.db.table.AiAnalysisHistoryChatsModel v1_2 = new com.yunke.repository.db.table.AiAnalysisHistoryChatsModel();
            String v4_0 = this.d;
            String v5 = this.e;
            int v6 = this.f;
            String v7 = this.g;
            String v8 = this.h;
            long v9 = this.i;
            v1_2.setUserId(this.c);
            v1_2.setType("message_reply_ajkm");
            v1_2.setThirdUserId(v4_0);
            v1_2.setThirdUserNickName("移动经纪人");
            String v3_3 = new StringBuilder();
            v3_3.append(v5);
            v3_3.append("&&");
            v3_3.append(v6);
            v1_2.setThirdFriendId(v3_3.toString());
            v1_2.setThirdFriendNickName(v7);
            v1_2.setContent(v8);
            v1_2.setTime(v9);
            v1_2.setRole("friend");
            this.a = 1;
            if (v12_5.d(v1_2, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p12);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
