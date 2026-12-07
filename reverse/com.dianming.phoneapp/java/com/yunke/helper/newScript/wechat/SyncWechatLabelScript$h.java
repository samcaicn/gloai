package com.yunke.helper.newScript.wechat;
final class SyncWechatLabelScript$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.SyncWechatLabelScript c;

    SyncWechatLabelScript$h(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.SyncWechatLabelScript$h) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$h v0_1 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$h(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$h v7;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            long v1_2 = this.c;
            kotlin.Unit v11_1 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) this.b).getCustomerWechatAlias();
            com.yunke.helper.script.util.WechatScriptUtil v4_1 = new StringBuilder();
            v4_1.append("处理 ");
            v4_1.append(v11_1);
            v4_1.append(" 失败，执行复位操作");
            com.yunke.helper.newScript.wechat.SyncWechatLabelScript.U(v1_2, v4_1.toString());
            this.a = 1;
            v7 = this;
            if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, this, 2, 0) != v0_0) {
                v7.a = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p11);
                v7 = this;
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p11);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
