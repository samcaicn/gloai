package com.yunke.home.ui.liveStream.quicklive.studio.template;
final class StudioTemplateHelper$loadGreenTemplate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper this$0;

    public StudioTemplateHelper$loadGreenTemplate$1(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadGreenTemplate$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadGreenTemplate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p38)
    {
        java.util.List v1_0;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_13;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_0;
        Object v10_1;
        int v22_1;
        com.yunke.api.studio.model.VideoComponent v12_3;
        int v21_2;
        com.yunke.api.studio.model.VideoComponent v9_1;
        com.yunke.api.live.model.VideoInfo v11_3;
        com.yunke.api.studio.model.VideoComponent v9_2;
        java.util.List v1_11 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_18 = this.label;
        String v4_1 = "示例视频";
        String v5_1 = "demo";
        int v6 = 0;
        if (v2_18 == null) {
            kotlin.e.b(p38);
            com.yunke.api.live.model.VideoInfo v11_0 = new com.yunke.api.live.model.VideoInfo[1];
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_2 = this.this$0;
            this.L$0 = v11_0;
            this.L$1 = v11_0;
            this.L$2 = "demo";
            this.L$3 = "示例视频";
            this.I$0 = 0;
            this.label = 1;
            v2_13 = com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.d(v2_2, this);
            if (v2_13 != v1_11) {
                v12_3 = "示例视频";
                v9_2 = 0;
                v21_2 = v11_0;
                v22_1 = v21_2;
                v11_3 = "demo";
                v21_2[v9_2] = new com.yunke.api.live.model.VideoInfo(v11_3, v12_3, 0, ((String) v2_13), 10000, 0, 0, 100, 0);
                java.util.List v26 = kotlin.collections.o.o(v22_1);
                com.yunke.api.studio.model.VideoComponent v9_5 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "toString(...)");
                v9_1 = new com.yunke.api.studio.model.VideoComponent(kotlin.text.t.B(v9_5, "-", "", 0, 4, 0), "视频图层1", v26, 0, 0, 0, 0, 0, 0, 0, 0, 2040, 0);
                com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_20 = this.this$0;
                v9_1.setWidth(((float) com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(v2_20).U1()));
                v9_1.setHeight(((float) com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(v2_20).S1()));
                v9_1.setGreenMattingEnabled(0);
                v9_1.setFullScreen(1);
                v9_1.setZIndex(1);
                v2_0 = new com.yunke.api.live.model.VideoInfo[1];
                Object v10_0 = this.this$0;
                this.L$0 = v9_1;
                this.L$1 = v2_0;
                this.L$2 = v2_0;
                this.L$3 = "demo";
                this.L$4 = "示例视频";
                this.I$0 = 0;
                this.label = 2;
                v10_1 = com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.b(v10_0, this);
                if (v10_1 != v1_11) {
                    v1_0 = v2_0;
                } else {
                    return v1_11;
                }
            }
        } else {
            if (v2_18 == 1) {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_17 = this.I$0;
                com.yunke.api.studio.model.VideoComponent v9_4 = ((String) this.L$3);
                Object v10_3 = ((String) this.L$2);
                com.yunke.api.live.model.VideoInfo v11_5 = ((com.yunke.api.live.model.VideoInfo[]) this.L$1);
                com.yunke.api.studio.model.VideoComponent v12_5 = ((com.yunke.api.live.model.VideoInfo[]) this.L$0);
                kotlin.e.b(p38);
                v21_2 = v11_5;
                v22_1 = v12_5;
                v12_3 = v9_4;
                v11_3 = v10_3;
                v9_2 = v2_17;
                v2_13 = p38;
            } else {
                if (v2_18 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6 = this.I$0;
                    v4_1 = ((String) this.L$4);
                    v5_1 = ((String) this.L$3);
                    v1_0 = ((com.yunke.api.live.model.VideoInfo[]) this.L$2);
                    v2_0 = ((com.yunke.api.live.model.VideoInfo[]) this.L$1);
                    v9_1 = ((com.yunke.api.studio.model.VideoComponent) this.L$0);
                    kotlin.e.b(p38);
                    v10_1 = p38;
                }
            }
        }
        v1_0[v6] = new com.yunke.api.live.model.VideoInfo(v5_1, v4_1, 0, ((String) v10_1), 10000, 0, 0, 100, 0);
        java.util.List v15_2 = kotlin.collections.o.o(v2_0);
        java.util.List v1_6 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "toString(...)");
        com.yunke.api.studio.model.VideoComponent v12_2 = new com.yunke.api.studio.model.VideoComponent(kotlin.text.t.B(v1_6, "-", "", 0, 4, 0), "视频图层2", v15_2, 0, 0, 0, 0, 0, 0, 0, 0, 2040, 0);
        v12_2.setGreenMattingEnabled(1);
        java.util.List v1_7 = com.yunke.base.YKAppContext.Companion;
        v12_2.setWidth(com.android.lib.base.utils.j.a(v1_7.getContext(), 1121583104));
        v12_2.setHeight(com.android.lib.base.utils.j.a(v1_7.getContext(), 1128464384));
        v12_2.setX(((((float) v12_2.getCanvasWidth()) - v12_2.getWidth()) - ((float) com.android.lib.base.utils.j.b(v1_7.getContext(), 37))));
        v12_2.setY((((float) (v12_2.getCanvasHeight() / 2)) - (v12_2.getHeight() / ((float) 2))));
        v12_2.setZIndex(2);
        java.util.List v1_17 = kotlin.collections.o.m(new com.yunke.api.studio.model.VideoComponent[] {v9_1, v12_2}));
        com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper.a(this.this$0).a2().F(v1_17, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadGreenTemplate$1$1(this.this$0, v1_17));
        return kotlin.l.a;
    }
}
