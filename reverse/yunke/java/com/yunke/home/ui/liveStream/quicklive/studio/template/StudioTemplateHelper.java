package com.yunke.home.ui.liveStream.quicklive.studio.template;
public final class StudioTemplateHelper {
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper b;

    public StudioTemplateHelper(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2, com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "layerUIHelper");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p0)
    {
        return p0.a;
    }

    public static final synthetic Object b(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p0, kotlin.coroutines.c p1)
    {
        return p0.e(p1);
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper c(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p0)
    {
        return p0.b;
    }

    public static final synthetic Object d(com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper p0, kotlin.coroutines.c p1)
    {
        return p0.f(p1);
    }

    public final Object e(kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$1) p7);
            Object v1_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            String v7_4 = this.a.requireContext().getExternalFilesDir("edit");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
            String v7_5 = v7_4.getAbsolutePath();
            kotlinx.coroutines.h0 v2_3 = new StringBuilder();
            v2_3.append(v7_5);
            v2_3.append("/live_green_video.mp4");
            String v7_7 = v2_3.toString();
            if (!new java.io.File(v7_7).exists()) {
                kotlinx.coroutines.h0 v2_7 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$2 v4_1 = new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getGreenVideoDemoPath$2(this, v7_7, 0);
                v0_2.L$0 = v7_7;
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v2_7, v4_1, v0_2) == v1_1) {
                    return v1_1;
                }
            }
            return v7_7;
        } else {
            if (v2_0 != 1) {
                Object v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                Object v6_4 = ((String) v0_2.L$0);
                kotlin.e.b(v7_1);
                return v6_4;
            }
        }
    }

    public final Object f(kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$1) p7);
            Object v1_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            String v7_4 = this.a.requireContext().getExternalFilesDir("edit");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
            String v7_5 = v7_4.getAbsolutePath();
            kotlinx.coroutines.h0 v2_3 = new StringBuilder();
            v2_3.append(v7_5);
            v2_3.append("/live_record_video_demo.mp4");
            String v7_7 = v2_3.toString();
            if (!new java.io.File(v7_7).exists()) {
                kotlinx.coroutines.h0 v2_7 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$2 v4_1 = new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$getVideoDemoPath$2(this, v7_7, 0);
                v0_2.L$0 = v7_7;
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v2_7, v4_1, v0_2) == v1_1) {
                    return v1_1;
                }
            }
            return v7_7;
        } else {
            if (v2_0 != 1) {
                Object v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                Object v6_4 = ((String) v0_2.L$0);
                kotlin.e.b(v7_1);
                return v6_4;
            }
        }
    }

    public final void g()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadActionTemplate$1(this, 0), 3, 0);
        return;
    }

    public final void h()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadGreenTemplate$1(this, 0), 3, 0);
        return;
    }

    public final void i()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadMixTemplate$1(this, 0), 3, 0);
        return;
    }

    public final void j(com.yunke.api.live.model.LiveType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "template");
        int v2_2 = com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$a.a[p2.ordinal()];
        if (v2_2 == 1) {
            this.k();
            return;
        } else {
            if (v2_2 == 2) {
                this.i();
                return;
            } else {
                if (v2_2 == 3) {
                    this.h();
                    return;
                } else {
                    if (v2_2 == 4) {
                        this.g();
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void k()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$loadVideoTemplate$1(this, 0), 3, 0);
        return;
    }
}
