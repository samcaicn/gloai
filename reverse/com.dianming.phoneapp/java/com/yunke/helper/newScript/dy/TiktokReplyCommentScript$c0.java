package com.yunke.helper.newScript.dy;
final class TiktokReplyCommentScript$c0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic String d;
    final synthetic com.yunke.helper.newScript.dy.TiktokCommentInfo e;
    final synthetic String f;

    TiktokReplyCommentScript$c0(String p1, String p2, String p3, com.yunke.helper.newScript.dy.TiktokCommentInfo p4, String p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c0(this.b, this.c, this.d, this.e, this.f, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.dy.TiktokReplyCommentScript$c0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_2 = this.a;
        try {
            if (v2_2 == null) {
                kotlin.ResultKt.throwOnFailure(p17);
                com.yunke.repository.db.table.TiktokReplyCommentHistoryModel v4_8 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "mContext");
                Object v2_1 = com.yunke.repository.db.AppDB.Companion.get(v4_8).getTiktokReplyCommentHistoryDao();
                String v5_0 = this.b;
                com.yunke.repository.db.table.TiktokReplyCommentHistoryModel v4_1 = com.yunke.login.l0.C().userId;
                String v6 = v4_1;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "try {\n                  …                        }");
                com.yunke.repository.db.table.TiktokReplyCommentHistoryModel v4_6 = new com.yunke.repository.db.table.TiktokReplyCommentHistoryModel(v5_0, v6, this.c, this.d, this.e.f(), this.e.e(), this.f, 0, 128, 0);
                this.a = 1;
                if (v2_1.insert(v4_6, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v2_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p17);
                }
            }
        } catch (String v0_3) {
            Object v2_6 = com.yunke.helper.script.Script.a.n();
            String v0_4 = v0_3.getMessage();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("保存回复历史异常：");
            v3_2.append(v0_4);
            com.yunke.util.j.a(v2_6, v3_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
