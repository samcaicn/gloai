package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioUIHelper {
    public static final com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper a;

    static StudioUIHelper()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.a = new com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper();
        return;
    }

    private StudioUIHelper()
    {
        return;
    }

    public static final synthetic java.io.File a(com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper p0, android.graphics.Bitmap p1)
    {
        return p0.g(p1);
    }

    public static synthetic android.graphics.Bitmap d(com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper p1, com.lansosdk.box.LSOLayerDisplayView p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        return p1.c(p2, p3, p4);
    }

    public final Object b(com.lansosdk.box.LSOLayerDisplayView p13, j4.l p14, kotlin.coroutines.c p15)
    {
        Object[] v0_2;
        if (!(p15 instanceof com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$1(this, p15);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$1) p15);
            Object v1_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$1) p15).label = (v1_2 - -2147483648);
            }
        }
        String v15_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v15_1);
                kotlin.l v12_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.d(this, p13, 0, 0, 6, 0);
                if (v12_1 != null) {
                    timber.log.Timber$a v13_1 = kotlinx.coroutines.x0.b();
                    String v15_3 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$thumbnailUrl$1(v12_1, 0);
                    v0_2.L$0 = p14;
                    v0_2.label = 1;
                    v15_1 = kotlinx.coroutines.g.e(v13_1, v15_3, v0_2);
                    if (v15_1 != v1_1) {
                        p14.invoke(((String) v15_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    String v15_4 = new Object[0];
                    timber.log.Timber.a.r("截图失败，bitmap为null", v15_4);
                    p14.invoke(0);
                    return kotlin.l.a;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v12_4 = new IllegalStateException;
                    v12_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_4;
                } else {
                    p14 = ((j4.l) v0_2.L$0);
                    kotlin.e.b(v15_1);
                }
            }
        } catch (Object[] v0_3) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.t(v0_3, "截图并上传失败", v0_4);
            p14.invoke(0);
        }
        return kotlin.l.a;
    }

    public final android.graphics.Bitmap c(com.lansosdk.box.LSOLayerDisplayView p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "displayView");
        if (p4.surfaceTexture() != null) {
            android.graphics.Bitmap v3_5 = this.f(p4);
            if (v3_5 != null) {
                if ((p5 <= null) || (p6 <= null)) {
                    android.graphics.Bitmap v3_1 = v3_5.getBitmap();
                } else {
                    v3_1 = v3_5.getBitmap(p5, p6);
                }
                if (v3_1 != null) {
                    return v3_1;
                }
            }
            Object[] v5_1 = new Object[0];
            timber.log.Timber.a.r("无法从SurfaceTexture获取Bitmap，TextureView获取失败", v5_1);
            return 0;
        } else {
            Object[] v5_2 = new Object[0];
            timber.log.Timber.a.r("SurfaceTexture为null，无法截图", v5_2);
            return 0;
        }
    }

    public final android.view.TextureView e(android.view.View p4)
    {
        if (!(p4 instanceof android.view.TextureView)) {
            if ((p4 instanceof android.view.ViewGroup)) {
                int v0_2 = ((android.view.ViewGroup) p4).getChildCount();
                int v1 = 0;
                while (v1 < v0_2) {
                    android.view.TextureView v2_0 = ((android.view.ViewGroup) p4).getChildAt(v1);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                    android.view.TextureView v2_1 = this.e(v2_0);
                    if (v2_1 == null) {
                        v1++;
                    } else {
                        return v2_1;
                    }
                }
            }
            return 0;
        } else {
            return ((android.view.TextureView) p4);
        }
    }

    public final android.view.TextureView f(com.lansosdk.box.LSOLayerDisplayView p5)
    {
        timber.log.Timber$a v0_4;
        timber.log.Timber$a v0_3 = p5.getClass().getSuperclass();
        android.view.TextureView v1_1 = 0;
        if (v0_3 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.getDeclaredField("textureRenderView");
        }
        if (v0_4 != null) {
            v0_4.setAccessible(1);
        } else {
        }
        timber.log.Timber$a v0_1;
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_4.get(p5);
        }
        if ((v0_1 instanceof android.view.TextureView)) {
            v1_1 = ((android.view.TextureView) v0_1);
        }
        if (v1_1 == null) {
            return this.e(p5);
        } else {
            return v1_1;
        }
    }

    public final java.io.File g(android.graphics.Bitmap p7)
    {
        try {
            timber.log.Timber$a v0_5 = com.yunke.base.YKAppContext.Companion.getContext().getCacheDir();
            String v2_4 = System.currentTimeMillis();
            StringBuilder v4_0 = new StringBuilder();
            v4_0.append("thumbnail_");
            v4_0.append(v2_4);
            v4_0.append(".jpg");
            Throwable v1_0 = new java.io.File(v0_5, v4_0.toString());
            timber.log.Timber$a v0_2 = new java.io.FileOutputStream(v1_0);
            try {
                p7.compress(android.graphics.Bitmap$CompressFormat.JPEG, 85, v0_2);
            } catch (Throwable v7_1) {
                try {
                    throw v7_1;
                } catch (Throwable v1_1) {
                    kotlin.io.b.a(v0_2, v7_1);
                    throw v1_1;
                }
            }
            kotlin.io.b.a(v0_2, 0);
            return v1_0;
        } catch (Throwable v7_2) {
            Throwable v1_3 = new Object[0];
            timber.log.Timber.a.f(v7_2, "保存截图文件失败", v1_3);
            return 0;
        }
    }
}
