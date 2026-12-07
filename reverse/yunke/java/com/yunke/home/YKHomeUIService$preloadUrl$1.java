package com.yunke.home;
final class YKHomeUIService$preloadUrl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    int label;

    public YKHomeUIService$preloadUrl$1(android.content.Context p1, kotlin.coroutines.c p2)
    {
        this.$context = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.YKHomeUIService$preloadUrl$1(this.$context, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.YKHomeUIService$preloadUrl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_5 = new IllegalStateException;
            v3_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_5;
        } else {
            kotlin.e.b(p4);
            com.bumptech.glide.Glide.with(this.$context).load(com.yunke.home.data.p.a.a(0)).preload(com.android.lib.base.utils.j.b(this.$context, 170), com.android.lib.base.utils.j.b(this.$context, 320));
            return kotlin.l.a;
        }
    }
}
