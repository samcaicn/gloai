package com.yunke.helper.newScript.wechat;
final class WechatGroupPicker$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;

    WechatGroupPicker$c(kotlin.coroutines.Continuation p2)
    {
        super(3, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.GroupFriendsEntity p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.wechat.WechatGroupPicker$c(p3).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.common.net.entity.GroupFriendsEntity) p1), ((String) p2), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return kotlin.Unit.INSTANCE;
        }
    }
}
