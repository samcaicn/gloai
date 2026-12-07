package com.yunke.helper.newScript.wechat;
final class WechatGroupInformationChangeScript$f$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript b;
    final synthetic com.yunke.common.net.entity.GroupSettingEntity c;

    WechatGroupInformationChangeScript$f$c(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p1, com.yunke.common.net.entity.GroupSettingEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f$c) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.GroupSettingEntity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_4 = this.b;
            com.yunke.common.net.entity.GroupSettingEntity v1_1 = this.c;
            this.a = 1;
            IllegalStateException v4_1 = com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript.a0(v4_4, v1_1, this);
            if (v4_1 != v0_0) {
                return v4_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
