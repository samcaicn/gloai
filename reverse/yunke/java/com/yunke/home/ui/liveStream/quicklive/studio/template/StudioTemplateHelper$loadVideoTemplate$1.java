package com.yunke.home.ui.liveStream.quicklive.studio.template;
final class StudioTemplateHelper$loadVideoTemplate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper this$0;

    public StudioTemplateHelper$loadVideoTemplate$1(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadVideoTemplate$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadVideoTemplate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p12);
            java.util.List v12_3 = this.this$0;
            this.label = 1;
            p12 = com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.d(v12_3, this);
            if (p12 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v11_1 = new IllegalStateException;
                v11_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_1;
            } else {
                kotlin.e.b(p12);
            }
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.J(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.c(this.this$0), kotlin.collections.n.e(new com.yunke.api.live.model.VideoInfo("demo", "示例视频", 0, ((String) p12), 10000, 0, 0, 100, 0)), 0, 2, 0);
        return kotlin.l.a;
    }
}
