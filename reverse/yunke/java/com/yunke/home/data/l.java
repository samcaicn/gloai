package com.yunke.home.data;
public final class l {

    public l()
    {
        return;
    }

    public static synthetic com.yunke.api.live.model.TaskInfo c(com.yunke.home.data.l p19, long p20, com.yunke.api.live.model.LivePlatform p22, com.yunke.api.live.model.LiveType p23, java.util.List p24, java.util.List p25, java.util.List p26, com.yunke.api.live.model.PasterPlayMode p27, String p28, String p29, com.yunke.api.live.model.AudioSourceType p30, com.yunke.api.live.model.DurationUseType p31, int p32, com.yunke.api.live.model.RatioType p33, java.util.List p34, int p35, Object p36)
    {
        java.util.List v8;
        if ((p35 & 8) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        java.util.List v9;
        if ((p35 & 16) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        java.util.List v10;
        if ((p35 & 32) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        com.yunke.api.live.model.PasterPlayMode v11;
        if ((p35 & 64) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p35 & 128) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p35 & 256) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        int v16;
        if ((p35 & 2048) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        com.yunke.api.live.model.RatioType v17;
        if ((p35 & 4096) == 0) {
            v17 = p33;
        } else {
            v17 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        java.util.List v18;
        if ((p35 & 8192) == 0) {
            v18 = p34;
        } else {
            v18 = 0;
        }
        return p19.b(p20, p22, p23, v8, v9, v10, v11, v12, v13, p30, p31, v16, v17, v18);
    }

    public static synthetic com.yunke.home.model.request.AddTaskRequest m(com.yunke.home.data.l p1, com.yunke.api.live.model.LiveInfo p2, java.util.List p3, Integer p4, String p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        return p1.l(p2, p3, p4, p5);
    }

    public static final void n(java.util.List p2, String p3)
    {
        if ((p2 == null) || (!p2.isEmpty())) {
            com.yunke.api.home.model.InteractionId v0_3 = p2.iterator();
            while (v0_3.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.home.model.InteractionId) v0_3.next()).getInteractionId(), p3)) {
                    return;
                }
            }
        }
        p2.add(new com.yunke.api.home.model.InteractionId(p3));
        return;
    }

    public static synthetic com.yunke.api.rpa.model.InteractionNewRule p(com.yunke.home.data.l p0, java.util.List p1, boolean p2, com.yunke.api.live.model.RoomType p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = com.yunke.api.live.model.RoomType.NORMAL;
        }
        return p0.o(p1, p2, p3);
    }

    public final java.util.List a(java.util.List p12, com.yunke.api.live.model.LivePlatform p13, long p14)
    {
        this = java.util.Calendar.getInstance();
        this.setTime(new java.util.Date(p14));
        java.util.ArrayList v13_3 = new java.util.ArrayList();
        java.util.Iterator v12_1 = p12.iterator();
        while (v12_1.hasNext()) {
            com.yunke.home.model.response.AudioLibrary v14_3 = ((com.yunke.home.model.response.AudioLibrary) v12_1.next());
            String v15_0 = com.yunke.api.live.model.TaskInfo.Companion;
            v15_0.getDateFormat().format(this.getTime());
            this.add(14, ((int) v14_3.getDuration()));
            v15_0.getDateFormat().format(this.getTime());
            String v15_2 = v14_3.getUrl();
            if (com.yunke.base.utils.u.a.a(v15_2)) {
                com.yunke.api.live.model.AudioInfo v0_7 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v15_2));
                if (w.b.a(v0_7)) {
                    v15_2 = v0_7.getAbsolutePath();
                }
            }
            String v4 = v15_2;
            String v15_3 = v14_3.getId();
            if (v15_3.length() == 0) {
                long v5_0 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "toString(...)");
                v15_3 = kotlin.text.t.B(v5_0, "-", "", 0, 4, 0);
            }
            String v1_5 = v15_3;
            String v3 = v14_3.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4);
            v13_3.add(new com.yunke.api.live.model.AudioInfo(v1_5, 0, v3, v4, v14_3.getDuration(), 2, 0));
        }
        return v13_3;
    }

    public final com.yunke.api.live.model.TaskInfo b(long p33, com.yunke.api.live.model.LivePlatform p35, com.yunke.api.live.model.LiveType p36, java.util.List p37, java.util.List p38, java.util.List p39, com.yunke.api.live.model.PasterPlayMode p40, String p41, String p42, com.yunke.api.live.model.AudioSourceType p43, com.yunke.api.live.model.DurationUseType p44, int p45, com.yunke.api.live.model.RatioType p46, java.util.List p47)
    {
        java.util.List v30;
        String v6_2 = java.util.Calendar.getInstance();
        v6_2.setTime(new java.util.Date(p33));
        int v7_1 = com.yunke.api.live.model.TaskInfo.Companion;
        String v6_1 = v7_1.getDateFormat().format(v6_2.getTime());
        java.util.List v9_1 = 1;
        if ((p37 == null) || ((p37.isEmpty() ^ v9_1) != v9_1)) {
            v30 = 0;
        } else {
            v30 = this.a(p37, p35, p33);
        }
        if ((p38 == null) || ((p38.isEmpty() ^ v9_1) != v9_1)) {
            java.util.List v31 = 0;
        } else {
            v31 = this.a(p38, p35, p33);
        }
        com.yunke.api.live.model.TaskInfo v0_9;
        com.yunke.api.live.model.PasterPlayMode v10_3;
        com.yunke.api.live.model.TaskInfo v0_5 = com.yunke.home.data.l$a.b[p44.ordinal()];
        if (v0_5 == 3) {
            if (v30 == null) {
                return 0;
            } else {
                com.yunke.api.live.model.TaskInfo v0_6 = v30.iterator();
                v10_3 = 0;
                while (v0_6.hasNext()) {
                    v10_3 += ((com.yunke.api.live.model.AudioInfo) v0_6.next()).getDuration();
                }
                v0_9 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p33 + v10_3)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "format(...)");
            }
        } else {
            if (v0_5 == 4) {
                if (p45 != 0) {
                    v10_3 = (((long) p45) * 1000);
                } else {
                    v10_3 = 28800000;
                }
                v0_9 = v7_1.getDateFormat().format(Long.valueOf((p33 + v10_3)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "format(...)");
            } else {
                return 0;
            }
        }
        int v17;
        int v4_3 = v0_9;
        timber.log.Timber$a v1_8 = System.currentTimeMillis();
        com.yunke.api.live.model.TaskInfo v0_13 = a3.k.d(new java.util.Date());
        if (p44 == com.yunke.api.live.model.DurationUseType.CUSTOM) {
            v17 = 0;
        } else {
            v17 = 1;
        }
        Object[] v3_14 = v6_1;
        int v5_3 = v10_3;
        String v11 = v0_13;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_14);
        com.yunke.api.live.model.TaskInfo v0_2 = new com.yunke.api.live.model.TaskInfo(v1_8, v3_14, v4_3, v5_3, 0, 0, p39, p40, v11, 1, p35, p41, p42, p36, v17, 0, 0, 0, 0, 0, p44, p43, p46, 0, 0, 26181632, 0);
        timber.log.Timber$a v1_1 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE;
        v0_2.setRenderFormat(v1_1.getRequestSizeByLivePlatform(v0_2.getRatioType()));
        v0_2.setLiveActionLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildLiveActionConfig$default(v1_1, v30, v31, p39, 0, 0, 24, 0));
        String v2_4 = new StringBuilder();
        v2_4.append("taskInfo=");
        v2_4.append(v0_2);
        Object[] v3_2 = new Object[0];
        timber.log.Timber.a.a(v2_4.toString(), v3_2);
        return v0_2;
    }

    public final com.yunke.api.live.model.TaskInfo d(long p35, com.yunke.api.live.model.LivePlatform p37, com.yunke.api.live.model.LiveType p38, java.util.List p39, java.util.List p40, java.util.List p41, java.util.List p42, java.util.List p43, com.yunke.api.live.model.PasterPlayMode p44, String p45, String p46, int p47, com.yunke.api.live.model.MixWindowParam p48, com.yunke.api.live.model.AudioSourceType p49, com.yunke.api.live.model.DurationUseType p50, String p51, com.yunke.api.live.model.RatioType p52)
    {
        java.util.List v30;
        String v6_2 = java.util.Calendar.getInstance();
        v6_2.setTime(new java.util.Date(p35));
        int v7_0 = com.yunke.api.live.model.TaskInfo.Companion;
        String v6_1 = v7_0.getDateFormat().format(v6_2.getTime());
        int v8_3 = 0;
        java.util.List v9_1 = 1;
        if ((p41 == null) || ((p41.isEmpty() ^ v9_1) != 1)) {
            v30 = 0;
        } else {
            v30 = this.a(p41, p37, p35);
        }
        if ((p42 == null) || ((p42.isEmpty() ^ v9_1) != v9_1)) {
            java.util.List v31 = 0;
        } else {
            v31 = this.a(p42, p37, p35);
        }
        java.util.List v32 = this.j(p40, p37, p35);
        if (p39 != null) {
            v8_3 = this.j(p39, p37, p35);
        }
        com.yunke.api.live.model.TaskInfo v0_3;
        java.util.List v33 = v8_3;
        com.yunke.api.live.model.TaskInfo v0_14 = com.yunke.home.data.l$a.b[p50.ordinal()];
        com.yunke.api.live.model.LiveLayerConfigCreator v10_0 = 0;
        if (v0_14 == 1) {
            com.yunke.api.live.model.TaskInfo v0_15 = v32.iterator();
            while (v0_15.hasNext()) {
                v10_0 += ((com.yunke.api.live.model.VideoInfo) v0_15.next()).getDuration();
            }
            v0_3 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p35 + v10_0)));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "format(...)");
        } else {
            if (v0_14 == 2) {
                if (p39 != null) {
                    com.yunke.api.live.model.TaskInfo v0_18 = p39.iterator();
                    while (v0_18.hasNext()) {
                        v10_0 += ((com.yunke.home.model.response.VideoLibrary) v0_18.next()).getDuration();
                    }
                }
                v0_3 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p35 + v10_0)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "format(...)");
            } else {
                if (v0_14 == 3) {
                    if (v30 != null) {
                        com.yunke.api.live.model.TaskInfo v0_21 = v30.iterator();
                        while (v0_21.hasNext()) {
                            v10_0 += ((com.yunke.api.live.model.AudioInfo) v0_21.next()).getDuration();
                        }
                    }
                    v0_3 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p35 + v10_0)));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "format(...)");
                } else {
                    if (v0_14 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v10_0 = (((long) p47) * 1000);
                        v0_3 = v7_0.getDateFormat().format(Long.valueOf((p35 + v10_0)));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "format(...)");
                    }
                }
            }
        }
        int v17_0;
        String v4_0 = v0_3;
        timber.log.Timber$a v1_5 = System.currentTimeMillis();
        com.yunke.api.live.model.TaskInfo v0_10 = a3.k.d(new java.util.Date());
        if (p50 == com.yunke.api.live.model.DurationUseType.CUSTOM) {
            v17_0 = 0;
        } else {
            v17_0 = 1;
        }
        Object[] v3_5 = v6_1;
        long v5_1 = v10_0;
        com.yunke.api.live.model.MixWindowParam v11_0 = v0_10;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_5);
        com.yunke.api.live.model.TaskInfo v0_12 = new com.yunke.api.live.model.TaskInfo(v1_5, v3_5, v4_0, v5_1, 0, 0, p43, p44, v11_0, 1, p37, p45, p46, p38, v17_0, 0, 0, 0, 0, 0, p50, p49, p52, 0, 0, 26181632, 0);
        com.yunke.api.live.model.LiveLayerConfigCreator v10_3 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE;
        v0_12.setRenderFormat(v10_3.getRequestSizeByLivePlatform(v0_12.getRatioType()));
        v0_12.setLiveGreenLayerConfig(v10_3.buildLiveGreenConfig(p48, v32, v33, v30, v31, p43, 0, p51, p52));
        String v2_1 = new StringBuilder();
        v2_1.append("taskInfo=");
        v2_1.append(v0_12);
        Object[] v3_7 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v3_7);
        return v0_12;
    }

    public final com.yunke.api.live.model.TaskInfo e(long p35, com.yunke.api.live.model.LivePlatform p37, com.yunke.api.live.model.LiveType p38, java.util.List p39, java.util.List p40, java.util.List p41, java.util.List p42, com.yunke.api.live.model.PasterPlayMode p43, String p44, String p45, com.yunke.api.live.model.AudioSourceType p46, com.yunke.api.live.model.DurationUseType p47, int p48, com.yunke.api.live.model.MixWindowParam p49, com.yunke.api.live.model.RatioType p50, java.util.HashMap p51, com.yunke.api.live.model.GreenMattingType p52)
    {
        java.util.List v31;
        long v5_3 = java.util.Calendar.getInstance();
        v5_3.setTime(new java.util.Date(p35));
        com.yunke.api.live.model.VideoInfo v6_0 = com.yunke.api.live.model.TaskInfo.Companion;
        long v5_2 = v6_0.getDateFormat().format(v5_3.getTime());
        java.util.List v30 = this.j(p39, p37, p35);
        com.yunke.api.live.model.MixWindowParam v8_2 = 1;
        if ((p40 == null) || ((p40.isEmpty() ^ v8_2) != 1)) {
            v31 = 0;
        } else {
            v31 = this.a(p40, p37, p35);
        }
        if ((p41 == null) || ((p41.isEmpty() ^ v8_2) != v8_2)) {
            java.util.List v32 = 0;
        } else {
            v32 = this.a(p41, p37, p35);
        }
        com.yunke.api.live.model.TaskInfo v0_9 = com.yunke.home.data.l$a.b[p47.ordinal()];
        if (v0_9 == 1) {
            return 0;
        } else {
            com.yunke.api.live.model.TaskInfo v0_2;
            java.util.List v9_1 = 0;
            if (v0_9 == 2) {
                com.yunke.api.live.model.TaskInfo v0_10 = v30.iterator();
                while (v0_10.hasNext()) {
                    v9_1 += ((com.yunke.api.live.model.VideoInfo) v0_10.next()).getDuration();
                }
                v0_2 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p35 + v9_1)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(...)");
            } else {
                if (v0_9 == 3) {
                    if (v31 == null) {
                        return 0;
                    } else {
                        com.yunke.api.live.model.TaskInfo v0_13 = v31.iterator();
                        while (v0_13.hasNext()) {
                            v9_1 += ((com.yunke.api.live.model.AudioInfo) v0_13.next()).getDuration();
                        }
                        v0_2 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p35 + v9_1)));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(...)");
                    }
                } else {
                    if (v0_9 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v9_1 = (((long) p48) * 1000);
                        v0_2 = v6_0.getDateFormat().format(Long.valueOf((p35 + v9_1)));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(...)");
                    }
                }
            }
            String v4_0 = v0_2;
            com.yunke.api.live.model.TaskInfo v0_4 = new java.util.HashMap();
            if ((p51 != null) && (!p51.isEmpty())) {
                timber.log.Timber$a v1_5 = p51.entrySet().iterator();
                while (v1_5.hasNext()) {
                    java.util.Iterator v2_5 = ((java.util.Map$Entry) v1_5.next());
                    com.yunke.api.live.model.VideoInfo v3_7 = v30.iterator();
                    while (v3_7.hasNext()) {
                        com.yunke.api.live.model.VideoInfo v6_3 = v3_7.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.VideoInfo) v6_3).getId(), v2_5.getKey())) {
                        }
                        com.yunke.api.live.model.VideoInfo v6_4 = ((com.yunke.api.live.model.VideoInfo) v6_3);
                        if (v6_4 != null) {
                            java.util.Iterator v2_8 = ((Iterable) v2_5.getValue()).iterator();
                            while (v2_8.hasNext()) {
                                v0_4.put(((String) v2_8.next()), v6_4);
                            }
                        }
                    }
                    v6_3 = 0;
                }
            }
            int v17_0;
            timber.log.Timber$a v1_6 = System.currentTimeMillis();
            boolean v11_1 = a3.k.d(new java.util.Date());
            if (p47 == com.yunke.api.live.model.DurationUseType.CUSTOM) {
                v17_0 = 0;
            } else {
                v17_0 = 1;
            }
            String v15_0 = v0_4;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
            String v33 = v15_0;
            com.yunke.api.live.model.TaskInfo v0_6 = new com.yunke.api.live.model.TaskInfo(v1_6, v5_2, v4_0, v9_1, 0, 0, p42, p43, v11_1, 1, p37, p44, p45, p38, v17_0, 0, 0, 0, 0, 0, p47, p46, p50, 0, 0, 26181632, 0);
            com.yunke.api.live.model.LiveLayerConfigCreator v7_3 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE;
            v0_6.setRenderFormat(v7_3.getRequestSizeByLivePlatform(v0_6.getRatioType()));
            v0_6.setLiveMixLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildMixConfig$default(v7_3, p49, v30, v31, v32, p42, 0, p50, v33, p52, 32, 0));
            java.util.Iterator v2_2 = new StringBuilder();
            v2_2.append("taskInfo=");
            v2_2.append(v0_6);
            com.yunke.api.live.model.VideoInfo v3_6 = new Object[0];
            timber.log.Timber.a.a(v2_2.toString(), v3_6);
            return v0_6;
        }
    }

    public final com.yunke.api.live.model.TaskInfo f(long p34, com.yunke.api.live.model.LivePlatform p36, com.yunke.api.live.model.LiveType p37, java.util.List p38, java.util.List p39, java.util.List p40, java.util.List p41, com.yunke.api.live.model.PasterPlayMode p42, String p43, String p44, com.yunke.api.live.model.AudioSourceType p45, com.yunke.api.live.model.DurationUseType p46, int p47, com.yunke.api.live.model.RatioType p48, boolean p49)
    {
        java.util.List v31;
        long v5_2 = java.util.Calendar.getInstance();
        v5_2.setTime(new java.util.Date(p34));
        com.yunke.api.live.model.DurationUseType v6_0 = com.yunke.api.live.model.TaskInfo.Companion;
        int v7_2 = v6_0.getDateFormat().format(v5_2.getTime());
        java.util.List v30 = this.j(p38, p36, p34);
        java.util.List v9_2 = 1;
        if ((p39 == null) || ((p39.isEmpty() ^ v9_2) != 1)) {
            v31 = 0;
        } else {
            v31 = this.a(p39, p36, p34);
        }
        if ((p40 == null) || ((p40.isEmpty() ^ v9_2) != v9_2)) {
            java.util.List v32 = 0;
        } else {
            v32 = this.a(p40, p36, p34);
        }
        com.yunke.api.live.model.TaskInfo v0_9 = com.yunke.home.data.l$a.b[p46.ordinal()];
        if (v0_9 == 1) {
            return 0;
        } else {
            com.yunke.api.live.model.TaskInfo v0_2;
            java.util.List v10_1 = 0;
            if (v0_9 == 2) {
                com.yunke.api.live.model.TaskInfo v0_10 = v30.iterator();
                while (v0_10.hasNext()) {
                    v10_1 += ((com.yunke.api.live.model.VideoInfo) v0_10.next()).getDuration();
                }
                v0_2 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p34 + v10_1)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(...)");
            } else {
                if (v0_9 == 3) {
                    if (v31 == null) {
                        return 0;
                    } else {
                        com.yunke.api.live.model.TaskInfo v0_13 = v31.iterator();
                        while (v0_13.hasNext()) {
                            v10_1 += ((com.yunke.api.live.model.AudioInfo) v0_13.next()).getDuration();
                        }
                        v0_2 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p34 + v10_1)));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(...)");
                    }
                } else {
                    if (v0_9 != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v10_1 = (((long) p47) * 1000);
                        v0_2 = v6_0.getDateFormat().format(Long.valueOf((p34 + v10_1)));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(...)");
                    }
                }
            }
            int v17_0;
            String v4_0 = v0_2;
            timber.log.Timber$a v1_3 = System.currentTimeMillis();
            com.yunke.api.live.model.TaskInfo v0_3 = v5_2.getTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getTime(...)");
            com.yunke.api.live.model.TaskInfo v0_4 = a3.k.d(v0_3);
            if (p46 == com.yunke.api.live.model.DurationUseType.CUSTOM) {
                v17_0 = 0;
            } else {
                v17_0 = 1;
            }
            long v5_1 = v10_1;
            java.util.List v11_0 = v0_4;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
            com.yunke.api.live.model.TaskInfo v0_6 = new com.yunke.api.live.model.TaskInfo(v1_3, v7_2, v4_0, v5_1, 0, 0, p41, p42, v11_0, 1, p36, p43, p44, p37, v17_0, 0, 0, 0, 0, 0, p46, p45, p48, 0, 0, 26181632, 0);
            com.yunke.api.live.model.LiveLayerConfigCreator v8_3 = com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE;
            v0_6.setRenderFormat(v8_3.getRequestSizeByLivePlatform(v0_6.getRatioType()));
            v0_6.setLiveVideoLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildLiveVideoConfig$default(v8_3, v30, v31, v32, p41, 0, p48, p49, 16, 0));
            String v2_1 = new StringBuilder();
            v2_1.append("taskInfo=");
            v2_1.append(v0_6);
            Object[] v3_6 = new Object[0];
            timber.log.Timber.a.a(v2_1.toString(), v3_6);
            return v0_6;
        }
    }

    public final com.yunke.api.rpa.model.ShopCarRule g(com.yunke.home.model.vo.ShopCarRuleVO p12)
    {
        if (p12 == null) {
            return 0;
        } else {
            if (p12.isOpen()) {
                com.yunke.api.rpa.model.ShopCarRule v1_0 = new com.yunke.api.rpa.model.ShopCarRule(0, 0, 0, 0, 0, 0, 63, 0);
                if (p12.getByMaterialsOpen()) {
                    boolean v2_1;
                    int v11_2 = new java.util.ArrayList;
                    v11_2();
                    boolean v2_0 = p12.getByMaterialType();
                    if ((!v2_0) || (v2_0.intValue() != 0)) {
                        if ((!v2_0) || (v2_0.intValue() != 1)) {
                            v2_1 = p12.getByAudioMaterials();
                            v1_0.setByMaterialType(com.yunke.api.rpa.model.MaterialType.AUDIO);
                        } else {
                            v2_1 = p12.getByFrontMaterials();
                            v1_0.setByMaterialType(com.yunke.api.rpa.model.MaterialType.FRONT);
                        }
                    } else {
                        v2_1 = p12.getByBackMaterials();
                        v1_0.setByMaterialType(com.yunke.api.rpa.model.MaterialType.BACK);
                    }
                    if (v2_1) {
                        boolean v2_3 = v2_1.iterator();
                        while (v2_3.hasNext()) {
                            java.util.ArrayList v4_12;
                            com.yunke.api.rpa.model.ShopCarByKeyword v3_10 = ((com.yunke.home.model.vo.ShopCarProductVO) v2_3.next());
                            java.util.ArrayList v4_11 = v3_10.getAudio();
                            if (v4_11 == null) {
                                java.util.ArrayList v4_13 = v3_10.getVideo();
                                if (v4_13 != null) {
                                    v4_12 = v4_13.getId();
                                }
                            } else {
                                v4_12 = v4_11.getId();
                                if (v4_12 == null) {
                                }
                            }
                            com.yunke.api.rpa.model.ShopCarByKeyword v3_11 = v3_10.index2List();
                            if (v3_11 != null) {
                                java.util.ArrayList v5_11 = new java.util.ArrayList(kotlin.collections.p.t(v3_11, 10));
                                com.yunke.api.rpa.model.ShopCarByKeyword v3_12 = v3_11.iterator();
                                while (v3_12.hasNext()) {
                                    v5_11.add(Integer.valueOf(Integer.parseInt(((String) v3_12.next()))));
                                }
                                v11_2.add(new com.yunke.api.rpa.model.ShopCarByMaterial(v4_12, v5_11));
                            }
                        }
                    }
                    if (!v11_2.isEmpty()) {
                        v1_0.setByMaterials(v11_2);
                    }
                }
                if (p12.getByTimeOpen()) {
                    int v11_4 = new java.util.ArrayList;
                    v11_4();
                    boolean v2_5 = p12.getByTime();
                    if (v2_5) {
                        boolean v2_6 = v2_5.iterator();
                        while (v2_6.hasNext()) {
                            com.yunke.api.rpa.model.ShopCarByKeyword v3_7 = ((com.yunke.api.studio.model.ShopCarTimeVO) v2_6.next());
                            if ((v3_7.getStartTime() != 0) || (v3_7.getEndTime() != 0)) {
                                java.util.ArrayList v4_8 = v3_7.index2List();
                                if (v4_8 != null) {
                                    java.util.ArrayList v10_1 = new java.util.ArrayList(kotlin.collections.p.t(v4_8, 10));
                                    java.util.ArrayList v4_9 = v4_8.iterator();
                                    while (v4_9.hasNext()) {
                                        v10_1.add(Integer.valueOf(Integer.parseInt(((String) v4_9.next()))));
                                    }
                                    v11_4.add(new com.yunke.api.rpa.model.ShopCarByTime((v3_7.getStartTime() * ((long) 1000)), (((long) 1000) * v3_7.getEndTime()), v10_1));
                                }
                            }
                        }
                    }
                    if (!v11_4.isEmpty()) {
                        v1_0.setByTime(v11_4);
                    }
                }
                if (p12.getByKeywordOpen()) {
                    int v11_6 = new java.util.ArrayList;
                    v11_6();
                    boolean v2_8 = p12.getByKeywords();
                    if (v2_8) {
                        boolean v2_9 = v2_8.iterator();
                        while (v2_9.hasNext()) {
                            com.yunke.api.rpa.model.ShopCarByKeyword v3_24 = ((com.yunke.api.studio.model.ShopCarKeywordVO) v2_9.next());
                            java.util.ArrayList v4_14 = v3_24.index2List();
                            if (v4_14 != null) {
                                java.util.ArrayList v5_0 = new java.util.ArrayList(kotlin.collections.p.t(v4_14, 10));
                                java.util.ArrayList v4_0 = v4_14.iterator();
                                while (v4_0.hasNext()) {
                                    v5_0.add(Integer.valueOf(Integer.parseInt(((String) v4_0.next()))));
                                }
                                com.yunke.api.rpa.model.ShopCarByKeyword v3_1 = v3_24.getKeywords();
                                java.util.ArrayList v4_3 = new java.util.ArrayList();
                                com.yunke.api.rpa.model.ShopCarByKeyword v3_2 = v3_1.iterator();
                                while (v3_2.hasNext()) {
                                    Integer v6_3 = v3_2.next();
                                    if (!kotlin.text.StringsKt__StringsKt.W(((String) v6_3))) {
                                        v4_3.add(v6_3);
                                    }
                                }
                                if (!v4_3.isEmpty()) {
                                    v11_6.add(new com.yunke.api.rpa.model.ShopCarByKeyword(v4_3, v5_0));
                                }
                            }
                        }
                    }
                    if (!v11_6.isEmpty()) {
                        v1_0.setByKeywords(v11_6);
                    }
                }
                v1_0.setType(p12.getType());
                return v1_0;
            } else {
                return 0;
            }
        }
    }

    public final com.yunke.api.live.model.TaskInfo h(long p21, com.yunke.api.live.model.LivePlatform p23, com.yunke.api.live.model.LiveType p24, java.util.List p25, java.util.List p26, java.util.List p27, java.util.List p28, java.util.List p29, com.yunke.api.live.model.PasterPlayMode p30, String p31, String p32, int p33, com.yunke.api.live.model.MixWindowParam p34, com.yunke.api.live.model.AudioSourceType p35, com.yunke.api.live.model.DurationUseType p36, String p37, com.yunke.api.live.model.RatioType p38, java.util.HashMap p39, boolean p40, com.yunke.api.live.model.GreenMattingType p41)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "audioSourceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "durationUseType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "ratioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "backgroundGreenMattingType");
        com.yunke.api.live.model.TaskInfo v0_5 = com.yunke.home.data.l$a.a[p24.ordinal()];
        if (v0_5 == 1) {
            return com.yunke.home.data.l.c(this, p21, p23, p24, p25, p26, p29, p30, p31, p32, p35, p36, p33, p38, 0, 8192, 0);
        } else {
            if ((v0_5 == 2) || (v0_5 == 3)) {
                java.util.List v6_2;
                if (p27 != null) {
                    v6_2 = p27;
                } else {
                    v6_2 = kotlin.collections.o.j();
                }
                return this.f(p21, p23, p24, v6_2, p25, p26, p29, p30, p31, p32, p35, p36, p33, p38, p40);
            } else {
                if (v0_5 == 4) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p28);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p34);
                    return this.d(p21, p23, p24, p27, p28, p25, p26, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38);
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p27);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p34);
                    return this.e(p21, p23, p24, p27, p25, p26, p29, p30, p31, p32, p35, p36, p33, p34, p38, p39, p41);
                }
            }
        }
    }

    public final String i(com.yunke.home.model.response.VideoLibrary p3)
    {
        this = p3.getUrl();
        if (com.yunke.base.utils.u.a.a(this)) {
            java.io.File v3_1 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), this));
            if (w.b.a(v3_1)) {
                this = v3_1.getAbsolutePath();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(this);
        }
        return this;
    }

    public final java.util.List j(java.util.List p17, com.yunke.api.live.model.LivePlatform p18, long p19)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.setTime(new java.util.Date(p19));
        java.util.ArrayList v1_3 = new java.util.ArrayList();
        java.util.Iterator v2_1 = p17.iterator();
        while (v2_1.hasNext()) {
            com.yunke.home.model.response.VideoLibrary v3_2 = ((com.yunke.home.model.response.VideoLibrary) v2_1.next());
            com.yunke.home.data.l v4_0 = com.yunke.api.live.model.TaskInfo.Companion;
            v4_0.getDateFormat().format(v0.getTime());
            v0.add(14, ((int) v3_2.getDuration()));
            v4_0.getDateFormat().format(v0.getTime());
            com.yunke.home.data.l v4_2 = v3_2.getId();
            if (v4_2.length() == 0) {
                com.yunke.api.live.model.VideoInfo v5_5 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "toString(...)");
                v4_2 = kotlin.text.t.B(v5_5, "-", "", 0, 4, 0);
            }
            v1_3.add(new com.yunke.api.live.model.VideoInfo(v4_2, v3_2.getName(), 0, this.i(v3_2), v3_2.getDuration(), v3_2.getWidth(), v3_2.getHeight(), 4, 0));
        }
        return v1_3;
    }

    public final String k(long p7)
    {
        String v7_3 = (p7 / ((long) 1000));
        String v7_7 = (v7_3 % ((long) 3600));
        String v6_2 = String.format(java.util.Locale.ROOT, "%02d:%02d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf((v7_3 / ((long) 3600))), Long.valueOf((v7_7 / ((long) 60))), Long.valueOf((v7_7 % ((long) 60)))}), 3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "format(...)");
        return v6_2;
    }

    public final com.yunke.home.model.request.AddTaskRequest l(com.yunke.api.live.model.LiveInfo p67, java.util.List p68, Integer p69, String p70)
    {
        int v22_0;
        int v45;
        int v42;
        com.yunke.home.model.request.AddTaskRequest v46;
        com.yunke.api.rpa.model.CommonInteractionRule v44;
        int v43;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p67, "liveInfo");
        java.util.Iterator v1_46 = new java.util.ArrayList();
        int v3_10 = com.yunke.home.data.l$a.a[p67.getTaskInfo().getType().ordinal()];
        if (v3_10 == 1) {
            int v4_15;
            v22_0 = v1_46;
            java.util.Iterator v1_33 = p67.getTaskInfo().getLiveActionLayerConfig();
            if (v1_33 == null) {
                v4_15 = 0;
            } else {
                java.util.Iterator v1_34 = v1_33.getAudioInfoList();
                if (v1_34 == null) {
                } else {
                    int v2_15 = new java.util.ArrayList(kotlin.collections.p.t(v1_34, 10));
                    java.util.Iterator v1_44 = v1_34.iterator();
                    while (v1_44.hasNext()) {
                        int v3_105 = ((com.yunke.api.live.model.AudioInfo) v1_44.next());
                        v2_15.add(new com.yunke.api.live.model.AudioInfo(v3_105.getId(), v3_105.getMaterialId(), v3_105.getName(), v3_105.getSourceUrl(), (v3_105.getDuration() / ((long) 1000))));
                    }
                    v4_15 = v2_15;
                }
            }
            int v5_25;
            java.util.Iterator v1_49 = p67.getTaskInfo().getLiveActionLayerConfig();
            if (v1_49 == null) {
                v5_25 = 0;
            } else {
                java.util.Iterator v1_50 = v1_49.getBgAudioLibraries();
                if (v1_50 == null) {
                } else {
                    int v2_17 = new java.util.ArrayList(kotlin.collections.p.t(v1_50, 10));
                    java.util.Iterator v1_51 = v1_50.iterator();
                    while (v1_51.hasNext()) {
                        int v3_77 = ((com.yunke.api.live.model.AudioInfo) v1_51.next());
                        v2_17.add(new com.yunke.api.live.model.AudioInfo(v3_77.getId(), v3_77.getMaterialId(), v3_77.getName(), v3_77.getSourceUrl(), (v3_77.getDuration() / ((long) 1000))));
                    }
                    v5_25 = v2_17;
                }
            }
            v44 = v4_15;
            v45 = v5_25;
            v42 = 0;
            v43 = 0;
            v46 = 0;
        } else {
            if (v3_10 == 3) {
                String v11_0;
                v22_0 = v1_46;
                java.util.Iterator v1_5 = p67.getTaskInfo().getLiveVideoLayerConfig();
                if (v1_5 == null) {
                    v11_0 = 0;
                } else {
                    java.util.Iterator v1_11 = v1_5.getVideoLayerItemInfo();
                    if (v1_11 == null) {
                    } else {
                        java.util.Iterator v1_19 = v1_11.getVideoInfos();
                        if (v1_19 == null) {
                        } else {
                            int v2_6 = new java.util.ArrayList(kotlin.collections.p.t(v1_19, 10));
                            java.util.Iterator v1_21 = v1_19.iterator();
                            while (v1_21.hasNext()) {
                                int v3_20 = ((com.yunke.api.live.model.VideoInfo) v1_21.next());
                                v2_6.add(new com.yunke.api.live.model.VideoInfo(v3_20.getId(), v3_20.getName(), 0, v3_20.getSourceUrl(), (v3_20.getDuration() / ((long) 1000)), 0, 0, 100, 0));
                            }
                            v11_0 = v2_6;
                        }
                    }
                }
                int v4_7;
                java.util.Iterator v1_23 = p67.getTaskInfo().getLiveVideoLayerConfig();
                if (v1_23 == null) {
                    v4_7 = 0;
                } else {
                    java.util.Iterator v1_24 = v1_23.getVideoLayerItemInfo();
                    if (v1_24 == null) {
                    } else {
                        java.util.Iterator v1_25 = v1_24.getAudioInfos();
                        if (v1_25 == null) {
                        } else {
                            int v2_8 = new java.util.ArrayList(kotlin.collections.p.t(v1_25, 10));
                            java.util.Iterator v1_26 = v1_25.iterator();
                            while (v1_26.hasNext()) {
                                int v3_18 = ((com.yunke.api.live.model.AudioInfo) v1_26.next());
                                v2_8.add(new com.yunke.api.live.model.AudioInfo(v3_18.getId(), v3_18.getMaterialId(), v3_18.getName(), v3_18.getSourceUrl(), (v3_18.getDuration() / ((long) 1000))));
                            }
                            v4_7 = v2_8;
                        }
                    }
                }
                int v5_11;
                java.util.Iterator v1_28 = p67.getTaskInfo().getLiveVideoLayerConfig();
                if (v1_28 == null) {
                    v5_11 = 0;
                } else {
                    java.util.Iterator v1_29 = v1_28.getVideoLayerItemInfo();
                    if (v1_29 == null) {
                    } else {
                        java.util.Iterator v1_30 = v1_29.getBgAudioInfos();
                        if (v1_30 == null) {
                        } else {
                            int v2_10 = new java.util.ArrayList(kotlin.collections.p.t(v1_30, 10));
                            java.util.Iterator v1_31 = v1_30.iterator();
                            while (v1_31.hasNext()) {
                                int v3_16 = ((com.yunke.api.live.model.AudioInfo) v1_31.next());
                                v2_10.add(new com.yunke.api.live.model.AudioInfo(v3_16.getId(), v3_16.getMaterialId(), v3_16.getName(), v3_16.getSourceUrl(), (v3_16.getDuration() / ((long) 1000))));
                            }
                            v5_11 = v2_10;
                        }
                    }
                }
                v44 = v4_7;
                v45 = v5_11;
                v42 = v11_0;
            } else {
                if (v3_10 == 4) {
                    String v11_5;
                    int v3_23 = p67.getTaskInfo().getLiveGreenLayerConfig();
                    if (v3_23 == 0) {
                        v11_5 = 0;
                    } else {
                        int v3_24 = v3_23.getBackgroundLayerItemInfo();
                        if (v3_24 == 0) {
                        } else {
                            int v3_25 = v3_24.getVideoInfos();
                            if (v3_25 == 0) {
                            } else {
                                int v4_12 = new java.util.ArrayList(kotlin.collections.p.t(v3_25, 10));
                                int v3_26 = v3_25.iterator();
                                while (v3_26.hasNext()) {
                                    int v5_23 = ((com.yunke.api.live.model.VideoInfo) v3_26.next());
                                    v4_12.add(new com.yunke.api.live.model.VideoInfo(v5_23.getId(), v5_23.getName(), 0, v5_23.getSourceUrl(), (v5_23.getDuration() / ((long) 1000)), 0, 0, 100, 0));
                                }
                                v11_5 = v4_12;
                            }
                        }
                    }
                    int v4_13;
                    int v3_28 = p67.getTaskInfo().getLiveGreenLayerConfig();
                    if (v3_28 == 0) {
                        v4_13 = 0;
                    } else {
                        int v3_29 = v3_28.getFrontVideoLayerItemInfo();
                        if (v3_29 == 0) {
                        } else {
                            int v3_30 = v3_29.getVideoInfos();
                            if (v3_30 == 0) {
                            } else {
                                v4_13 = new java.util.ArrayList(kotlin.collections.p.t(v3_30, 10));
                                int v3_31 = v3_30.iterator();
                                while (v3_31.hasNext()) {
                                    int v5_20 = ((com.yunke.api.live.model.VideoInfo) v3_31.next());
                                    v4_13.add(new com.yunke.api.live.model.VideoInfo(v5_20.getId(), v5_20.getName(), 0, v5_20.getSourceUrl(), (v5_20.getDuration() / ((long) 1000)), 0, 0, 100, 0));
                                }
                            }
                        }
                    }
                    int v5_17;
                    int v3_33 = p67.getTaskInfo().getLiveGreenLayerConfig();
                    if (v3_33 == 0) {
                        v22_0 = v1_46;
                        v5_17 = 0;
                    } else {
                        int v3_34 = v3_33.getFrontVideoLayerItemInfo();
                        if (v3_34 == 0) {
                        } else {
                            int v3_35 = v3_34.getAudioInfos();
                            if (v3_35 == 0) {
                            } else {
                                v5_17 = new java.util.ArrayList(kotlin.collections.p.t(v3_35, 10));
                                int v3_36 = v3_35.iterator();
                                while (v3_36.hasNext()) {
                                    String v6_6 = ((com.yunke.api.live.model.AudioInfo) v3_36.next());
                                    int v22_1 = v1_46;
                                    v5_17.add(new com.yunke.api.live.model.AudioInfo(v6_6.getId(), v6_6.getMaterialId(), v6_6.getName(), v6_6.getSourceUrl(), (v6_6.getDuration() / ((long) 1000))));
                                    v1_46 = v22_1;
                                }
                                v22_0 = v1_46;
                            }
                        }
                    }
                    int v2_13;
                    java.util.Iterator v1_36 = p67.getTaskInfo().getLiveGreenLayerConfig();
                    if (v1_36 == null) {
                        v2_13 = 0;
                    } else {
                        java.util.Iterator v1_37 = v1_36.getFrontVideoLayerItemInfo();
                        if (v1_37 == null) {
                        } else {
                            java.util.Iterator v1_38 = v1_37.getBgAudioInfos();
                            if (v1_38 == null) {
                            } else {
                                v2_13 = new java.util.ArrayList(kotlin.collections.p.t(v1_38, 10));
                                java.util.Iterator v1_39 = v1_38.iterator();
                                while (v1_39.hasNext()) {
                                    int v3_43 = ((com.yunke.api.live.model.AudioInfo) v1_39.next());
                                    v2_13.add(new com.yunke.api.live.model.AudioInfo(v3_43.getId(), v3_43.getMaterialId(), v3_43.getName(), v3_43.getSourceUrl(), (v3_43.getDuration() / ((long) 1000))));
                                }
                            }
                        }
                    }
                    java.util.Iterator v1_42;
                    java.util.Iterator v1_41 = p67.getTaskInfo().getLiveGreenLayerConfig();
                    if (v1_41 == null) {
                        v1_42 = 0;
                    } else {
                        v1_42 = v1_41.getFrontVideoLayerItemInfo();
                    }
                    java.util.List v24_6;
                    if (v1_42 == null) {
                        v24_6 = 0;
                    } else {
                        int v31_4;
                        int v3_41 = ((int) v1_42.getScaleWidth());
                        String v6_3 = ((int) v1_42.getScaleHeight());
                        String v7_18 = ((int) v1_42.getXPos());
                        int v9_6 = ((int) v1_42.getYPos());
                        com.yunke.api.live.model.ProductTime v10_7 = v1_42.getRotation();
                        if (v1_42.getGreenMattingType() != com.yunke.api.live.model.GreenMattingType.GREEN_MATTING) {
                            v31_4 = 0;
                        } else {
                            v31_4 = 1;
                        }
                        v24_6 = new com.yunke.api.live.model.TaskPictureInPicture("front", v3_41, v6_3, v7_18, v9_6, ((int) v10_7), v31_4);
                    }
                    v45 = v2_13;
                    v43 = v4_13;
                    v44 = v5_17;
                    v42 = v11_5;
                    v46 = v24_6;
                } else {
                    if ((v3_10 == 5) || (v3_10 == 6)) {
                        String v11_9;
                        int v3_46 = p67.getTaskInfo().getLiveMixLayerConfig();
                        if (v3_46 == 0) {
                            v11_9 = 0;
                        } else {
                            int v3_47 = v3_46.getVideoLayerItemInfo();
                            if (v3_47 == 0) {
                            } else {
                                int v3_48 = v3_47.getVideoInfos();
                                if (v3_48 == 0) {
                                } else {
                                    v11_9 = new java.util.ArrayList(kotlin.collections.p.t(v3_48, 10));
                                    int v3_49 = v3_48.iterator();
                                    while (v3_49.hasNext()) {
                                        String v12_32 = ((com.yunke.api.live.model.VideoInfo) v3_49.next());
                                        v11_9.add(new com.yunke.api.live.model.VideoInfo(v12_32.getId(), v12_32.getName(), 0, v12_32.getSourceUrl(), (v12_32.getDuration() / ((long) 1000)), 0, 0, 100, 0));
                                        int v5 = 3;
                                    }
                                }
                            }
                        }
                        int v4_16;
                        int v3_51 = p67.getTaskInfo().getLiveMixLayerConfig();
                        if (v3_51 == 0) {
                            v4_16 = 0;
                        } else {
                            int v3_52 = v3_51.getVideoLayerItemInfo();
                            if (v3_52 == 0) {
                            } else {
                                int v3_53 = v3_52.getAudioInfos();
                                if (v3_53 == 0) {
                                } else {
                                    v4_16 = new java.util.ArrayList(kotlin.collections.p.t(v3_53, 10));
                                    int v3_54 = v3_53.iterator();
                                    while (v3_54.hasNext()) {
                                        int v5_31 = ((com.yunke.api.live.model.AudioInfo) v3_54.next());
                                        v4_16.add(new com.yunke.api.live.model.AudioInfo(v5_31.getId(), v5_31.getMaterialId(), v5_31.getName(), v5_31.getSourceUrl(), (v5_31.getDuration() / ((long) 1000))));
                                    }
                                }
                            }
                        }
                        int v5_28;
                        int v3_56 = p67.getTaskInfo().getLiveMixLayerConfig();
                        if (v3_56 == 0) {
                            v5_28 = 0;
                        } else {
                            int v3_57 = v3_56.getVideoLayerItemInfo();
                            if (v3_57 == 0) {
                            } else {
                                int v3_58 = v3_57.getBgAudioInfos();
                                if (v3_58 == 0) {
                                } else {
                                    v5_28 = new java.util.ArrayList(kotlin.collections.p.t(v3_58, 10));
                                    int v3_59 = v3_58.iterator();
                                    while (v3_59.hasNext()) {
                                        String v7_27 = ((com.yunke.api.live.model.AudioInfo) v3_59.next());
                                        v5_28.add(new com.yunke.api.live.model.AudioInfo(v7_27.getId(), v7_27.getMaterialId(), v7_27.getName(), v7_27.getSourceUrl(), (v7_27.getDuration() / ((long) 1000))));
                                    }
                                }
                            }
                        }
                        int v3_66;
                        int v3_62 = p67.getTaskInfo().getLiveMixLayerConfig();
                        if ((v3_62 == 0) || (v3_62.getCameraLayerIsFirstLayer() != 1)) {
                            int v3_65 = p67.getTaskInfo().getLiveMixLayerConfig();
                            if (v3_65 == 0) {
                                v3_66 = 0;
                            } else {
                                v3_66 = v3_65.getCameraLayerItemInfo();
                            }
                        } else {
                            int v3_68 = p67.getTaskInfo().getLiveMixLayerConfig();
                            if (v3_68 == 0) {
                            } else {
                                v3_66 = v3_68.getVideoLayerItemInfo();
                            }
                        }
                        java.util.List v24_12;
                        if (v3_66 == 0) {
                            v24_12 = 0;
                        } else {
                            String v6_11;
                            String v6_9 = p67.getTaskInfo().getLiveMixLayerConfig();
                            if ((v6_9 == null) || (v6_9.getCameraLayerIsFirstLayer() != 1)) {
                                v6_11 = "front";
                            } else {
                                v6_11 = "back";
                            }
                            int v31_7;
                            String v25_7 = v6_11;
                            String v6_13 = ((int) v3_66.getScaleWidth());
                            String v7_23 = ((int) v3_66.getScaleHeight());
                            int v9_12 = ((int) v3_66.getXPos());
                            com.yunke.api.live.model.ProductTime v10_10 = ((int) v3_66.getYPos());
                            String v12_24 = v3_66.getRotation();
                            if (v3_66.getGreenMattingType() != com.yunke.api.live.model.GreenMattingType.GREEN_MATTING) {
                                v31_7 = 0;
                            } else {
                                v31_7 = 1;
                            }
                            v24_12 = new com.yunke.api.live.model.TaskPictureInPicture(v25_7, v6_13, v7_23, v9_12, v10_10, ((int) v12_24), v31_7);
                        }
                        int v3_72 = p67.getTaskInfo().getLiveMixLayerConfig();
                        if (v3_72 != 0) {
                            int v3_73 = v3_72.getKeywordVideoIdMap();
                            if (v3_73 != 0) {
                                int v3_75 = v3_73.entrySet().iterator();
                                while (v3_75.hasNext()) {
                                    String v6_16 = ((java.util.Map$Entry) v3_75.next());
                                    v1_46.add(new com.yunke.api.live.model.PipKeyword(((String) v6_16.getKey()), ((com.yunke.api.live.model.VideoInfo) v6_16.getValue()).getId()));
                                }
                            }
                        }
                        v22_0 = v1_46;
                        v44 = v4_16;
                        v45 = v5_28;
                        v42 = v11_9;
                        v46 = v24_12;
                        v43 = 0;
                    } else {
                        v22_0 = v1_46;
                        v42 = 0;
                        v43 = 0;
                        v44 = 0;
                        v45 = 0;
                    }
                }
            }
        }
        int v53;
        int v50;
        int v52;
        int v51;
        java.util.Iterator v1_52 = p67.getShopCarRule();
        int v2_0 = "";
        if (v1_52 == null) {
            v50 = 0;
            v51 = 0;
            v52 = 0;
            v53 = 0;
        } else {
            int v3_83;
            com.yunke.api.live.model.ProductTime v10_12 = (v1_52.getType() + 1);
            int v3_81 = com.yunke.home.data.l$a.c[v1_52.getByMaterialType().ordinal()];
            if (v3_81 == 1) {
                v3_83 = "audio";
            } else {
                if (v3_81 == 2) {
                    v3_83 = "front_video";
                } else {
                    if (v3_81 != 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v3_83 = "back_video";
                    }
                }
            }
            String v11_12;
            String v7_29;
            int v14_16 = v3_83;
            int v3_84 = v1_52.getByKeywords();
            if (v3_84 == 0) {
                v7_29 = 1;
                v11_12 = 0;
            } else {
                v7_29 = 1;
                if ((v3_84.isEmpty() ^ 1) != 1) {
                } else {
                    v11_12 = 1;
                }
            }
            String v12_34;
            int v3_87 = v1_52.getByTime();
            if ((v3_87 == 0) || ((v3_87.isEmpty() ^ v7_29) != v7_29)) {
                v12_34 = 0;
            } else {
                v12_34 = v7_29;
            }
            int v13_12;
            int v3_90 = v1_52.getByMaterials();
            if ((v3_90 == 0) || ((v3_90.isEmpty() ^ v7_29) != v7_29)) {
                v13_12 = 0;
            } else {
                v13_12 = 1;
            }
            int v4_21;
            int v9_18 = new com.yunke.api.live.model.TaskDialog(v10_12, v11_12, v12_34, v13_12, v14_16);
            int v3_93 = v1_52.getByKeywords();
            if (v3_93 == 0) {
                v4_21 = 0;
            } else {
                if (v3_93.isEmpty()) {
                    v4_21 = 0;
                } else {
                    v4_21 = new java.util.ArrayList();
                    int v3_94 = v3_93.iterator();
                    while (v3_94.hasNext()) {
                        int v5_8 = ((com.yunke.api.rpa.model.ShopCarByKeyword) v3_94.next());
                        v4_21.add(new com.yunke.api.live.model.ProductKeyword(kotlin.collections.CollectionsKt___CollectionsKt.k0(v5_8.getKeywords(), ",", 0, 0, 0, 0, 0, 62, 0), kotlin.collections.CollectionsKt___CollectionsKt.k0(v5_8.getProductIndexList(), ",", 0, 0, 0, 0, 0, 62, 0)));
                    }
                }
            }
            int v5_34;
            int v3_95 = v1_52.getByMaterials();
            if (v3_95 == 0) {
                v5_34 = 0;
            } else {
                if (v3_95.isEmpty()) {
                    v5_34 = 0;
                } else {
                    v5_34 = new java.util.ArrayList();
                    int v3_96 = v3_95.iterator();
                    while (v3_96.hasNext()) {
                        String v7_12 = ((com.yunke.api.rpa.model.ShopCarByMaterial) v3_96.next());
                        v5_34.add(new com.yunke.api.live.model.ProductMaterials(v7_12.getMaterialId(), "", kotlin.collections.CollectionsKt___CollectionsKt.k0(v7_12.getProductIndexList(), ",", 0, 0, 0, 0, 0, 62, 0)));
                    }
                }
            }
            int v3_97;
            java.util.Iterator v1_53 = v1_52.getByTime();
            if (v1_53 == null) {
                v3_97 = 0;
            } else {
                if (v1_53.isEmpty()) {
                    v3_97 = 0;
                } else {
                    v3_97 = new java.util.ArrayList();
                    java.util.Iterator v1_54 = v1_53.iterator();
                    while (v1_54.hasNext()) {
                        String v7_9 = ((com.yunke.api.rpa.model.ShopCarByTime) v1_54.next());
                        v3_97.add(new com.yunke.api.live.model.ProductTime(this.k(v7_9.getStartTime()), this.k(v7_9.getEndTime()), kotlin.collections.CollectionsKt___CollectionsKt.k0(v7_9.getProductIndexList(), ",", 0, 0, 0, 0, 0, 62, 0)));
                    }
                }
            }
            v52 = v3_97;
            v51 = v4_21;
            v53 = v5_34;
            v50 = v9_18;
        }
        com.yunke.api.live.model.LiveGreenLayerConfig v49;
        kotlin.NoWhenBranchMatchedException v0_17 = p67.getTaskInfo().getPasterScenes();
        if (v0_17 == null) {
            v49 = 0;
        } else {
            java.util.Iterator v1_56;
            if (v0_17.isEmpty()) {
                v1_56 = 0;
            } else {
                int v3_103;
                v1_56 = new java.util.ArrayList();
                int v3_101 = p67.getTaskInfo().getPasterPlayMode();
                if (v3_101 == 0) {
                    v3_103 = 0;
                } else {
                    v3_103 = (v3_101.getIntervalMinute() * 60);
                }
                kotlin.NoWhenBranchMatchedException v0_18 = v0_17.iterator();
                while (v0_18.hasNext()) {
                    int v5_6;
                    int v4_6 = ((com.yunke.api.live.model.PasterScene) v0_18.next()).getUrl();
                    int v5_5 = p67.getTaskInfo().getPasterPlayMode();
                    if (v5_5 == 0) {
                        v5_6 = 0;
                    } else {
                        v5_6 = v5_5.getMode();
                    }
                    v1_56.add(new com.yunke.api.live.model.PasterSceneDetail("", v3_103, v4_6, v5_6));
                }
            }
            v49 = v1_56;
        }
        com.yunke.api.live.model.Streamer v48;
        kotlin.NoWhenBranchMatchedException v0_19 = p67.getInteractionNewRule();
        if (v0_19 == null) {
            v48 = 0;
        } else {
            java.util.Iterator v1_59 = new java.util.ArrayList();
            int v3_107 = new java.util.ArrayList();
            int v4_26 = new java.util.ArrayList();
            int v5_38 = new java.util.ArrayList();
            String v7_33 = new java.util.ArrayList();
            int v9_22 = new java.util.ArrayList();
            com.yunke.api.live.model.ProductTime v10_14 = new java.util.ArrayList();
            if (p68 != null) {
                String v11_13 = p68.iterator();
                while (v11_13.hasNext()) {
                    String v12_1 = ((com.yunke.api.live.model.InteractionAction) v11_13.next());
                    int v13_0 = v12_1.getId();
                    if ((v13_0 != 0) && (v13_0.length() != 0)) {
                        String v12_2 = v12_1.getAction();
                        switch (v12_2.hashCode()) {
                            case -224019169:
                                if (v12_2.equals("incre_follow")) {
                                    com.yunke.home.data.l.n(v5_38, v13_0);
                                }
                                break;
                            case 95351033:
                                if (v12_2.equals("danmu")) {
                                    com.yunke.home.data.l.n(v10_14, v13_0);
                                }
                                break;
                            case 1058659366:
                                if (v12_2.equals("incre_before_close")) {
                                    com.yunke.home.data.l.n(v9_22, v13_0);
                                }
                                break;
                            case 1407759493:
                                if (v12_2.equals("incre_like")) {
                                    com.yunke.home.data.l.n(v3_107, v13_0);
                                }
                                break;
                            case 1408037049:
                                if (v12_2.equals("incre_user")) {
                                    com.yunke.home.data.l.n(v4_26, v13_0);
                                }
                                break;
                            case 1467100034:
                                if (v12_2.equals("incre_duration")) {
                                    com.yunke.home.data.l.n(v7_33, v13_0);
                                }
                                break;
                            default:
                        }
                    }
                    java.util.ArrayList v55;
                    if (v22_0.isEmpty() != 1) {
                        v55 = v22_0;
                    } else {
                        v55 = 0;
                    }
                    int v39;
                    kotlin.NoWhenBranchMatchedException v0_22 = com.yunke.api.live.model.TaskInfo.Companion;
                    java.util.Iterator v1_61 = v0_22.getDateFormat().parse(p67.getTaskInfo().getStart());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_61);
                    int v30_5 = v1_61.getTime();
                    kotlin.NoWhenBranchMatchedException v0_24 = v0_22.getDateFormat().parse(p67.getTaskInfo().getEnd());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_24);
                    int v32_6 = v0_24.getTime();
                    String v25_8 = p67.getTaskInfo().getLivePlatform().getNameStr();
                    int v26_8 = p67.getTaskInfo().getLiveUrl();
                    int v27_0 = p67.getTaskInfo().getLiveTitle();
                    int v28_0 = p67.getTaskInfo().getStart();
                    int v29_0 = p67.getTaskInfo().getEnd();
                    kotlin.NoWhenBranchMatchedException v0_7 = ((int) (p67.getTaskInfo().getDuration() / ((long) 1000)));
                    int v35 = p67.getTaskInfo().getLiveRadio();
                    int v36 = p67.getTaskInfo().getType().getValue();
                    String v38 = p67.getRoomNumber();
                    java.util.Iterator v1_9 = com.yunke.home.data.l$a.b[p67.getTaskInfo().getDurationUseType().ordinal()];
                    if (v1_9 == 1) {
                        v39 = 4;
                    } else {
                        if (v1_9 == 2) {
                            v39 = 1;
                        } else {
                            if (v1_9 == 3) {
                                v39 = 2;
                            } else {
                                if (v1_9 != 4) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                } else {
                                    v39 = 3;
                                }
                            }
                        }
                    }
                    int v41;
                    Integer v40 = Integer.valueOf(kotlin.ranges.a.d(((int) ((System.currentTimeMillis() - p67.getTaskInfo().getStartTime()) / ((long) 1000))), 0));
                    java.util.Iterator v1_17 = com.yunke.home.data.l$a.d[p67.getTaskInfo().getAudioSourceType().ordinal()];
                    if (v1_17 == 1) {
                        v41 = 1;
                    } else {
                        if (v1_17 == 2) {
                            v41 = 2;
                        } else {
                            if (v1_17 != 3) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                v41 = 3;
                            }
                        }
                    }
                    int v3_3 = p67.getRoomNumber();
                    if (v3_3 != 0) {
                        v2_0 = v3_3;
                    }
                    int v9_1;
                    int v3_5 = com.yunke.base.data.d.a.l();
                    if (v3_5 == 0) {
                        v9_1 = 0;
                    } else {
                        v9_1 = v3_5.getUserId();
                    }
                    String v56;
                    java.util.Iterator v1_20 = new com.yunke.api.live.model.Streamer(v2_0, v9_1);
                    int v2_4 = com.yunke.home.data.l$a.e[p67.getTaskInfo().getRatioType().ordinal()];
                    if (v2_4 == 1) {
                        v56 = 1;
                    } else {
                        if (v2_4 == 2) {
                            v56 = 3;
                        } else {
                            if (v2_4 != 3) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                v56 = 2;
                            }
                        }
                    }
                    return new com.yunke.home.model.request.AddTaskRequest(v25_8, v26_8, v27_0, v28_0, v29_0, v30_5, v32_6, v0_7, v35, v36, 0, v38, v39, v40, v41, v42, v43, v44, v45, v46, 0, v48, v49, v50, v51, v52, v53, v1_20, v55, v56, p69, p70, p67.getHumanType(), p67.getHumanRoomId(), 0, 1048576, 4, 0);
                }
            }
            int v18_2;
            int v3_108;
            String v11_14 = v0_19.getLikeRule();
            if (v11_14 == null) {
                v3_108 = v9_22;
                v18_2 = v10_14;
            } else {
                v18_2 = v10_14;
                v3_108 = v9_22;
                v1_59.add(new com.yunke.api.home.model.InteractionRequest("incre_like", 0, v11_14.getTriggerCoolDownTime(), v11_14.getTriggerNum(), v11_14.getTriggerMaxNum(), v11_14.getReplyType(), 1, v3_107));
            }
            int v9_25 = v0_19.getEnterRule();
            if (v9_25 != 0) {
                v1_59.add(new com.yunke.api.home.model.InteractionRequest("incre_user", 0, v9_25.getTriggerCoolDownTime(), v9_25.getTriggerNum(), v9_25.getTriggerMaxNum(), v9_25.getReplyType(), 1, v4_26));
            }
            int v4_27 = v0_19.getFollowRule();
            if (v4_27 != 0) {
                v1_59.add(new com.yunke.api.home.model.InteractionRequest("incre_follow", 0, v4_27.getTriggerCoolDownTime(), v4_27.getTriggerNum(), v4_27.getTriggerMaxNum(), v4_27.getReplyType(), 1, v5_38));
            }
            int v4_29 = v0_19.getDurationRule();
            if (v4_29 != 0) {
                v1_59.add(new com.yunke.api.home.model.InteractionRequest("incre_duration", 0, v4_29.getTriggerNum(), v4_29.getTriggerCoolDownTime(), v4_29.getTriggerMaxNum(), v4_29.getReplyType(), 1, v7_33));
            }
            int v4_30 = v0_19.getBeforeCloseRule();
            if (v4_30 != 0) {
                v1_59.add(new com.yunke.api.home.model.InteractionRequest("incre_before_close", 0, v4_30.getTriggerNum(), v4_30.getTriggerCoolDownTime(), v4_30.getTriggerMaxNum(), v4_30.getReplyType(), 1, v3_108));
            }
            kotlin.NoWhenBranchMatchedException v0_20 = v0_19.getDanmuRule();
            if (v0_20 != null) {
                v1_59.add(new com.yunke.api.home.model.InteractionRequest("danmu", v0_20.getTriggerMatch(), v0_20.getTriggerCoolDownTime(), 0, 0, v0_20.getReplyType(), 1, v18_2));
            }
            v48 = v1_59;
        }
    }

    public final com.yunke.api.rpa.model.InteractionNewRule o(java.util.List p1, boolean p2, com.yunke.api.live.model.RoomType p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomType");
        return com.yunke.home.data.h.a.a(p1, p2, p3);
    }

    public final String q(long p3, com.yunke.api.live.model.DurationUseType p5, java.util.List p6, java.util.List p7, java.util.List p8, int p9)
    {
        String v2_2 = com.yunke.home.data.l$a.b[p5.ordinal()];
        long v0 = 0;
        if (v2_2 == 1) {
            String v2_14 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat();
            if (p7 != null) {
                java.util.Iterator v5_1 = p7.iterator();
                while (v5_1.hasNext()) {
                    v0 += ((com.yunke.api.live.model.VideoInfo) v5_1.next()).getDuration();
                }
            }
            return v2_14.format(Long.valueOf((p3 + v0)));
        } else {
            if (v2_2 == 2) {
                String v2_4 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat();
                if (p6 != 0) {
                    java.util.Iterator v5_4 = p6.iterator();
                    while (v5_4.hasNext()) {
                        v0 += ((com.yunke.api.live.model.VideoInfo) v5_4.next()).getDuration();
                    }
                }
                return v2_4.format(Long.valueOf((p3 + v0)));
            } else {
                if (v2_2 == 3) {
                    String v2_7 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat();
                    if (p8 != null) {
                        java.util.Iterator v5_7 = p8.iterator();
                        while (v5_7.hasNext()) {
                            v0 += ((com.yunke.api.live.model.AudioInfo) v5_7.next()).getDuration();
                        }
                    }
                    return v2_7.format(Long.valueOf((p3 + v0)));
                } else {
                    if (v2_2 != 4) {
                        String v2_10 = new kotlin.NoWhenBranchMatchedException;
                        v2_10();
                        throw v2_10;
                    } else {
                        return com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(Long.valueOf((p3 + ((long) (p9 * 1000)))));
                    }
                }
            }
        }
    }

    public final java.util.List r(java.util.List p36)
    {
        if (p36 == null) {
            return 0;
        } else {
            int v2_5 = 10;
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.p.t(p36, 10));
            int v0_1 = p36.iterator();
            while (v0_1.hasNext()) {
                com.yunke.api.live.model.SceneConfig v3_2 = ((com.yunke.api.live.model.SceneConfig) v0_1.next());
                int v6 = v3_2.getWidth();
                int v7 = v3_2.getHeight();
                com.yunke.api.live.model.LayerConfigScene v4_0 = v3_2.getContents();
                java.util.ArrayList v5_1 = new java.util.ArrayList(kotlin.collections.p.t(v4_0, v2_5));
                com.yunke.api.live.model.LayerConfigScene v4_1 = v4_0.iterator();
                int v8_2 = 0;
                int v9_0 = 0;
                while (v4_1.hasNext()) {
                    com.yunke.api.live.model.SceneDetail v10_2 = v4_1.next();
                    int v11 = (v9_0 + 1);
                    if (v9_0 < 0) {
                        kotlin.collections.o.s();
                    }
                    com.yunke.api.live.model.SceneDetail v10_3 = ((com.yunke.api.live.model.SceneDetail) v10_2);
                    boolean v12_1 = kotlin.text.t.s(v10_3.getImageUrl(), ".gif", 1);
                    float v13_2 = com.android.lib.base.utils.e.c(v10_3.getConfig(), "x", v8_2);
                    int v2_7 = com.android.lib.base.utils.e.c(v10_3.getConfig(), "y", v8_2);
                    int v14_2 = com.android.lib.base.utils.e.c(v10_3.getConfig(), "width", v8_2);
                    int v34 = v0_1;
                    int v0_5 = com.android.lib.base.utils.e.c(v10_3.getConfig(), "height", v8_2);
                    float v15_4 = ((float) v14_2);
                    float v23 = ((v15_4 / 1073741824) + ((float) v13_2));
                    float v13_4 = ((float) v0_5);
                    float v24 = ((v13_4 / 1073741824) + ((float) v2_7));
                    int v2_9 = v3_2.getId();
                    int v8_6 = new StringBuilder();
                    v8_6.append(v2_9);
                    v8_6.append("_");
                    v8_6.append(v9_0);
                    String v17_1 = v8_6.toString();
                    int v2_0 = v10_3.getName();
                    if (v2_0 == 0) {
                        int v2_12 = new StringBuilder();
                        v2_12.append("图层");
                        v2_12.append(v11);
                        v2_0 = v2_12.toString();
                    }
                    int v2_2;
                    String v18 = v2_0;
                    if (v10_3.getType() != 1) {
                        if (!v12_1) {
                            v2_2 = "image";
                        } else {
                            v2_2 = "gif";
                        }
                    } else {
                        v2_2 = "background";
                    }
                    int v29;
                    String v19 = v2_2;
                    String v20 = v10_3.getImageUrl();
                    float v27 = v10_3.getRotate();
                    if (v10_3.getType() != 1) {
                        v29 = 0;
                    } else {
                        v29 = 1;
                    }
                    int v33;
                    if (v10_3.getType() != 1) {
                        v33 = 0;
                    } else {
                        v33 = 1;
                    }
                    v5_1.add(new com.yunke.api.live.model.LayerConfigInfo(v17_1, v18, v19, v20, v14_2, v0_5, v23, v24, v15_4, v13_4, v27, 1, v29, v10_3.getSequence(), 0, "NORMAL", v33));
                    v9_0 = v11;
                    v0_1 = v34;
                    v8_2 = 0;
                }
                v1_1.add(new com.yunke.api.live.model.LayerConfigScene(v5_1, v6, v7, 0, 8, 0));
                v2_5 = 10;
            }
            return v1_1;
        }
    }

    public final void s(com.yunke.api.live.model.TaskInfo p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskInfo");
        com.yunke.api.live.model.LiveActionLayerConfig v0_1 = java.util.Calendar.getInstance();
        long v3 = v0_1.getTime().getTime();
        String v1_1 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(v0_1.getTime());
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        p14.setStart(v1_1);
        com.yunke.api.live.model.DurationUseType v5 = p14.getDurationUseType();
        v0_1.setTime(new java.util.Date(v3));
        java.util.List v7_0 = 0;
        if (!p14.isLiveAction()) {
            if (!p14.isLiveVideo()) {
                if (!p14.isLiveMix()) {
                    if (p14.getLiveGreenLayerConfig() != null) {
                        String v13_34 = new java.util.Date;
                        v13_34(v3);
                        v0_1.setTime(v13_34);
                        String v13_35 = p14.getLiveGreenLayerConfig();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_35);
                        String v13_36 = v13_35.getBackgroundLayerItemInfo();
                        if (v13_36 != null) {
                            String v13_37 = v13_36.getVideoInfos();
                            if (v13_37 != null) {
                                String v13_38 = v13_37.iterator();
                                while (v13_38.hasNext()) {
                                    com.yunke.api.live.model.LayerItemInfo v15_12 = ((com.yunke.api.live.model.VideoInfo) v13_38.next());
                                    int v8_4 = com.yunke.api.live.model.TaskInfo.Companion;
                                    v8_4.getDateFormat().format(v0_1.getTime());
                                    v0_1.add(14, ((int) v15_12.getDuration()));
                                    v8_4.getDateFormat().format(v0_1.getTime());
                                }
                            }
                        }
                        String v13_39 = new java.util.Date;
                        v13_39(v3);
                        v0_1.setTime(v13_39);
                        String v13_40 = p14.getLiveGreenLayerConfig();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_40);
                        String v13_42 = v13_40.getFrontVideoLayerItemInfo().getVideoInfos();
                        if (v13_42 != null) {
                            String v13_43 = v13_42.iterator();
                            while (v13_43.hasNext()) {
                                com.yunke.api.live.model.LayerItemInfo v15_8 = ((com.yunke.api.live.model.VideoInfo) v13_43.next());
                                int v8_2 = com.yunke.api.live.model.TaskInfo.Companion;
                                v8_2.getDateFormat().format(v0_1.getTime());
                                v0_1.add(14, ((int) v15_8.getDuration()));
                                v8_2.getDateFormat().format(v0_1.getTime());
                            }
                        }
                        String v13_44 = new java.util.Date;
                        v13_44(v3);
                        v0_1.setTime(v13_44);
                        String v13_45 = p14.getLiveGreenLayerConfig();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_45);
                        String v13_47 = v13_45.getFrontVideoLayerItemInfo().getAudioInfos();
                        if (v13_47 != null) {
                            String v13_48 = v13_47.iterator();
                            while (v13_48.hasNext()) {
                                com.yunke.api.live.model.LayerItemInfo v15_4 = ((com.yunke.api.live.model.AudioInfo) v13_48.next());
                                String v1_2 = com.yunke.api.live.model.TaskInfo.Companion;
                                v1_2.getDateFormat().format(v0_1.getTime());
                                v0_1.add(14, ((int) v15_4.getDuration()));
                                v1_1 = v1_2.getDateFormat().format(v0_1.getTime());
                            }
                        }
                    }
                    int v6_4;
                    String v13_49 = p14.getLiveGreenLayerConfig();
                    if (v13_49 == null) {
                        v6_4 = 0;
                    } else {
                        String v13_50 = v13_49.getBackgroundLayerItemInfo();
                        if (v13_50 == null) {
                        } else {
                            v6_4 = v13_50.getVideoInfos();
                        }
                    }
                    String v13_2;
                    String v13_52 = p14.getLiveGreenLayerConfig();
                    if (v13_52 == null) {
                        v13_2 = 0;
                    } else {
                        String v13_1 = v13_52.getFrontVideoLayerItemInfo();
                        if (v13_1 == null) {
                        } else {
                            v13_2 = v13_1.getVideoInfos();
                        }
                    }
                    com.yunke.api.live.model.LayerItemInfo v15_1 = p14.getLiveGreenLayerConfig();
                    if (v15_1 != null) {
                        com.yunke.api.live.model.LayerItemInfo v15_2 = v15_1.getFrontVideoLayerItemInfo();
                        if (v15_2 != null) {
                            v7_0 = v15_2.getAudioInfos();
                        }
                    }
                    String v13_3 = this.q(v3, v5, v6_4, v13_2, v7_0, p15);
                    if (v13_3 != null) {
                        v1_1 = v13_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "element");
                    }
                    p14.setEnd(v1_1);
                    return;
                } else {
                    String v13_4 = new java.util.Date;
                    v13_4(v3);
                    v0_1.setTime(v13_4);
                    String v13_5 = p14.getLiveMixLayerConfig();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_5);
                    String v13_7 = v13_5.getVideoLayerItemInfo().getAudioInfos();
                    if (v13_7 != null) {
                        String v13_8 = v13_7.iterator();
                        while (v13_8.hasNext()) {
                            com.yunke.api.live.model.LayerItemInfo v15_22 = ((com.yunke.api.live.model.AudioInfo) v13_8.next());
                            int v8_8 = com.yunke.api.live.model.TaskInfo.Companion;
                            v8_8.getDateFormat().format(v0_1.getTime());
                            v0_1.add(14, ((int) v15_22.getDuration()));
                            v8_8.getDateFormat().format(v0_1.getTime());
                        }
                    }
                    String v13_9 = new java.util.Date;
                    v13_9(v3);
                    v0_1.setTime(v13_9);
                    String v13_10 = p14.getLiveMixLayerConfig();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_10);
                    String v13_12 = v13_10.getVideoLayerItemInfo().getVideoInfos();
                    if (v13_12 != null) {
                        String v13_13 = v13_12.iterator();
                        while (v13_13.hasNext()) {
                            com.yunke.api.live.model.LayerItemInfo v15_18 = ((com.yunke.api.live.model.VideoInfo) v13_13.next());
                            String v1_4 = com.yunke.api.live.model.TaskInfo.Companion;
                            v1_4.getDateFormat().format(v0_1.getTime());
                            v0_1.add(14, ((int) v15_18.getDuration()));
                            v1_1 = v1_4.getDateFormat().format(v0_1.getTime());
                        }
                    }
                    String v13_14 = p14.getLiveMixLayerConfig();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_14);
                    int v6_0 = v13_14.getVideoLayerItemInfo().getVideoInfos();
                    String v13_16 = p14.getLiveMixLayerConfig();
                    if (v13_16 != null) {
                        String v13_17 = v13_16.getVideoLayerItemInfo();
                        if (v13_17 != null) {
                            v7_0 = v13_17.getAudioInfos();
                        }
                    }
                    String v13_18 = this.q(v3, v5, v6_0, 0, v7_0, p15);
                    if (v13_18 != null) {
                        v1_1 = v13_18;
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "element");
                    }
                    p14.setEnd(v1_1);
                    return;
                }
            } else {
                String v13_19 = new java.util.Date;
                v13_19(v3);
                v0_1.setTime(v13_19);
                String v13_20 = p14.getLiveVideoLayerConfig();
                if (v13_20 != null) {
                    String v13_21 = v13_20.getVideoLayerItemInfo();
                    if (v13_21 != null) {
                        String v13_22 = v13_21.getVideoInfos();
                        if (v13_22 != null) {
                            String v13_23 = v13_22.iterator();
                            while (v13_23.hasNext()) {
                                String v1_7 = ((com.yunke.api.live.model.VideoInfo) v13_23.next());
                                int v8_12 = com.yunke.api.live.model.TaskInfo.Companion;
                                v8_12.getDateFormat().format(v0_1.getTime());
                                v0_1.add(14, ((int) v1_7.getDuration()));
                                v1_1 = v8_12.getDateFormat().format(v0_1.getTime());
                            }
                        }
                    }
                }
                int v6_2;
                String v13_25 = p14.getLiveVideoLayerConfig();
                if (v13_25 == null) {
                    v6_2 = 0;
                } else {
                    String v13_26 = v13_25.getVideoLayerItemInfo();
                    if (v13_26 == null) {
                    } else {
                        v6_2 = v13_26.getVideoInfos();
                    }
                }
                String v13_28 = p14.getLiveVideoLayerConfig();
                if (v13_28 != null) {
                    String v13_29 = v13_28.getVideoLayerItemInfo();
                    if (v13_29 != null) {
                        v7_0 = v13_29.getAudioInfos();
                    }
                }
                String v13_30 = this.q(v3, v5, v6_2, 0, v7_0, p15);
                if (v13_30 != null) {
                    v1_1 = v13_30;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "element");
                }
                p14.setEnd(v1_1);
                return;
            }
        } else {
            java.util.List v2_5 = p14.getLiveActionLayerConfig();
            if (v2_5 != null) {
                java.util.List v2_6 = v2_5.getAudioInfoList();
                if (v2_6 != null) {
                    java.util.List v2_7 = v2_6.iterator();
                    while (v2_7.hasNext()) {
                        v0_1.add(14, ((int) ((com.yunke.api.live.model.AudioInfo) v2_7.next()).getDuration()));
                        v1_1 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(v0_1.getTime());
                    }
                }
            }
            java.util.List v2_9;
            java.util.List v2_8 = p14.getLiveActionLayerConfig();
            if (v2_8 == null) {
                v2_9 = 0;
            } else {
                v2_9 = v2_8.getAudioInfoList();
            }
            if ((v2_9 == null) || (v2_9.isEmpty())) {
                v0_1.add(11, 8);
                v1_1 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().format(v0_1.getTime());
            }
            com.yunke.api.live.model.LiveActionLayerConfig v0_3 = p14.getLiveActionLayerConfig();
            if (v0_3 != null) {
                v7_0 = v0_3.getAudioInfoList();
            }
            if (p15 == null) {
                p15 = 28800;
            }
            String v13_33 = this.q(v3, v5, 0, 0, v7_0, p15);
            if (v13_33 != null) {
                v1_1 = v13_33;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            }
            p14.setEnd(v1_1);
            return;
        }
    }
}
