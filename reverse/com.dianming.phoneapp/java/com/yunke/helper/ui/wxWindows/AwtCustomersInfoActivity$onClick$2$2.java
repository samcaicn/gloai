package com.yunke.helper.ui.wxWindows;
final class AwtCustomersInfoActivity$onClick$2$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity b;

    AwtCustomersInfoActivity$onClick$2$2(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onClick$2$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onClick$2$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.AwtWxBody v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        com.yunke.util.LogUtils.a.c("-----forActivityResult---延迟两秒去刷新一下子");
        kotlin.Unit v4_5 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.Q(this.b);
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v0_3 = this.b;
        com.yunke.common.net.request.AwtWxBody v1_2 = new com.yunke.common.net.request.AwtWxBody();
        String v2_1 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.N(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        com.yunke.common.net.request.AwtWxBody v1_3 = v1_2.alias(v2_1.getCustomerWechatAlias());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "AwtWxBody().alias(mWxBody!!.customerWechatAlias)");
        v4_5.a(v0_3, v1_3);
        return kotlin.Unit.INSTANCE;
    }
}
