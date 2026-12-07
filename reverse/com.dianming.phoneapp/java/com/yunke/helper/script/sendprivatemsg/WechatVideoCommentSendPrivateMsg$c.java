package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel b;

    WechatVideoCommentSendPrivateMsg$c(com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$c(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            String v1_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
            String v0_3 = com.yunke.repository.db.AppDB.Companion.get(v1_0).getAppInstanceDao().getAccountsByCategorySelect("微信");
            if (v0_3 != null) {
                if (!v0_3.isEmpty()) {
                    String v1_3 = v0_3.size();
                    StringBuilder v2_1 = 0;
                    while (v2_1 < v1_3) {
                        com.yunke.repository.db.table.AppInstanceModel v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_3.get(v2_1));
                        if (v3_1 != null) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getThirdUserId(), v3_1.getAccount())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getThirdUserNickName(), v3_1.getName())) {
                                    v2_1++;
                                } else {
                                }
                            }
                            String v0_6 = com.yunke.helper.script.Script.a.n();
                            String v1_5 = com.yunke.util.GsonUtils.a.d(v3_1);
                            StringBuilder v2_3 = new StringBuilder();
                            v2_3.append("找到匹配的微信账号: ");
                            v2_3.append(v1_5);
                            com.yunke.util.j.a(v0_6, v2_3.toString());
                            return v3_1;
                        }
                    }
                    return 0;
                } else {
                }
            }
            return 0;
        }
    }
}
