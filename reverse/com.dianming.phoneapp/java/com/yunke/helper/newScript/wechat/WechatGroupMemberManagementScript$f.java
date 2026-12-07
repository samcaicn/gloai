package com.yunke.helper.newScript.wechat;
final class WechatGroupMemberManagementScript$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript b;
    final synthetic com.yunke.common.net.entity.GroupSettingEntity c;

    WechatGroupMemberManagementScript$f(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p1, com.yunke.common.net.entity.GroupSettingEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$f(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$f) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.T(this.b).clear();
            IllegalStateException v7_3 = com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.T(this.b);
            String v0_2 = com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(this.b, this.c, 0, 0, 6, 0);
            v0_2.setCreateGroupStatus(3);
            v7_3.add(v0_2);
            return kotlin.Unit.INSTANCE;
        }
    }
}
