package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$loadFromTemplate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $components;
    final synthetic j4.a $onLoaded;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$loadFromTemplate$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p1, java.util.List p2, j4.a p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$components = p2;
        this.$onLoaded = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$loadFromTemplate$1(this.this$0, this.$components, this.$onLoaded, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$loadFromTemplate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_1 = new IllegalStateException;
            v1_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_1;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.g(this.this$0).setValue(kotlin.collections.CollectionsKt___CollectionsKt.H0(this.$components));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.d(this.this$0).setValue(d4.a.c(((com.yunke.api.studio.model.BaseComponent) kotlin.collections.CollectionsKt___CollectionsKt.c0(this.$components)).getCanvasWidth()));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.c(this.this$0).setValue(d4.a.c(((com.yunke.api.studio.model.BaseComponent) kotlin.collections.CollectionsKt___CollectionsKt.c0(this.$components)).getCanvasHeight()));
            this.$onLoaded.invoke();
            return kotlin.l.a;
        }
    }
}
