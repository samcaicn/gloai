package com.yunke.api.live.model;
public final class TaskInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    public static final com.yunke.api.live.model.TaskInfo$Companion Companion;
    private static final java.text.SimpleDateFormat dateFormat;
    private com.yunke.api.live.model.AudioSourceType audioSourceType;
    private final String date;
    private final long duration;
    private com.yunke.api.live.model.DurationUseType durationUseType;
    private String end;
    private boolean isLocalTask;
    private boolean isPlaySequence;
    private com.yunke.api.live.model.LiveActionLayerConfig liveActionLayerConfig;
    private com.yunke.api.live.model.LiveGreenLayerConfig liveGreenLayerConfig;
    private com.yunke.api.live.model.LiveMixLayerConfig liveMixLayerConfig;
    private com.yunke.api.live.model.LivePlatform livePlatform;
    private int liveRadio;
    private final String liveTitle;
    private final String liveUrl;
    private com.yunke.api.live.model.LiveVideoLayerConfig liveVideoLayerConfig;
    private Float micVolume;
    private java.util.List pasterLayerConfigs;
    private java.util.HashMap pasterMaterialMap;
    private final com.yunke.api.live.model.PasterPlayMode pasterPlayMode;
    private final java.util.List pasterScenes;
    private com.yunke.api.live.model.RatioType ratioType;
    private com.yunke.api.live.model.RenderFormat renderFormat;
    private String start;
    private long taskId;
    private final com.yunke.api.live.model.LiveType type;

    static TaskInfo()
    {
        com.yunke.api.live.model.TaskInfo.Companion = new com.yunke.api.live.model.TaskInfo$Companion(0);
        com.yunke.api.live.model.TaskInfo.CREATOR = new com.yunke.api.live.model.TaskInfo$Creator();
        com.yunke.api.live.model.TaskInfo.dateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.ROOT);
        return;
    }

    public TaskInfo(long p8, String p10, String p11, long p12, int p14, Float p15, java.util.List p16, com.yunke.api.live.model.PasterPlayMode p17, String p18, boolean p19, com.yunke.api.live.model.LivePlatform p20, String p21, String p22, com.yunke.api.live.model.LiveType p23, boolean p24, com.yunke.api.live.model.RenderFormat p25, com.yunke.api.live.model.LiveVideoLayerConfig p26, com.yunke.api.live.model.LiveActionLayerConfig p27, com.yunke.api.live.model.LiveMixLayerConfig p28, com.yunke.api.live.model.LiveGreenLayerConfig p29, com.yunke.api.live.model.DurationUseType p30, com.yunke.api.live.model.AudioSourceType p31, com.yunke.api.live.model.RatioType p32, java.util.List p33, java.util.HashMap p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "end");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "date");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "durationUseType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "audioSourceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "ratioType");
        this.taskId = p8;
        this.start = p10;
        this.end = p11;
        this.duration = p12;
        this.liveRadio = p14;
        this.micVolume = p15;
        this.pasterScenes = p16;
        this.pasterPlayMode = p17;
        this.date = p18;
        this.isLocalTask = p19;
        this.livePlatform = p20;
        this.liveTitle = p21;
        this.liveUrl = p22;
        this.type = p23;
        this.isPlaySequence = p24;
        this.renderFormat = p25;
        this.liveVideoLayerConfig = p26;
        this.liveActionLayerConfig = p27;
        this.liveMixLayerConfig = p28;
        this.liveGreenLayerConfig = p29;
        this.durationUseType = p30;
        this.audioSourceType = p31;
        this.ratioType = p32;
        this.pasterLayerConfigs = p33;
        this.pasterMaterialMap = p34;
        return;
    }

    public synthetic TaskInfo(long p32, String p34, String p35, long p36, int p38, Float p39, java.util.List p40, com.yunke.api.live.model.PasterPlayMode p41, String p42, boolean p43, com.yunke.api.live.model.LivePlatform p44, String p45, String p46, com.yunke.api.live.model.LiveType p47, boolean p48, com.yunke.api.live.model.RenderFormat p49, com.yunke.api.live.model.LiveVideoLayerConfig p50, com.yunke.api.live.model.LiveActionLayerConfig p51, com.yunke.api.live.model.LiveMixLayerConfig p52, com.yunke.api.live.model.LiveGreenLayerConfig p53, com.yunke.api.live.model.DurationUseType p54, com.yunke.api.live.model.AudioSourceType p55, com.yunke.api.live.model.RatioType p56, java.util.List p57, java.util.HashMap p58, int p59, kotlin.jvm.internal.DefaultConstructorMarker p60)
    {
        int v10;
        if ((p59 & 16) == 0) {
            v10 = p38;
        } else {
            v10 = 0;
        }
        java.util.List v12;
        if ((p59 & 64) == 0) {
            v12 = p40;
        } else {
            v12 = 0;
        }
        com.yunke.api.live.model.PasterPlayMode v13;
        if ((p59 & 128) == 0) {
            v13 = p41;
        } else {
            v13 = 0;
        }
        boolean v15;
        if ((p59 & 512) == 0) {
            v15 = p43;
        } else {
            v15 = 0;
        }
        String v17;
        if ((p59 & 2048) == 0) {
            v17 = p45;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p59 & 4096) == 0) {
            v18 = p46;
        } else {
            v18 = 0;
        }
        boolean v20;
        if ((p59 & 16384) == 0) {
            v20 = p48;
        } else {
            v20 = 1;
        }
        com.yunke.api.live.model.RenderFormat v21;
        if ((32768 & p59) == 0) {
            v21 = p49;
        } else {
            v21 = 0;
        }
        com.yunke.api.live.model.LiveVideoLayerConfig v22;
        if ((65536 & p59) == 0) {
            v22 = p50;
        } else {
            v22 = 0;
        }
        com.yunke.api.live.model.LiveActionLayerConfig v23;
        if ((131072 & p59) == 0) {
            v23 = p51;
        } else {
            v23 = 0;
        }
        com.yunke.api.live.model.LiveMixLayerConfig v24;
        if ((262144 & p59) == 0) {
            v24 = p52;
        } else {
            v24 = 0;
        }
        com.yunke.api.live.model.LiveGreenLayerConfig v25;
        if ((524288 & p59) == 0) {
            v25 = p53;
        } else {
            v25 = 0;
        }
        com.yunke.api.live.model.DurationUseType v26;
        if ((1048576 & p59) == 0) {
            v26 = p54;
        } else {
            v26 = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
        }
        com.yunke.api.live.model.AudioSourceType v27;
        if ((2097152 & p59) == 0) {
            v27 = p55;
        } else {
            v27 = com.yunke.api.live.model.AudioSourceType.BACK;
        }
        com.yunke.api.live.model.RatioType v28;
        if ((4194304 & p59) == 0) {
            v28 = p56;
        } else {
            v28 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        }
        java.util.List v29;
        if ((8388608 & p59) == 0) {
            v29 = p57;
        } else {
            v29 = 0;
        }
        String v7;
        java.util.HashMap v30;
        com.yunke.api.live.model.LiveType v19;
        String v14;
        long v8;
        String v6;
        long v4;
        com.yunke.api.live.model.TaskInfo v3_0;
        com.yunke.api.live.model.LivePlatform v16;
        Float v11;
        if ((p59 & 16777216) == 0) {
            v30 = p58;
            v3_0 = this;
            v4 = p32;
            v6 = p34;
            v7 = p35;
            v8 = p36;
            v11 = p39;
            v14 = p42;
            v16 = p44;
            v19 = p47;
        } else {
            v30 = 0;
            v4 = p32;
            v6 = p34;
            v7 = p35;
            v8 = p36;
            v11 = p39;
            v14 = p42;
            v16 = p44;
            v19 = p47;
            v3_0 = this;
        }
        v3_0(v4, v6, v7, v8, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30);
        return;
    }

    public static final synthetic java.text.SimpleDateFormat access$getDateFormat$cp()
    {
        return com.yunke.api.live.model.TaskInfo.dateFormat;
    }

    public static synthetic com.yunke.api.live.model.TaskInfo copy$default(com.yunke.api.live.model.TaskInfo p19, long p20, String p22, String p23, long p24, int p26, Float p27, java.util.List p28, com.yunke.api.live.model.PasterPlayMode p29, String p30, boolean p31, com.yunke.api.live.model.LivePlatform p32, String p33, String p34, com.yunke.api.live.model.LiveType p35, boolean p36, com.yunke.api.live.model.RenderFormat p37, com.yunke.api.live.model.LiveVideoLayerConfig p38, com.yunke.api.live.model.LiveActionLayerConfig p39, com.yunke.api.live.model.LiveMixLayerConfig p40, com.yunke.api.live.model.LiveGreenLayerConfig p41, com.yunke.api.live.model.DurationUseType p42, com.yunke.api.live.model.AudioSourceType p43, com.yunke.api.live.model.RatioType p44, java.util.List p45, java.util.HashMap p46, int p47, Object p48)
    {
        boolean v2_1;
        if ((p47 & 1) == 0) {
            v2_1 = p20;
        } else {
            v2_1 = p19.taskId;
        }
        String v4_1;
        if ((p47 & 2) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = p19.start;
        }
        String v5_1;
        if ((p47 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = p19.end;
        }
        long v6_1;
        if ((p47 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p19.duration;
        }
        int v8_1;
        if ((p47 & 16) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = p19.liveRadio;
        }
        Float v9_1;
        if ((p47 & 32) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p19.micVolume;
        }
        java.util.List v10_1;
        if ((p47 & 64) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = p19.pasterScenes;
        }
        com.yunke.api.live.model.PasterPlayMode v11_1;
        if ((p47 & 128) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p19.pasterPlayMode;
        }
        String v12_1;
        if ((p47 & 256) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = p19.date;
        }
        boolean v13_1;
        if ((p47 & 512) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p19.isLocalTask;
        }
        com.yunke.api.live.model.LivePlatform v14_1;
        if ((p47 & 1024) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p19.livePlatform;
        }
        String v15_1;
        if ((p47 & 2048) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p19.liveTitle;
        }
        boolean v2_3;
        if ((p47 & 4096) == 0) {
            v2_3 = p34;
        } else {
            v2_3 = p19.liveUrl;
        }
        com.yunke.api.live.model.LiveType v3_1;
        if ((p47 & 8192) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = p19.type;
        }
        boolean v2_5;
        if ((p47 & 16384) == 0) {
            v2_5 = p36;
        } else {
            v2_5 = p19.isPlaySequence;
        }
        java.util.HashMap v1_5;
        if ((p47 & 32768) == 0) {
            v1_5 = p37;
        } else {
            v1_5 = p19.renderFormat;
        }
        java.util.HashMap v1_6;
        if ((p47 & 65536) == 0) {
            v1_6 = p38;
        } else {
            v1_6 = p19.liveVideoLayerConfig;
        }
        java.util.HashMap v1_7;
        if ((p47 & 131072) == 0) {
            v1_7 = p39;
        } else {
            v1_7 = p19.liveActionLayerConfig;
        }
        java.util.HashMap v1_8;
        if ((p47 & 262144) == 0) {
            v1_8 = p40;
        } else {
            v1_8 = p19.liveMixLayerConfig;
        }
        java.util.HashMap v1_9;
        if ((p47 & 524288) == 0) {
            v1_9 = p41;
        } else {
            v1_9 = p19.liveGreenLayerConfig;
        }
        java.util.HashMap v1_10;
        if ((p47 & 1048576) == 0) {
            v1_10 = p42;
        } else {
            v1_10 = p19.durationUseType;
        }
        java.util.HashMap v1_1;
        if ((p47 & 2097152) == 0) {
            v1_1 = p43;
        } else {
            v1_1 = p19.audioSourceType;
        }
        java.util.HashMap v1_2;
        if ((p47 & 4194304) == 0) {
            v1_2 = p44;
        } else {
            v1_2 = p19.ratioType;
        }
        java.util.HashMap v1_3;
        if ((p47 & 8388608) == 0) {
            v1_3 = p45;
        } else {
            v1_3 = p19.pasterLayerConfigs;
        }
        java.util.List v47_1;
        java.util.HashMap v46_1;
        if ((p47 & 16777216) == 0) {
            v47_1 = p46;
            v46_1 = v1_3;
        } else {
            v46_1 = v1_3;
            v47_1 = p19.pasterMaterialMap;
        }
        return p19.copy(v2_1, v4_1, v5_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v3_1, v2_5, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_1, v1_2, v46_1, v47_1);
    }

    public final long component1()
    {
        return this.taskId;
    }

    public final boolean component10()
    {
        return this.isLocalTask;
    }

    public final com.yunke.api.live.model.LivePlatform component11()
    {
        return this.livePlatform;
    }

    public final String component12()
    {
        return this.liveTitle;
    }

    public final String component13()
    {
        return this.liveUrl;
    }

    public final com.yunke.api.live.model.LiveType component14()
    {
        return this.type;
    }

    public final boolean component15()
    {
        return this.isPlaySequence;
    }

    public final com.yunke.api.live.model.RenderFormat component16()
    {
        return this.renderFormat;
    }

    public final com.yunke.api.live.model.LiveVideoLayerConfig component17()
    {
        return this.liveVideoLayerConfig;
    }

    public final com.yunke.api.live.model.LiveActionLayerConfig component18()
    {
        return this.liveActionLayerConfig;
    }

    public final com.yunke.api.live.model.LiveMixLayerConfig component19()
    {
        return this.liveMixLayerConfig;
    }

    public final String component2()
    {
        return this.start;
    }

    public final com.yunke.api.live.model.LiveGreenLayerConfig component20()
    {
        return this.liveGreenLayerConfig;
    }

    public final com.yunke.api.live.model.DurationUseType component21()
    {
        return this.durationUseType;
    }

    public final com.yunke.api.live.model.AudioSourceType component22()
    {
        return this.audioSourceType;
    }

    public final com.yunke.api.live.model.RatioType component23()
    {
        return this.ratioType;
    }

    public final java.util.List component24()
    {
        return this.pasterLayerConfigs;
    }

    public final java.util.HashMap component25()
    {
        return this.pasterMaterialMap;
    }

    public final String component3()
    {
        return this.end;
    }

    public final long component4()
    {
        return this.duration;
    }

    public final int component5()
    {
        return this.liveRadio;
    }

    public final Float component6()
    {
        return this.micVolume;
    }

    public final java.util.List component7()
    {
        return this.pasterScenes;
    }

    public final com.yunke.api.live.model.PasterPlayMode component8()
    {
        return this.pasterPlayMode;
    }

    public final String component9()
    {
        return this.date;
    }

    public final com.yunke.api.live.model.TaskInfo copy(long p30, String p32, String p33, long p34, int p36, Float p37, java.util.List p38, com.yunke.api.live.model.PasterPlayMode p39, String p40, boolean p41, com.yunke.api.live.model.LivePlatform p42, String p43, String p44, com.yunke.api.live.model.LiveType p45, boolean p46, com.yunke.api.live.model.RenderFormat p47, com.yunke.api.live.model.LiveVideoLayerConfig p48, com.yunke.api.live.model.LiveActionLayerConfig p49, com.yunke.api.live.model.LiveMixLayerConfig p50, com.yunke.api.live.model.LiveGreenLayerConfig p51, com.yunke.api.live.model.DurationUseType p52, com.yunke.api.live.model.AudioSourceType p53, com.yunke.api.live.model.RatioType p54, java.util.List p55, java.util.HashMap p56)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "end");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "date");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "durationUseType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "audioSourceType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "ratioType");
        return new com.yunke.api.live.model.TaskInfo(p30, p32, p33, p34, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.live.model.TaskInfo)) {
                if (this.taskId == ((com.yunke.api.live.model.TaskInfo) p8).taskId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.start, ((com.yunke.api.live.model.TaskInfo) p8).start)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.end, ((com.yunke.api.live.model.TaskInfo) p8).end)) {
                            if (this.duration == ((com.yunke.api.live.model.TaskInfo) p8).duration) {
                                if (this.liveRadio == ((com.yunke.api.live.model.TaskInfo) p8).liveRadio) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.micVolume, ((com.yunke.api.live.model.TaskInfo) p8).micVolume)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterScenes, ((com.yunke.api.live.model.TaskInfo) p8).pasterScenes)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterPlayMode, ((com.yunke.api.live.model.TaskInfo) p8).pasterPlayMode)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.api.live.model.TaskInfo) p8).date)) {
                                                    if (this.isLocalTask == ((com.yunke.api.live.model.TaskInfo) p8).isLocalTask) {
                                                        if (this.livePlatform == ((com.yunke.api.live.model.TaskInfo) p8).livePlatform) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTitle, ((com.yunke.api.live.model.TaskInfo) p8).liveTitle)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveUrl, ((com.yunke.api.live.model.TaskInfo) p8).liveUrl)) {
                                                                    if (this.type == ((com.yunke.api.live.model.TaskInfo) p8).type) {
                                                                        if (this.isPlaySequence == ((com.yunke.api.live.model.TaskInfo) p8).isPlaySequence) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.renderFormat, ((com.yunke.api.live.model.TaskInfo) p8).renderFormat)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveVideoLayerConfig, ((com.yunke.api.live.model.TaskInfo) p8).liveVideoLayerConfig)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveActionLayerConfig, ((com.yunke.api.live.model.TaskInfo) p8).liveActionLayerConfig)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveMixLayerConfig, ((com.yunke.api.live.model.TaskInfo) p8).liveMixLayerConfig)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveGreenLayerConfig, ((com.yunke.api.live.model.TaskInfo) p8).liveGreenLayerConfig)) {
                                                                                                if (this.durationUseType == ((com.yunke.api.live.model.TaskInfo) p8).durationUseType) {
                                                                                                    if (this.audioSourceType == ((com.yunke.api.live.model.TaskInfo) p8).audioSourceType) {
                                                                                                        if (this.ratioType == ((com.yunke.api.live.model.TaskInfo) p8).ratioType) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterLayerConfigs, ((com.yunke.api.live.model.TaskInfo) p8).pasterLayerConfigs)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterMaterialMap, ((com.yunke.api.live.model.TaskInfo) p8).pasterMaterialMap)) {
                                                                                                                    return 1;
                                                                                                                } else {
                                                                                                                    return 0;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return 0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return 0;
                                                                                                    }
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            } else {
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.api.live.model.AudioSourceType getAudioSourceType()
    {
        return this.audioSourceType;
    }

    public final String getDate()
    {
        return this.date;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final com.yunke.api.live.model.DurationUseType getDurationUseType()
    {
        return this.durationUseType;
    }

    public final String getEnd()
    {
        return this.end;
    }

    public final long getEndTime()
    {
        long v0 = 0;
        try {
            java.util.Date v3_2 = com.yunke.api.live.model.TaskInfo.dateFormat.parse(this.end);
        } catch (Exception) {
            return v0;
        }
        if (v3_2 == null) {
            return v0;
        } else {
            v0 = v3_2.getTime();
            return v0;
        }
    }

    public final com.yunke.api.live.model.LiveActionLayerConfig getLiveActionLayerConfig()
    {
        return this.liveActionLayerConfig;
    }

    public final com.yunke.api.live.model.LiveGreenLayerConfig getLiveGreenLayerConfig()
    {
        return this.liveGreenLayerConfig;
    }

    public final com.yunke.api.live.model.LiveMixLayerConfig getLiveMixLayerConfig()
    {
        return this.liveMixLayerConfig;
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return this.livePlatform;
    }

    public final int getLiveRadio()
    {
        return this.liveRadio;
    }

    public final String getLiveTitle()
    {
        return this.liveTitle;
    }

    public final String getLiveUrl()
    {
        return this.liveUrl;
    }

    public final com.yunke.api.live.model.LiveVideoLayerConfig getLiveVideoLayerConfig()
    {
        return this.liveVideoLayerConfig;
    }

    public final Float getMicVolume()
    {
        return this.micVolume;
    }

    public final java.util.List getPasterLayerConfigs()
    {
        return this.pasterLayerConfigs;
    }

    public final java.util.HashMap getPasterMaterialMap()
    {
        return this.pasterMaterialMap;
    }

    public final com.yunke.api.live.model.PasterPlayMode getPasterPlayMode()
    {
        return this.pasterPlayMode;
    }

    public final java.util.List getPasterScenes()
    {
        return this.pasterScenes;
    }

    public final com.yunke.api.live.model.RatioType getRatioType()
    {
        return this.ratioType;
    }

    public final long getRemainStopTime()
    {
        try {
            return (com.yunke.api.live.model.TaskInfo.dateFormat.parse(this.end).getTime() - System.currentTimeMillis());
        } catch (Exception) {
            return 0;
        }
    }

    public final com.yunke.api.live.model.RenderFormat getRenderFormat()
    {
        return this.renderFormat;
    }

    public final String getStart()
    {
        return this.start;
    }

    public final long getStartTime()
    {
        long v0 = 0;
        try {
            java.util.Date v3_2 = com.yunke.api.live.model.TaskInfo.dateFormat.parse(this.start);
        } catch (Exception) {
            return v0;
        }
        if (v3_2 == null) {
            return v0;
        } else {
            v0 = v3_2.getTime();
            return v0;
        }
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final com.yunke.api.live.model.LiveType getType()
    {
        return this.type;
    }

    public final boolean hasAudio()
    {
        int v0_0 = this.liveVideoLayerConfig;
        int v1 = 1;
        if (v0_0 == 0) {
            int v0_5 = this.liveVideoLayerConfig;
            if (v0_5 != 0) {
                int v0_6 = v0_5.getVideoLayerItemInfo();
                if (v0_6 != 0) {
                    int v0_7 = v0_6.getBgAudioInfos();
                    if ((v0_7 != 0) && ((v0_7.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_10 = this.liveActionLayerConfig;
            if (v0_10 != 0) {
                int v0_11 = v0_10.getAudioInfoList();
                if ((v0_11 != 0) && ((v0_11.isEmpty() ^ v1) == v1)) {
                    return 1;
                }
            }
            int v0_14 = this.liveActionLayerConfig;
            if (v0_14 != 0) {
                int v0_15 = v0_14.getBgAudioLibraries();
                if ((v0_15 != 0) && ((v0_15.isEmpty() ^ v1) == 1)) {
                    return 1;
                }
            }
            int v0_19 = this.liveMixLayerConfig;
            if (v0_19 != 0) {
                int v0_20 = v0_19.getVideoLayerItemInfo();
                if (v0_20 != 0) {
                    int v0_21 = v0_20.getAudioInfos();
                    if ((v0_21 != 0) && ((v0_21.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_24 = this.liveMixLayerConfig;
            if (v0_24 != 0) {
                int v0_25 = v0_24.getVideoLayerItemInfo();
                if (v0_25 != 0) {
                    int v0_26 = v0_25.getBgAudioInfos();
                    if ((v0_26 != 0) && ((v0_26.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_29 = this.liveGreenLayerConfig;
            if (v0_29 != 0) {
                int v0_31 = v0_29.getFrontVideoLayerItemInfo();
                if (v0_31 != 0) {
                    int v0_32 = v0_31.getAudioInfos();
                    if ((v0_32 != 0) && ((v0_32.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_35 = this.liveGreenLayerConfig;
            if (v0_35 != 0) {
                int v0_36 = v0_35.getFrontVideoLayerItemInfo();
                if (v0_36 != 0) {
                    int v0_37 = v0_36.getBgAudioInfos();
                    if ((v0_37 != 0) && ((v0_37.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_40 = this.liveGreenLayerConfig;
            if (v0_40 != 0) {
                int v0_41 = v0_40.getBackgroundLayerItemInfo();
                if (v0_41 != 0) {
                    int v0_42 = v0_41.getAudioInfos();
                    if ((v0_42 != 0) && ((v0_42.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v2_1 = this.liveGreenLayerConfig;
            if (v2_1 != 0) {
                int v2_2 = v2_1.getBackgroundLayerItemInfo();
                if (v2_2 != 0) {
                    int v2_3 = v2_2.getBgAudioInfos();
                    if ((v2_3 != 0) && ((v2_3.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            int v0_16 = v0_0.getVideoLayerItemInfo();
            if (v0_16 == 0) {
            } else {
                int v0_30 = v0_16.getAudioInfos();
                if ((v0_30 == 0) || ((v0_30.isEmpty() ^ v1) != 1)) {
                }
            }
        }
        return 1;
    }

    public final boolean hasPaster()
    {
        int v0_0 = this.pasterLayerConfigs;
        int v1 = 1;
        if ((v0_0 == 0) || ((v0_0.isEmpty() ^ v1) != 1)) {
            int v0_17 = this.liveVideoLayerConfig;
            if (v0_17 != 0) {
                int v0_1 = v0_17.getPasterLayerItemInfo();
                if (v0_1 != 0) {
                    int v0_2 = v0_1.getPasterSceneDetails();
                    if ((v0_2 != 0) && ((v0_2.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_5 = this.liveMixLayerConfig;
            if (v0_5 != 0) {
                int v0_6 = v0_5.getPasterLayerItemInfo();
                if (v0_6 != 0) {
                    int v0_7 = v0_6.getPasterSceneDetails();
                    if ((v0_7 != 0) && ((v0_7.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v0_10 = this.liveActionLayerConfig;
            if (v0_10 != 0) {
                int v0_11 = v0_10.getPasterLayerItemInfo();
                if (v0_11 != 0) {
                    int v0_12 = v0_11.getPasterSceneDetails();
                    if ((v0_12 != 0) && ((v0_12.isEmpty() ^ v1) == 1)) {
                        return 1;
                    }
                }
            }
            int v2_1 = this.liveGreenLayerConfig;
            if (v2_1 != 0) {
                int v2_2 = v2_1.getPasterLayerItemInfo();
                if (v2_2 != 0) {
                    int v2_3 = v2_2.getPasterSceneDetails();
                    if ((v2_3 != 0) && ((v2_3.isEmpty() ^ v1) == v1)) {
                        return 1;
                    }
                }
            }
            return 0;
        }
        return 1;
    }

    public final boolean hasVideo()
    {
        boolean v0_11;
        boolean v0_0 = this.liveVideoLayerConfig;
        java.util.List v1 = 0;
        if (!v0_0) {
            v0_11 = 0;
        } else {
            boolean v0_10 = v0_0.getVideoLayerItemInfo();
            if (!v0_10) {
            } else {
                v0_11 = v0_10.getVideoInfos();
            }
        }
        if ((!v0_11) || (v0_11.isEmpty())) {
            boolean v0_4;
            boolean v0_2 = this.liveMixLayerConfig;
            if (!v0_2) {
                v0_4 = 0;
            } else {
                boolean v0_3 = v0_2.getVideoLayerItemInfo();
                if (!v0_3) {
                } else {
                    v0_4 = v0_3.getVideoInfos();
                }
            }
            if ((!v0_4) || (v0_4.isEmpty())) {
                boolean v0_8;
                boolean v0_6 = this.liveGreenLayerConfig;
                if (!v0_6) {
                    v0_8 = 0;
                } else {
                    boolean v0_7 = v0_6.getFrontVideoLayerItemInfo();
                    if (!v0_7) {
                    } else {
                        v0_8 = v0_7.getVideoInfos();
                    }
                }
                if ((!v0_8) || (v0_8.isEmpty())) {
                    int v2_1 = this.liveGreenLayerConfig;
                    if (v2_1 != 0) {
                        int v2_2 = v2_1.getBackgroundLayerItemInfo();
                        if (v2_2 != 0) {
                            v1 = v2_2.getVideoInfos();
                        }
                    }
                    if ((v1 == null) || (v1.isEmpty())) {
                        return 0;
                    }
                }
            }
        }
        return 1;
    }

    public int hashCode()
    {
        int v1_19;
        int v0_22 = (((((((((Long.hashCode(this.taskId) * 31) + this.start.hashCode()) * 31) + this.end.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.liveRadio)) * 31);
        int v1_18 = this.micVolume;
        int v2 = 0;
        if (v1_18 != 0) {
            v1_19 = v1_18.hashCode();
        } else {
            v1_19 = 0;
        }
        int v1_21;
        int v0_25 = ((v0_22 + v1_19) * 31);
        int v1_20 = this.pasterScenes;
        if (v1_20 != 0) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        int v1_24;
        int v0_27 = ((v0_25 + v1_21) * 31);
        int v1_22 = this.pasterPlayMode;
        if (v1_22 != 0) {
            v1_24 = v1_22.hashCode();
        } else {
            v1_24 = 0;
        }
        int v1_33;
        int v0_35 = ((((((((v0_27 + v1_24) * 31) + this.date.hashCode()) * 31) + Boolean.hashCode(this.isLocalTask)) * 31) + this.livePlatform.hashCode()) * 31);
        int v1_32 = this.liveTitle;
        if (v1_32 != 0) {
            v1_33 = v1_32.hashCode();
        } else {
            v1_33 = 0;
        }
        int v1_35;
        int v0_37 = ((v0_35 + v1_33) * 31);
        int v1_34 = this.liveUrl;
        if (v1_34 != 0) {
            v1_35 = v1_34.hashCode();
        } else {
            v1_35 = 0;
        }
        int v1_41;
        int v0_45 = ((((((v0_37 + v1_35) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isPlaySequence)) * 31);
        int v1_40 = this.renderFormat;
        if (v1_40 != 0) {
            v1_41 = v1_40.hashCode();
        } else {
            v1_41 = 0;
        }
        int v1_44;
        int v0_47 = ((v0_45 + v1_41) * 31);
        int v1_43 = this.liveVideoLayerConfig;
        if (v1_43 != 0) {
            v1_44 = v1_43.hashCode();
        } else {
            v1_44 = 0;
        }
        int v1_0;
        int v0_49 = ((v0_47 + v1_44) * 31);
        int v1_45 = this.liveActionLayerConfig;
        if (v1_45 != 0) {
            v1_0 = v1_45.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_49 + v1_0) * 31);
        int v1_1 = this.liveMixLayerConfig;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_5;
        int v0_4 = ((v0_2 + v1_2) * 31);
        int v1_4 = this.liveGreenLayerConfig;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_13;
        int v0_14 = ((((((((v0_4 + v1_5) * 31) + this.durationUseType.hashCode()) * 31) + this.audioSourceType.hashCode()) * 31) + this.ratioType.hashCode()) * 31);
        int v1_12 = this.pasterLayerConfigs;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v0_16 = ((v0_14 + v1_13) * 31);
        java.util.HashMap v3_1 = this.pasterMaterialMap;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_16 + v2);
    }

    public final boolean isLiveAction()
    {
        if (this.type != com.yunke.api.live.model.LiveType.LIVE_ACTION) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLiveGreen()
    {
        if (this.type != com.yunke.api.live.model.LiveType.LIVE_GREEN) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLiveMix()
    {
        if (this.type != com.yunke.api.live.model.LiveType.LIVE_MIX) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLiveStudio()
    {
        if (this.type != com.yunke.api.live.model.LiveType.LIVE_STUDIO) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLiveVideo()
    {
        if (this.type != com.yunke.api.live.model.LiveType.LIVE_VIDEO) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLocalTask()
    {
        return this.isLocalTask;
    }

    public final boolean isPlaySequence()
    {
        return this.isPlaySequence;
    }

    public final boolean isTaskValid()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.end, this.start)) {
            try {
                int v6_4 = com.yunke.api.live.model.TaskInfo.dateFormat.parse(this.end);
            } catch (Exception) {
                return 0;
            }
            if (v6_4 != 0) {
                if (System.currentTimeMillis() > v6_4.getTime()) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void setAudioSourceType(com.yunke.api.live.model.AudioSourceType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.audioSourceType = p2;
        return;
    }

    public final void setDurationUseType(com.yunke.api.live.model.DurationUseType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.durationUseType = p2;
        return;
    }

    public final void setEnd(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.end = p2;
        return;
    }

    public final void setLiveActionLayerConfig(com.yunke.api.live.model.LiveActionLayerConfig p1)
    {
        this.liveActionLayerConfig = p1;
        return;
    }

    public final void setLiveGreenLayerConfig(com.yunke.api.live.model.LiveGreenLayerConfig p1)
    {
        this.liveGreenLayerConfig = p1;
        return;
    }

    public final void setLiveMixLayerConfig(com.yunke.api.live.model.LiveMixLayerConfig p1)
    {
        this.liveMixLayerConfig = p1;
        return;
    }

    public final void setLivePlatform(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.livePlatform = p2;
        return;
    }

    public final void setLiveRadio(int p1)
    {
        this.liveRadio = p1;
        return;
    }

    public final void setLiveVideoLayerConfig(com.yunke.api.live.model.LiveVideoLayerConfig p1)
    {
        this.liveVideoLayerConfig = p1;
        return;
    }

    public final void setLocalTask(boolean p1)
    {
        this.isLocalTask = p1;
        return;
    }

    public final void setMicVolume(Float p1)
    {
        this.micVolume = p1;
        return;
    }

    public final void setPasterLayerConfigs(java.util.List p1)
    {
        this.pasterLayerConfigs = p1;
        return;
    }

    public final void setPasterMaterialMap(java.util.HashMap p1)
    {
        this.pasterMaterialMap = p1;
        return;
    }

    public final void setPlaySequence(boolean p1)
    {
        this.isPlaySequence = p1;
        return;
    }

    public final void setRatioType(com.yunke.api.live.model.RatioType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.ratioType = p2;
        return;
    }

    public final void setRenderFormat(com.yunke.api.live.model.RenderFormat p1)
    {
        this.renderFormat = p1;
        return;
    }

    public final void setStart(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.start = p2;
        return;
    }

    public final void setTaskId(long p1)
    {
        this.taskId = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.taskId;
        String v3 = this.start;
        String v4 = this.end;
        long v5 = this.duration;
        int v7 = this.liveRadio;
        Float v8 = this.micVolume;
        java.util.List v9 = this.pasterScenes;
        com.yunke.api.live.model.PasterPlayMode v10 = this.pasterPlayMode;
        String v11 = this.date;
        boolean v12 = this.isLocalTask;
        com.yunke.api.live.model.LivePlatform v13 = this.livePlatform;
        String v14 = this.liveTitle;
        String v16 = this.liveUrl;
        com.yunke.api.live.model.LiveType v17 = this.type;
        boolean v18 = this.isPlaySequence;
        com.yunke.api.live.model.RenderFormat v19 = this.renderFormat;
        com.yunke.api.live.model.LiveVideoLayerConfig v20 = this.liveVideoLayerConfig;
        com.yunke.api.live.model.LiveActionLayerConfig v21 = this.liveActionLayerConfig;
        com.yunke.api.live.model.LiveMixLayerConfig v22 = this.liveMixLayerConfig;
        com.yunke.api.live.model.LiveGreenLayerConfig v23 = this.liveGreenLayerConfig;
        com.yunke.api.live.model.DurationUseType v24 = this.durationUseType;
        com.yunke.api.live.model.AudioSourceType v25 = this.audioSourceType;
        com.yunke.api.live.model.RatioType v26 = this.ratioType;
        String v15_11 = this.pasterLayerConfigs;
        java.util.HashMap v28_1 = this.pasterMaterialMap;
        String v0_4 = new StringBuilder();
        java.util.List v27 = v15_11;
        v0_4.append("TaskInfo(taskId=");
        v0_4.append(v1_0);
        v0_4.append(", start=");
        v0_4.append(v3);
        v0_4.append(", end=");
        v0_4.append(v4);
        v0_4.append(", duration=");
        v0_4.append(v5);
        v0_4.append(", liveRadio=");
        v0_4.append(v7);
        v0_4.append(", micVolume=");
        v0_4.append(v8);
        v0_4.append(", pasterScenes=");
        v0_4.append(v9);
        v0_4.append(", pasterPlayMode=");
        v0_4.append(v10);
        v0_4.append(", date=");
        v0_4.append(v11);
        v0_4.append(", isLocalTask=");
        v0_4.append(v12);
        v0_4.append(", livePlatform=");
        v0_4.append(v13);
        v0_4.append(", liveTitle=");
        v0_4.append(v14);
        v0_4.append(", liveUrl=");
        v0_4.append(v16);
        v0_4.append(", type=");
        v0_4.append(v17);
        v0_4.append(", isPlaySequence=");
        v0_4.append(v18);
        v0_4.append(", renderFormat=");
        v0_4.append(v19);
        v0_4.append(", liveVideoLayerConfig=");
        v0_4.append(v20);
        v0_4.append(", liveActionLayerConfig=");
        v0_4.append(v21);
        v0_4.append(", liveMixLayerConfig=");
        v0_4.append(v22);
        v0_4.append(", liveGreenLayerConfig=");
        v0_4.append(v23);
        v0_4.append(", durationUseType=");
        v0_4.append(v24);
        v0_4.append(", audioSourceType=");
        v0_4.append(v25);
        v0_4.append(", ratioType=");
        v0_4.append(v26);
        v0_4.append(", pasterLayerConfigs=");
        v0_4.append(v27);
        v0_4.append(", pasterMaterialMap=");
        v0_4.append(v28_1);
        v0_4.append(")");
        return v0_4.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        p5.writeLong(this.taskId);
        p5.writeString(this.start);
        p5.writeString(this.end);
        p5.writeLong(this.duration);
        p5.writeInt(this.liveRadio);
        java.util.Iterator v0_4 = this.micVolume;
        if (v0_4 != null) {
            p5.writeInt(1);
            p5.writeFloat(v0_4.floatValue());
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_13 = this.pasterScenes;
        if (v0_13 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_13.size());
            java.util.Iterator v0_14 = v0_13.iterator();
            while (v0_14.hasNext()) {
                ((com.yunke.api.live.model.PasterScene) v0_14.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_15 = this.pasterPlayMode;
        if (v0_15 != null) {
            p5.writeInt(1);
            v0_15.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.date);
        p5.writeInt(this.isLocalTask);
        p5.writeString(this.livePlatform.name());
        p5.writeString(this.liveTitle);
        p5.writeString(this.liveUrl);
        p5.writeString(this.type.name());
        p5.writeInt(this.isPlaySequence);
        java.util.Iterator v0_27 = this.renderFormat;
        if (v0_27 != null) {
            p5.writeInt(1);
            v0_27.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_28 = this.liveVideoLayerConfig;
        if (v0_28 != null) {
            p5.writeInt(1);
            v0_28.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_29 = this.liveActionLayerConfig;
        if (v0_29 != null) {
            p5.writeInt(1);
            v0_29.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_30 = this.liveMixLayerConfig;
        if (v0_30 != null) {
            p5.writeInt(1);
            v0_30.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_32 = this.liveGreenLayerConfig;
        if (v0_32 != null) {
            p5.writeInt(1);
            v0_32.writeToParcel(p5, p6);
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.durationUseType.name());
        p5.writeString(this.audioSourceType.name());
        p5.writeString(this.ratioType.name());
        java.util.Iterator v0_39 = this.pasterLayerConfigs;
        if (v0_39 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_39.size());
            java.util.Iterator v0_2 = v0_39.iterator();
            while (v0_2.hasNext()) {
                ((com.yunke.api.live.model.LayerConfigScene) v0_2.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v4_1 = this.pasterMaterialMap;
        if (v4_1 != null) {
            p5.writeInt(1);
            p5.writeInt(v4_1.size());
            java.util.Iterator v4_3 = v4_1.entrySet().iterator();
            while (v4_3.hasNext()) {
                java.util.Iterator v0_7 = ((java.util.Map$Entry) v4_3.next());
                p5.writeString(((String) v0_7.getKey()));
                java.util.Iterator v0_9 = ((java.util.List) v0_7.getValue());
                p5.writeInt(v0_9.size());
                java.util.Iterator v0_10 = v0_9.iterator();
                while (v0_10.hasNext()) {
                    ((com.yunke.api.live.model.LayerConfigScene) v0_10.next()).writeToParcel(p5, p6);
                }
            }
            return;
        } else {
            p5.writeInt(0);
            return;
        }
    }
}
