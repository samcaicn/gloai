package com.yunke.helper.autoTask;
final class AiAutoDBUtil$getNotReplyMessageWechatVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    AiAutoDBUtil$getNotReplyMessageWechatVideo$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageWechatVideo$1(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageWechatVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.Unit v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        retrofit2.Call v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(2500, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        com.yunke.helper.autoTask.AiAutoDBUtil.d();
        retrofit2.Call v1_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
        kotlin.Unit v0_4 = com.yunke.repository.db.AppDB.Companion.get(v1_1).getWechatVideoCommentMessageReplyDao();
        retrofit2.Call v1_3 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getNotNullAPPUser().userId");
        retrofit2.Call v1_4 = v0_4.getMessagesByStatus(0, v1_3);
        StringBuilder v2_5 = new java.util.ArrayList();
        retrofit2.Call v1_5 = v1_4.iterator();
        while (v1_5.hasNext()) {
            com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageWechatVideo$1$1$1 v3_3 = v1_5.next();
            if (!com.yunke.helper.autoTask.AiAutoDBUtil.h().contains(((String) v3_3))) {
                v2_5.add(v3_3);
            }
        }
        if (v2_5.isEmpty()) {
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.helper.autoTask.AiAutoDBUtil.h().addAll(v2_5);
            com.yunke.common.net.d.witchNewWxz().j1(v2_5).enqueue(new com.yunke.helper.autoTask.AiAutoDBUtil$getNotReplyMessageWechatVideo$1$1$1(v2_5, v0_4));
            return kotlin.Unit.INSTANCE;
        }
    }
}
