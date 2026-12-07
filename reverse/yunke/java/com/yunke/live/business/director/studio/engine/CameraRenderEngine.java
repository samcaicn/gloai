package com.yunke.live.business.director.studio.engine;
public final class CameraRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.CameraRenderEngine$Companion Companion;

    static CameraRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.CameraRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.CameraRenderEngine$Companion(0);
        return;
    }

    public CameraRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.CameraComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        return;
    }

    public static final synthetic com.yunke.api.studio.model.CameraComponent p(com.yunke.live.business.director.studio.engine.CameraRenderEngine p0)
    {
        return p0.q();
    }

    public void e(j4.l p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onLayerCreated");
        com.lansosdk.box.LSOLayerRender v0_3 = timber.log.Timber.a.v("CameraRenderEngine");
        int v1_5 = this.q().getId();
        int v2_1 = new StringBuilder();
        v2_1.append("添加相机图层: ");
        v2_1.append(v1_5);
        int v2_3 = new Object[0];
        v0_3.a(v2_1.toString(), v2_3);
        com.lansosdk.box.LSOLayerRender v0_2 = this.i();
        if (v0_2 != null) {
            v0_2.addNv12Layer(this.l().getCompWith(), this.l().getCompHeight(), ((int) this.q().getRotation()), new com.yunke.live.business.director.studio.engine.CameraRenderEngine$a(this, p6));
        }
        return;
    }

    public void f(com.LanSongSDK.box.LSOCamLayer p14, com.yunke.api.studio.model.BaseComponent p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "layer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "component");
        float v9_4;
        Object[] v2_19 = com.yunke.live.business.director.studio.a.a;
        String v3_6 = v2_19.b(p15);
        int v4_8 = v2_19.d(this.l(), p15);
        float v5_2 = ((Number) v4_8.component1()).floatValue();
        int v4_11 = ((Number) v4_8.component2()).floatValue();
        Object[] v2_18 = v2_19.e(this.l(), p15);
        int v6_4 = k4.b.b((v3_6.b() / v5_2));
        int v7_2 = k4.b.b((v3_6.a() / v4_11));
        timber.log.Timber$a v8 = timber.log.Timber.a;
        float v9_2 = v8.v("CameraRenderEngine");
        float v10_3 = new StringBuilder();
        v10_3.append("with:");
        v10_3.append(v7_2);
        v10_3.append(", height=");
        v10_3.append(v6_4);
        v10_3.append(", scaleX=");
        v10_3.append(v5_2);
        v10_3.append(", scaleY=");
        v10_3.append(v4_11);
        v10_3.append(", offset=");
        v10_3.append(v2_18);
        float v11_5 = new Object[0];
        v9_2.a(v10_3.toString(), v11_5);
        if (!p15.isVisible()) {
            v9_4 = 8;
        } else {
            v9_4 = 0;
        }
        p14.setVisibility(v9_4);
        float v9_5 = ((float) v7_2);
        float v10_5 = ((float) v6_4);
        p14.setScaledValue(v9_5, v10_5);
        if ((!p15.isFullScreen()) || ((v3_6.c() != 0) || (v3_6.d() != 0))) {
            p14.setPosition((((v3_6.d() / v4_11) + ((Number) v2_18.getFirst()).floatValue()) + ((float) (v7_2 / 2))), ((((((float) p15.getCanvasWidth()) - v3_6.c()) / v5_2) + ((Number) v2_18.getSecond()).floatValue()) - ((float) (v6_4 / 2))));
        } else {
            p14.setPosition(((v9_5 / 1073741824) + ((Number) v2_18.getFirst()).floatValue()), ((v10_5 / 1073741824) + ((Number) v2_18.getSecond()).floatValue()));
        }
        p14.setRotation(p15.getRotation());
        p14.setLayerMirror(p15.isFlipHorizontal(), p15.isFlipVertical());
        if (!p15.isGreenMattingEnabled()) {
            p14.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.NONE);
        } else {
            p14.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
            p14.setGreenMattingLevel(p15.getGreenMattingLevel());
            p14.setMattingGreenMinThreshold(((float) p15.getMattingGreenMinThreshold()));
            p14.setMattingGreenMaxThreshold(((float) p15.getMattingGreenMaxThreshold()));
        }
        timber.log.Timber$b v13_1 = this.i();
        if (v13_1 != null) {
            v13_1.requestRender();
        }
        timber.log.Timber$b v13_3 = v8.v("CameraRenderEngine");
        String v14_3 = p15.getId();
        Object[] v2_16 = new StringBuilder();
        v2_16.append("图层配置应用成功: ");
        v2_16.append(v14_3);
        Object[] v2_17 = new Object[0];
        v13_3.a(v2_16.toString(), v2_17);
        return;
    }

    public void m()
    {
        return;
    }

    public void n()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("CameraRenderEngine");
        String v3_3 = this.q().getId();
        Object[] v1_4 = new StringBuilder();
        v1_4.append("CameraComponentEngine 已释放: ");
        v1_4.append(v3_3);
        Object[] v1_2 = new Object[0];
        v0_1.a(v1_4.toString(), v1_2);
        return;
    }

    public final com.yunke.api.studio.model.CameraComponent q()
    {
        com.yunke.api.studio.model.CameraComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.CameraComponent");
        return ((com.yunke.api.studio.model.CameraComponent) v1_1);
    }
}
