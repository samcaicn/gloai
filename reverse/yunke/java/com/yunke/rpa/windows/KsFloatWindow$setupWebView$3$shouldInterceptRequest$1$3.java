package com.yunke.rpa.windows;
final class KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveStreamId;
    int label;

    public KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3(String p1, kotlin.coroutines.c p2)
    {
        this.$liveStreamId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3(this.$liveStreamId, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_4 = new IllegalStateException;
            v3_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_4;
        } else {
            kotlin.e.b(p4);
            com.yunke.base.YKAppContext v0_1 = com.yunke.base.YKAppContext.Companion.getContext();
            IllegalStateException v3_1 = this.$liveStreamId;
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("获取弹幕信息成功: ");
            v1_1.append(v3_1);
            com.android.lib.base.utils.l.a.d(v0_1, v1_1.toString());
            com.yunke.rpa.windows.r.a();
            return kotlin.l.a;
        }
    }
}
