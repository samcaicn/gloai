package com.yunke.helper.ui.wxWindows;
final class WechatLastMessageResultActivity$quickShare$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity b;
    final synthetic String c;

    WechatLastMessageResultActivity$quickShare$1(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$quickShare$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$quickShare$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            Object v5_12 = com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.N(this.b);
            if ((v5_12 == 1) || ((v5_12 == 2) || (v5_12 == 3))) {
                Object v5_2 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                String v1_1 = this.c;
                v5_2.setType("1");
                v5_2.setContent(v1_1);
                Object v5_4 = com.yunke.util.GsonUtils.a.d(kotlin.collections.CollectionsKt.listOf(v5_2));
                int v2_3 = com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.N(this.b);
                this.a = 1;
                if (com.yunke.helper.script.ChatContentScript.a.k(v5_4, v2_3, this) != v0_0) {
                    return "";
                }
            } else {
                String v1_4 = this.c;
                Boolean v3_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                this.a = 2;
                if (com.yunke.helper.script.util.WechatChattingManager.a.a0(v1_4, v3_0, this) != v0_0) {
                    return "";
                }
            }
            return v0_0;
        } else {
            if ((v1_2 != 1) && (v1_2 != 2)) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return "";
    }
}
