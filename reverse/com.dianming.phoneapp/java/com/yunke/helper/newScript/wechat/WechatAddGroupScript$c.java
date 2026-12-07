package com.yunke.helper.newScript.wechat;
final class WechatAddGroupScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.newScript.wechat.WechatAddGroupScript b;
    final synthetic com.yunke.common.net.entity.GroupSettingEntity c;

    WechatAddGroupScript$c(com.yunke.helper.newScript.wechat.WechatAddGroupScript p1, com.yunke.common.net.entity.GroupSettingEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.wechat.WechatAddGroupScript$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$c) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            if (!com.yunke.helper.newScript.wechat.WechatAddGroupScript.V(this.b)) {
                kotlin.Unit v4_3 = com.yunke.helper.newScript.wechat.WechatAddGroupScript.W(this.b);
                com.yunke.common.net.request.GroupOperateLogsBody v0_2 = new com.yunke.common.net.request.GroupOperateLogsBody();
                int v1_0 = this.c;
                v0_2.setOperateObjectType(1);
                v0_2.setObjectId(kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_0.getId()));
                v0_2.setCreateGroupStatus(1);
                v0_2.setAddMemberStatus(3);
                v4_3.add(0, v0_2);
            } else {
                com.yunke.util.j.c(this.b.v(), "---群级失败兜底：本群已有成功成员，不记addMember=3---");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
