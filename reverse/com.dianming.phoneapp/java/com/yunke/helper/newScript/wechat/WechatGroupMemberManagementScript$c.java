package com.yunke.helper.newScript.wechat;
final class WechatGroupMemberManagementScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript b;
    final synthetic com.yunke.common.net.entity.GroupSettingEntity c;

    WechatGroupMemberManagementScript$c(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p1, com.yunke.common.net.entity.GroupSettingEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$c) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            if (!com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.S(this.b)) {
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.T(this.b).add(0, com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.j0(this.b, this.c, 3, 0, 4, 0));
            } else {
                com.yunke.util.j.c(this.b.v(), "---群级失败兜底：本群已有成功成员，不记addMember=3---");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
