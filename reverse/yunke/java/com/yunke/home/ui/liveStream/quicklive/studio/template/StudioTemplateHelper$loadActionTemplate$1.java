package com.yunke.home.ui.liveStream.quicklive.studio.template;
final class StudioTemplateHelper$loadActionTemplate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper this$0;

    public StudioTemplateHelper$loadActionTemplate$1(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadActionTemplate$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadActionTemplate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v8_1 = new IllegalStateException;
            v8_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_1;
        } else {
            kotlin.e.b(p9);
            String v2_0 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "toString(...)");
            com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadActionTemplate$1$1 v1_0 = new com.yunke.api.studio.model.CameraComponent(kotlin.text.t.B(v2_0, "-", "", 0, 4, 0), "摄像头图层1", 0, 4, 0);
            String v9_3 = this.this$0;
            v1_0.setWidth(((float) com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(v9_3).U1()));
            v1_0.setHeight(((float) com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(v9_3).S1()));
            v1_0.setFullScreen(1);
            v1_0.setZIndex(1);
            String v9_9 = kotlin.collections.n.e(v1_0);
            com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(this.this$0).a2().F(v9_9, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadActionTemplate$1$1(this.this$0, v9_9));
            return kotlin.l.a;
        }
    }
}
