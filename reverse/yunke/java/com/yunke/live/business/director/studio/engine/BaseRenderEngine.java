package com.yunke.live.business.director.studio.engine;
public abstract class BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.BaseRenderEngine$Companion Companion;
    public final com.yunke.live.business.director.studio.d a;
    public final com.yunke.api.live.model.RenderFormat b;
    public final com.lansosdk.box.LSOLayerRender c;
    public final com.yunke.api.studio.model.BaseComponent d;
    public com.LanSongSDK.box.LSOCamLayer e;

    static BaseRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.BaseRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.BaseRenderEngine$Companion(0);
        return;
    }

    public BaseRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public abstract void e(j4.l p0);

    public void f(com.LanSongSDK.box.LSOCamLayer p18, com.yunke.api.studio.model.BaseComponent p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "layer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "component");
        float v6_0 = com.yunke.live.business.director.studio.a.a;
        float v7_0 = v6_0.b(p19);
        float v8_2 = v6_0.d(this.b, p19);
        float v9_3 = ((Number) v8_2.component1()).floatValue();
        float v8_6 = ((Number) v8_2.component2()).floatValue();
        float v6_13 = v6_0.e(this.b, p19);
        int v10_3 = k4.b.b((v7_0.b() / v9_3));
        int v11_2 = k4.b.b((v7_0.a() / v8_6));
        StringBuilder v12_2 = ((float) v10_3);
        String v13_1 = ((float) v11_2);
        p18.setScaledValue(v12_2, v13_1);
        if ((!p19.isFullScreen()) || ((v7_0.c() != 0) || (v7_0.d() != 0))) {
            p18.setPosition(((v13_1 / 1073741824) + ((v7_0.d() / v8_6) + ((Number) v6_13.getFirst()).floatValue())), ((((((float) p19.getCanvasWidth()) - v7_0.c()) / v9_3) + ((Number) v6_13.getSecond()).floatValue()) - (v12_2 / 1073741824)));
        } else {
            p18.setPosition(((v13_1 / 1073741824) + ((Number) v6_13.getFirst()).floatValue()), ((v12_2 / 1073741824) + ((Number) v6_13.getSecond()).floatValue()));
        }
        p18.setRotation((p19.getRotation() - 1119092736));
        p18.setLayerMirror(p19.isFlipHorizontal(), p19.isFlipVertical());
        p18.setOpacityPercent(p19.getAlpha());
        if (!p19.isGreenMattingEnabled()) {
            p18.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.NONE);
        } else {
            p18.setGreenMattingType(com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING);
            p18.setGreenMattingLevel(p19.getGreenMattingLevel());
            p18.setMattingGreenMinThreshold(((float) p19.getMattingGreenMinThreshold()));
            p18.setMattingGreenMaxThreshold(((float) p19.getMattingGreenMaxThreshold()));
        }
        timber.log.Timber$b v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.requestRender();
        }
        timber.log.Timber$b v0_4 = timber.log.Timber.a.v("BaseComponentEngine");
        String v1_3 = p19.getId();
        float v6_12 = v7_0.b();
        float v8_3 = v7_0.a();
        float v9_0 = v7_0.c();
        float v7_1 = v7_0.d();
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("图层配置应用成功: ");
        v12_1.append(v1_3);
        v12_1.append(", size=");
        v12_1.append(v10_3);
        v12_1.append("x");
        v12_1.append(v11_2);
        v12_1.append(", layout=(");
        v12_1.append(v6_12);
        v12_1.append("x");
        v12_1.append(v8_3);
        v12_1.append("@");
        v12_1.append(v9_0);
        v12_1.append(",");
        v12_1.append(v7_1);
        v12_1.append(")");
        Object[] v3_3 = new Object[0];
        v0_4.a(v12_1.toString(), v3_3);
        return;
    }

    public final com.yunke.api.studio.model.BaseComponent g()
    {
        return this.d;
    }

    public final com.LanSongSDK.box.LSOCamLayer h()
    {
        return this.e;
    }

    public final com.lansosdk.box.LSOLayerRender i()
    {
        return this.c;
    }

    public java.util.List j()
    {
        java.util.List v0_1 = this.e;
        if (v0_1 != null) {
            java.util.List v0_2 = kotlin.collections.n.e(v0_1);
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return kotlin.collections.o.j();
    }

    public final com.yunke.live.business.director.studio.d k()
    {
        return this.a;
    }

    public final com.yunke.api.live.model.RenderFormat l()
    {
        return this.b;
    }

    public abstract void m();

    public abstract void n();

    public final void o(com.LanSongSDK.box.LSOCamLayer p1)
    {
        this.e = p1;
        return;
    }
}
