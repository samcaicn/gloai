package com.yunke.live.business.director.studio;
public final class a {
    public static final com.yunke.live.business.director.studio.a a;

    static a()
    {
        com.yunke.live.business.director.studio.a.a = new com.yunke.live.business.director.studio.a();
        return;
    }

    private a()
    {
        return;
    }

    public final void a(com.yunke.api.live.model.RenderFormat p8, com.yunke.api.studio.model.BaseComponent p9, com.LanSongSDK.box.LSOCamLayer p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "component");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "layer");
        float v0_4 = this.b(p9);
        int v1_4 = this.d(p8, p9);
        float v2_2 = ((Number) v1_4.component1()).floatValue();
        int v1_2 = ((Number) v1_4.component2()).floatValue();
        float v8_1 = this.e(p8, p9);
        float v3_1 = (v0_4.b() / v2_2);
        float v4_1 = (v0_4.a() / v1_2);
        p10.setScaledValue(v3_1, v4_1);
        p10.setPosition(((v4_1 / 1073741824) + ((v0_4.d() / v1_2) + ((Number) v8_1.getFirst()).floatValue())), ((((((float) p9.getCanvasWidth()) - v0_4.c()) / v2_2) + ((Number) v8_1.getSecond()).floatValue()) - (v3_1 / 1073741824)));
        p10.setRotation(this.g(p9));
        return;
    }

    public final com.yunke.live.business.director.studio.a$a b(com.yunke.api.studio.model.BaseComponent p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "component");
        return new com.yunke.live.business.director.studio.a$a(kotlin.ranges.a.c(p7.getWidth(), 1065353216), kotlin.ranges.a.c(p7.getHeight(), 1065353216), p7.getX(), p7.getY(), 0);
    }

    public final kotlin.Pair c(com.yunke.api.live.model.RenderFormat p2, com.yunke.api.studio.model.BaseComponent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        com.yunke.live.business.director.studio.a$a v0_2 = this.b(p3);
        kotlin.Pair v1_7 = this.d(p2, p3);
        return kotlin.f.a(Integer.valueOf(k4.b.b((v0_2.b() / ((Number) v1_7.component1()).floatValue()))), Integer.valueOf(k4.b.b((v0_2.a() / ((Number) v1_7.component2()).floatValue()))));
    }

    public final kotlin.Pair d(com.yunke.api.live.model.RenderFormat p2, com.yunke.api.studio.model.BaseComponent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        if (!this.h(p3)) {
            kotlin.Pair v1_12 = this.f(p2, p3);
            return kotlin.f.a(Float.valueOf((((float) p3.getCanvasWidth()) / ((float) ((Number) v1_12.component1()).intValue()))), Float.valueOf((((float) p3.getCanvasHeight()) / ((float) ((Number) v1_12.component2()).intValue()))));
        } else {
            kotlin.Pair v1_9 = (((float) p3.getCanvasWidth()) / ((float) p2.getCompHeight()));
            return kotlin.f.a(Float.valueOf(v1_9), Float.valueOf(v1_9));
        }
    }

    public final kotlin.Pair e(com.yunke.api.live.model.RenderFormat p4, com.yunke.api.studio.model.BaseComponent p5)
    {
        int v1_3 = Float.valueOf(0);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        if (this.h(p5)) {
            kotlin.Pair v3_1 = this.d(p4, p5);
            return kotlin.f.a(Float.valueOf(kotlin.ranges.a.c(((((float) p4.getCompWith()) - (((float) p5.getCanvasHeight()) / ((Number) v3_1.component2()).floatValue())) / 1073741824), 0)), Float.valueOf(kotlin.ranges.a.c(((((float) p4.getCompHeight()) - (((float) p5.getCanvasWidth()) / ((Number) v3_1.component1()).floatValue())) / 1073741824), 0)));
        } else {
            return kotlin.f.a(v1_3, v1_3);
        }
    }

    public final kotlin.Pair f(com.yunke.api.live.model.RenderFormat p2, com.yunke.api.studio.model.BaseComponent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "component");
        if (!this.h(p3)) {
            return kotlin.f.a(Integer.valueOf(p2.getCompHeight()), Integer.valueOf(p2.getCompWith()));
        } else {
            return kotlin.f.a(Integer.valueOf(p2.getCompWith()), Integer.valueOf(p2.getCompHeight()));
        }
    }

    public final float g(com.yunke.api.studio.model.BaseComponent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "component");
        return (p1.getRotation() - 1119092736);
    }

    public final boolean h(com.yunke.api.studio.model.BaseComponent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "component");
        if (p1.getCanvasWidth() <= p1.getCanvasHeight()) {
            return 0;
        } else {
            return 1;
        }
    }
}
