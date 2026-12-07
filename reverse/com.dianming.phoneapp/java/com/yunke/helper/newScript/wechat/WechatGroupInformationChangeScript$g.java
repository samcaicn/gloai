package com.yunke.helper.newScript.wechat;
final class WechatGroupInformationChangeScript$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript b;

    WechatGroupInformationChangeScript$g(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.GroupSettingEntity p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$g) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$g(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.common.net.entity.GroupSettingEntity) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript.Y(this.b, "当前群处理失败，回微信首页复位");
            com.yunke.helper.script.util.WechatScriptUtil.a.h0();
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
