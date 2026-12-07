package com.yunke.module_api.bean;
public final class CallConfigBean implements java.io.Serializable {
    public static final com.yunke.module_api.bean.CallConfigBean$Companion Companion;
    private String aiMatchModel;
    private boolean aiMatchScriptEnabled;
    private boolean aiTransferHumanEnabled;
    private String aiTransferHumanKeywords;
    private String aiTransferHumanScript;
    private int aiVoiceSensitivityMs;
    private int askWaitingTime;
    private String asrLanguage;
    private boolean autoHangupAfterOpening;
    private int autoHangupWaitSeconds;
    private boolean careModeEnabled;
    private String doubaoDialect;
    private boolean doubaoOpusEnabled;
    private boolean duplexLocalGreetingEnabled;
    private boolean dynamicOpeningEnabled;
    private int dynamicOpeningHangUpDelaySec;
    private String dynamicOpeningText;
    private boolean friendlyListen;
    private java.util.List hotwords;
    private boolean isOpenCallHistoryMemory;
    private boolean isVolcWebSearchEnabled;
    private String language;
    private int leadingFillMs;
    private boolean listenOptimizeRecord;
    private boolean listenResponseEnabled;
    private boolean noResponseAutoHangup;
    private int noResponseTimeoutSeconds;
    private boolean noResponseTransferHuman;
    private boolean openingDelayInterruptEnabled;
    private long openingDelayInterruptMs;
    private boolean proactiveInquiryEnabled;
    private int silenceDetectMs;
    private String tantanLlmProfile;
    private boolean transferHumanAfterDefaultReply;
    private boolean transferHumanAfterOpening;
    private float voiceSensitivity;
    private String xiaoouAsrLanguage;

    static CallConfigBean()
    {
        com.yunke.module_api.bean.CallConfigBean.Companion = new com.yunke.module_api.bean.CallConfigBean$Companion(0);
        return;
    }

    public CallConfigBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 31, 0);
        return;
    }

    public CallConfigBean(int p5, boolean p6, boolean p7, int p8, int p9, long p10, boolean p12, boolean p13, String p14, boolean p15, boolean p16, boolean p17, String p18, int p19, boolean p20, boolean p21, boolean p22, int p23, boolean p24, int p25, boolean p26, int p27, float p28, String p29, boolean p30, String p31, String p32, boolean p33, boolean p34, boolean p35, boolean p36, boolean p37, String p38, String p39, String p40, String p41, java.util.List p42)
    {
        s12.A(p14, p18, p31, p32, p38);
        p39.getClass();
        p40.getClass();
        p41.getClass();
        p42.getClass();
        this.autoHangupWaitSeconds = p5;
        this.listenOptimizeRecord = p6;
        this.friendlyListen = p7;
        this.leadingFillMs = p8;
        this.silenceDetectMs = p9;
        this.openingDelayInterruptMs = p10;
        this.openingDelayInterruptEnabled = p12;
        this.aiMatchScriptEnabled = p13;
        this.aiMatchModel = p14;
        this.autoHangupAfterOpening = p15;
        this.transferHumanAfterOpening = p16;
        this.dynamicOpeningEnabled = p17;
        this.dynamicOpeningText = p18;
        this.dynamicOpeningHangUpDelaySec = p19;
        this.transferHumanAfterDefaultReply = p20;
        this.noResponseAutoHangup = p21;
        this.noResponseTransferHuman = p22;
        this.noResponseTimeoutSeconds = p23;
        this.proactiveInquiryEnabled = p24;
        this.askWaitingTime = p25;
        this.careModeEnabled = p26;
        this.aiVoiceSensitivityMs = p27;
        this.voiceSensitivity = p28;
        this.asrLanguage = p29;
        this.aiTransferHumanEnabled = p30;
        this.aiTransferHumanScript = p31;
        this.aiTransferHumanKeywords = p32;
        this.isVolcWebSearchEnabled = p33;
        this.isOpenCallHistoryMemory = p34;
        this.listenResponseEnabled = p35;
        this.duplexLocalGreetingEnabled = p36;
        this.doubaoOpusEnabled = p37;
        this.doubaoDialect = p38;
        this.xiaoouAsrLanguage = p39;
        this.tantanLlmProfile = p40;
        this.language = p41;
        this.hotwords = p42;
        return;
    }

    public synthetic CallConfigBean(int p39, boolean p40, boolean p41, int p42, int p43, long p44, boolean p46, boolean p47, String p48, boolean p49, boolean p50, boolean p51, String p52, int p53, boolean p54, boolean p55, boolean p56, int p57, boolean p58, int p59, boolean p60, int p61, float p62, String p63, boolean p64, String p65, String p66, boolean p67, boolean p68, boolean p69, boolean p70, boolean p71, String p72, String p73, String p74, String p75, java.util.List p76, int p77, int p78, kotlin.jvm.internal.DefaultConstructorMarker p79)
    {
        boolean v1_1;
        if ((p77 & 1) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = 12;
        }
        boolean v3_1;
        if ((p77 & 2) == 0) {
            v3_1 = p40;
        } else {
            v3_1 = 1;
        }
        boolean v5_0;
        if ((p77 & 4) == 0) {
            v5_0 = p41;
        } else {
            v5_0 = 1;
        }
        int v6_1;
        if ((p77 & 8) == 0) {
            v6_1 = p42;
        } else {
            v6_1 = 300;
        }
        int v7_1;
        if ((p77 & 16) == 0) {
            v7_1 = p43;
        } else {
            v7_1 = 500;
        }
        long v8_1;
        if ((p77 & 32) == 0) {
            v8_1 = p44;
        } else {
            v8_1 = 0;
        }
        boolean v10_1;
        if ((p77 & 64) == 0) {
            v10_1 = p46;
        } else {
            v10_1 = 0;
        }
        boolean v12_1;
        if ((p77 & 128) == 0) {
            v12_1 = p47;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p77 & 256) == 0) {
            v13_1 = p48;
        } else {
            v13_1 = "glm-4.5-air";
        }
        boolean v14_1;
        if ((p77 & 512) == 0) {
            v14_1 = p49;
        } else {
            v14_1 = 0;
        }
        boolean v15_1;
        if ((p77 & 1024) == 0) {
            v15_1 = p50;
        } else {
            v15_1 = 0;
        }
        boolean v2_1;
        if ((p77 & 2048) == 0) {
            v2_1 = p51;
        } else {
            v2_1 = 0;
        }
        String v4_1;
        String v16 = "";
        if ((p77 & 4096) == 0) {
            v4_1 = p52;
        } else {
            v4_1 = "";
        }
        int v11_1;
        if ((p77 & 8192) == 0) {
            v11_1 = p53;
        } else {
            v11_1 = 2;
        }
        boolean v1_3;
        int v17 = v1_1;
        if ((p77 & 16384) == 0) {
            v1_3 = p54;
        } else {
            v1_3 = 0;
        }
        boolean v18_2;
        if ((p77 & 32768) == 0) {
            v18_2 = p55;
        } else {
            v18_2 = 0;
        }
        boolean v19_2;
        if ((p77 & 65536) == 0) {
            v19_2 = p56;
        } else {
            v19_2 = 0;
        }
        int v20_2;
        if ((p77 & 131072) == 0) {
            v20_2 = p57;
        } else {
            v20_2 = 12;
        }
        boolean v21_2;
        if ((p77 & 262144) == 0) {
            v21_2 = p58;
        } else {
            v21_2 = 0;
        }
        int v22_2;
        if ((p77 & 524288) == 0) {
            v22_2 = p59;
        } else {
            v22_2 = 3;
        }
        boolean v23_2;
        if ((p77 & 1048576) == 0) {
            v23_2 = p60;
        } else {
            v23_2 = 0;
        }
        int v24_2;
        if ((p77 & 2097152) == 0) {
            v24_2 = p61;
        } else {
            v24_2 = 1000;
        }
        float v25_0;
        if ((p77 & 4194304) == 0) {
            v25_0 = p62;
        } else {
            v25_0 = 1058642330;
        }
        String v26_2;
        if ((p77 & 8388608) == 0) {
            v26_2 = p63;
        } else {
            v26_2 = 0;
        }
        boolean v27_2;
        if ((p77 & 16777216) == 0) {
            v27_2 = p64;
        } else {
            v27_2 = 0;
        }
        String v28_2;
        if ((p77 & 33554432) == 0) {
            v28_2 = p65;
        } else {
            v28_2 = "为您转接专属客服";
        }
        String v29_2;
        if ((p77 & 67108864) == 0) {
            v29_2 = p66;
        } else {
            v29_2 = "";
        }
        boolean v30_2;
        if ((p77 & 134217728) == 0) {
            v30_2 = p67;
        } else {
            v30_2 = 0;
        }
        boolean v31_2;
        if ((p77 & 268435456) == 0) {
            v31_2 = p68;
        } else {
            v31_2 = 0;
        }
        boolean v32_2;
        if ((p77 & 536870912) == 0) {
            v32_2 = p69;
        } else {
            v32_2 = 0;
        }
        boolean v33_2;
        if ((p77 & 1073741824) == 0) {
            v33_2 = p70;
        } else {
            v33_2 = 1;
        }
        boolean v0_2;
        if ((p77 & -2147483648) == 0) {
            v0_2 = p71;
        } else {
            v0_2 = 1;
        }
        if ((p78 & 1) == 0) {
            v16 = p72;
        }
        String v34_3;
        if ((p78 & 2) == 0) {
            v34_3 = p73;
        } else {
            v34_3 = "auto";
        }
        String v35_1;
        if ((p78 & 4) == 0) {
            v35_1 = p74;
        } else {
            v35_1 = "flash";
        }
        String v36_1;
        if ((p78 & 8) == 0) {
            v36_1 = p75;
        } else {
            v36_1 = com.yunke.module_api.bean.CallConfigBean.Companion.defaultLanguage();
        }
        java.util.List v77_1;
        if ((p78 & 16) == 0) {
            v77_1 = p76;
        } else {
            v77_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(v17, v3_1, v5_0, v6_1, v7_1, v8_1, v10_1, v12_1, v13_1, v14_1, v15_1, v2_1, v4_1, v11_1, v1_3, v18_2, v19_2, v20_2, v21_2, v22_2, v23_2, v24_2, v25_0, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v0_2, v16, v34_3, v35_1, v36_1, v77_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallConfigBean copy$default(com.yunke.module_api.bean.CallConfigBean p17, int p18, boolean p19, boolean p20, int p21, int p22, long p23, boolean p25, boolean p26, String p27, boolean p28, boolean p29, boolean p30, String p31, int p32, boolean p33, boolean p34, boolean p35, int p36, boolean p37, int p38, boolean p39, int p40, float p41, String p42, boolean p43, String p44, String p45, boolean p46, boolean p47, boolean p48, boolean p49, boolean p50, String p51, String p52, String p53, String p54, java.util.List p55, int p56, int p57, Object p58)
    {
        boolean v2_1;
        if ((p56 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.autoHangupWaitSeconds;
        }
        boolean v3_1;
        if ((p56 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.listenOptimizeRecord;
        }
        boolean v4_1;
        if ((p56 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.friendlyListen;
        }
        int v5_1;
        if ((p56 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.leadingFillMs;
        }
        int v6_1;
        if ((p56 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.silenceDetectMs;
        }
        long v7_1;
        if ((p56 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.openingDelayInterruptMs;
        }
        boolean v9_1;
        if ((p56 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.openingDelayInterruptEnabled;
        }
        boolean v10_1;
        if ((p56 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.aiMatchScriptEnabled;
        }
        String v11_1;
        if ((p56 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.aiMatchModel;
        }
        boolean v12_1;
        if ((p56 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.autoHangupAfterOpening;
        }
        boolean v13_1;
        if ((p56 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.transferHumanAfterOpening;
        }
        boolean v14_1;
        if ((p56 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.dynamicOpeningEnabled;
        }
        String v15_1;
        if ((p56 & 4096) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.dynamicOpeningText;
        }
        boolean v2_3;
        if ((p56 & 8192) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.dynamicOpeningHangUpDelaySec;
        }
        boolean v2_5;
        int v19_2 = v2_3;
        if ((p56 & 16384) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.transferHumanAfterDefaultReply;
        }
        java.util.List v1_17;
        if ((p56 & 32768) == 0) {
            v1_17 = p34;
        } else {
            v1_17 = p17.noResponseAutoHangup;
        }
        java.util.List v1_18;
        boolean v20_2 = v1_17;
        if ((p56 & 65536) == 0) {
            v1_18 = p35;
        } else {
            v1_18 = p17.noResponseTransferHuman;
        }
        java.util.List v1_19;
        boolean v21_2 = v1_18;
        if ((p56 & 131072) == 0) {
            v1_19 = p36;
        } else {
            v1_19 = p17.noResponseTimeoutSeconds;
        }
        java.util.List v1_20;
        int v22_2 = v1_19;
        if ((p56 & 262144) == 0) {
            v1_20 = p37;
        } else {
            v1_20 = p17.proactiveInquiryEnabled;
        }
        java.util.List v1_21;
        int v23_2 = v1_20;
        if ((p56 & 524288) == 0) {
            v1_21 = p38;
        } else {
            v1_21 = p17.askWaitingTime;
        }
        java.util.List v1_22;
        long v24_1 = v1_21;
        if ((p56 & 1048576) == 0) {
            v1_22 = p39;
        } else {
            v1_22 = p17.careModeEnabled;
        }
        java.util.List v1_1;
        boolean v25_1 = v1_22;
        if ((p56 & 2097152) == 0) {
            v1_1 = p40;
        } else {
            v1_1 = p17.aiVoiceSensitivityMs;
        }
        java.util.List v1_2;
        boolean v26_1 = v1_1;
        if ((p56 & 4194304) == 0) {
            v1_2 = p41;
        } else {
            v1_2 = p17.voiceSensitivity;
        }
        java.util.List v1_3;
        boolean v27_1 = v1_2;
        if ((p56 & 8388608) == 0) {
            v1_3 = p42;
        } else {
            v1_3 = p17.asrLanguage;
        }
        java.util.List v1_4;
        String v28_1 = v1_3;
        if ((p56 & 16777216) == 0) {
            v1_4 = p43;
        } else {
            v1_4 = p17.aiTransferHumanEnabled;
        }
        java.util.List v1_5;
        boolean v29_1 = v1_4;
        if ((p56 & 33554432) == 0) {
            v1_5 = p44;
        } else {
            v1_5 = p17.aiTransferHumanScript;
        }
        java.util.List v1_6;
        boolean v30_1 = v1_5;
        if ((p56 & 67108864) == 0) {
            v1_6 = p45;
        } else {
            v1_6 = p17.aiTransferHumanKeywords;
        }
        java.util.List v1_7;
        boolean v31_1 = v1_6;
        if ((p56 & 134217728) == 0) {
            v1_7 = p46;
        } else {
            v1_7 = p17.isVolcWebSearchEnabled;
        }
        java.util.List v1_8;
        String v32_1 = v1_7;
        if ((p56 & 268435456) == 0) {
            v1_8 = p47;
        } else {
            v1_8 = p17.isOpenCallHistoryMemory;
        }
        java.util.List v1_9;
        int v33_1 = v1_8;
        if ((p56 & 536870912) == 0) {
            v1_9 = p48;
        } else {
            v1_9 = p17.listenResponseEnabled;
        }
        java.util.List v1_10;
        boolean v34_1 = v1_9;
        if ((p56 & 1073741824) == 0) {
            v1_10 = p49;
        } else {
            v1_10 = p17.duplexLocalGreetingEnabled;
        }
        java.util.List v1_11;
        boolean v35_1 = v1_10;
        if ((p56 & -2147483648) == 0) {
            v1_11 = p50;
        } else {
            v1_11 = p17.doubaoOpusEnabled;
        }
        java.util.List v1_12;
        boolean v36_1 = v1_11;
        if ((p57 & 1) == 0) {
            v1_12 = p51;
        } else {
            v1_12 = p17.doubaoDialect;
        }
        java.util.List v1_13;
        int v37_1 = v1_12;
        if ((p57 & 2) == 0) {
            v1_13 = p52;
        } else {
            v1_13 = p17.xiaoouAsrLanguage;
        }
        java.util.List v1_14;
        boolean v38_1 = v1_13;
        if ((p57 & 4) == 0) {
            v1_14 = p53;
        } else {
            v1_14 = p17.tantanLlmProfile;
        }
        java.util.List v1_15;
        int v39_1 = v1_14;
        if ((p57 & 8) == 0) {
            v1_15 = p54;
        } else {
            v1_15 = p17.language;
        }
        boolean v42_1;
        boolean v44_1;
        String v28_2;
        boolean v36_2;
        boolean v46_1;
        boolean v50_1;
        boolean v26_2;
        boolean v31_2;
        boolean v27_2;
        boolean v51_1;
        int v52_1;
        String v47_1;
        boolean v40_1;
        boolean v53_1;
        boolean v34_2;
        int v54_1;
        boolean v41_1;
        java.util.List v55_1;
        int v33_2;
        String v56_1;
        boolean v38_2;
        boolean v35_2;
        boolean v45_1;
        int v48_1;
        int v37_2;
        String v43_1;
        int v39_2;
        String v32_2;
        boolean v49_1;
        boolean v29_2;
        boolean v30_2;
        if ((p57 & 16) == 0) {
            v56_1 = p55;
            v55_1 = v1_15;
            v40_1 = v25_1;
            v41_1 = v26_1;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v33_1;
            v49_1 = v34_1;
            v50_1 = v35_1;
            v51_1 = v36_1;
            v52_1 = v37_1;
            v53_1 = v38_1;
            v54_1 = v39_1;
            v34_2 = v2_5;
            v26_2 = v9_1;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v33_2 = v19_2;
            v35_2 = v20_2;
            v36_2 = v21_2;
            v37_2 = v22_2;
            v38_2 = v23_2;
            v39_2 = v24_1;
        } else {
            v55_1 = v1_15;
            v56_1 = p17.hotwords;
            v41_1 = v26_1;
            v42_1 = v27_1;
            v43_1 = v28_1;
            v44_1 = v29_1;
            v45_1 = v30_1;
            v46_1 = v31_1;
            v47_1 = v32_1;
            v48_1 = v33_1;
            v49_1 = v34_1;
            v50_1 = v35_1;
            v51_1 = v36_1;
            v52_1 = v37_1;
            v53_1 = v38_1;
            v54_1 = v39_1;
            v34_2 = v2_5;
            v26_2 = v9_1;
            v27_2 = v10_1;
            v28_2 = v11_1;
            v29_2 = v12_1;
            v30_2 = v13_1;
            v31_2 = v14_1;
            v32_2 = v15_1;
            v33_2 = v19_2;
            v35_2 = v20_2;
            v36_2 = v21_2;
            v37_2 = v22_2;
            v38_2 = v23_2;
            v39_2 = v24_1;
            v40_1 = v25_1;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v34_2, v35_2, v36_2, v37_2, v38_2, v39_2, v40_1, v41_1, v42_1, v43_1, v44_1, v45_1, v46_1, v47_1, v48_1, v49_1, v50_1, v51_1, v52_1, v53_1, v54_1, v55_1, v56_1);
    }

    public final int component1()
    {
        return this.autoHangupWaitSeconds;
    }

    public final boolean component10()
    {
        return this.autoHangupAfterOpening;
    }

    public final boolean component11()
    {
        return this.transferHumanAfterOpening;
    }

    public final boolean component12()
    {
        return this.dynamicOpeningEnabled;
    }

    public final String component13()
    {
        return this.dynamicOpeningText;
    }

    public final int component14()
    {
        return this.dynamicOpeningHangUpDelaySec;
    }

    public final boolean component15()
    {
        return this.transferHumanAfterDefaultReply;
    }

    public final boolean component16()
    {
        return this.noResponseAutoHangup;
    }

    public final boolean component17()
    {
        return this.noResponseTransferHuman;
    }

    public final int component18()
    {
        return this.noResponseTimeoutSeconds;
    }

    public final boolean component19()
    {
        return this.proactiveInquiryEnabled;
    }

    public final boolean component2()
    {
        return this.listenOptimizeRecord;
    }

    public final int component20()
    {
        return this.askWaitingTime;
    }

    public final boolean component21()
    {
        return this.careModeEnabled;
    }

    public final int component22()
    {
        return this.aiVoiceSensitivityMs;
    }

    public final float component23()
    {
        return this.voiceSensitivity;
    }

    public final String component24()
    {
        return this.asrLanguage;
    }

    public final boolean component25()
    {
        return this.aiTransferHumanEnabled;
    }

    public final String component26()
    {
        return this.aiTransferHumanScript;
    }

    public final String component27()
    {
        return this.aiTransferHumanKeywords;
    }

    public final boolean component28()
    {
        return this.isVolcWebSearchEnabled;
    }

    public final boolean component29()
    {
        return this.isOpenCallHistoryMemory;
    }

    public final boolean component3()
    {
        return this.friendlyListen;
    }

    public final boolean component30()
    {
        return this.listenResponseEnabled;
    }

    public final boolean component31()
    {
        return this.duplexLocalGreetingEnabled;
    }

    public final boolean component32()
    {
        return this.doubaoOpusEnabled;
    }

    public final String component33()
    {
        return this.doubaoDialect;
    }

    public final String component34()
    {
        return this.xiaoouAsrLanguage;
    }

    public final String component35()
    {
        return this.tantanLlmProfile;
    }

    public final String component36()
    {
        return this.language;
    }

    public final java.util.List component37()
    {
        return this.hotwords;
    }

    public final int component4()
    {
        return this.leadingFillMs;
    }

    public final int component5()
    {
        return this.silenceDetectMs;
    }

    public final long component6()
    {
        return this.openingDelayInterruptMs;
    }

    public final boolean component7()
    {
        return this.openingDelayInterruptEnabled;
    }

    public final boolean component8()
    {
        return this.aiMatchScriptEnabled;
    }

    public final String component9()
    {
        return this.aiMatchModel;
    }

    public final com.yunke.module_api.bean.CallConfigBean copy(int p40, boolean p41, boolean p42, int p43, int p44, long p45, boolean p47, boolean p48, String p49, boolean p50, boolean p51, boolean p52, String p53, int p54, boolean p55, boolean p56, boolean p57, int p58, boolean p59, int p60, boolean p61, int p62, float p63, String p64, boolean p65, String p66, String p67, boolean p68, boolean p69, boolean p70, boolean p71, boolean p72, String p73, String p74, String p75, String p76, java.util.List p77)
    {
        s12.A(p49, p53, p66, p67, p73);
        p74.getClass();
        p75.getClass();
        p76.getClass();
        p77.getClass();
        return new com.yunke.module_api.bean.CallConfigBean(p40, p41, p42, p43, p44, p45, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61, p62, p63, p64, p65, p66, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.CallConfigBean)) {
                if (this.autoHangupWaitSeconds == ((com.yunke.module_api.bean.CallConfigBean) p8).autoHangupWaitSeconds) {
                    if (this.listenOptimizeRecord == ((com.yunke.module_api.bean.CallConfigBean) p8).listenOptimizeRecord) {
                        if (this.friendlyListen == ((com.yunke.module_api.bean.CallConfigBean) p8).friendlyListen) {
                            if (this.leadingFillMs == ((com.yunke.module_api.bean.CallConfigBean) p8).leadingFillMs) {
                                if (this.silenceDetectMs == ((com.yunke.module_api.bean.CallConfigBean) p8).silenceDetectMs) {
                                    if (this.openingDelayInterruptMs == ((com.yunke.module_api.bean.CallConfigBean) p8).openingDelayInterruptMs) {
                                        if (this.openingDelayInterruptEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).openingDelayInterruptEnabled) {
                                            if (this.aiMatchScriptEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).aiMatchScriptEnabled) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiMatchModel, ((com.yunke.module_api.bean.CallConfigBean) p8).aiMatchModel)) {
                                                    if (this.autoHangupAfterOpening == ((com.yunke.module_api.bean.CallConfigBean) p8).autoHangupAfterOpening) {
                                                        if (this.transferHumanAfterOpening == ((com.yunke.module_api.bean.CallConfigBean) p8).transferHumanAfterOpening) {
                                                            if (this.dynamicOpeningEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).dynamicOpeningEnabled) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.dynamicOpeningText, ((com.yunke.module_api.bean.CallConfigBean) p8).dynamicOpeningText)) {
                                                                    if (this.dynamicOpeningHangUpDelaySec == ((com.yunke.module_api.bean.CallConfigBean) p8).dynamicOpeningHangUpDelaySec) {
                                                                        if (this.transferHumanAfterDefaultReply == ((com.yunke.module_api.bean.CallConfigBean) p8).transferHumanAfterDefaultReply) {
                                                                            if (this.noResponseAutoHangup == ((com.yunke.module_api.bean.CallConfigBean) p8).noResponseAutoHangup) {
                                                                                if (this.noResponseTransferHuman == ((com.yunke.module_api.bean.CallConfigBean) p8).noResponseTransferHuman) {
                                                                                    if (this.noResponseTimeoutSeconds == ((com.yunke.module_api.bean.CallConfigBean) p8).noResponseTimeoutSeconds) {
                                                                                        if (this.proactiveInquiryEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).proactiveInquiryEnabled) {
                                                                                            if (this.askWaitingTime == ((com.yunke.module_api.bean.CallConfigBean) p8).askWaitingTime) {
                                                                                                if (this.careModeEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).careModeEnabled) {
                                                                                                    if (this.aiVoiceSensitivityMs == ((com.yunke.module_api.bean.CallConfigBean) p8).aiVoiceSensitivityMs) {
                                                                                                        if (Float.compare(this.voiceSensitivity, ((com.yunke.module_api.bean.CallConfigBean) p8).voiceSensitivity) == 0) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.asrLanguage, ((com.yunke.module_api.bean.CallConfigBean) p8).asrLanguage)) {
                                                                                                                if (this.aiTransferHumanEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).aiTransferHumanEnabled) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiTransferHumanScript, ((com.yunke.module_api.bean.CallConfigBean) p8).aiTransferHumanScript)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiTransferHumanKeywords, ((com.yunke.module_api.bean.CallConfigBean) p8).aiTransferHumanKeywords)) {
                                                                                                                            if (this.isVolcWebSearchEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).isVolcWebSearchEnabled) {
                                                                                                                                if (this.isOpenCallHistoryMemory == ((com.yunke.module_api.bean.CallConfigBean) p8).isOpenCallHistoryMemory) {
                                                                                                                                    if (this.listenResponseEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).listenResponseEnabled) {
                                                                                                                                        if (this.duplexLocalGreetingEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).duplexLocalGreetingEnabled) {
                                                                                                                                            if (this.doubaoOpusEnabled == ((com.yunke.module_api.bean.CallConfigBean) p8).doubaoOpusEnabled) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.doubaoDialect, ((com.yunke.module_api.bean.CallConfigBean) p8).doubaoDialect)) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.xiaoouAsrLanguage, ((com.yunke.module_api.bean.CallConfigBean) p8).xiaoouAsrLanguage)) {
                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tantanLlmProfile, ((com.yunke.module_api.bean.CallConfigBean) p8).tantanLlmProfile)) {
                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.language, ((com.yunke.module_api.bean.CallConfigBean) p8).language)) {
                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hotwords, ((com.yunke.module_api.bean.CallConfigBean) p8).hotwords)) {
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

    public final String getAiMatchModel()
    {
        return this.aiMatchModel;
    }

    public final boolean getAiMatchScriptEnabled()
    {
        return this.aiMatchScriptEnabled;
    }

    public final boolean getAiTransferHumanEnabled()
    {
        return this.aiTransferHumanEnabled;
    }

    public final String getAiTransferHumanKeywords()
    {
        return this.aiTransferHumanKeywords;
    }

    public final String getAiTransferHumanScript()
    {
        return this.aiTransferHumanScript;
    }

    public final int getAiVoiceSensitivityMs()
    {
        return this.aiVoiceSensitivityMs;
    }

    public final int getAskWaitingTime()
    {
        return this.askWaitingTime;
    }

    public final String getAsrLanguage()
    {
        return this.asrLanguage;
    }

    public final boolean getAutoHangupAfterOpening()
    {
        return this.autoHangupAfterOpening;
    }

    public final int getAutoHangupWaitSeconds()
    {
        return this.autoHangupWaitSeconds;
    }

    public final boolean getCareModeEnabled()
    {
        return this.careModeEnabled;
    }

    public final String getDoubaoDialect()
    {
        return this.doubaoDialect;
    }

    public final boolean getDoubaoOpusEnabled()
    {
        return this.doubaoOpusEnabled;
    }

    public final boolean getDuplexLocalGreetingEnabled()
    {
        return this.duplexLocalGreetingEnabled;
    }

    public final boolean getDynamicOpeningEnabled()
    {
        return this.dynamicOpeningEnabled;
    }

    public final int getDynamicOpeningHangUpDelaySec()
    {
        return this.dynamicOpeningHangUpDelaySec;
    }

    public final String getDynamicOpeningText()
    {
        return this.dynamicOpeningText;
    }

    public final boolean getFriendlyListen()
    {
        return this.friendlyListen;
    }

    public final java.util.List getHotwords()
    {
        return this.hotwords;
    }

    public final String getLanguage()
    {
        return this.language;
    }

    public final int getLeadingFillMs()
    {
        return this.leadingFillMs;
    }

    public final boolean getListenOptimizeRecord()
    {
        return this.listenOptimizeRecord;
    }

    public final boolean getListenResponseEnabled()
    {
        return this.listenResponseEnabled;
    }

    public final boolean getNoResponseAutoHangup()
    {
        return this.noResponseAutoHangup;
    }

    public final int getNoResponseTimeoutSeconds()
    {
        return this.noResponseTimeoutSeconds;
    }

    public final boolean getNoResponseTransferHuman()
    {
        return this.noResponseTransferHuman;
    }

    public final boolean getOpeningDelayInterruptEnabled()
    {
        return this.openingDelayInterruptEnabled;
    }

    public final long getOpeningDelayInterruptMs()
    {
        return this.openingDelayInterruptMs;
    }

    public final boolean getProactiveInquiryEnabled()
    {
        return this.proactiveInquiryEnabled;
    }

    public final int getSilenceDetectMs()
    {
        return this.silenceDetectMs;
    }

    public final String getTantanLlmProfile()
    {
        return this.tantanLlmProfile;
    }

    public final boolean getTransferHumanAfterDefaultReply()
    {
        return this.transferHumanAfterDefaultReply;
    }

    public final boolean getTransferHumanAfterOpening()
    {
        return this.transferHumanAfterOpening;
    }

    public final float getVoiceSensitivity()
    {
        return this.voiceSensitivity;
    }

    public final String getXiaoouAsrLanguage()
    {
        return this.xiaoouAsrLanguage;
    }

    public int hashCode()
    {
        int v0_31;
        String v2_28 = ((Float.hashCode(this.voiceSensitivity) + s12.c(this.aiVoiceSensitivityMs, qq0.c(s12.c(this.askWaitingTime, qq0.c(s12.c(this.noResponseTimeoutSeconds, qq0.c(qq0.c(qq0.c(s12.c(this.dynamicOpeningHangUpDelaySec, ax3.b(qq0.c(qq0.c(qq0.c(ax3.b(qq0.c(qq0.c(ee.b(s12.c(this.silenceDetectMs, s12.c(this.leadingFillMs, qq0.c(qq0.c((Integer.hashCode(this.autoHangupWaitSeconds) * 31), 31, this.listenOptimizeRecord), 31, this.friendlyListen), 31), 31), 31, this.openingDelayInterruptMs), 31, this.openingDelayInterruptEnabled), 31, this.aiMatchScriptEnabled), 31, this.aiMatchModel), 31, this.autoHangupAfterOpening), 31, this.transferHumanAfterOpening), 31, this.dynamicOpeningEnabled), 31, this.dynamicOpeningText), 31), 31, this.transferHumanAfterDefaultReply), 31, this.noResponseAutoHangup), 31, this.noResponseTransferHuman), 31), 31, this.proactiveInquiryEnabled), 31), 31, this.careModeEnabled), 31)) * 31);
        int v0_30 = this.asrLanguage;
        if (v0_30 != 0) {
            v0_31 = v0_30.hashCode();
        } else {
            v0_31 = 0;
        }
        return (this.hotwords.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(qq0.c(qq0.c(qq0.c(qq0.c(qq0.c(ax3.b(ax3.b(qq0.c(((v2_28 + v0_31) * 31), 31, this.aiTransferHumanEnabled), 31, this.aiTransferHumanScript), 31, this.aiTransferHumanKeywords), 31, this.isVolcWebSearchEnabled), 31, this.isOpenCallHistoryMemory), 31, this.listenResponseEnabled), 31, this.duplexLocalGreetingEnabled), 31, this.doubaoOpusEnabled), 31, this.doubaoDialect), 31, this.xiaoouAsrLanguage), 31, this.tantanLlmProfile), 31, this.language));
    }

    public final boolean isOpenCallHistoryMemory()
    {
        return this.isOpenCallHistoryMemory;
    }

    public final boolean isVolcWebSearchEnabled()
    {
        return this.isVolcWebSearchEnabled;
    }

    public final void setAiMatchModel(String p1)
    {
        p1.getClass();
        this.aiMatchModel = p1;
        return;
    }

    public final void setAiMatchScriptEnabled(boolean p1)
    {
        this.aiMatchScriptEnabled = p1;
        return;
    }

    public final void setAiTransferHumanEnabled(boolean p1)
    {
        this.aiTransferHumanEnabled = p1;
        return;
    }

    public final void setAiTransferHumanKeywords(String p1)
    {
        p1.getClass();
        this.aiTransferHumanKeywords = p1;
        return;
    }

    public final void setAiTransferHumanScript(String p1)
    {
        p1.getClass();
        this.aiTransferHumanScript = p1;
        return;
    }

    public final void setAiVoiceSensitivityMs(int p1)
    {
        this.aiVoiceSensitivityMs = p1;
        return;
    }

    public final void setAskWaitingTime(int p1)
    {
        this.askWaitingTime = p1;
        return;
    }

    public final void setAsrLanguage(String p1)
    {
        this.asrLanguage = p1;
        return;
    }

    public final void setAutoHangupAfterOpening(boolean p1)
    {
        this.autoHangupAfterOpening = p1;
        return;
    }

    public final void setAutoHangupWaitSeconds(int p1)
    {
        this.autoHangupWaitSeconds = p1;
        return;
    }

    public final void setCareModeEnabled(boolean p1)
    {
        this.careModeEnabled = p1;
        return;
    }

    public final void setDoubaoDialect(String p1)
    {
        p1.getClass();
        this.doubaoDialect = p1;
        return;
    }

    public final void setDoubaoOpusEnabled(boolean p1)
    {
        this.doubaoOpusEnabled = p1;
        return;
    }

    public final void setDuplexLocalGreetingEnabled(boolean p1)
    {
        this.duplexLocalGreetingEnabled = p1;
        return;
    }

    public final void setDynamicOpeningEnabled(boolean p1)
    {
        this.dynamicOpeningEnabled = p1;
        return;
    }

    public final void setDynamicOpeningHangUpDelaySec(int p1)
    {
        this.dynamicOpeningHangUpDelaySec = p1;
        return;
    }

    public final void setDynamicOpeningText(String p1)
    {
        p1.getClass();
        this.dynamicOpeningText = p1;
        return;
    }

    public final void setFriendlyListen(boolean p1)
    {
        this.friendlyListen = p1;
        return;
    }

    public final void setHotwords(java.util.List p1)
    {
        p1.getClass();
        this.hotwords = p1;
        return;
    }

    public final void setLanguage(String p1)
    {
        p1.getClass();
        this.language = p1;
        return;
    }

    public final void setLeadingFillMs(int p1)
    {
        this.leadingFillMs = p1;
        return;
    }

    public final void setListenOptimizeRecord(boolean p1)
    {
        this.listenOptimizeRecord = p1;
        return;
    }

    public final void setListenResponseEnabled(boolean p1)
    {
        this.listenResponseEnabled = p1;
        return;
    }

    public final void setNoResponseAutoHangup(boolean p1)
    {
        this.noResponseAutoHangup = p1;
        return;
    }

    public final void setNoResponseTimeoutSeconds(int p1)
    {
        this.noResponseTimeoutSeconds = p1;
        return;
    }

    public final void setNoResponseTransferHuman(boolean p1)
    {
        this.noResponseTransferHuman = p1;
        return;
    }

    public final void setOpenCallHistoryMemory(boolean p1)
    {
        this.isOpenCallHistoryMemory = p1;
        return;
    }

    public final void setOpeningDelayInterruptEnabled(boolean p1)
    {
        this.openingDelayInterruptEnabled = p1;
        return;
    }

    public final void setOpeningDelayInterruptMs(long p1)
    {
        this.openingDelayInterruptMs = p1;
        return;
    }

    public final void setProactiveInquiryEnabled(boolean p1)
    {
        this.proactiveInquiryEnabled = p1;
        return;
    }

    public final void setSilenceDetectMs(int p1)
    {
        this.silenceDetectMs = p1;
        return;
    }

    public final void setTantanLlmProfile(String p1)
    {
        p1.getClass();
        this.tantanLlmProfile = p1;
        return;
    }

    public final void setTransferHumanAfterDefaultReply(boolean p1)
    {
        this.transferHumanAfterDefaultReply = p1;
        return;
    }

    public final void setTransferHumanAfterOpening(boolean p1)
    {
        this.transferHumanAfterOpening = p1;
        return;
    }

    public final void setVoiceSensitivity(float p1)
    {
        this.voiceSensitivity = p1;
        return;
    }

    public final void setVolcWebSearchEnabled(boolean p1)
    {
        this.isVolcWebSearchEnabled = p1;
        return;
    }

    public final void setXiaoouAsrLanguage(String p1)
    {
        p1.getClass();
        this.xiaoouAsrLanguage = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.autoHangupWaitSeconds;
        String v2_2 = this.listenOptimizeRecord;
        String v3_2 = this.friendlyListen;
        String v4_2 = this.leadingFillMs;
        int v5 = this.silenceDetectMs;
        long v6 = this.openingDelayInterruptMs;
        boolean v8 = this.openingDelayInterruptEnabled;
        boolean v9 = this.aiMatchScriptEnabled;
        String v10 = this.aiMatchModel;
        boolean v11 = this.autoHangupAfterOpening;
        boolean v12 = this.transferHumanAfterOpening;
        boolean v13 = this.dynamicOpeningEnabled;
        String v14 = this.dynamicOpeningText;
        int v16 = this.dynamicOpeningHangUpDelaySec;
        boolean v17 = this.transferHumanAfterDefaultReply;
        boolean v18 = this.noResponseAutoHangup;
        boolean v19 = this.noResponseTransferHuman;
        int v20 = this.noResponseTimeoutSeconds;
        boolean v21 = this.proactiveInquiryEnabled;
        int v22 = this.askWaitingTime;
        boolean v23 = this.careModeEnabled;
        int v24 = this.aiVoiceSensitivityMs;
        float v25 = this.voiceSensitivity;
        String v26 = this.asrLanguage;
        boolean v27 = this.aiTransferHumanEnabled;
        String v28 = this.aiTransferHumanScript;
        String v29 = this.aiTransferHumanKeywords;
        boolean v30 = this.isVolcWebSearchEnabled;
        boolean v31 = this.isOpenCallHistoryMemory;
        boolean v32 = this.listenResponseEnabled;
        boolean v33 = this.duplexLocalGreetingEnabled;
        boolean v34 = this.doubaoOpusEnabled;
        String v35 = this.doubaoDialect;
        String v36 = this.xiaoouAsrLanguage;
        String v37 = this.tantanLlmProfile;
        java.util.List v39_1 = this.hotwords;
        String v38 = this.language;
        String v0_4 = new StringBuilder("CallConfigBean(autoHangupWaitSeconds=");
        v0_4.append(v1_0);
        v0_4.append(", listenOptimizeRecord=");
        v0_4.append(v2_2);
        v0_4.append(", friendlyListen=");
        v0_4.append(v3_2);
        v0_4.append(", leadingFillMs=");
        v0_4.append(v4_2);
        v0_4.append(", silenceDetectMs=");
        v0_4.append(v5);
        v0_4.append(", openingDelayInterruptMs=");
        v0_4.append(v6);
        v0_4.append(", openingDelayInterruptEnabled=");
        v0_4.append(v8);
        v0_4.append(", aiMatchScriptEnabled=");
        v0_4.append(v9);
        v0_4.append(", aiMatchModel=");
        v0_4.append(v10);
        v0_4.append(", autoHangupAfterOpening=");
        v0_4.append(v11);
        v0_4.append(", transferHumanAfterOpening=");
        v0_4.append(v12);
        v0_4.append(", dynamicOpeningEnabled=");
        v0_4.append(v13);
        v0_4.append(", dynamicOpeningText=");
        v0_4.append(v14);
        v0_4.append(", dynamicOpeningHangUpDelaySec=");
        v0_4.append(v16);
        v0_4.append(", transferHumanAfterDefaultReply=");
        v0_4.append(v17);
        v0_4.append(", noResponseAutoHangup=");
        v0_4.append(v18);
        v0_4.append(", noResponseTransferHuman=");
        v0_4.append(v19);
        v0_4.append(", noResponseTimeoutSeconds=");
        v0_4.append(v20);
        v0_4.append(", proactiveInquiryEnabled=");
        v0_4.append(v21);
        v0_4.append(", askWaitingTime=");
        v0_4.append(v22);
        v0_4.append(", careModeEnabled=");
        v0_4.append(v23);
        v0_4.append(", aiVoiceSensitivityMs=");
        v0_4.append(v24);
        v0_4.append(", voiceSensitivity=");
        v0_4.append(v25);
        v0_4.append(", asrLanguage=");
        v0_4.append(v26);
        v0_4.append(", aiTransferHumanEnabled=");
        v0_4.append(v27);
        v0_4.append(", aiTransferHumanScript=");
        v0_4.append(v28);
        v0_4.append(", aiTransferHumanKeywords=");
        v0_4.append(v29);
        v0_4.append(", isVolcWebSearchEnabled=");
        v0_4.append(v30);
        v0_4.append(", isOpenCallHistoryMemory=");
        v0_4.append(v31);
        v0_4.append(", listenResponseEnabled=");
        v0_4.append(v32);
        v0_4.append(", duplexLocalGreetingEnabled=");
        v0_4.append(v33);
        v0_4.append(", doubaoOpusEnabled=");
        v0_4.append(v34);
        qq0.x(v0_4, ", doubaoDialect=", v35, ", xiaoouAsrLanguage=", v36);
        qq0.x(v0_4, ", tantanLlmProfile=", v37, ", language=", v38);
        v0_4.append(", hotwords=");
        v0_4.append(v39_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
