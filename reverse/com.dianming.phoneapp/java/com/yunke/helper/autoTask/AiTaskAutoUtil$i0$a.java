package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$i0$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    AiTaskAutoUtil$i0$a(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$i0$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$i0$a) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_0 = com.yunke.util.GsonUtils.a.d(this.b);
            com.yunke.repository.db.table.AppInstanceModel v3_0 = this.c;
            this.a = 1;
            IllegalStateException v5_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.a.b0(v1_0, v3_0, this);
            if (v5_1 != v0_0) {
                return v5_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
