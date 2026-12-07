package com.yunke.live.business.director.studio.engine;
public final class ImageRenderEngine$a implements com.LanSongSDK.box.OnAddLayerResultListener {
    public final synthetic int a;
    public final synthetic com.yunke.live.business.director.studio.engine.ImageRenderEngine b;
    public final synthetic boolean c;
    public final synthetic j4.l d;

    public ImageRenderEngine$a(int p1, com.yunke.live.business.director.studio.engine.ImageRenderEngine p2, boolean p3, j4.l p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public static synthetic void a(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0, int p1, j4.l p2)
    {
        com.yunke.live.business.director.studio.engine.ImageRenderEngine$a.b(p0, p1, p2);
        return;
    }

    public static final void b(com.yunke.live.business.director.studio.engine.ImageRenderEngine p1, int p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$onLayerCreated");
        com.yunke.live.business.director.studio.engine.ImageRenderEngine.p(p1, p2, p3);
        return;
    }

    public void onError(String p8)
    {
        long v0_0 = timber.log.Timber.a;
        com.yunke.live.business.director.studio.engine.r v2_1 = v0_0.v("ImageComponentEngine");
        int v3_5 = com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(this.b).getId();
        int v4_0 = new StringBuilder();
        v4_0.append("图片图层创建失败: ");
        v4_0.append(v3_5);
        v4_0.append(", error: ");
        v4_0.append(p8);
        int v5_1 = new Object[0];
        v2_1.d(v4_0.toString(), v5_1);
        if (((p8 != null) && (kotlin.text.StringsKt__StringsKt.K(p8, "先调用start()", 0, 2, 0) == 1)) || ((p8 != null) && (kotlin.text.StringsKt__StringsKt.K(p8, "is not run", 0, 2, 0) == 1))) {
            android.os.Handler v8_2 = v0_0.v("ImageComponentEngine");
            long v0_3 = com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(this.b).getId();
            int v1_2 = new StringBuilder();
            v1_2.append("layerRender 未启动，500ms 后重试: ");
            v1_2.append(v0_3);
            int v1_3 = new Object[0];
            v8_2.r(v1_2.toString(), v1_3);
            com.yunke.live.business.director.studio.engine.ImageRenderEngine.s(this.b).postDelayed(new com.yunke.live.business.director.studio.engine.r(this.b, this.a, this.d), 500);
        }
        return;
    }

    public void onSuccess(com.LanSongSDK.box.LSOCamLayer p7)
    {
        if (p7 != null) {
            com.yunke.api.studio.model.ImageComponent v1_2 = timber.log.Timber.a.v("ImageComponentEngine");
            String v2_3 = this.a;
            String v3_0 = com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(this.b).getId();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("图片图层[");
            v4_1.append(v2_3);
            v4_1.append("]创建成功: ");
            v4_1.append(v3_0);
            int v0_1 = new Object[0];
            v1_2.a(v4_1.toString(), v0_1);
            this.b.o(p7);
            int v0_3 = this.b;
            v0_3.f(p7, com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(v0_3));
            if ((this.c) && (com.yunke.live.business.director.studio.engine.ImageRenderEngine.r(this.b).isLoop())) {
                p7.setLooping(1);
            }
            this.d.invoke(p7);
            return;
        } else {
            Object[] v7_1 = new Object[0];
            timber.log.Timber.a.v("ImageComponentEngine").d("图片图层创建失败: layer is null", v7_1);
            return;
        }
    }
}
