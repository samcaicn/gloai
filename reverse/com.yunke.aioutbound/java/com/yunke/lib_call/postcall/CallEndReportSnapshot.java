package com.yunke.lib_call.postcall;
public final class CallEndReportSnapshot {
    private final String baiRongRequestId;
    private final String bleDeviceNo;
    private final dy bridgeSession;
    private final String businessPhone;
    private final String callActionId;
    private final long callDisconnectedTime;
    private final long callDurationMs;
    private final long callSeq;
    private final com.yunke.module_api.bean.CallTypeEnum callType;
    private final int callTypeApi;
    private final com.yunke.module_api.bean.CallingJsonBean callingJson;
    private final String customerCompany;
    private final boolean customerConnected;
    private final String customerId;
    private final String customerName;
    private final int dialogueRounds;
    private final boolean expectPopup;
    private final java.util.List extractFields;
    private final int greetingMode;
    private final int hangUpType;
    private final String hangUpTypeApi;
    private final java.util.List historyList;
    private final String historyText;
    private final boolean isBaiRongSingle;
    private final boolean isBaiRongTask;
    private final boolean isConnected;
    private final boolean isTransferManual;
    private final boolean isWorkPhone;
    private final boolean keywordHangup;
    private final int largeModel;
    private final String localRecordPath;
    private final long manualDuration;
    private final String phone;
    private final String rawPhone;
    private final long recordStartMs;
    private final String reportId;
    private final com.yunke.lib_call.postcall.ReportMode reportMode;
    private final java.util.List scriptIdList;
    private final int scriptType;
    private final String simIccId;
    private final String simPhone;
    private final long startCallTime;
    private final long startConnectedTime;
    private final Integer statusCategory;
    private final String statusName;
    private final boolean suppressPopupUi;
    private final String taskId;
    private final String taskSubId;
    private final long ttsTextChars;
    private final String unconnectedRecordPath;
    private final l91 usage;
    private final boolean useSipMode;

    public CallEndReportSnapshot(String p1, long p2, String p4, String p5, String p6, String p7, com.yunke.module_api.bean.CallTypeEnum p8, boolean p9, boolean p10, String p11, String p12, String p13, String p14, String p15, String p16, boolean p17, boolean p18, long p19, long p21, long p23, long p25, long p27, int p29, String p30, boolean p31, int p32, java.util.List p33, String p34, com.yunke.module_api.bean.CallingJsonBean p35, String p36, boolean p37, String p38, dy p39, long p40, boolean p42, int p43, int p44, boolean p45, String p46, l91 p47, String p48, String p49, Integer p50, String p51, java.util.List p52, java.util.List p53, boolean p54, boolean p55, int p56, com.yunke.lib_call.postcall.ReportMode p57, int p58, long p59)
    {
        s12.A(p1, p4, p5, p6, p7);
        p8.getClass();
        p11.getClass();
        p12.getClass();
        p13.getClass();
        p14.getClass();
        p15.getClass();
        p30.getClass();
        p33.getClass();
        p34.getClass();
        p47.getClass();
        p48.getClass();
        p49.getClass();
        p52.getClass();
        p53.getClass();
        p57.getClass();
        this.reportId = p1;
        this.callSeq = p2;
        this.callActionId = p4;
        this.phone = p5;
        this.businessPhone = p6;
        this.rawPhone = p7;
        this.callType = p8;
        this.isConnected = p9;
        this.customerConnected = p10;
        this.taskId = p11;
        this.taskSubId = p12;
        this.customerId = p13;
        this.customerName = p14;
        this.customerCompany = p15;
        this.baiRongRequestId = p16;
        this.isBaiRongSingle = p17;
        this.isBaiRongTask = p18;
        this.startCallTime = p19;
        this.startConnectedTime = p21;
        this.callDisconnectedTime = p23;
        this.callDurationMs = p25;
        this.recordStartMs = p27;
        this.hangUpType = p29;
        this.hangUpTypeApi = p30;
        this.keywordHangup = p31;
        this.dialogueRounds = p32;
        this.historyList = p33;
        this.historyText = p34;
        this.callingJson = p35;
        this.localRecordPath = p36;
        this.isWorkPhone = p37;
        this.unconnectedRecordPath = p38;
        this.bridgeSession = p39;
        this.manualDuration = p40;
        this.isTransferManual = p42;
        this.largeModel = p43;
        this.callTypeApi = p44;
        this.useSipMode = p45;
        this.bleDeviceNo = p46;
        this.usage = p47;
        this.simPhone = p48;
        this.simIccId = p49;
        this.statusCategory = p50;
        this.statusName = p51;
        this.extractFields = p52;
        this.scriptIdList = p53;
        this.expectPopup = p54;
        this.suppressPopupUi = p55;
        this.scriptType = p56;
        this.reportMode = p57;
        this.greetingMode = p58;
        this.ttsTextChars = p59;
        return;
    }

    public synthetic CallEndReportSnapshot(String p64, long p65, String p67, String p68, String p69, String p70, com.yunke.module_api.bean.CallTypeEnum p71, boolean p72, boolean p73, String p74, String p75, String p76, String p77, String p78, String p79, boolean p80, boolean p81, long p82, long p84, long p86, long p88, long p90, int p92, String p93, boolean p94, int p95, java.util.List p96, String p97, com.yunke.module_api.bean.CallingJsonBean p98, String p99, boolean p100, String p101, dy p102, long p103, boolean p105, int p106, int p107, boolean p108, String p109, l91 p110, String p111, String p112, Integer p113, String p114, java.util.List p115, java.util.List p116, boolean p117, boolean p118, int p119, com.yunke.lib_call.postcall.ReportMode p120, int p121, long p122, int p124, int p125, kotlin.jvm.internal.DefaultConstructorMarker p126)
    {
        String v3;
        if ((p124 & 1) == 0) {
            v3 = p64;
        } else {
            int v1_15 = java.util.UUID.randomUUID().toString();
            v1_15.getClass();
            v3 = v1_15;
        }
        boolean v33;
        if ((p124 & 16777216) == 0) {
            v33 = p94;
        } else {
            v33 = 0;
        }
        String v40;
        if ((p124 & -2147483648) == 0) {
            v40 = p101;
        } else {
            v40 = 0;
        }
        boolean v44;
        if ((p125 & 4) == 0) {
            v44 = p105;
        } else {
            v44 = 0;
        }
        String v50;
        if ((p125 & 256) == 0) {
            v50 = p111;
        } else {
            v50 = "";
        }
        String v51;
        if ((p125 & 512) == 0) {
            v51 = p112;
        } else {
            v51 = "";
        }
        boolean v57;
        if ((32768 & p125) == 0) {
            v57 = p118;
        } else {
            v57 = 0;
        }
        int v60;
        if ((262144 & p125) == 0) {
            v60 = p121;
        } else {
            v60 = 0;
        }
        long v61;
        if ((p125 & 524288) == 0) {
            v61 = p122;
        } else {
            v61 = 0;
        }
        this(v3, p65, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77, p78, p79, p80, p81, p82, p84, p86, p88, p90, p92, p93, v33, p95, p96, p97, p98, p99, p100, v40, p102, p103, v44, p106, p107, p108, p109, p110, v50, v51, p113, p114, p115, p116, p117, v57, p119, p120, v60, v61);
        return;
    }

    public static synthetic com.yunke.lib_call.postcall.CallEndReportSnapshot copy$default(com.yunke.lib_call.postcall.CallEndReportSnapshot p23, String p24, long p25, String p27, String p28, String p29, String p30, com.yunke.module_api.bean.CallTypeEnum p31, boolean p32, boolean p33, String p34, String p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, long p42, long p44, long p46, long p48, long p50, int p52, String p53, boolean p54, int p55, java.util.List p56, String p57, com.yunke.module_api.bean.CallingJsonBean p58, String p59, boolean p60, String p61, dy p62, long p63, boolean p65, int p66, int p67, boolean p68, String p69, l91 p70, String p71, String p72, Integer p73, String p74, java.util.List p75, java.util.List p76, boolean p77, boolean p78, int p79, com.yunke.lib_call.postcall.ReportMode p80, int p81, long p82, int p84, int p85, Object p86)
    {
        long v3_4;
        if ((p84 & 1) == 0) {
            v3_4 = p24;
        } else {
            v3_4 = p23.reportId;
        }
        long v4_0;
        if ((p84 & 2) == 0) {
            v4_0 = p25;
        } else {
            v4_0 = p23.callSeq;
        }
        String v6_1;
        if ((p84 & 4) == 0) {
            v6_1 = p27;
        } else {
            v6_1 = p23.callActionId;
        }
        String v7_1;
        if ((p84 & 8) == 0) {
            v7_1 = p28;
        } else {
            v7_1 = p23.phone;
        }
        String v8_1;
        if ((p84 & 16) == 0) {
            v8_1 = p29;
        } else {
            v8_1 = p23.businessPhone;
        }
        String v9_1;
        if ((p84 & 32) == 0) {
            v9_1 = p30;
        } else {
            v9_1 = p23.rawPhone;
        }
        com.yunke.module_api.bean.CallTypeEnum v10_1;
        if ((p84 & 64) == 0) {
            v10_1 = p31;
        } else {
            v10_1 = p23.callType;
        }
        boolean v11_1;
        if ((p84 & 128) == 0) {
            v11_1 = p32;
        } else {
            v11_1 = p23.isConnected;
        }
        boolean v12_1;
        if ((p84 & 256) == 0) {
            v12_1 = p33;
        } else {
            v12_1 = p23.customerConnected;
        }
        String v13_1;
        if ((p84 & 512) == 0) {
            v13_1 = p34;
        } else {
            v13_1 = p23.taskId;
        }
        String v14_1;
        if ((p84 & 1024) == 0) {
            v14_1 = p35;
        } else {
            v14_1 = p23.taskSubId;
        }
        String v15_1;
        if ((p84 & 2048) == 0) {
            v15_1 = p36;
        } else {
            v15_1 = p23.customerId;
        }
        long v3_6;
        if ((p84 & 4096) == 0) {
            v3_6 = p37;
        } else {
            v3_6 = p23.customerName;
        }
        long v3_8;
        if ((p84 & 8192) == 0) {
            v3_8 = p38;
        } else {
            v3_8 = p23.customerCompany;
        }
        long v3_10;
        if ((p84 & 16384) == 0) {
            v3_10 = p39;
        } else {
            v3_10 = p23.baiRongRequestId;
        }
        long v1_38;
        if ((p84 & 32768) == 0) {
            v1_38 = p40;
        } else {
            v1_38 = p23.isBaiRongSingle;
        }
        long v1_39;
        if ((p84 & 65536) == 0) {
            v1_39 = p41;
        } else {
            v1_39 = p23.isBaiRongTask;
        }
        long v3_11;
        long v19_1;
        if ((p84 & 131072) == 0) {
            v19_1 = v4_0;
            v3_11 = p42;
        } else {
            v19_1 = v4_0;
            v3_11 = p23.startCallTime;
        }
        long v5_1;
        if ((p84 & 262144) == 0) {
            v5_1 = p44;
        } else {
            v5_1 = p23.startConnectedTime;
        }
        long v3_12;
        if ((p84 & 524288) == 0) {
            v3_12 = p46;
        } else {
            v3_12 = p23.callDisconnectedTime;
        }
        long v3_0;
        if ((p84 & 1048576) == 0) {
            v3_0 = p48;
        } else {
            v3_0 = p23.callDurationMs;
        }
        long v3_1;
        if ((p84 & 2097152) == 0) {
            v3_1 = p50;
        } else {
            v3_1 = p23.recordStartMs;
        }
        long v1_1;
        if ((p84 & 4194304) == 0) {
            v1_1 = p52;
        } else {
            v1_1 = p23.hangUpType;
        }
        long v1_2;
        if ((p84 & 8388608) == 0) {
            v1_2 = p53;
        } else {
            v1_2 = p23.hangUpTypeApi;
        }
        long v1_3;
        if ((p84 & 16777216) == 0) {
            v1_3 = p54;
        } else {
            v1_3 = p23.keywordHangup;
        }
        long v1_4;
        if ((p84 & 33554432) == 0) {
            v1_4 = p55;
        } else {
            v1_4 = p23.dialogueRounds;
        }
        long v1_5;
        if ((p84 & 67108864) == 0) {
            v1_5 = p56;
        } else {
            v1_5 = p23.historyList;
        }
        long v1_6;
        if ((p84 & 134217728) == 0) {
            v1_6 = p57;
        } else {
            v1_6 = p23.historyText;
        }
        long v1_7;
        if ((p84 & 268435456) == 0) {
            v1_7 = p58;
        } else {
            v1_7 = p23.callingJson;
        }
        long v1_8;
        if ((p84 & 536870912) == 0) {
            v1_8 = p59;
        } else {
            v1_8 = p23.localRecordPath;
        }
        long v1_9;
        if ((p84 & 1073741824) == 0) {
            v1_9 = p60;
        } else {
            v1_9 = p23.isWorkPhone;
        }
        long v1_10;
        if ((p84 & -2147483648) == 0) {
            v1_10 = p61;
        } else {
            v1_10 = p23.unconnectedRecordPath;
        }
        long v1_11;
        if ((p85 & 1) == 0) {
            v1_11 = p62;
        } else {
            v1_11 = p23.bridgeSession;
        }
        long v3_2;
        if ((p85 & 2) == 0) {
            v3_2 = p63;
        } else {
            v3_2 = p23.manualDuration;
        }
        long v1_12;
        if ((p85 & 4) == 0) {
            v1_12 = p65;
        } else {
            v1_12 = p23.isTransferManual;
        }
        long v1_13;
        if ((p85 & 8) == 0) {
            v1_13 = p66;
        } else {
            v1_13 = p23.largeModel;
        }
        long v1_14;
        if ((p85 & 16) == 0) {
            v1_14 = p67;
        } else {
            v1_14 = p23.callTypeApi;
        }
        long v1_15;
        if ((p85 & 32) == 0) {
            v1_15 = p68;
        } else {
            v1_15 = p23.useSipMode;
        }
        long v1_16;
        if ((p85 & 64) == 0) {
            v1_16 = p69;
        } else {
            v1_16 = p23.bleDeviceNo;
        }
        long v1_18;
        if ((p85 & 128) == 0) {
            v1_18 = p70;
        } else {
            v1_18 = p23.usage;
        }
        long v1_20;
        if ((p85 & 256) == 0) {
            v1_20 = p71;
        } else {
            v1_20 = p23.simPhone;
        }
        long v1_22;
        if ((p85 & 512) == 0) {
            v1_22 = p72;
        } else {
            v1_22 = p23.simIccId;
        }
        long v1_24;
        if ((p85 & 1024) == 0) {
            v1_24 = p73;
        } else {
            v1_24 = p23.statusCategory;
        }
        long v1_26;
        if ((p85 & 2048) == 0) {
            v1_26 = p74;
        } else {
            v1_26 = p23.statusName;
        }
        long v1_28;
        if ((p85 & 4096) == 0) {
            v1_28 = p75;
        } else {
            v1_28 = p23.extractFields;
        }
        long v1_30;
        if ((p85 & 8192) == 0) {
            v1_30 = p76;
        } else {
            v1_30 = p23.scriptIdList;
        }
        long v1_32;
        if ((p85 & 16384) == 0) {
            v1_32 = p77;
        } else {
            v1_32 = p23.expectPopup;
        }
        long v1_33;
        if ((p85 & 32768) == 0) {
            v1_33 = p78;
        } else {
            v1_33 = p23.suppressPopupUi;
        }
        long v1_34;
        if ((p85 & 65536) == 0) {
            v1_34 = p79;
        } else {
            v1_34 = p23.scriptType;
        }
        long v1_35;
        if ((p85 & 131072) == 0) {
            v1_35 = p80;
        } else {
            v1_35 = p23.reportMode;
        }
        long v1_36;
        if ((p85 & 262144) == 0) {
            v1_36 = p81;
        } else {
            v1_36 = p23.greetingMode;
        }
        int v83;
        long v82_1;
        if ((p85 & 524288) == 0) {
            v83 = p82;
            v82_1 = v1_36;
        } else {
            v82_1 = v1_36;
            v83 = p23.ttsTextChars;
        }
        return p23.copy(v3_4, v19_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_6, v3_8, v3_10, v1_38, v1_39, v3_11, v5_1, v3_12, v3_0, v3_1, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v3_2, v1_12, v1_13, v1_14, v1_15, v1_16, v1_18, v1_20, v1_22, v1_24, v1_26, v1_28, v1_30, v1_32, v1_33, v1_34, v1_35, v82_1, v83);
    }

    public final String component1()
    {
        return this.reportId;
    }

    public final String component10()
    {
        return this.taskId;
    }

    public final String component11()
    {
        return this.taskSubId;
    }

    public final String component12()
    {
        return this.customerId;
    }

    public final String component13()
    {
        return this.customerName;
    }

    public final String component14()
    {
        return this.customerCompany;
    }

    public final String component15()
    {
        return this.baiRongRequestId;
    }

    public final boolean component16()
    {
        return this.isBaiRongSingle;
    }

    public final boolean component17()
    {
        return this.isBaiRongTask;
    }

    public final long component18()
    {
        return this.startCallTime;
    }

    public final long component19()
    {
        return this.startConnectedTime;
    }

    public final long component2()
    {
        return this.callSeq;
    }

    public final long component20()
    {
        return this.callDisconnectedTime;
    }

    public final long component21()
    {
        return this.callDurationMs;
    }

    public final long component22()
    {
        return this.recordStartMs;
    }

    public final int component23()
    {
        return this.hangUpType;
    }

    public final String component24()
    {
        return this.hangUpTypeApi;
    }

    public final boolean component25()
    {
        return this.keywordHangup;
    }

    public final int component26()
    {
        return this.dialogueRounds;
    }

    public final java.util.List component27()
    {
        return this.historyList;
    }

    public final String component28()
    {
        return this.historyText;
    }

    public final com.yunke.module_api.bean.CallingJsonBean component29()
    {
        return this.callingJson;
    }

    public final String component3()
    {
        return this.callActionId;
    }

    public final String component30()
    {
        return this.localRecordPath;
    }

    public final boolean component31()
    {
        return this.isWorkPhone;
    }

    public final String component32()
    {
        return this.unconnectedRecordPath;
    }

    public final dy component33()
    {
        return this.bridgeSession;
    }

    public final long component34()
    {
        return this.manualDuration;
    }

    public final boolean component35()
    {
        return this.isTransferManual;
    }

    public final int component36()
    {
        return this.largeModel;
    }

    public final int component37()
    {
        return this.callTypeApi;
    }

    public final boolean component38()
    {
        return this.useSipMode;
    }

    public final String component39()
    {
        return this.bleDeviceNo;
    }

    public final String component4()
    {
        return this.phone;
    }

    public final l91 component40()
    {
        return this.usage;
    }

    public final String component41()
    {
        return this.simPhone;
    }

    public final String component42()
    {
        return this.simIccId;
    }

    public final Integer component43()
    {
        return this.statusCategory;
    }

    public final String component44()
    {
        return this.statusName;
    }

    public final java.util.List component45()
    {
        return this.extractFields;
    }

    public final java.util.List component46()
    {
        return this.scriptIdList;
    }

    public final boolean component47()
    {
        return this.expectPopup;
    }

    public final boolean component48()
    {
        return this.suppressPopupUi;
    }

    public final int component49()
    {
        return this.scriptType;
    }

    public final String component5()
    {
        return this.businessPhone;
    }

    public final com.yunke.lib_call.postcall.ReportMode component50()
    {
        return this.reportMode;
    }

    public final int component51()
    {
        return this.greetingMode;
    }

    public final long component52()
    {
        return this.ttsTextChars;
    }

    public final String component6()
    {
        return this.rawPhone;
    }

    public final com.yunke.module_api.bean.CallTypeEnum component7()
    {
        return this.callType;
    }

    public final boolean component8()
    {
        return this.isConnected;
    }

    public final boolean component9()
    {
        return this.customerConnected;
    }

    public final com.yunke.lib_call.postcall.CallEndReportSnapshot copy(String p62, long p63, String p65, String p66, String p67, String p68, com.yunke.module_api.bean.CallTypeEnum p69, boolean p70, boolean p71, String p72, String p73, String p74, String p75, String p76, String p77, boolean p78, boolean p79, long p80, long p82, long p84, long p86, long p88, int p90, String p91, boolean p92, int p93, java.util.List p94, String p95, com.yunke.module_api.bean.CallingJsonBean p96, String p97, boolean p98, String p99, dy p100, long p101, boolean p103, int p104, int p105, boolean p106, String p107, l91 p108, String p109, String p110, Integer p111, String p112, java.util.List p113, java.util.List p114, boolean p115, boolean p116, int p117, com.yunke.lib_call.postcall.ReportMode p118, int p119, long p120)
    {
        s12.A(p62, p65, p66, p67, p68);
        p69.getClass();
        p72.getClass();
        p73.getClass();
        p74.getClass();
        p75.getClass();
        p76.getClass();
        p91.getClass();
        p94.getClass();
        p95.getClass();
        p108.getClass();
        p109.getClass();
        p110.getClass();
        p113.getClass();
        p114.getClass();
        p118.getClass();
        return new com.yunke.lib_call.postcall.CallEndReportSnapshot(p62, p63, p65, p66, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77, p78, p79, p80, p82, p84, p86, p88, p90, p91, p92, p93, p94, p95, p96, p97, p98, p99, p100, p101, p103, p104, p105, p106, p107, p108, p109, p110, p111, p112, p113, p114, p115, p116, p117, p118, p119, p120);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.postcall.CallEndReportSnapshot)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reportId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).reportId)) {
                    if (this.callSeq == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callSeq) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callActionId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callActionId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).phone)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.businessPhone, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).businessPhone)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rawPhone, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).rawPhone)) {
                                        if (this.callType == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callType) {
                                            if (this.isConnected == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).isConnected) {
                                                if (this.customerConnected == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).customerConnected) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).taskId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskSubId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).taskSubId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).customerId)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).customerName)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCompany, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).customerCompany)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.baiRongRequestId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).baiRongRequestId)) {
                                                                            if (this.isBaiRongSingle == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).isBaiRongSingle) {
                                                                                if (this.isBaiRongTask == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).isBaiRongTask) {
                                                                                    if (this.startCallTime == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).startCallTime) {
                                                                                        if (this.startConnectedTime == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).startConnectedTime) {
                                                                                            if (this.callDisconnectedTime == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callDisconnectedTime) {
                                                                                                if (this.callDurationMs == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callDurationMs) {
                                                                                                    if (this.recordStartMs == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).recordStartMs) {
                                                                                                        if (this.hangUpType == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).hangUpType) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.hangUpTypeApi, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).hangUpTypeApi)) {
                                                                                                                if (this.keywordHangup == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).keywordHangup) {
                                                                                                                    if (this.dialogueRounds == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).dialogueRounds) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.historyList, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).historyList)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.historyText, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).historyText)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callingJson, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callingJson)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.localRecordPath, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).localRecordPath)) {
                                                                                                                                        if (this.isWorkPhone == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).isWorkPhone) {
                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.unconnectedRecordPath, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).unconnectedRecordPath)) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.bridgeSession, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).bridgeSession)) {
                                                                                                                                                    if (this.manualDuration == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).manualDuration) {
                                                                                                                                                        if (this.isTransferManual == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).isTransferManual) {
                                                                                                                                                            if (this.largeModel == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).largeModel) {
                                                                                                                                                                if (this.callTypeApi == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).callTypeApi) {
                                                                                                                                                                    if (this.useSipMode == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).useSipMode) {
                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.bleDeviceNo, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).bleDeviceNo)) {
                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.usage, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).usage)) {
                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.simPhone, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).simPhone)) {
                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.simIccId, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).simIccId)) {
                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusCategory, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).statusCategory)) {
                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.statusName, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).statusName)) {
                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.extractFields, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).extractFields)) {
                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptIdList, ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).scriptIdList)) {
                                                                                                                                                                                                        if (this.expectPopup == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).expectPopup) {
                                                                                                                                                                                                            if (this.suppressPopupUi == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).suppressPopupUi) {
                                                                                                                                                                                                                if (this.scriptType == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).scriptType) {
                                                                                                                                                                                                                    if (this.reportMode == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).reportMode) {
                                                                                                                                                                                                                        if (this.greetingMode == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).greetingMode) {
                                                                                                                                                                                                                            if (this.ttsTextChars == ((com.yunke.lib_call.postcall.CallEndReportSnapshot) p8).ttsTextChars) {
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

    public final String getBaiRongRequestId()
    {
        return this.baiRongRequestId;
    }

    public final String getBleDeviceNo()
    {
        return this.bleDeviceNo;
    }

    public final dy getBridgeSession()
    {
        return this.bridgeSession;
    }

    public final String getBusinessPhone()
    {
        return this.businessPhone;
    }

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final long getCallDisconnectedTime()
    {
        return this.callDisconnectedTime;
    }

    public final long getCallDurationMs()
    {
        return this.callDurationMs;
    }

    public final long getCallSeq()
    {
        return this.callSeq;
    }

    public final com.yunke.module_api.bean.CallTypeEnum getCallType()
    {
        return this.callType;
    }

    public final int getCallTypeApi()
    {
        return this.callTypeApi;
    }

    public final com.yunke.module_api.bean.CallingJsonBean getCallingJson()
    {
        return this.callingJson;
    }

    public final String getCustomerCompany()
    {
        return this.customerCompany;
    }

    public final boolean getCustomerConnected()
    {
        return this.customerConnected;
    }

    public final String getCustomerId()
    {
        return this.customerId;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final int getDialogueRounds()
    {
        return this.dialogueRounds;
    }

    public final boolean getExpectPopup()
    {
        return this.expectPopup;
    }

    public final java.util.List getExtractFields()
    {
        return this.extractFields;
    }

    public final int getGreetingMode()
    {
        return this.greetingMode;
    }

    public final int getHangUpType()
    {
        return this.hangUpType;
    }

    public final String getHangUpTypeApi()
    {
        return this.hangUpTypeApi;
    }

    public final java.util.List getHistoryList()
    {
        return this.historyList;
    }

    public final String getHistoryText()
    {
        return this.historyText;
    }

    public final boolean getKeywordHangup()
    {
        return this.keywordHangup;
    }

    public final int getLargeModel()
    {
        return this.largeModel;
    }

    public final String getLocalRecordPath()
    {
        return this.localRecordPath;
    }

    public final long getManualDuration()
    {
        return this.manualDuration;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getRawPhone()
    {
        return this.rawPhone;
    }

    public final long getRecordStartMs()
    {
        return this.recordStartMs;
    }

    public final String getReportId()
    {
        return this.reportId;
    }

    public final com.yunke.lib_call.postcall.ReportMode getReportMode()
    {
        return this.reportMode;
    }

    public final java.util.List getScriptIdList()
    {
        return this.scriptIdList;
    }

    public final int getScriptType()
    {
        return this.scriptType;
    }

    public final String getSimIccId()
    {
        return this.simIccId;
    }

    public final String getSimPhone()
    {
        return this.simPhone;
    }

    public final long getStartCallTime()
    {
        return this.startCallTime;
    }

    public final long getStartConnectedTime()
    {
        return this.startConnectedTime;
    }

    public final Integer getStatusCategory()
    {
        return this.statusCategory;
    }

    public final String getStatusName()
    {
        return this.statusName;
    }

    public final boolean getSuppressPopupUi()
    {
        return this.suppressPopupUi;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final long getTtsTextChars()
    {
        return this.ttsTextChars;
    }

    public final String getUnconnectedRecordPath()
    {
        return this.unconnectedRecordPath;
    }

    public final l91 getUsage()
    {
        return this.usage;
    }

    public final boolean getUseSipMode()
    {
        return this.useSipMode;
    }

    public int hashCode()
    {
        int v2_45;
        long v1_1 = 31;
        int v0_42 = ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(qq0.c(qq0.c(((this.callType.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b(ee.b((this.reportId.hashCode() * 31), 31, this.callSeq), 31, this.callActionId), 31, this.phone), 31, this.businessPhone), 31, this.rawPhone)) * v1_1), v1_1, this.isConnected), 31, this.customerConnected), 31, this.taskId), 31, this.taskSubId), 31, this.customerId), 31, this.customerName), 31, this.customerCompany);
        int v2_43 = this.baiRongRequestId;
        int v3 = 0;
        if (v2_43 != 0) {
            v2_45 = v2_43.hashCode();
        } else {
            v2_45 = 0;
        }
        int v2_56;
        int v0_58 = ax3.b(ax3.d(this.historyList, s12.c(this.dialogueRounds, qq0.c(ax3.b(s12.c(this.hangUpType, ee.b(ee.b(ee.b(ee.b(ee.b(qq0.c(qq0.c(((v0_42 + v2_45) * 31), 31, this.isBaiRongSingle), 31, this.isBaiRongTask), 31, this.startCallTime), 31, this.startConnectedTime), 31, this.callDisconnectedTime), 31, this.callDurationMs), 31, this.recordStartMs), 31), 31, this.hangUpTypeApi), 31, this.keywordHangup), 31), 31), 31, this.historyText);
        int v2_55 = this.callingJson;
        if (v2_55 != 0) {
            v2_56 = v2_55.hashCode();
        } else {
            v2_56 = 0;
        }
        int v2_1;
        int v0_60 = ((v0_58 + v2_56) * 31);
        int v2_0 = this.localRecordPath;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_5;
        int v0_4 = qq0.c(((v0_60 + v2_1) * 31), 31, this.isWorkPhone);
        int v2_4 = this.unconnectedRecordPath;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_6 = ((v0_4 + v2_5) * 31);
        int v2_6 = this.bridgeSession;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_14;
        int v0_14 = qq0.c(s12.c(this.callTypeApi, s12.c(this.largeModel, qq0.c(ee.b(((v0_6 + v2_7) * 31), 31, this.manualDuration), 31, this.isTransferManual), 31), 31), 31, this.useSipMode);
        int v2_12 = this.bleDeviceNo;
        if (v2_12 != 0) {
            v2_14 = v2_12.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_21;
        int v0_19 = ax3.b(ax3.b(((this.usage.hashCode() + ((v0_14 + v2_14) * 31)) * v1_1), v1_1, this.simPhone), 31, this.simIccId);
        int v2_20 = this.statusCategory;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v0_22 = ((v0_19 + v2_21) * 31);
        int v2_22 = this.statusName;
        if (v2_22 != 0) {
            v3 = v2_22.hashCode();
        }
        return (Long.hashCode(this.ttsTextChars) + s12.c(this.greetingMode, ((this.reportMode.hashCode() + s12.c(this.scriptType, qq0.c(qq0.c(ax3.d(this.scriptIdList, ax3.d(this.extractFields, ((v0_22 + v3) * 31), 31), 31), 31, this.expectPopup), 31, this.suppressPopupUi), 31)) * v1_1), v1_1));
    }

    public final boolean isBaiRongSingle()
    {
        return this.isBaiRongSingle;
    }

    public final boolean isBaiRongTask()
    {
        return this.isBaiRongTask;
    }

    public final boolean isConnected()
    {
        return this.isConnected;
    }

    public final boolean isTransferManual()
    {
        return this.isTransferManual;
    }

    public final boolean isWorkPhone()
    {
        return this.isWorkPhone;
    }

    public String toString()
    {
        boolean v4_4 = this.callActionId;
        String v5 = this.phone;
        String v6 = this.businessPhone;
        String v7 = this.rawPhone;
        com.yunke.module_api.bean.CallTypeEnum v8 = this.callType;
        boolean v9 = this.isConnected;
        boolean v10 = this.customerConnected;
        String v11 = this.taskId;
        String v12 = this.taskSubId;
        String v13 = this.customerId;
        String v16 = this.customerName;
        String v17 = this.baiRongRequestId;
        boolean v18 = this.isBaiRongSingle;
        boolean v20 = this.isBaiRongTask;
        String v19 = this.customerCompany;
        long v21 = this.startCallTime;
        long v23 = this.startConnectedTime;
        long v25 = this.callDisconnectedTime;
        long v27 = this.callDurationMs;
        long v29 = this.recordStartMs;
        String v31 = this.hangUpTypeApi;
        boolean v32 = this.keywordHangup;
        int v33 = this.dialogueRounds;
        java.util.List v34 = this.historyList;
        String v35 = this.historyText;
        com.yunke.module_api.bean.CallingJsonBean v36 = this.callingJson;
        String v37 = this.localRecordPath;
        boolean v38 = this.isWorkPhone;
        String v39 = this.unconnectedRecordPath;
        int v40 = this.hangUpType;
        dy v41 = this.bridgeSession;
        long v42 = this.manualDuration;
        int v44 = this.largeModel;
        int v45 = this.callTypeApi;
        boolean v46 = this.useSipMode;
        String v47 = this.bleDeviceNo;
        l91 v48 = this.usage;
        String v49 = this.simPhone;
        String v50 = this.simIccId;
        Integer v51 = this.statusCategory;
        String v52 = this.statusName;
        java.util.List v53 = this.extractFields;
        java.util.List v54 = this.scriptIdList;
        boolean v55 = this.expectPopup;
        boolean v56 = this.suppressPopupUi;
        int v57 = this.scriptType;
        com.yunke.lib_call.postcall.ReportMode v58 = this.reportMode;
        boolean v59 = this.isTransferManual;
        int v60 = this.greetingMode;
        long v61 = this.ttsTextChars;
        String v0_3 = ec4.g(this.callSeq, "CallEndReportSnapshot(reportId=", this.reportId, ", callSeq=");
        qq0.x(v0_3, ", callActionId=", v4_4, ", phone=", v5);
        qq0.x(v0_3, ", businessPhone=", v6, ", rawPhone=", v7);
        v0_3.append(", callType=");
        v0_3.append(v8);
        v0_3.append(", isConnected=");
        v0_3.append(v9);
        v0_3.append(", customerConnected=");
        v0_3.append(v10);
        v0_3.append(", taskId=");
        v0_3.append(v11);
        qq0.x(v0_3, ", taskSubId=", v12, ", customerId=", v13);
        qq0.x(v0_3, ", customerName=", v16, ", customerCompany=", v19);
        v0_3.append(", baiRongRequestId=");
        v0_3.append(v17);
        v0_3.append(", isBaiRongSingle=");
        v0_3.append(v18);
        v0_3.append(", isBaiRongTask=");
        v0_3.append(v20);
        v0_3.append(", startCallTime=");
        v0_3.append(v21);
        ec4.s(v0_3, ", startConnectedTime=", v23, ", callDisconnectedTime=");
        v0_3.append(v25);
        ec4.s(v0_3, ", callDurationMs=", v27, ", recordStartMs=");
        v0_3.append(v29);
        v0_3.append(", hangUpType=");
        v0_3.append(v40);
        v0_3.append(", hangUpTypeApi=");
        v0_3.append(v31);
        v0_3.append(", keywordHangup=");
        v0_3.append(v32);
        v0_3.append(", dialogueRounds=");
        v0_3.append(v33);
        v0_3.append(", historyList=");
        v0_3.append(v34);
        v0_3.append(", historyText=");
        v0_3.append(v35);
        v0_3.append(", callingJson=");
        v0_3.append(v36);
        v0_3.append(", localRecordPath=");
        v0_3.append(v37);
        v0_3.append(", isWorkPhone=");
        v0_3.append(v38);
        v0_3.append(", unconnectedRecordPath=");
        v0_3.append(v39);
        v0_3.append(", bridgeSession=");
        v0_3.append(v41);
        ec4.s(v0_3, ", manualDuration=", v42, ", isTransferManual=");
        v0_3.append(v59);
        v0_3.append(", largeModel=");
        v0_3.append(v44);
        v0_3.append(", callTypeApi=");
        v0_3.append(v45);
        v0_3.append(", useSipMode=");
        v0_3.append(v46);
        v0_3.append(", bleDeviceNo=");
        v0_3.append(v47);
        v0_3.append(", usage=");
        v0_3.append(v48);
        v0_3.append(", simPhone=");
        qq0.x(v0_3, v49, ", simIccId=", v50, ", statusCategory=");
        qq0.u(v0_3, v51, ", statusName=", v52, ", extractFields=");
        v0_3.append(v53);
        v0_3.append(", scriptIdList=");
        v0_3.append(v54);
        v0_3.append(", expectPopup=");
        qq0.z(v0_3, v55, ", suppressPopupUi=", v56, ", scriptType=");
        v0_3.append(v57);
        v0_3.append(", reportMode=");
        v0_3.append(v58);
        v0_3.append(", greetingMode=");
        v0_3.append(v60);
        v0_3.append(", ttsTextChars=");
        v0_3.append(v61);
        v0_3.append(")");
        return v0_3.toString();
    }
}
