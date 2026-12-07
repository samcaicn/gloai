package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel b;
    final synthetic String c;

    WechatVideoCommentSendPrivateMsg$e(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$e(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            try {
                return com.yunke.helper.autoTask.AiTaskAutoUtil.a.F(this.b.getThirdUserId(), this.b.getThirdUserNickName(), this.c);
            } catch (int v4_2) {
                String v0_3 = com.yunke.helper.script.Script.a.n();
                int v4_3 = v4_2.getMessage();
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("获取新任务数据失败: ");
                v1_3.append(v4_3);
                com.yunke.util.j.c(v0_3, v1_3.toString());
                return 0;
            }
        }
    }
}
