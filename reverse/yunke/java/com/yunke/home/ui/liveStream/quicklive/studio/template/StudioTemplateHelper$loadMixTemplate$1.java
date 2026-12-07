package com.yunke.home.ui.liveStream.quicklive.studio.template;
final class StudioTemplateHelper$loadMixTemplate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper this$0;

    public StudioTemplateHelper$loadMixTemplate$1(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadMixTemplate$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadMixTemplate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p20)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_18;
        java.util.List v1_2;
        java.util.List v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_13 = this.label;
        if (v2_13 == null) {
            kotlin.e.b(p20);
            float v6_3 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "toString(...)");
            com.yunke.api.studio.model.VideoComponent v5_0 = new com.yunke.api.studio.model.CameraComponent(kotlin.text.t.B(v6_3, "-", "", 0, 4, 0), "摄像头图层1", 0, 4, 0);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_12 = this.this$0;
            v5_0.setWidth(((float) com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(v2_12).U1()));
            v5_0.setHeight(((float) com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(v2_12).S1()));
            v5_0.setFullScreen(1);
            v5_0.setZIndex(1);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_17 = this.this$0;
            this.L$0 = v5_0;
            this.label = 1;
            v2_18 = com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.b(v2_17, this);
            if (v2_18 != v1_1) {
                v1_2 = v5_0;
            } else {
                return v1_1;
            }
        } else {
            if (v2_13 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_2 = ((com.yunke.api.studio.model.CameraComponent) this.L$0);
                kotlin.e.b(p20);
                v2_18 = p20;
            }
        }
        java.util.List v8_3 = kotlin.collections.o.o(new com.yunke.api.live.model.VideoInfo[] {new com.yunke.api.live.model.VideoInfo("demo", "示例视频", 0, ((String) v2_18), 10000, 0, 0, 100, 0)}));
        int v9_4 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "toString(...)");
        com.yunke.api.studio.model.VideoComponent v5_5 = new com.yunke.api.studio.model.VideoComponent(kotlin.text.t.B(v9_4, "-", "", 0, 4, 0), "视频图层2", v8_3, 0, 0, 0, 0, 0, 0, 0, 0, 2040, 0);
        v5_5.setGreenMattingEnabled(1);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_21 = com.yunke.base.YKAppContext.Companion;
        v5_5.setWidth(com.android.lib.base.utils.j.a(v2_21.getContext(), 1121583104));
        v5_5.setHeight(com.android.lib.base.utils.j.a(v2_21.getContext(), 1128464384));
        v5_5.setX(((((float) v5_5.getCanvasWidth()) - v5_5.getWidth()) - ((float) com.android.lib.base.utils.j.b(v2_21.getContext(), 37))));
        v5_5.setY((((float) (v5_5.getCanvasHeight() / 2)) - (v5_5.getHeight() / ((float) 2))));
        v5_5.setZIndex(2);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_8 = new com.yunke.api.studio.model.BaseComponent[2];
        v2_8[0] = v1_2;
        v2_8[1] = v5_5;
        java.util.List v1_0 = kotlin.collections.o.m(v2_8);
        com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(this.this$0).a2().F(v1_0, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadMixTemplate$1$1(this.this$0, v1_0));
        return kotlin.l.a;
    }
}
