package com.yunke.helper.newScript.wechat;
final class WechatGroupMemberManagementScript$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;
    synthetic Object b;
    synthetic int c;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript d;

    WechatGroupMemberManagementScript$b(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(3, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.GroupFriendsEntity p3, int p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b v0_1 = new com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript$b(this.d, p5);
        v0_1.b = p3;
        v0_1.c = p4;
        return v0_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.common.net.entity.GroupFriendsEntity) p1), ((Number) p2).intValue(), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            com.yunke.common.net.entity.GroupFriendsEntity v1_0 = ((com.yunke.common.net.entity.GroupFriendsEntity) this.b);
            int v2 = this.c;
            if (v2 == 1) {
                com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.d0(this.d, 1);
            }
            com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.T(this.d).add(com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScript.o0(this.d, v1_0, v2, 0, 4, 0));
            return kotlin.Unit.INSTANCE;
        }
    }
}
