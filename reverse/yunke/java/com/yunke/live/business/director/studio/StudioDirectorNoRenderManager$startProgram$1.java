package com.yunke.live.business.director.studio;
final class StudioDirectorNoRenderManager$startProgram$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.live.business.director.studio.StudioDirectorNoRenderManager this$0;

    public StudioDirectorNoRenderManager$startProgram$1(com.yunke.live.business.director.studio.StudioDirectorNoRenderManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$startProgram$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$startProgram$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        java.util.Iterator v1_2;
        com.yunke.live.business.director.studio.StudioDirectorNoRenderManager v4_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p8);
            v4_0 = this.this$0;
            v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.y0(this.this$0.e().getComponents(), new com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$startProgram$1$a()).iterator();
            if (!v1_2.hasNext()) {
                return kotlin.l.a;
            } else {
                Object v8_6 = ((com.yunke.api.studio.model.BaseComponent) v1_2.next());
                this.L$0 = v4_0;
                this.L$1 = v1_2;
                this.label = 1;
                if (com.yunke.live.business.director.studio.StudioDirectorNoRenderManager.k(v4_0, v8_6, this) != v0) {
                    this.L$0 = v4_0;
                    this.L$1 = v1_2;
                    this.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(100, this) == v0) {
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_2 = ((java.util.Iterator) this.L$1);
                v4_0 = ((com.yunke.live.business.director.studio.StudioDirectorNoRenderManager) this.L$0);
                kotlin.e.b(p8);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    v1_2 = ((java.util.Iterator) this.L$1);
                    v4_0 = ((com.yunke.live.business.director.studio.StudioDirectorNoRenderManager) this.L$0);
                    kotlin.e.b(p8);
                }
            }
        }
        return v0;
    }
}
