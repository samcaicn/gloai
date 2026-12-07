package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$loadLiveConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.StudioLiveConfig $config;
    final synthetic j4.l $onLoaded;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$loadLiveConfig$1(com.yunke.api.studio.model.StudioLiveConfig p1, com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p2, j4.l p3, kotlin.coroutines.c p4)
    {
        this.$config = p1;
        this.this$0 = p2;
        this.$onLoaded = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$loadLiveConfig$1(this.$config, this.this$0, this.$onLoaded, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$loadLiveConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            j4.l v5_1 = this.$config.getComponents();
            int v0_2 = new java.util.ArrayList();
            j4.l v5_2 = v5_1.iterator();
            while (v5_2.hasNext()) {
                Object v1_1 = v5_2.next();
                boolean v2_1 = ((com.yunke.api.studio.model.BaseComponent) v1_1);
                if ((!(v2_1 instanceof com.yunke.api.studio.model.AudioComponent)) && ((!(v2_1 instanceof com.yunke.api.studio.model.BGMusicComponent)) && (!(v2_1 instanceof com.yunke.api.studio.model.ScriptComponent)))) {
                    v0_2.add(v1_1);
                }
            }
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.g(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.H0(v0_2));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.d(this.this$0).setValue(d4.a.c(this.$config.getCanvasWidth()));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.c(this.this$0).setValue(d4.a.c(this.$config.getCanvasHeight()));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.k(this.this$0).setValue(0);
            this.this$0.J();
            this.$onLoaded.invoke(this.$config);
            return kotlin.l.a;
        }
    }
}
