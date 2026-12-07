package com.yunke.helper.script.wechatroom;
final class WechatRoomSendMsgScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    WechatRoomSendMsgScript$e(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$e(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_2 = this.b;
        if (v1_2 == null) {
            Object v6_2;
            kotlin.ResultKt.throwOnFailure(p6);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
            Object v6_1 = this.c;
            if (v6_1 == null) {
                v6_2 = 0;
            } else {
                v6_2 = v6_1.getIndex();
            }
            v1_1 = v6_2;
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            this.a = v1_1;
            this.b = 1;
            if (com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.d(com.yunke.helper.script.wechatroom.WechatRoomSendMsgScript.a, 1000, this) != v0_0) {
                this.b = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v1_1, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = this.a;
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
