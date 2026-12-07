package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$downloadPasterImage$1$path$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel this$0;

    public StudioViewModel$downloadPasterImage$1$path$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$url = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$downloadPasterImage$1$path$1(this.this$0, this.$url, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$downloadPasterImage$1$path$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.LocalTaskFileRepository v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.l(this.this$0, this.$url);
            com.yunke.home.data.LocalTaskFileRepository v1_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.a(this.this$0);
            String v3 = this.$url;
            this.label = 1;
            IllegalStateException v4_1 = v1_1.c("paster", v3, v5_3, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
