package com.yunke.rpa.business.scripts.douyin;
final class DYErrorHandler$onFoundSheetBaseDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public DYErrorHandler$onFoundSheetBaseDialog$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundSheetBaseDialog$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundSheetBaseDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v4_3 = new IllegalStateException;
            v4_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_3;
        } else {
            kotlin.e.b(p5);
            IllegalStateException v4_4 = com.yunke.base.utils.MDMUtils.a;
            String v5_3 = com.yunke.base.YKAppContext.Companion;
            v4_4.b(v5_3.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity"), 1);
            v4_4.b(v5_3.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity"), 1);
            return kotlin.l.a;
        }
    }
}
