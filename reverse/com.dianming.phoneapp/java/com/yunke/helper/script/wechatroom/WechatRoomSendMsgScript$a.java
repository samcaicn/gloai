package com.yunke.helper.script.wechatroom;
final class WechatRoomSendMsgScript$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    WechatRoomSendMsgScript$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$a(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            try {
                int v1_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
                com.yunke.repository.db.table.AppInstanceModel v0_3 = com.yunke.repository.db.AppDB.Companion.get(v1_0).getAppInstanceDao().getAccountsByCategorySelect("微信");
            } catch (com.yunke.repository.db.table.AppInstanceModel v0_6) {
                int v1_5 = com.yunke.helper.script.Script.a.n();
                com.yunke.repository.db.table.AppInstanceModel v0_7 = v0_6.getMessage();
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("获取应用数据失败: ");
                v2_2.append(v0_7);
                com.yunke.util.j.c(v1_5, v2_2.toString());
                return 0;
            }
            if (v0_3 != null) {
                if (!v0_3.isEmpty()) {
                    return ((com.yunke.repository.db.table.AppInstanceModel) v0_3.get(0));
                } else {
                }
            }
            return 0;
        }
    }
}
