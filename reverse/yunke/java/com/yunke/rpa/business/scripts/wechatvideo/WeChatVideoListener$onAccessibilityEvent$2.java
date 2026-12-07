package com.yunke.rpa.business.scripts.wechatvideo;
final class WeChatVideoListener$onAccessibilityEvent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public WeChatVideoListener$onAccessibilityEvent$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$onAccessibilityEvent$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$onAccessibilityEvent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v0_2 = new IllegalStateException;
            v0_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_2;
        } else {
            kotlin.e.b(p1);
            com.yunke.rpa.business.scripts.wechatvideo.g.a();
            return kotlin.l.a;
        }
    }
}
