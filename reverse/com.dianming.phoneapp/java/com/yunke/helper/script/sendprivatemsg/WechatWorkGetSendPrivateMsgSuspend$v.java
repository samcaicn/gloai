package com.yunke.helper.script.sendprivatemsg;
final class WechatWorkGetSendPrivateMsgSuspend$v extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    WechatWorkGetSendPrivateMsgSuspend$v(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$v(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$v) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            if (this.b != null) {
                this.a = 3;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(this) == v0_0) {
                    return v0_0;
                }
            } else {
                this.a = 1;
                if (com.yunke.helper.utils.AppUtils.a.y(this) != v0_0) {
                    this.a = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p6);
            } else {
                if (v1_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(p6);
                } else {
                    if (v1_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p6);
                    }
                }
            }
        }
        String v0_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
        IllegalStateException v6_9 = com.yunke.helper.utils.AppUtils.a.k(v0_2);
        String v0_4 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("appVersion:");
        v1_3.append(v6_9);
        com.yunke.util.j.a(v0_4, v1_3.toString());
        StringBuilder v1_6 = new StringBuilder();
        v1_6.append("已装版本：企业微信V");
        v1_6.append(v6_9);
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.n(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend.a, v1_6.toString());
        return kotlin.Unit.INSTANCE;
    }
}
