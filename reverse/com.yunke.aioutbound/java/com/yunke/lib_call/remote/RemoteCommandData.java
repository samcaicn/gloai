package com.yunke.lib_call.remote;
public final class RemoteCommandData {
    public static final du3 Companion;
    private final String audioCodec;
    private final String audioUrl;
    private final String bizId;
    private final String callbackUrl;
    private final com.yunke.lib_call.remote.CommandType cmd;
    private final org.json.JSONObject config;
    private final String date;
    private final com.yunke.module_api.bean.DoudouConfigBean doudou;
    private final String extraParams;
    private final int frameDurationMs;
    private final com.yunke.module_api.bean.GeneralConfigBean general;
    private final String greeting;
    private final int maxCallSeconds;
    private final int maxRingSeconds;
    private final String opusHeader;
    private final String path;
    private final com.yunke.lib_call.remote.PayloadData payload;
    private final String pcId;
    private final String phone;
    private final String playPolicy;
    private final String prompt;
    private final int sampleRate;
    private final String takeoverMode;
    private final String taskId;
    private final long timestamp;
    private final boolean useCustomPrompt;
    private final int waitAfterPlaySeconds;

    static RemoteCommandData()
    {
        com.yunke.lib_call.remote.RemoteCommandData.Companion = new du3();
        return;
    }

    public RemoteCommandData(com.yunke.lib_call.remote.CommandType p1, String p2, String p3, long p4, String p6, String p7, String p8, String p9, String p10, boolean p11, String p12, String p13, int p14, int p15, String p16, String p17, String p18, String p19, int p20, int p21, String p22, int p23, String p24, com.yunke.lib_call.remote.PayloadData p25, com.yunke.module_api.bean.GeneralConfigBean p26, com.yunke.module_api.bean.DoudouConfigBean p27, org.json.JSONObject p28)
    {
        p1.getClass();
        this.cmd = p1;
        this.phone = p2;
        this.pcId = p3;
        this.timestamp = p4;
        this.date = p6;
        this.path = p7;
        this.takeoverMode = p8;
        this.taskId = p9;
        this.prompt = p10;
        this.useCustomPrompt = p11;
        this.greeting = p12;
        this.audioCodec = p13;
        this.sampleRate = p14;
        this.frameDurationMs = p15;
        this.opusHeader = p16;
        this.audioUrl = p17;
        this.callbackUrl = p18;
        this.bizId = p19;
        this.maxRingSeconds = p20;
        this.maxCallSeconds = p21;
        this.playPolicy = p22;
        this.waitAfterPlaySeconds = p23;
        this.extraParams = p24;
        this.payload = p25;
        this.general = p26;
        this.doudou = p27;
        this.config = p28;
        return;
    }

    public synthetic RemoteCommandData(com.yunke.lib_call.remote.CommandType p29, String p30, String p31, long p32, String p34, String p35, String p36, String p37, String p38, boolean p39, String p40, String p41, int p42, int p43, String p44, String p45, String p46, String p47, int p48, int p49, String p50, int p51, String p52, com.yunke.lib_call.remote.PayloadData p53, com.yunke.module_api.bean.GeneralConfigBean p54, com.yunke.module_api.bean.DoudouConfigBean p55, org.json.JSONObject p56, int p57, kotlin.jvm.internal.DefaultConstructorMarker p58)
    {
        String v1_1;
        if ((p57 & 2) == 0) {
            v1_1 = p30;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p57 & 4) == 0) {
            v3_1 = p31;
        } else {
            v3_1 = 0;
        }
        long v4_0;
        if ((p57 & 8) == 0) {
            v4_0 = p32;
        } else {
            v4_0 = 0;
        }
        String v6_1;
        if ((p57 & 16) == 0) {
            v6_1 = p34;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p57 & 32) == 0) {
            v7_1 = p35;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p57 & 64) == 0) {
            v8_1 = p36;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p57 & 128) == 0) {
            v9_1 = p37;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p57 & 256) == 0) {
            v10_1 = p38;
        } else {
            v10_1 = 0;
        }
        boolean v11_1;
        if ((p57 & 512) == 0) {
            v11_1 = p39;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p57 & 1024) == 0) {
            v12_1 = p40;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p57 & 2048) == 0) {
            v13_1 = p41;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p57 & 4096) == 0) {
            v14_1 = p42;
        } else {
            v14_1 = 16000;
        }
        int v15_1;
        if ((p57 & 8192) == 0) {
            v15_1 = p43;
        } else {
            v15_1 = 20;
        }
        String v2_1;
        if ((p57 & 16384) == 0) {
            v2_1 = p44;
        } else {
            v2_1 = 0;
        }
        String v16_2;
        if ((p57 & 32768) == 0) {
            v16_2 = p45;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p57 & 65536) == 0) {
            v17_2 = p46;
        } else {
            v17_2 = 0;
        }
        String v18_2;
        if ((p57 & 131072) == 0) {
            v18_2 = p47;
        } else {
            v18_2 = 0;
        }
        int v19_2;
        if ((p57 & 262144) == 0) {
            v19_2 = p48;
        } else {
            v19_2 = 45;
        }
        int v20_2;
        if ((p57 & 524288) == 0) {
            v20_2 = p49;
        } else {
            v20_2 = 120;
        }
        String v21_2;
        if ((p57 & 1048576) == 0) {
            v21_2 = p50;
        } else {
            v21_2 = 0;
        }
        int v22_2;
        if ((p57 & 2097152) == 0) {
            v22_2 = p51;
        } else {
            v22_2 = 3;
        }
        String v23_2;
        if ((p57 & 4194304) == 0) {
            v23_2 = p52;
        } else {
            v23_2 = 0;
        }
        com.yunke.lib_call.remote.PayloadData v24_0;
        if ((p57 & 8388608) == 0) {
            v24_0 = p53;
        } else {
            v24_0 = 0;
        }
        com.yunke.module_api.bean.GeneralConfigBean v25_2;
        if ((p57 & 16777216) == 0) {
            v25_2 = p54;
        } else {
            v25_2 = 0;
        }
        com.yunke.module_api.bean.DoudouConfigBean v26_2;
        if ((p57 & 33554432) == 0) {
            v26_2 = p55;
        } else {
            v26_2 = 0;
        }
        if ((p57 & 67108864) == 0) {
            p58 = p56;
        } else {
            p58 = 0;
        }
        this(p29, v1_1, v3_1, v4_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_2, v23_2, v24_0, v25_2, v26_2, p58);
        return;
    }

    public static synthetic com.yunke.lib_call.remote.RemoteCommandData copy$default(com.yunke.lib_call.remote.RemoteCommandData p17, com.yunke.lib_call.remote.CommandType p18, String p19, String p20, long p21, String p23, String p24, String p25, String p26, String p27, boolean p28, String p29, String p30, int p31, int p32, String p33, String p34, String p35, String p36, int p37, int p38, String p39, int p40, String p41, com.yunke.lib_call.remote.PayloadData p42, com.yunke.module_api.bean.GeneralConfigBean p43, com.yunke.module_api.bean.DoudouConfigBean p44, org.json.JSONObject p45, int p46, Object p47)
    {
        String v2_1;
        if ((p46 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.cmd;
        }
        String v3_1;
        if ((p46 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.phone;
        }
        String v4_1;
        if ((p46 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.pcId;
        }
        long v5_1;
        if ((p46 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.timestamp;
        }
        String v7_1;
        if ((p46 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.date;
        }
        String v8_1;
        if ((p46 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.path;
        }
        String v9_1;
        if ((p46 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.takeoverMode;
        }
        String v10_1;
        if ((p46 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.taskId;
        }
        String v11_1;
        if ((p46 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.prompt;
        }
        boolean v12_1;
        if ((p46 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.useCustomPrompt;
        }
        String v13_1;
        if ((p46 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.greeting;
        }
        String v14_1;
        if ((p46 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.audioCodec;
        }
        int v15_1;
        if ((p46 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.sampleRate;
        }
        String v2_3;
        if ((p46 & 8192) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.frameDurationMs;
        }
        String v2_5;
        if ((p46 & 16384) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.opusHeader;
        }
        org.json.JSONObject v1_7;
        if ((p46 & 32768) == 0) {
            v1_7 = p34;
        } else {
            v1_7 = p17.audioUrl;
        }
        org.json.JSONObject v1_8;
        if ((p46 & 65536) == 0) {
            v1_8 = p35;
        } else {
            v1_8 = p17.callbackUrl;
        }
        org.json.JSONObject v1_9;
        if ((p46 & 131072) == 0) {
            v1_9 = p36;
        } else {
            v1_9 = p17.bizId;
        }
        org.json.JSONObject v1_10;
        if ((p46 & 262144) == 0) {
            v1_10 = p37;
        } else {
            v1_10 = p17.maxRingSeconds;
        }
        org.json.JSONObject v1_11;
        if ((p46 & 524288) == 0) {
            v1_11 = p38;
        } else {
            v1_11 = p17.maxCallSeconds;
        }
        org.json.JSONObject v1_12;
        if ((p46 & 1048576) == 0) {
            v1_12 = p39;
        } else {
            v1_12 = p17.playPolicy;
        }
        org.json.JSONObject v1_1;
        if ((p46 & 2097152) == 0) {
            v1_1 = p40;
        } else {
            v1_1 = p17.waitAfterPlaySeconds;
        }
        org.json.JSONObject v1_2;
        if ((p46 & 4194304) == 0) {
            v1_2 = p41;
        } else {
            v1_2 = p17.extraParams;
        }
        org.json.JSONObject v1_3;
        if ((p46 & 8388608) == 0) {
            v1_3 = p42;
        } else {
            v1_3 = p17.payload;
        }
        org.json.JSONObject v1_4;
        if ((p46 & 16777216) == 0) {
            v1_4 = p43;
        } else {
            v1_4 = p17.general;
        }
        org.json.JSONObject v1_5;
        if ((p46 & 33554432) == 0) {
            v1_5 = p44;
        } else {
            v1_5 = p17.doudou;
        }
        org.json.JSONObject v45_1;
        com.yunke.module_api.bean.DoudouConfigBean v46_1;
        if ((p46 & 67108864) == 0) {
            v46_1 = p45;
            v45_1 = v1_5;
        } else {
            v45_1 = v1_5;
            v46_1 = p17.config;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v2_5, v1_7, v1_8, v1_9, v1_10, v1_11, v1_12, v1_1, v1_2, v1_3, v1_4, v45_1, v46_1);
    }

    public final com.yunke.lib_call.remote.CommandType component1()
    {
        return this.cmd;
    }

    public final boolean component10()
    {
        return this.useCustomPrompt;
    }

    public final String component11()
    {
        return this.greeting;
    }

    public final String component12()
    {
        return this.audioCodec;
    }

    public final int component13()
    {
        return this.sampleRate;
    }

    public final int component14()
    {
        return this.frameDurationMs;
    }

    public final String component15()
    {
        return this.opusHeader;
    }

    public final String component16()
    {
        return this.audioUrl;
    }

    public final String component17()
    {
        return this.callbackUrl;
    }

    public final String component18()
    {
        return this.bizId;
    }

    public final int component19()
    {
        return this.maxRingSeconds;
    }

    public final String component2()
    {
        return this.phone;
    }

    public final int component20()
    {
        return this.maxCallSeconds;
    }

    public final String component21()
    {
        return this.playPolicy;
    }

    public final int component22()
    {
        return this.waitAfterPlaySeconds;
    }

    public final String component23()
    {
        return this.extraParams;
    }

    public final com.yunke.lib_call.remote.PayloadData component24()
    {
        return this.payload;
    }

    public final com.yunke.module_api.bean.GeneralConfigBean component25()
    {
        return this.general;
    }

    public final com.yunke.module_api.bean.DoudouConfigBean component26()
    {
        return this.doudou;
    }

    public final org.json.JSONObject component27()
    {
        return this.config;
    }

    public final String component3()
    {
        return this.pcId;
    }

    public final long component4()
    {
        return this.timestamp;
    }

    public final String component5()
    {
        return this.date;
    }

    public final String component6()
    {
        return this.path;
    }

    public final String component7()
    {
        return this.takeoverMode;
    }

    public final String component8()
    {
        return this.taskId;
    }

    public final String component9()
    {
        return this.prompt;
    }

    public final com.yunke.lib_call.remote.RemoteCommandData copy(com.yunke.lib_call.remote.CommandType p30, String p31, String p32, long p33, String p35, String p36, String p37, String p38, String p39, boolean p40, String p41, String p42, int p43, int p44, String p45, String p46, String p47, String p48, int p49, int p50, String p51, int p52, String p53, com.yunke.lib_call.remote.PayloadData p54, com.yunke.module_api.bean.GeneralConfigBean p55, com.yunke.module_api.bean.DoudouConfigBean p56, org.json.JSONObject p57)
    {
        p30.getClass();
        return new com.yunke.lib_call.remote.RemoteCommandData(p30, p31, p32, p33, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.remote.RemoteCommandData)) {
                if (this.cmd == ((com.yunke.lib_call.remote.RemoteCommandData) p8).cmd) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.lib_call.remote.RemoteCommandData) p8).phone)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pcId, ((com.yunke.lib_call.remote.RemoteCommandData) p8).pcId)) {
                            if (this.timestamp == ((com.yunke.lib_call.remote.RemoteCommandData) p8).timestamp) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.lib_call.remote.RemoteCommandData) p8).date)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.path, ((com.yunke.lib_call.remote.RemoteCommandData) p8).path)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.takeoverMode, ((com.yunke.lib_call.remote.RemoteCommandData) p8).takeoverMode)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.lib_call.remote.RemoteCommandData) p8).taskId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.lib_call.remote.RemoteCommandData) p8).prompt)) {
                                                    if (this.useCustomPrompt == ((com.yunke.lib_call.remote.RemoteCommandData) p8).useCustomPrompt) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.greeting, ((com.yunke.lib_call.remote.RemoteCommandData) p8).greeting)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioCodec, ((com.yunke.lib_call.remote.RemoteCommandData) p8).audioCodec)) {
                                                                if (this.sampleRate == ((com.yunke.lib_call.remote.RemoteCommandData) p8).sampleRate) {
                                                                    if (this.frameDurationMs == ((com.yunke.lib_call.remote.RemoteCommandData) p8).frameDurationMs) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.opusHeader, ((com.yunke.lib_call.remote.RemoteCommandData) p8).opusHeader)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioUrl, ((com.yunke.lib_call.remote.RemoteCommandData) p8).audioUrl)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callbackUrl, ((com.yunke.lib_call.remote.RemoteCommandData) p8).callbackUrl)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bizId, ((com.yunke.lib_call.remote.RemoteCommandData) p8).bizId)) {
                                                                                        if (this.maxRingSeconds == ((com.yunke.lib_call.remote.RemoteCommandData) p8).maxRingSeconds) {
                                                                                            if (this.maxCallSeconds == ((com.yunke.lib_call.remote.RemoteCommandData) p8).maxCallSeconds) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.playPolicy, ((com.yunke.lib_call.remote.RemoteCommandData) p8).playPolicy)) {
                                                                                                    if (this.waitAfterPlaySeconds == ((com.yunke.lib_call.remote.RemoteCommandData) p8).waitAfterPlaySeconds) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.extraParams, ((com.yunke.lib_call.remote.RemoteCommandData) p8).extraParams)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.payload, ((com.yunke.lib_call.remote.RemoteCommandData) p8).payload)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.general, ((com.yunke.lib_call.remote.RemoteCommandData) p8).general)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.doudou, ((com.yunke.lib_call.remote.RemoteCommandData) p8).doudou)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.config, ((com.yunke.lib_call.remote.RemoteCommandData) p8).config)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAudioCodec()
    {
        return this.audioCodec;
    }

    public final String getAudioUrl()
    {
        return this.audioUrl;
    }

    public final String getBizId()
    {
        return this.bizId;
    }

    public final String getCallbackUrl()
    {
        return this.callbackUrl;
    }

    public final com.yunke.lib_call.remote.CommandType getCmd()
    {
        return this.cmd;
    }

    public final org.json.JSONObject getConfig()
    {
        return this.config;
    }

    public final String getDate()
    {
        return this.date;
    }

    public final com.yunke.module_api.bean.DoudouConfigBean getDoudou()
    {
        return this.doudou;
    }

    public final String getExtraParams()
    {
        return this.extraParams;
    }

    public final int getFrameDurationMs()
    {
        return this.frameDurationMs;
    }

    public final com.yunke.module_api.bean.GeneralConfigBean getGeneral()
    {
        return this.general;
    }

    public final String getGreeting()
    {
        return this.greeting;
    }

    public final int getMaxCallSeconds()
    {
        return this.maxCallSeconds;
    }

    public final int getMaxRingSeconds()
    {
        return this.maxRingSeconds;
    }

    public final String getOpusHeader()
    {
        return this.opusHeader;
    }

    public final String getPath()
    {
        return this.path;
    }

    public final com.yunke.lib_call.remote.PayloadData getPayload()
    {
        return this.payload;
    }

    public final String getPcId()
    {
        return this.pcId;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getPlayPolicy()
    {
        return this.playPolicy;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }

    public final int getSampleRate()
    {
        return this.sampleRate;
    }

    public final String getTakeoverMode()
    {
        return this.takeoverMode;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final long getTimestamp()
    {
        return this.timestamp;
    }

    public final boolean getUseCustomPrompt()
    {
        return this.useCustomPrompt;
    }

    public final int getWaitAfterPlaySeconds()
    {
        return this.waitAfterPlaySeconds;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_29 = (this.cmd.hashCode() * 31);
        int v2_26 = this.phone;
        int v3 = 0;
        if (v2_26 != 0) {
            v2_0 = v2_26.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_17;
        int v0_8 = ((v0_29 + v2_0) * 31);
        int v2_10 = this.pcId;
        if (v2_10 != 0) {
            v2_17 = v2_10.hashCode();
        } else {
            v2_17 = 0;
        }
        int v2_19;
        int v0_24 = ee.b(((v0_8 + v2_17) * 31), 31, this.timestamp);
        int v2_18 = this.date;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_26 = ((v0_24 + v2_19) * 31);
        int v2_20 = this.path;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v2_23;
        int v0_28 = ((v0_26 + v2_21) * 31);
        int v2_22 = this.takeoverMode;
        if (v2_22 != 0) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v0_31 = ((v0_28 + v2_23) * 31);
        int v2_24 = this.taskId;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_28;
        int v0_33 = ((v0_31 + v2_25) * 31);
        int v2_27 = this.prompt;
        if (v2_27 != 0) {
            v2_28 = v2_27.hashCode();
        } else {
            v2_28 = 0;
        }
        int v2_31;
        int v0_36 = qq0.c(((v0_33 + v2_28) * 31), 31, this.useCustomPrompt);
        int v2_30 = this.greeting;
        if (v2_30 != 0) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        int v2_33;
        int v0_38 = ((v0_36 + v2_31) * 31);
        int v2_32 = this.audioCodec;
        if (v2_32 != 0) {
            v2_33 = v2_32.hashCode();
        } else {
            v2_33 = 0;
        }
        int v2_37;
        int v0_42 = s12.c(this.frameDurationMs, s12.c(this.sampleRate, ((v0_38 + v2_33) * 31), 31), 31);
        int v2_36 = this.opusHeader;
        if (v2_36 != 0) {
            v2_37 = v2_36.hashCode();
        } else {
            v2_37 = 0;
        }
        int v2_39;
        int v0_44 = ((v0_42 + v2_37) * 31);
        int v2_38 = this.audioUrl;
        if (v2_38 != 0) {
            v2_39 = v2_38.hashCode();
        } else {
            v2_39 = 0;
        }
        int v2_41;
        int v0_46 = ((v0_44 + v2_39) * 31);
        int v2_40 = this.callbackUrl;
        if (v2_40 != 0) {
            v2_41 = v2_40.hashCode();
        } else {
            v2_41 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_46 + v2_41) * 31);
        int v2_1 = this.bizId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_6;
        int v0_7 = s12.c(this.maxCallSeconds, s12.c(this.maxRingSeconds, ((v0_2 + v2_2) * 31), 31), 31);
        int v2_5 = this.playPolicy;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_9;
        int v0_11 = s12.c(this.waitAfterPlaySeconds, ((v0_7 + v2_6) * 31), 31);
        int v2_8 = this.extraParams;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_9) * 31);
        int v2_11 = this.payload;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.general;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_17 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.doudou;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v0_19 = ((v0_17 + v2_16) * 31);
        org.json.JSONObject v6_1 = this.config;
        if (v6_1 != null) {
            v3 = v6_1.hashCode();
        }
        return (v0_19 + v3);
    }

    public final boolean isCustomPromptEnabled()
    {
        int v1_3;
        int v1_1 = this.prompt;
        if ((v1_1 != 0) && (!kotlin.text.StringsKt.isBlank(v1_1))) {
            v1_3 = 0;
        } else {
            v1_3 = 1;
        }
        return (v1_3 ^ 1);
    }

    public final boolean isOpusCodec()
    {
        boolean v1_2;
        boolean v1_1 = this.audioCodec;
        if (!v1_1) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.toLowerCase(java.util.Locale.ROOT);
            v1_2.getClass();
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(v1_2, "opus");
    }

    public final boolean isTempTakeover()
    {
        boolean v1_2;
        boolean v1_1 = this.takeoverMode;
        if (!v1_1) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.toLowerCase(java.util.Locale.ROOT);
            v1_2.getClass();
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(v1_2, "temp");
    }

    public String toString()
    {
        String v1_0 = this.cmd;
        String v2_0 = this.phone;
        String v3_0 = this.pcId;
        String v4_0 = this.timestamp;
        String v6 = this.date;
        String v7 = this.path;
        String v8 = this.takeoverMode;
        String v9 = this.taskId;
        String v10 = this.prompt;
        boolean v11 = this.useCustomPrompt;
        String v12 = this.greeting;
        String v13 = this.audioCodec;
        int v14 = this.sampleRate;
        int v16 = this.frameDurationMs;
        String v17 = this.opusHeader;
        String v18 = this.audioUrl;
        String v19 = this.callbackUrl;
        String v20 = this.bizId;
        int v21 = this.maxRingSeconds;
        int v22 = this.maxCallSeconds;
        String v23 = this.playPolicy;
        int v24 = this.waitAfterPlaySeconds;
        String v25 = this.extraParams;
        com.yunke.lib_call.remote.PayloadData v26 = this.payload;
        com.yunke.module_api.bean.GeneralConfigBean v27 = this.general;
        org.json.JSONObject v29_1 = this.config;
        com.yunke.module_api.bean.DoudouConfigBean v28 = this.doudou;
        String v0_4 = new StringBuilder("RemoteCommandData(cmd=");
        v0_4.append(v1_0);
        v0_4.append(", phone=");
        v0_4.append(v2_0);
        v0_4.append(", pcId=");
        v0_4.append(v3_0);
        v0_4.append(", timestamp=");
        v0_4.append(v4_0);
        qq0.x(v0_4, ", date=", v6, ", path=", v7);
        qq0.x(v0_4, ", takeoverMode=", v8, ", taskId=", v9);
        v0_4.append(", prompt=");
        v0_4.append(v10);
        v0_4.append(", useCustomPrompt=");
        v0_4.append(v11);
        qq0.x(v0_4, ", greeting=", v12, ", audioCodec=", v13);
        v0_4.append(", sampleRate=");
        v0_4.append(v14);
        v0_4.append(", frameDurationMs=");
        v0_4.append(v16);
        qq0.x(v0_4, ", opusHeader=", v17, ", audioUrl=", v18);
        qq0.x(v0_4, ", callbackUrl=", v19, ", bizId=", v20);
        v0_4.append(", maxRingSeconds=");
        v0_4.append(v21);
        v0_4.append(", maxCallSeconds=");
        v0_4.append(v22);
        v0_4.append(", playPolicy=");
        v0_4.append(v23);
        v0_4.append(", waitAfterPlaySeconds=");
        v0_4.append(v24);
        v0_4.append(", extraParams=");
        v0_4.append(v25);
        v0_4.append(", payload=");
        v0_4.append(v26);
        v0_4.append(", general=");
        v0_4.append(v27);
        v0_4.append(", doudou=");
        v0_4.append(v28);
        v0_4.append(", config=");
        v0_4.append(v29_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
