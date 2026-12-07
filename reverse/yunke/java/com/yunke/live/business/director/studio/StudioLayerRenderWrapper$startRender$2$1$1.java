package com.yunke.live.business.director.studio;
final class StudioLayerRenderWrapper$startRender$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public StudioLayerRenderWrapper$startRender$2$1$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$2$1$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p5);
            com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "图层渲染启动失败，请重试");
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(2000, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        android.os.Process.killProcess(android.os.Process.myPid());
        return kotlin.l.a;
    }
}
