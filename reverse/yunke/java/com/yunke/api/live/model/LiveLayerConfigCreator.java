package com.yunke.api.live.model;
public final class LiveLayerConfigCreator {
    public static final com.yunke.api.live.model.LiveLayerConfigCreator INSTANCE;

    static LiveLayerConfigCreator()
    {
        com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE = new com.yunke.api.live.model.LiveLayerConfigCreator();
        return;
    }

    private LiveLayerConfigCreator()
    {
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveActionLayerConfig buildLiveActionConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator p1, java.util.List p2, java.util.List p3, java.util.List p4, java.util.List p5, com.yunke.api.live.model.RatioType p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        return p1.buildLiveActionConfig(p2, p3, p4, p5, p6);
    }

    public static synthetic com.yunke.api.live.model.LiveGreenLayerConfig buildLiveGreenConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator p1, com.yunke.api.live.model.MixWindowParam p2, java.util.List p3, java.util.List p4, java.util.List p5, java.util.List p6, java.util.List p7, java.util.List p8, String p9, com.yunke.api.live.model.RatioType p10, int p11, Object p12)
    {
        if ((p11 & 8) != 0) {
            p5 = 0;
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = 0;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        return p1.buildLiveGreenConfig(p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public static synthetic com.yunke.api.live.model.LiveVideoLayerConfig buildLiveVideoConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator p1, java.util.List p2, java.util.List p3, java.util.List p4, java.util.List p5, java.util.List p6, com.yunke.api.live.model.RatioType p7, boolean p8, int p9, Object p10)
    {
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        return p1.buildLiveVideoConfig(p2, p3, p4, p5, p6, p7, p8);
    }

    public static synthetic com.yunke.api.live.model.LiveMixLayerConfig buildMixConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator p1, com.yunke.api.live.model.MixWindowParam p2, java.util.List p3, java.util.List p4, java.util.List p5, java.util.List p6, java.util.List p7, com.yunke.api.live.model.RatioType p8, java.util.HashMap p9, com.yunke.api.live.model.GreenMattingType p10, int p11, Object p12)
    {
        if ((p11 & 4) != 0) {
            p4 = 0;
        }
        if ((p11 & 8) != 0) {
            p5 = 0;
        }
        if ((p11 & 16) != 0) {
            p6 = 0;
        }
        if ((p11 & 32) != 0) {
            p7 = 0;
        }
        if ((p11 & 64) != 0) {
            p8 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        if ((p11 & 128) != 0) {
            p9 = 0;
        }
        if ((p11 & 256) != 0) {
            p10 = com.yunke.api.live.model.GreenMattingType.NONE;
        }
        return p1.buildMixConfig(p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public static synthetic com.yunke.api.live.model.RenderFormat getRenderFormatByDataSizeType$default(com.yunke.api.live.model.LiveLayerConfigCreator p0, com.yunke.api.live.model.DataSizeType p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1920;
        }
        if ((p4 & 4) != 0) {
            p3 = 1080;
        }
        return p0.getRenderFormatByDataSizeType(p1, p2, p3);
    }

    public static synthetic com.yunke.api.live.model.RenderFormat getRequestSizeByLivePlatform$default(com.yunke.api.live.model.LiveLayerConfigCreator p0, com.yunke.api.live.model.RatioType p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        return p0.getRequestSizeByLivePlatform(p1);
    }

    private final boolean isSmallSizeDevice()
    {
        return com.yunke.base.utils.o.a.c();
    }

    public final com.yunke.api.live.model.LiveActionLayerConfig buildLiveActionConfig(java.util.List p53, java.util.List p54, java.util.List p55, java.util.List p56, com.yunke.api.live.model.RatioType p57)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "ratioType");
        String v1_12 = this.getLayerSize(p57);
        com.yunke.api.live.model.LayerItemInfo v3_1 = new com.yunke.api.live.model.LayerItemInfo(((Number) v1_12.getFirst()).intValue(), ((Number) v1_12.getSecond()).intValue(), com.yunke.api.live.model.ScaleType.NONE, ((float) ((Number) v1_12.getFirst()).intValue()), ((float) ((Number) v1_12.getSecond()).intValue()), 0, 0, 0, (((float) ((Number) v1_12.getSecond()).intValue()) / 1073741824), (((float) ((Number) v1_12.getFirst()).intValue()) / 1073741824), 0, 0, 0, com.yunke.api.live.model.LayerType.NV12, 0, 0, 0, 0, 0, 0, 0, 2081984, 0);
        com.yunke.api.live.model.LayerItemInfo v2_1 = 0;
        if (((p55 != null) && (!p55.isEmpty())) || ((p56 != null) && (!p56.isEmpty()))) {
            int v29 = ((Number) v1_12.getFirst()).intValue();
            int v30 = ((Number) v1_12.getSecond()).intValue();
            java.util.List v4_11 = ((float) ((Number) v1_12.getFirst()).intValue());
            float v5_4 = ((float) ((Number) v1_12.getSecond()).intValue());
            float v37 = (((float) ((Number) v1_12.getFirst()).intValue()) / 1073741824);
            float v38 = (((float) ((Number) v1_12.getSecond()).intValue()) / 1073741824);
            if (p55 != null) {
                v2_1 = new java.util.ArrayList(kotlin.collections.p.t(p55, 10));
                java.util.Iterator v0_1 = p55.iterator();
                while (v0_1.hasNext()) {
                    v2_1.add(((com.yunke.api.live.model.PasterScene) v0_1.next()).getUrl());
                }
            }
            v2_1 = new com.yunke.api.live.model.LayerItemInfo(v29, v30, com.yunke.api.live.model.ScaleType.FILL_COMPOSITION, v4_11, v5_4, -1028390912, 0, 0, v37, v38, 0, 1, 1, com.yunke.api.live.model.LayerType.BITMAP, 0, 0, 0, v2_1, p56, 0, 0, 1688768, 0);
        }
        return new com.yunke.api.live.model.LiveActionLayerConfig(v3_1, p53, p54, v2_1);
    }

    public final com.yunke.api.live.model.LiveGreenLayerConfig buildLiveGreenConfig(com.yunke.api.live.model.MixWindowParam p49, java.util.List p50, java.util.List p51, java.util.List p52, java.util.List p53, java.util.List p54, java.util.List p55, String p56, com.yunke.api.live.model.RatioType p57)
    {
        int v5_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "mixWindowParam");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "foregroundVideoList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "ratioType");
        String v1_1 = this.getLayerSize(p57);
        com.yunke.api.live.model.LayerType v38 = com.yunke.api.live.model.LayerType.VIDEO;
        com.yunke.api.live.model.LayerItemInfo v3_2 = new com.yunke.api.live.model.LayerItemInfo(((int) p49.getHeight()), ((int) p49.getWidth()), com.yunke.api.live.model.ScaleType.FILL_COMPOSITION, p49.getHeight(), p49.getWidth(), p49.getRotation(), 0, 0, p49.getPosX(), p49.getPosY(), 0, 1, 1, v38, p50, p52, p53, 0, 0, p49.getGreenMattingType(), p49.getUseVideoMask(), 394432, 0);
        com.yunke.api.live.model.LayerItemInfo v2_4 = 0;
        if (p51 == null) {
            v5_0 = 0;
        } else {
            v5_0 = new com.yunke.api.live.model.LayerItemInfo(((Number) v1_1.getFirst()).intValue(), ((Number) v1_1.getSecond()).intValue(), com.yunke.api.live.model.ScaleType.NONE, ((float) ((Number) v1_1.getFirst()).intValue()), ((float) ((Number) v1_1.getSecond()).intValue()), 0, 0, 0, (((Number) v1_1.getSecond()).floatValue() / 1073741824), (((Number) v1_1.getFirst()).floatValue() / 1073741824), 0, 0, 0, v38, p51, 0, 0, 0, 0, 0, 0, 2065600, 0);
        }
        if (((p54 != null) && (!p54.isEmpty())) || ((p55 != null) && (!p55.isEmpty()))) {
            int v8_0 = ((Number) v1_1.getFirst()).intValue();
            int v9_0 = ((Number) v1_1.getSecond()).intValue();
            float v11_0 = ((float) ((Number) v1_1.getFirst()).intValue());
            float v12_0 = ((float) ((Number) v1_1.getSecond()).intValue());
            float v16_0 = (((float) ((Number) v1_1.getFirst()).intValue()) / 1073741824);
            float v17_0 = (((float) ((Number) v1_1.getSecond()).intValue()) / 1073741824);
            if (p54 != null) {
                v2_4 = new java.util.ArrayList(kotlin.collections.p.t(p54, 10));
                java.util.Iterator v0_1 = p54.iterator();
                while (v0_1.hasNext()) {
                    v2_4.add(((com.yunke.api.live.model.PasterScene) v0_1.next()).getUrl());
                }
            }
            v2_4 = new com.yunke.api.live.model.LayerItemInfo(v8_0, v9_0, com.yunke.api.live.model.ScaleType.CROP_FILL_COMPOSITION, v11_0, v12_0, -1028390912, 0, 0, v16_0, v17_0, 0, 2, 2, com.yunke.api.live.model.LayerType.BITMAP, 0, 0, 0, v2_4, p55, 0, 0, 1688768, 0);
        }
        return new com.yunke.api.live.model.LiveGreenLayerConfig(v5_0, v3_2, v2_4, p56);
    }

    public final com.yunke.api.live.model.LiveVideoLayerConfig buildLiveVideoConfig(java.util.List p53, java.util.List p54, java.util.List p55, java.util.List p56, java.util.List p57, com.yunke.api.live.model.RatioType p58, boolean p59)
    {
        com.yunke.api.live.model.LayerItemInfo v2_22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "videoInfos");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "ratioType");
        String v1_11 = this.getLayerSize(p58);
        boolean v4_0 = ((Number) v1_11.getFirst()).intValue();
        float v5_1 = ((Number) v1_11.getSecond()).intValue();
        float v7 = ((float) ((Number) v1_11.getFirst()).intValue());
        float v8 = ((float) ((Number) v1_11.getSecond()).intValue());
        float v12 = (((float) ((Number) v1_11.getSecond()).intValue()) / 1073741824);
        int vtmp13 = ((Number) v1_11.getFirst()).intValue();
        if (!p59) {
            v2_22 = com.yunke.api.live.model.GreenMattingType.NONE;
        } else {
            v2_22 = com.yunke.api.live.model.GreenMattingType.GREEN_MATTING;
        }
        com.yunke.api.live.model.LayerItemInfo v3_2 = new com.yunke.api.live.model.LayerItemInfo(v4_0, v5_1, com.yunke.api.live.model.ScaleType.NONE, v7, v8, 0, 0, 0, v12, (((float) vtmp13) / 1073741824), 0, 0, 0, com.yunke.api.live.model.LayerType.VIDEO, p53, p54, p55, 0, 0, v2_22, 0, 1443008, 0);
        com.yunke.api.live.model.LayerItemInfo v2_3 = 0;
        if (((p56 != null) && (!p56.isEmpty())) || ((p57 != null) && (!p57.isEmpty()))) {
            int v29 = ((Number) v1_11.getFirst()).intValue();
            int v30 = ((Number) v1_11.getSecond()).intValue();
            boolean v4_10 = ((float) ((Number) v1_11.getFirst()).intValue());
            float v5_0 = ((float) ((Number) v1_11.getSecond()).intValue());
            float v37 = (((float) ((Number) v1_11.getFirst()).intValue()) / 1073741824);
            float v38 = (((float) ((Number) v1_11.getSecond()).intValue()) / 1073741824);
            if (p56 != null) {
                v2_3 = new java.util.ArrayList(kotlin.collections.p.t(p56, 10));
                java.util.Iterator v0_1 = p56.iterator();
                while (v0_1.hasNext()) {
                    v2_3.add(((com.yunke.api.live.model.PasterScene) v0_1.next()).getUrl());
                }
            }
            v2_3 = new com.yunke.api.live.model.LayerItemInfo(v29, v30, com.yunke.api.live.model.ScaleType.CROP_FILL_COMPOSITION, v4_10, v5_0, -1028390912, 0, 0, v37, v38, 0, 1, 1, com.yunke.api.live.model.LayerType.BITMAP, 0, 0, 0, v2_3, p57, 0, 0, 1688768, 0);
        }
        return new com.yunke.api.live.model.LiveVideoLayerConfig(v3_2, v2_3);
    }

    public final com.yunke.api.live.model.LiveMixLayerConfig buildMixConfig(com.yunke.api.live.model.MixWindowParam p55, java.util.List p56, java.util.List p57, java.util.List p58, java.util.List p59, java.util.List p60, com.yunke.api.live.model.RatioType p61, java.util.HashMap p62, com.yunke.api.live.model.GreenMattingType p63)
    {
        com.yunke.api.live.model.LayerItemInfo v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "mixWindowParam");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "videoInfos");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "ratioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "backgroundGreenMattingType");
        com.yunke.api.live.model.LayerItemInfo v2_5 = p55.getCameraInBackground();
        String v1_1 = this.getLayerSize(p61);
        if (v2_5 == null) {
            v4_1 = new com.yunke.api.live.model.LayerItemInfo(((Number) v1_1.getFirst()).intValue(), ((Number) v1_1.getSecond()).intValue(), com.yunke.api.live.model.ScaleType.NONE, ((float) ((Number) v1_1.getFirst()).intValue()), ((float) ((Number) v1_1.getSecond()).intValue()), 0, 0, 0, (((float) ((Number) v1_1.getFirst()).intValue()) / 1073741824), (((float) ((Number) v1_1.getSecond()).intValue()) / 1073741824), 0, 0, 0, com.yunke.api.live.model.LayerType.VIDEO, p56, p57, p58, 0, 0, p63, p55.getUseVideoMask(), 394432, 0);
        } else {
            v4_1 = new com.yunke.api.live.model.LayerItemInfo(((Number) v1_1.getFirst()).intValue(), ((Number) v1_1.getSecond()).intValue(), com.yunke.api.live.model.ScaleType.FILL_COMPOSITION, p55.getHeight(), p55.getWidth(), p55.getRotation(), 0, 0, p55.getPosX(), p55.getPosY(), 0, 1, 1, com.yunke.api.live.model.LayerType.VIDEO, p56, p57, p58, 0, 0, p55.getGreenMattingType(), 0, 394432, 0);
        }
        com.yunke.api.live.model.LayerItemInfo v29 = v4_1;
        com.yunke.api.live.model.LayerItemInfo v4_3;
        if (v2_5 == null) {
            v4_3 = new com.yunke.api.live.model.LayerItemInfo(((Number) v1_1.getFirst()).intValue(), ((Number) v1_1.getSecond()).intValue(), com.yunke.api.live.model.ScaleType.FILL_COMPOSITION, p55.getHeight(), p55.getWidth(), p55.getRotation(), 0, 0, p55.getPosX(), p55.getPosY(), 0, 1, 1, com.yunke.api.live.model.LayerType.NV12, 0, 0, 0, 0, 0, p55.getGreenMattingType(), 0, 509120, 0);
        } else {
            v4_3 = new com.yunke.api.live.model.LayerItemInfo(((Number) v1_1.getFirst()).intValue(), ((Number) v1_1.getSecond()).intValue(), com.yunke.api.live.model.ScaleType.NONE, ((float) ((Number) v1_1.getFirst()).intValue()), ((float) ((Number) v1_1.getSecond()).intValue()), 0, 0, 0, (((float) ((Number) v1_1.getFirst()).intValue()) / 1073741824), (((float) ((Number) v1_1.getSecond()).intValue()) / 1073741824), 0, 0, 0, com.yunke.api.live.model.LayerType.NV12, 0, 0, 0, 0, 0, p63, 0, 509120, 0);
        }
        com.yunke.api.live.model.LayerItemInfo v2_25 = 0;
        if (((p59 != null) && (!p59.isEmpty())) || ((p60 != null) && (!p60.isEmpty()))) {
            int v31 = ((Number) v1_1.getFirst()).intValue();
            int v32 = ((Number) v1_1.getSecond()).intValue();
            boolean v5_12 = ((float) ((Number) v1_1.getFirst()).intValue());
            float v6_6 = ((float) ((Number) v1_1.getSecond()).intValue());
            float v39 = (((float) ((Number) v1_1.getFirst()).intValue()) / 1073741824);
            float v40 = (((float) ((Number) v1_1.getSecond()).intValue()) / 1073741824);
            if (p59 != null) {
                v2_25 = new java.util.ArrayList(kotlin.collections.p.t(p59, 10));
                java.util.Iterator v0_1 = p59.iterator();
                while (v0_1.hasNext()) {
                    v2_25.add(((com.yunke.api.live.model.PasterScene) v0_1.next()).getUrl());
                }
            }
            v2_25 = new com.yunke.api.live.model.LayerItemInfo(v31, v32, com.yunke.api.live.model.ScaleType.FILL_COMPOSITION, v5_12, v6_6, -1028390912, 0, 0, v39, v40, 0, 1, 2, com.yunke.api.live.model.LayerType.BITMAP, 0, 0, 0, v2_25, p60, 0, 0, 1688768, 0);
        }
        java.util.Iterator v0_2 = new com.yunke.api.live.model.LiveMixLayerConfig;
        v0_2(v4_3, v29, p55.getCameraInBackground(), v2_25, p62);
        return v0_2;
    }

    public final kotlin.Pair getLayerSize(com.yunke.api.live.model.RatioType p7)
    {
        Integer v0_1 = Integer.valueOf(1920);
        Integer v1_1 = Integer.valueOf(608);
        Integer v2_1 = Integer.valueOf(1080);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "ratioType");
        if (!this.isSmallSizeDevice()) {
            kotlin.NoWhenBranchMatchedException v6_3 = com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$0[p7.ordinal()];
            if (v6_3 == 1) {
                return kotlin.f.a(v0_1, v2_1);
            } else {
                if (v6_3 == 2) {
                    return kotlin.f.a(Integer.valueOf(1440), v2_1);
                } else {
                    if (v6_3 != 3) {
                        kotlin.NoWhenBranchMatchedException v6_8 = new kotlin.NoWhenBranchMatchedException;
                        v6_8();
                        throw v6_8;
                    } else {
                        return kotlin.f.a(v2_1, v1_1);
                    }
                }
            }
        } else {
            kotlin.NoWhenBranchMatchedException v6_11 = com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$0[p7.ordinal()];
            if (v6_11 == 1) {
                return kotlin.f.a(v0_1, v2_1);
            } else {
                if (v6_11 == 2) {
                    return kotlin.f.a(v2_1, Integer.valueOf(810));
                } else {
                    if (v6_11 != 3) {
                        kotlin.NoWhenBranchMatchedException v6_16 = new kotlin.NoWhenBranchMatchedException;
                        v6_16();
                        throw v6_16;
                    } else {
                        return kotlin.f.a(v2_1, v1_1);
                    }
                }
            }
        }
    }

    public final kotlin.Pair getLayerSizeForUI(com.yunke.api.live.model.RatioType p6)
    {
        Integer v0_1 = Integer.valueOf(1264);
        Integer v1_1 = Integer.valueOf(1080);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "ratioType");
        if (!this.isSmallSizeDevice()) {
            kotlin.NoWhenBranchMatchedException v5_2 = com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$0[p6.ordinal()];
            if (v5_2 == 1) {
                return kotlin.f.a(v0_1, Integer.valueOf(2248));
            } else {
                if (v5_2 == 2) {
                    return kotlin.f.a(v0_1, Integer.valueOf(948));
                } else {
                    if (v5_2 != 3) {
                        kotlin.NoWhenBranchMatchedException v5_9 = new kotlin.NoWhenBranchMatchedException;
                        v5_9();
                        throw v5_9;
                    } else {
                        return kotlin.f.a(v1_1, Integer.valueOf(492));
                    }
                }
            }
        } else {
            kotlin.NoWhenBranchMatchedException v5_14 = com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$0[p6.ordinal()];
            if (v5_14 == 1) {
                return kotlin.f.a(v1_1, Integer.valueOf(1920));
            } else {
                if (v5_14 == 2) {
                    return kotlin.f.a(v1_1, Integer.valueOf(810));
                } else {
                    if (v5_14 != 3) {
                        kotlin.NoWhenBranchMatchedException v5_21 = new kotlin.NoWhenBranchMatchedException;
                        v5_21();
                        throw v5_21;
                    } else {
                        return kotlin.f.a(v1_1, Integer.valueOf(484));
                    }
                }
            }
        }
    }

    public final com.yunke.api.live.model.RenderFormat getRenderFormatByDataSizeType(com.yunke.api.live.model.DataSizeType p9, int p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "dataSizeType");
        kotlin.NoWhenBranchMatchedException v8_3 = com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$1[p9.ordinal()];
        if (v8_3 == 1) {
            return new com.yunke.api.live.model.RenderFormat(0, p9, 960, 640, 1, 0);
        } else {
            if (v8_3 == 2) {
                return new com.yunke.api.live.model.RenderFormat(0, p9, 1280, 720, 1, 0);
            } else {
                if (v8_3 == 3) {
                    return new com.yunke.api.live.model.RenderFormat(0, p9, 1920, 1080, 1, 0);
                } else {
                    if (v8_3 != 4) {
                        kotlin.NoWhenBranchMatchedException v8_2 = new kotlin.NoWhenBranchMatchedException;
                        v8_2();
                        throw v8_2;
                    } else {
                        return new com.yunke.api.live.model.RenderFormat(0, p9, p10, p11, 1, 0);
                    }
                }
            }
        }
    }

    public final com.yunke.api.live.model.RenderFormat getRequestSizeByLivePlatform(com.yunke.api.live.model.RatioType p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "ratioType");
        boolean v10_3 = com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$0[p10.ordinal()];
        if (v10_3 == 1) {
            return new com.yunke.api.live.model.RenderFormat(0, com.yunke.api.live.model.DataSizeType.TYPE_1080P, 1920, 1080, 1, 0);
        } else {
            if (v10_3 == 2) {
                if (!this.isSmallSizeDevice()) {
                    return new com.yunke.api.live.model.RenderFormat(0, com.yunke.api.live.model.DataSizeType.TYPE_FULL, 1920, 1440, 1, 0);
                } else {
                    return new com.yunke.api.live.model.RenderFormat(0, com.yunke.api.live.model.DataSizeType.TYPE_FULL, 1440, 1080, 1, 0);
                }
            } else {
                if (v10_3 != 3) {
                    boolean v9_3 = new kotlin.NoWhenBranchMatchedException;
                    v9_3();
                    throw v9_3;
                } else {
                    boolean v9_4 = com.yunke.base.utils.o.a;
                    if (!v9_4.c()) {
                        if (!v9_4.d()) {
                            return new com.yunke.api.live.model.RenderFormat(0, com.yunke.api.live.model.DataSizeType.TYPE_FULL, 1920, 1440, 1, 0);
                        } else {
                            return new com.yunke.api.live.model.RenderFormat(0, com.yunke.api.live.model.DataSizeType.TYPE_FULL, 1920, 1440, 1, 0);
                        }
                    } else {
                        return new com.yunke.api.live.model.RenderFormat(0, com.yunke.api.live.model.DataSizeType.TYPE_FULL, 1440, 1080, 1, 0);
                    }
                }
            }
        }
    }
}
