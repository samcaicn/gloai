package com.yunke.rpa.business.scripts.tiktok;
final class TikTokScript$onEnter$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    int label;

    public TikTokScript$onEnter$1$1(String p1, kotlin.coroutines.c p2)
    {
        this.$content = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.tiktok.TikTokScript$onEnter$1$1(this.$content, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.tiktok.TikTokScript$onEnter$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_2 = new IllegalStateException;
            v1_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_2;
        } else {
            kotlin.e.b(p2);
            IllegalStateException v1_3 = this.$content;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_3, "content");
            com.yunke.rpa.business.scripts.tiktok.d.b.setValue(v1_3);
            return kotlin.l.a;
        }
    }
}
