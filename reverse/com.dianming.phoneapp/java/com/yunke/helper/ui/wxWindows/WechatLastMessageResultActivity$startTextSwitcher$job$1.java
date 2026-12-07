package com.yunke.helper.ui.wxWindows;
final class WechatLastMessageResultActivity$startTextSwitcher$job$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity c;
    final synthetic android.widget.TextView d;
    final synthetic String[] e;
    final synthetic boolean f;
    final synthetic long g;

    WechatLastMessageResultActivity$startTextSwitcher$job$1(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1, android.widget.TextView p2, String[] p3, boolean p4, long p5, kotlin.coroutines.Continuation p7)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p4;
        this.g = p5;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$startTextSwitcher$job$1 v0_1 = new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$startTextSwitcher$job$1(this.c, this.d, this.e, this.f, this.g, p10);
        v0_1.b = p9;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$startTextSwitcher$job$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        android.widget.TextView v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        while (kotlinx.coroutines.CoroutineScopeKt.isActive(v1_1)) {
            Object v7_8;
            Object v7_7 = ((Integer) com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.K(this.c).get(this.d));
            if (v7_7 == null) {
                v7_8 = 0;
            } else {
                v7_8 = v7_7.intValue();
            }
            this.d.setText(this.e[v7_8]);
            if ((!this.f) && (v7_8 >= (this.e.length - 1))) {
                break;
            }
            long v3_7 = com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.K(this.c);
            Object v7_9 = (v7_8 + 1);
            if (this.f) {
                v7_9 %= this.e.length;
            }
            v3_7.put(this.d, kotlin.coroutines.jvm.internal.Boxing.boxInt(v7_9));
            long v3_8 = this.g;
            this.b = v1_1;
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(v3_8, this) == v0_0) {
                return v0_0;
            }
        }
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.L(this.c).remove(this.d);
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.K(this.c).remove(this.d);
        return kotlin.Unit.INSTANCE;
    }
}
