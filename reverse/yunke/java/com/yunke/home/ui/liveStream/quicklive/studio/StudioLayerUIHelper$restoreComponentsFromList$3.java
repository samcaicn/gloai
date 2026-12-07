package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLayerUIHelper$restoreComponentsFromList$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $sortedComponents;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper this$0;

    public StudioLayerUIHelper$restoreComponentsFromList$3(java.util.List p1, com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p2, kotlin.coroutines.c p3)
    {
        this.$sortedComponents = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreComponentsFromList$3(this.$sortedComponents, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$restoreComponentsFromList$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper v3_0;
        java.util.Iterator v1_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            v3_0 = this.this$0;
            v1_0 = this.$sortedComponents.iterator();
        } else {
            if (v1_2 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                v1_0 = ((java.util.Iterator) this.L$1);
                v3_0 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper) this.L$0);
                kotlin.e.b(p5);
            }
        }
        while (v1_0.hasNext()) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper v5_5 = ((com.yunke.api.studio.model.BaseComponent) v1_0.next());
            this.L$0 = v3_0;
            this.L$1 = v1_0;
            this.label = 1;
            if (com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.y(v3_0, v5_5, this) == v0) {
                return v0;
            }
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.x(this.this$0, 1);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.E(this.this$0);
        return kotlin.l.a;
    }
}
