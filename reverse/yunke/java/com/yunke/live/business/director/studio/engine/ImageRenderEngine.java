package com.yunke.live.business.director.studio.engine;
public final class ImageRenderEngine extends com.yunke.live.business.director.studio.engine.BaseRenderEngine {
    public static final com.yunke.live.business.director.studio.engine.ImageRenderEngine$Companion Companion;
    public int f;
    public final android.os.Handler g;
    public Runnable h;

    static ImageRenderEngine()
    {
        com.yunke.live.business.director.studio.engine.ImageRenderEngine.Companion = new com.yunke.live.business.director.studio.engine.ImageRenderEngine$Companion(0);
        return;
    }

    public ImageRenderEngine(com.yunke.live.business.director.studio.d p2, com.yunke.api.live.model.RenderFormat p3, com.lansosdk.box.LSOLayerRender p4, com.yunke.api.studio.model.ImageComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programHost");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layerRender");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        super(p2, p3, p4, p5);
        super.g = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic void p(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0, int p1, j4.l p2)
    {
        p0.v(p1, p2);
        return;
    }

    public static final synthetic int q(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.api.studio.model.ImageComponent r(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0)
    {
        return p0.w();
    }

    public static final synthetic android.os.Handler s(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0)
    {
        return p0.g;
    }

    public static final synthetic void t(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void u(com.yunke.live.business.director.studio.engine.ImageRenderEngine p0, int p1)
    {
        p0.z(p1);
        return;
    }

    public void e(j4.l p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "onLayerCreated");
        String v0_5 = this.w().getAllImagePaths();
        if (!v0_5.isEmpty()) {
            int v4_1;
            timber.log.Timber$b v1_1 = timber.log.Timber.a.v("ImageComponentEngine");
            Object[] v2_1 = this.w().getId();
            String v0_1 = v0_5.size();
            int v4_0 = this.i();
            if (v4_0 == 0) {
                v4_1 = 0;
            } else {
                v4_1 = Boolean.valueOf(v4_0.isRunning());
            }
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("添加图片图层: ");
            v5_1.append(v2_1);
            v5_1.append(", 图片数量: ");
            v5_1.append(v0_1);
            v5_1.append(", layerRender.isRunning: ");
            v5_1.append(v4_1);
            Object[] v2_3 = new Object[0];
            v1_1.a(v5_1.toString(), v2_3);
            this.v(0, p8);
            if ((this.w().isMultiImageMode()) && (this.w().isAutoSwitch())) {
                this.x();
            }
            return;
        } else {
            boolean v8_6 = timber.log.Timber.a.v("ImageComponentEngine");
            String v7_2 = this.w().getId();
            String v0_7 = new StringBuilder();
            v0_7.append("图片组件 ");
            v0_7.append(v7_2);
            v0_7.append(" 没有图片列表，跳过");
            String v0_8 = new Object[0];
            v8_6.r(v0_7.toString(), v0_8);
            return;
        }
    }

    public void m()
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("ImageComponentEngine");
        String v1_4 = this.w().getImagePathList().size();
        int v2_1 = new StringBuilder();
        v2_1.append("ImageComponentEngine init, 图片数量: ");
        v2_1.append(v1_4);
        Object[] v3_1 = new Object[0];
        v0_1.a(v2_1.toString(), v3_1);
        this.f = 0;
        return;
    }

    public void n()
    {
        this.g.removeCallbacksAndMessages(0);
        this.h = 0;
        this.o(0);
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("ImageComponentEngine");
        String v3_2 = this.w().getId();
        Object[] v1_2 = new StringBuilder();
        v1_2.append("ImageComponentEngine 已释放: ");
        v1_2.append(v3_2);
        Object[] v1_4 = new Object[0];
        v0_2.a(v1_2.toString(), v1_4);
        return;
    }

    public final void v(int p8, j4.l p9)
    {
        String v0_3 = this.w().getAllImagePaths();
        if ((p8 >= null) && (p8 < v0_3.size())) {
            String v0_2 = ((String) v0_3.get(p8));
            boolean v3_1 = v0_2.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "toLowerCase(...)");
            boolean v3_2 = kotlin.text.t.t(v3_1, ".gif", 0, 2, 0);
            if (com.yunke.base.utils.u.a.a(v0_2)) {
                v0_2 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v0_2);
            }
            com.yunke.live.business.director.studio.engine.ImageRenderEngine$a v1_0 = timber.log.Timber.a.v("ImageComponentEngine");
            String v4_7 = new StringBuilder();
            v4_7.append("添加图片图层[");
            v4_7.append(p8);
            v4_7.append("]: ");
            v4_7.append(v0_2);
            v4_7.append(", isGif=");
            v4_7.append(v3_2);
            Object[] v2_0 = new Object[0];
            v1_0.a(v4_7.toString(), v2_0);
            com.yunke.live.business.director.studio.engine.ImageRenderEngine$a v1_3 = new com.yunke.live.business.director.studio.engine.ImageRenderEngine$a(p8, this, v3_2, p9);
            if (!v3_2) {
                com.lansosdk.box.LSOLayerRender v7_1 = this.i();
                if (v7_1 != null) {
                    v7_1.addBitmapLayer(v0_2, v1_3);
                }
            } else {
                com.lansosdk.box.LSOLayerRender v7_2 = this.i();
                if (v7_2 != null) {
                    v7_2.addGifLayer(v0_2, v1_3);
                    return;
                }
            }
            return;
        } else {
            com.lansosdk.box.LSOLayerRender v7_4 = timber.log.Timber.a.v("ImageComponentEngine");
            Object[] v9_1 = v0_3.size();
            String v0_5 = new StringBuilder();
            v0_5.append("无效的图片索引: ");
            v0_5.append(p8);
            v0_5.append(", 总数: ");
            v0_5.append(v9_1);
            Object[] v9_2 = new Object[0];
            v7_4.r(v0_5.toString(), v9_2);
            return;
        }
    }

    public final com.yunke.api.studio.model.ImageComponent w()
    {
        com.yunke.api.studio.model.ImageComponent v1_1 = this.g();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.api.studio.model.ImageComponent");
        return ((com.yunke.api.studio.model.ImageComponent) v1_1);
    }

    public final void x()
    {
        this.y();
        Object[] v0_2 = this.w().getAllImagePaths();
        if (v0_2.size() > 1) {
            long v1_2 = kotlin.ranges.a.e(this.w().getSwitchInterval(), 500);
            timber.log.Timber$b v3_2 = new com.yunke.live.business.director.studio.engine.ImageRenderEngine$b(this, v0_2, v1_2);
            this.h = v3_2;
            StringBuilder v4_0 = this.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
            v4_0.postDelayed(v3_2, v1_2);
            timber.log.Timber$b v3_4 = timber.log.Timber.a.v("ImageComponentEngine");
            String v6_2 = this.w().getId();
            Object[] v0_1 = v0_2.size();
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append("图片切换已启动: ");
            v4_3.append(v6_2);
            v4_3.append(", 间隔: ");
            v4_3.append(v1_2);
            v4_3.append("ms, 图片数: ");
            v4_3.append(v0_1);
            Object[] v0_4 = new Object[0];
            v3_4.a(v4_3.toString(), v0_4);
            return;
        } else {
            return;
        }
    }

    public final void y()
    {
        timber.log.Timber$b v0_0 = this.h;
        if (v0_0 != null) {
            this.g.removeCallbacks(v0_0);
            this.h = 0;
            timber.log.Timber$b v0_3 = timber.log.Timber.a.v("ImageComponentEngine");
            String v3_2 = this.w().getId();
            Object[] v1_1 = new StringBuilder();
            v1_1.append("图片切换已停止: ");
            v1_1.append(v3_2);
            Object[] v1_4 = new Object[0];
            v0_3.a(v1_1.toString(), v1_4);
        }
        return;
    }

    public final void z(int p8)
    {
        String v0_7 = this.w().getAllImagePaths();
        if ((p8 >= null) && (p8 < v0_7.size())) {
            timber.log.Timber$b v3_0 = this.h();
            if (v3_0 != null) {
                String v0_6 = ((String) v0_7.get(p8));
                if (com.yunke.base.utils.u.a.a(v0_6)) {
                    v0_6 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v0_6);
                }
                Object[] v4_3 = android.graphics.BitmapFactory.decodeFile(v0_6);
                if (v4_3 != null) {
                    v3_0.switchBitmap(v4_3, 1);
                    timber.log.Timber$b v3_2 = this.i();
                    if (v3_2 != null) {
                        v3_2.requestRender();
                    }
                    timber.log.Timber$b v3_4 = timber.log.Timber.a.v("ImageComponentEngine");
                    Object[] v4_5 = this.w().getId();
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("成功切换到图片[");
                    v5_4.append(p8);
                    v5_4.append("]: ");
                    v5_4.append(v0_6);
                    v5_4.append(", 组件: ");
                    v5_4.append(v4_5);
                    Object[] v4_6 = new Object[0];
                    v3_4.a(v5_4.toString(), v4_6);
                    return;
                } else {
                    timber.log.Timber$b v3_6 = timber.log.Timber.a.v("ImageComponentEngine");
                    Object[] v4_8 = new StringBuilder();
                    v4_8.append("解码图片失败: ");
                    v4_8.append(v0_6);
                    Object[] v4_9 = new Object[0];
                    v3_6.d(v4_8.toString(), v4_9);
                    return;
                }
            } else {
                Object[] v8_5 = timber.log.Timber.a.v("ImageComponentEngine");
                String v7_9 = this.w().getId();
                String v0_1 = new StringBuilder();
                v0_1.append("图层不存在，无法切换图片: ");
                v0_1.append(v7_9);
                String v0_2 = new Object[0];
                v8_5.r(v0_1.toString(), v0_2);
                return;
            }
        } else {
            String v7_3 = timber.log.Timber.a.v("ImageComponentEngine");
            String v0_3 = v0_7.size();
            timber.log.Timber$b v2_2 = new StringBuilder();
            v2_2.append("无效的图片索引: ");
            v2_2.append(p8);
            v2_2.append(", 总数: ");
            v2_2.append(v0_3);
            String v0_4 = new Object[0];
            v7_3.r(v2_2.toString(), v0_4);
            return;
        }
    }
}
