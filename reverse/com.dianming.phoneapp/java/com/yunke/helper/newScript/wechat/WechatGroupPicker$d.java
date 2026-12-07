package com.yunke.helper.newScript.wechat;
final class WechatGroupPicker$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic kotlin.jvm.functions.Function3 c;
    final synthetic com.yunke.common.net.entity.GroupFriendsEntity d;

    WechatGroupPicker$d(kotlin.jvm.functions.Function3 p1, com.yunke.common.net.entity.GroupFriendsEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final Object a(String p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatGroupPicker$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.wechat.WechatGroupPicker$d v0_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$d(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((String) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.functions.Function3 v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_6 = ((String) this.b);
            kotlin.jvm.functions.Function3 v1_1 = this.c;
            com.yunke.common.net.entity.GroupFriendsEntity v3 = this.d;
            this.a = 1;
            if (v1_1.invoke(v3, v5_6, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
