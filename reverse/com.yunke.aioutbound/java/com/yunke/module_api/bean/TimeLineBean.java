package com.yunke.module_api.bean;
public final class TimeLineBean implements java.io.Serializable {
    private final Integer ai;
    private final java.util.List atUserNames;
    private final Integer callDirection;
    private final Integer callDuration;
    private final String callDurationDesc;
    private final String callDurationStr;
    private final String callUrl;
    private final Integer collateNum;
    private final String content;
    private final String createdTime;
    private final String customerName;
    private final Integer docmsgNum;
    private final String endTime;
    private final String errMsg;
    private final Integer fileNum;
    private final java.util.List fileV;
    private final String friendNickName;
    private final String hideHourTime;
    private final String id;
    private final Integer imagesNum;
    private final String keyword;
    private final String label;
    private final Integer linkNum;
    private final Integer meetingNum;
    private final String modifyAfterName;
    private final String modifyBeforeName;
    private final java.util.List modifyDetail;
    private final String msgId;
    private final String recordFile;
    private final Integer redPacketsNum;
    private final String refStatusMsg;
    private final String remark;
    private final String remarkRecord;
    private final Integer sendLocationNum;
    private final String sensitiveWord;
    private final String showRecord;
    private final String startTime;
    private final String status;
    private final String summary;
    private final String talker;
    private final String talkerDetailUrl;
    private final String timeLineShow;
    private final Integer timeLineType;
    private final String timeLineTypeName;
    private final String title;
    private final Integer todoNum;
    private final String transferAmount;
    private final Integer transferNum;
    private final String userId;
    private final String userName;
    private final Integer videoCallsNum;
    private final Integer videoNum;
    private final Integer visitingCard;
    private final Integer voiceCallsNum;
    private final Integer voiceNum;
    private final Integer voteNum;
    private final String wechatId;

    public TimeLineBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 33554431, 0);
        return;
    }

    public TimeLineBean(Integer p1, String p2, String p3, String p4, String p5, String p6, String p7, java.util.List p8, Integer p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, Integer p23, String p24, Integer p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, java.util.List p39, java.util.List p40, Integer p41, Integer p42, Integer p43, Integer p44, Integer p45, String p46, Integer p47, Integer p48, Integer p49, Integer p50, Integer p51, Integer p52, Integer p53, Integer p54, Integer p55, Integer p56, Integer p57)
    {
        this.timeLineType = p1;
        this.timeLineTypeName = p2;
        this.createdTime = p3;
        this.remark = p4;
        this.title = p5;
        this.content = p6;
        this.userName = p7;
        this.modifyDetail = p8;
        this.callDuration = p9;
        this.recordFile = p10;
        this.talkerDetailUrl = p11;
        this.wechatId = p12;
        this.talker = p13;
        this.startTime = p14;
        this.endTime = p15;
        this.sensitiveWord = p16;
        this.showRecord = p17;
        this.userId = p18;
        this.summary = p19;
        this.callUrl = p20;
        this.callDurationDesc = p21;
        this.callDurationStr = p22;
        this.callDirection = p23;
        this.id = p24;
        this.ai = p25;
        this.remarkRecord = p26;
        this.msgId = p27;
        this.hideHourTime = p28;
        this.modifyBeforeName = p29;
        this.modifyAfterName = p30;
        this.timeLineShow = p31;
        this.customerName = p32;
        this.keyword = p33;
        this.friendNickName = p34;
        this.refStatusMsg = p35;
        this.errMsg = p36;
        this.label = p37;
        this.status = p38;
        this.atUserNames = p39;
        this.fileV = p40;
        this.imagesNum = p41;
        this.voiceCallsNum = p42;
        this.videoCallsNum = p43;
        this.redPacketsNum = p44;
        this.transferNum = p45;
        this.transferAmount = p46;
        this.videoNum = p47;
        this.voiceNum = p48;
        this.sendLocationNum = p49;
        this.visitingCard = p50;
        this.fileNum = p51;
        this.collateNum = p52;
        this.linkNum = p53;
        this.docmsgNum = p54;
        this.meetingNum = p55;
        this.voteNum = p56;
        this.todoNum = p57;
        return;
    }

    public synthetic TimeLineBean(Integer p50, String p51, String p52, String p53, String p54, String p55, String p56, java.util.List p57, Integer p58, String p59, String p60, String p61, String p62, String p63, String p64, String p65, String p66, String p67, String p68, String p69, String p70, String p71, Integer p72, String p73, Integer p74, String p75, String p76, String p77, String p78, String p79, String p80, String p81, String p82, String p83, String p84, String p85, String p86, String p87, java.util.List p88, java.util.List p89, Integer p90, Integer p91, Integer p92, Integer p93, Integer p94, String p95, Integer p96, Integer p97, Integer p98, Integer p99, Integer p100, Integer p101, Integer p102, Integer p103, Integer p104, Integer p105, Integer p106, int p107, int p108, kotlin.jvm.internal.DefaultConstructorMarker p109)
    {
        String v2_1;
        if ((p107 & 1) == 0) {
            v2_1 = p50;
        } else {
            v2_1 = 0;
        }
        String v4_1;
        if ((p107 & 2) == 0) {
            v4_1 = p51;
        } else {
            v4_1 = 0;
        }
        String v5_1;
        if ((p107 & 4) == 0) {
            v5_1 = p52;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p107 & 8) == 0) {
            v6_1 = p53;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p107 & 16) == 0) {
            v7_1 = p54;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p107 & 32) == 0) {
            v8_1 = p55;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p107 & 64) == 0) {
            v9_1 = p56;
        } else {
            v9_1 = 0;
        }
        java.util.List v10_1;
        if ((p107 & 128) == 0) {
            v10_1 = p57;
        } else {
            v10_1 = 0;
        }
        Integer v11_1;
        if ((p107 & 256) == 0) {
            v11_1 = p58;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p107 & 512) == 0) {
            v12_1 = p59;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p107 & 1024) == 0) {
            v13_1 = p60;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p107 & 2048) == 0) {
            v14_1 = p61;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p107 & 4096) == 0) {
            v15_1 = p62;
        } else {
            v15_1 = 0;
        }
        String v3_1;
        if ((p107 & 8192) == 0) {
            v3_1 = p63;
        } else {
            v3_1 = 0;
        }
        String v2_3;
        if ((p107 & 16384) == 0) {
            v2_3 = p64;
        } else {
            v2_3 = 0;
        }
        String v17_1;
        if ((p107 & 32768) == 0) {
            v17_1 = p65;
        } else {
            v17_1 = 0;
        }
        String v19_1;
        if ((p107 & 65536) == 0) {
            v19_1 = p66;
        } else {
            v19_1 = 0;
        }
        String v21_1;
        if ((p107 & 131072) == 0) {
            v21_1 = p67;
        } else {
            v21_1 = 0;
        }
        String v23_1;
        if ((p107 & 262144) == 0) {
            v23_1 = p68;
        } else {
            v23_1 = 0;
        }
        String v25_1;
        if ((p107 & 524288) == 0) {
            v25_1 = p69;
        } else {
            v25_1 = 0;
        }
        String v27_1;
        if ((p107 & 1048576) == 0) {
            v27_1 = p70;
        } else {
            v27_1 = 0;
        }
        String v28_2;
        if ((p107 & 2097152) == 0) {
            v28_2 = p71;
        } else {
            v28_2 = 0;
        }
        Integer v29_0;
        if ((p107 & 4194304) == 0) {
            v29_0 = p72;
        } else {
            v29_0 = 0;
        }
        String v30_2;
        if ((p107 & 8388608) == 0) {
            v30_2 = p73;
        } else {
            v30_2 = 0;
        }
        Integer v31_2;
        if ((p107 & 16777216) == 0) {
            v31_2 = p74;
        } else {
            v31_2 = 0;
        }
        String v32_2;
        if ((p107 & 33554432) == 0) {
            v32_2 = p75;
        } else {
            v32_2 = 0;
        }
        String v33_2;
        if ((p107 & 67108864) == 0) {
            v33_2 = p76;
        } else {
            v33_2 = 0;
        }
        String v34_2;
        if ((p107 & 134217728) == 0) {
            v34_2 = p77;
        } else {
            v34_2 = 0;
        }
        String v35_2;
        if ((p107 & 268435456) == 0) {
            v35_2 = p78;
        } else {
            v35_2 = 0;
        }
        String v36_2;
        if ((p107 & 536870912) == 0) {
            v36_2 = p79;
        } else {
            v36_2 = 0;
        }
        String v37_2;
        if ((p107 & 1073741824) == 0) {
            v37_2 = p80;
        } else {
            v37_2 = 0;
        }
        Integer v0_2;
        if ((p107 & -2147483648) == 0) {
            v0_2 = p81;
        } else {
            v0_2 = 0;
        }
        String v38_2;
        if ((p108 & 1) == 0) {
            v38_2 = p82;
        } else {
            v38_2 = 0;
        }
        String v39_1;
        if ((p108 & 2) == 0) {
            v39_1 = p83;
        } else {
            v39_1 = 0;
        }
        String v40_1;
        if ((p108 & 4) == 0) {
            v40_1 = p84;
        } else {
            v40_1 = 0;
        }
        String v41_1;
        if ((p108 & 8) == 0) {
            v41_1 = p85;
        } else {
            v41_1 = 0;
        }
        String v42_1;
        if ((p108 & 16) == 0) {
            v42_1 = p86;
        } else {
            v42_1 = 0;
        }
        String v43_1;
        if ((p108 & 32) == 0) {
            v43_1 = p87;
        } else {
            v43_1 = 0;
        }
        java.util.List v44_1;
        if ((p108 & 64) == 0) {
            v44_1 = p88;
        } else {
            v44_1 = 0;
        }
        Integer v0_4;
        if ((p108 & 128) == 0) {
            v0_4 = p89;
        } else {
            v0_4 = 0;
        }
        Integer v0_6;
        if ((p108 & 256) == 0) {
            v0_6 = p90;
        } else {
            v0_6 = 0;
        }
        Integer v0_8;
        if ((p108 & 512) == 0) {
            v0_8 = p91;
        } else {
            v0_8 = 0;
        }
        Integer v0_10;
        if ((p108 & 1024) == 0) {
            v0_10 = p92;
        } else {
            v0_10 = 0;
        }
        Integer v0_12;
        if ((p108 & 2048) == 0) {
            v0_12 = p93;
        } else {
            v0_12 = 0;
        }
        Integer v0_14;
        if ((p108 & 4096) == 0) {
            v0_14 = p94;
        } else {
            v0_14 = 0;
        }
        Integer v0_16;
        if ((p108 & 8192) == 0) {
            v0_16 = p95;
        } else {
            v0_16 = 0;
        }
        Integer v0_18;
        if ((p108 & 16384) == 0) {
            v0_18 = p96;
        } else {
            v0_18 = 0;
        }
        Integer v16_1;
        if ((p108 & 32768) == 0) {
            v16_1 = p97;
        } else {
            v16_1 = 0;
        }
        Integer v18_1;
        if ((p108 & 65536) == 0) {
            v18_1 = p98;
        } else {
            v18_1 = 0;
        }
        Integer v20_1;
        if ((p108 & 131072) == 0) {
            v20_1 = p99;
        } else {
            v20_1 = 0;
        }
        Integer v22_1;
        if ((p108 & 262144) == 0) {
            v22_1 = p100;
        } else {
            v22_1 = 0;
        }
        Integer v24_1;
        if ((p108 & 524288) == 0) {
            v24_1 = p101;
        } else {
            v24_1 = 0;
        }
        Integer v26_1;
        if ((p108 & 1048576) == 0) {
            v26_1 = p102;
        } else {
            v26_1 = 0;
        }
        Integer v45_2;
        if ((p108 & 2097152) == 0) {
            v45_2 = p103;
        } else {
            v45_2 = 0;
        }
        Integer v46_2;
        if ((p108 & 4194304) == 0) {
            v46_2 = p104;
        } else {
            v46_2 = 0;
        }
        Integer v47_2;
        if ((p108 & 8388608) == 0) {
            v47_2 = p105;
        } else {
            v47_2 = 0;
        }
        Integer v107_1;
        if ((p108 & 16777216) == 0) {
            v107_1 = p106;
        } else {
            v107_1 = 0;
        }
        this(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_1, v2_3, v17_1, v19_1, v21_1, v23_1, v25_1, v27_1, v28_2, v29_0, v30_2, v31_2, v32_2, v33_2, v34_2, v35_2, v36_2, v37_2, v0_2, v38_2, v39_1, v40_1, v41_1, v42_1, v43_1, v44_1, v0_4, v0_6, v0_8, v0_10, v0_12, v0_14, v0_16, v0_18, v16_1, v18_1, v20_1, v22_1, v24_1, v26_1, v45_2, v46_2, v47_2, v107_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TimeLineBean copy$default(com.yunke.module_api.bean.TimeLineBean p24, Integer p25, String p26, String p27, String p28, String p29, String p30, String p31, java.util.List p32, Integer p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41, String p42, String p43, String p44, String p45, String p46, Integer p47, String p48, Integer p49, String p50, String p51, String p52, String p53, String p54, String p55, String p56, String p57, String p58, String p59, String p60, String p61, String p62, java.util.List p63, java.util.List p64, Integer p65, Integer p66, Integer p67, Integer p68, Integer p69, String p70, Integer p71, Integer p72, Integer p73, Integer p74, Integer p75, Integer p76, Integer p77, Integer p78, Integer p79, Integer p80, Integer p81, int p82, int p83, Object p84)
    {
        String v3_1;
        if ((p82 & 1) == 0) {
            v3_1 = p25;
        } else {
            v3_1 = p24.timeLineType;
        }
        String v4_0;
        if ((p82 & 2) == 0) {
            v4_0 = p26;
        } else {
            v4_0 = p24.timeLineTypeName;
        }
        String v5_1;
        if ((p82 & 4) == 0) {
            v5_1 = p27;
        } else {
            v5_1 = p24.createdTime;
        }
        String v6_1;
        if ((p82 & 8) == 0) {
            v6_1 = p28;
        } else {
            v6_1 = p24.remark;
        }
        String v7_1;
        if ((p82 & 16) == 0) {
            v7_1 = p29;
        } else {
            v7_1 = p24.title;
        }
        String v8_1;
        if ((p82 & 32) == 0) {
            v8_1 = p30;
        } else {
            v8_1 = p24.content;
        }
        String v9_1;
        if ((p82 & 64) == 0) {
            v9_1 = p31;
        } else {
            v9_1 = p24.userName;
        }
        java.util.List v10_1;
        if ((p82 & 128) == 0) {
            v10_1 = p32;
        } else {
            v10_1 = p24.modifyDetail;
        }
        Integer v11_1;
        if ((p82 & 256) == 0) {
            v11_1 = p33;
        } else {
            v11_1 = p24.callDuration;
        }
        String v12_1;
        if ((p82 & 512) == 0) {
            v12_1 = p34;
        } else {
            v12_1 = p24.recordFile;
        }
        String v13_1;
        if ((p82 & 1024) == 0) {
            v13_1 = p35;
        } else {
            v13_1 = p24.talkerDetailUrl;
        }
        String v14_1;
        if ((p82 & 2048) == 0) {
            v14_1 = p36;
        } else {
            v14_1 = p24.wechatId;
        }
        String v15_1;
        if ((p82 & 4096) == 0) {
            v15_1 = p37;
        } else {
            v15_1 = p24.talker;
        }
        String v3_3;
        if ((p82 & 8192) == 0) {
            v3_3 = p38;
        } else {
            v3_3 = p24.startTime;
        }
        String v3_5;
        if ((p82 & 16384) == 0) {
            v3_5 = p39;
        } else {
            v3_5 = p24.endTime;
        }
        Integer v1_44;
        if ((p82 & 32768) == 0) {
            v1_44 = p40;
        } else {
            v1_44 = p24.sensitiveWord;
        }
        Integer v1_45;
        if ((p82 & 65536) == 0) {
            v1_45 = p41;
        } else {
            v1_45 = p24.showRecord;
        }
        Integer v1_46;
        if ((p82 & 131072) == 0) {
            v1_46 = p42;
        } else {
            v1_46 = p24.userId;
        }
        Integer v1_47;
        if ((p82 & 262144) == 0) {
            v1_47 = p43;
        } else {
            v1_47 = p24.summary;
        }
        Integer v1_48;
        if ((p82 & 524288) == 0) {
            v1_48 = p44;
        } else {
            v1_48 = p24.callUrl;
        }
        Integer v1_49;
        if ((p82 & 1048576) == 0) {
            v1_49 = p45;
        } else {
            v1_49 = p24.callDurationDesc;
        }
        Integer v1_1;
        if ((p82 & 2097152) == 0) {
            v1_1 = p46;
        } else {
            v1_1 = p24.callDurationStr;
        }
        Integer v1_2;
        if ((p82 & 4194304) == 0) {
            v1_2 = p47;
        } else {
            v1_2 = p24.callDirection;
        }
        Integer v1_3;
        if ((p82 & 8388608) == 0) {
            v1_3 = p48;
        } else {
            v1_3 = p24.id;
        }
        Integer v1_4;
        if ((p82 & 16777216) == 0) {
            v1_4 = p49;
        } else {
            v1_4 = p24.ai;
        }
        Integer v1_5;
        if ((p82 & 33554432) == 0) {
            v1_5 = p50;
        } else {
            v1_5 = p24.remarkRecord;
        }
        Integer v1_6;
        if ((p82 & 67108864) == 0) {
            v1_6 = p51;
        } else {
            v1_6 = p24.msgId;
        }
        Integer v1_7;
        if ((p82 & 134217728) == 0) {
            v1_7 = p52;
        } else {
            v1_7 = p24.hideHourTime;
        }
        Integer v1_8;
        if ((p82 & 268435456) == 0) {
            v1_8 = p53;
        } else {
            v1_8 = p24.modifyBeforeName;
        }
        Integer v1_9;
        if ((p82 & 536870912) == 0) {
            v1_9 = p54;
        } else {
            v1_9 = p24.modifyAfterName;
        }
        Integer v1_10;
        if ((p82 & 1073741824) == 0) {
            v1_10 = p55;
        } else {
            v1_10 = p24.timeLineShow;
        }
        Integer v1_11;
        if ((p82 & -2147483648) == 0) {
            v1_11 = p56;
        } else {
            v1_11 = p24.customerName;
        }
        Integer v1_12;
        if ((p83 & 1) == 0) {
            v1_12 = p57;
        } else {
            v1_12 = p24.keyword;
        }
        Integer v1_13;
        if ((p83 & 2) == 0) {
            v1_13 = p58;
        } else {
            v1_13 = p24.friendNickName;
        }
        Integer v1_14;
        if ((p83 & 4) == 0) {
            v1_14 = p59;
        } else {
            v1_14 = p24.refStatusMsg;
        }
        Integer v1_15;
        if ((p83 & 8) == 0) {
            v1_15 = p60;
        } else {
            v1_15 = p24.errMsg;
        }
        Integer v1_16;
        if ((p83 & 16) == 0) {
            v1_16 = p61;
        } else {
            v1_16 = p24.label;
        }
        Integer v1_17;
        if ((p83 & 32) == 0) {
            v1_17 = p62;
        } else {
            v1_17 = p24.status;
        }
        Integer v1_18;
        if ((p83 & 64) == 0) {
            v1_18 = p63;
        } else {
            v1_18 = p24.atUserNames;
        }
        Integer v1_20;
        if ((p83 & 128) == 0) {
            v1_20 = p64;
        } else {
            v1_20 = p24.fileV;
        }
        Integer v1_22;
        if ((p83 & 256) == 0) {
            v1_22 = p65;
        } else {
            v1_22 = p24.imagesNum;
        }
        Integer v1_24;
        if ((p83 & 512) == 0) {
            v1_24 = p66;
        } else {
            v1_24 = p24.voiceCallsNum;
        }
        Integer v1_26;
        if ((p83 & 1024) == 0) {
            v1_26 = p67;
        } else {
            v1_26 = p24.videoCallsNum;
        }
        Integer v1_28;
        if ((p83 & 2048) == 0) {
            v1_28 = p68;
        } else {
            v1_28 = p24.redPacketsNum;
        }
        Integer v1_30;
        if ((p83 & 4096) == 0) {
            v1_30 = p69;
        } else {
            v1_30 = p24.transferNum;
        }
        Integer v1_32;
        if ((p83 & 8192) == 0) {
            v1_32 = p70;
        } else {
            v1_32 = p24.transferAmount;
        }
        Integer v1_34;
        if ((p83 & 16384) == 0) {
            v1_34 = p71;
        } else {
            v1_34 = p24.videoNum;
        }
        Integer v1_35;
        if ((p83 & 32768) == 0) {
            v1_35 = p72;
        } else {
            v1_35 = p24.voiceNum;
        }
        Integer v1_36;
        if ((p83 & 65536) == 0) {
            v1_36 = p73;
        } else {
            v1_36 = p24.sendLocationNum;
        }
        Integer v1_37;
        if ((p83 & 131072) == 0) {
            v1_37 = p74;
        } else {
            v1_37 = p24.visitingCard;
        }
        Integer v1_38;
        if ((p83 & 262144) == 0) {
            v1_38 = p75;
        } else {
            v1_38 = p24.fileNum;
        }
        Integer v1_39;
        if ((p83 & 524288) == 0) {
            v1_39 = p76;
        } else {
            v1_39 = p24.collateNum;
        }
        Integer v1_40;
        if ((p83 & 1048576) == 0) {
            v1_40 = p77;
        } else {
            v1_40 = p24.linkNum;
        }
        Integer v1_41;
        if ((p83 & 2097152) == 0) {
            v1_41 = p78;
        } else {
            v1_41 = p24.docmsgNum;
        }
        Integer v1_42;
        if ((p83 & 4194304) == 0) {
            v1_42 = p79;
        } else {
            v1_42 = p24.meetingNum;
        }
        Integer v1_43;
        if ((p83 & 8388608) == 0) {
            v1_43 = p80;
        } else {
            v1_43 = p24.voteNum;
        }
        Integer v82_1;
        if ((p83 & 16777216) == 0) {
            v82_1 = p81;
        } else {
            v82_1 = p24.todoNum;
        }
        return p24.copy(v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_3, v3_5, v1_44, v1_45, v1_46, v1_47, v1_48, v1_49, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_16, v1_17, v1_18, v1_20, v1_22, v1_24, v1_26, v1_28, v1_30, v1_32, v1_34, v1_35, v1_36, v1_37, v1_38, v1_39, v1_40, v1_41, v1_42, v1_43, v82_1);
    }

    public final Integer component1()
    {
        return this.timeLineType;
    }

    public final String component10()
    {
        return this.recordFile;
    }

    public final String component11()
    {
        return this.talkerDetailUrl;
    }

    public final String component12()
    {
        return this.wechatId;
    }

    public final String component13()
    {
        return this.talker;
    }

    public final String component14()
    {
        return this.startTime;
    }

    public final String component15()
    {
        return this.endTime;
    }

    public final String component16()
    {
        return this.sensitiveWord;
    }

    public final String component17()
    {
        return this.showRecord;
    }

    public final String component18()
    {
        return this.userId;
    }

    public final String component19()
    {
        return this.summary;
    }

    public final String component2()
    {
        return this.timeLineTypeName;
    }

    public final String component20()
    {
        return this.callUrl;
    }

    public final String component21()
    {
        return this.callDurationDesc;
    }

    public final String component22()
    {
        return this.callDurationStr;
    }

    public final Integer component23()
    {
        return this.callDirection;
    }

    public final String component24()
    {
        return this.id;
    }

    public final Integer component25()
    {
        return this.ai;
    }

    public final String component26()
    {
        return this.remarkRecord;
    }

    public final String component27()
    {
        return this.msgId;
    }

    public final String component28()
    {
        return this.hideHourTime;
    }

    public final String component29()
    {
        return this.modifyBeforeName;
    }

    public final String component3()
    {
        return this.createdTime;
    }

    public final String component30()
    {
        return this.modifyAfterName;
    }

    public final String component31()
    {
        return this.timeLineShow;
    }

    public final String component32()
    {
        return this.customerName;
    }

    public final String component33()
    {
        return this.keyword;
    }

    public final String component34()
    {
        return this.friendNickName;
    }

    public final String component35()
    {
        return this.refStatusMsg;
    }

    public final String component36()
    {
        return this.errMsg;
    }

    public final String component37()
    {
        return this.label;
    }

    public final String component38()
    {
        return this.status;
    }

    public final java.util.List component39()
    {
        return this.atUserNames;
    }

    public final String component4()
    {
        return this.remark;
    }

    public final java.util.List component40()
    {
        return this.fileV;
    }

    public final Integer component41()
    {
        return this.imagesNum;
    }

    public final Integer component42()
    {
        return this.voiceCallsNum;
    }

    public final Integer component43()
    {
        return this.videoCallsNum;
    }

    public final Integer component44()
    {
        return this.redPacketsNum;
    }

    public final Integer component45()
    {
        return this.transferNum;
    }

    public final String component46()
    {
        return this.transferAmount;
    }

    public final Integer component47()
    {
        return this.videoNum;
    }

    public final Integer component48()
    {
        return this.voiceNum;
    }

    public final Integer component49()
    {
        return this.sendLocationNum;
    }

    public final String component5()
    {
        return this.title;
    }

    public final Integer component50()
    {
        return this.visitingCard;
    }

    public final Integer component51()
    {
        return this.fileNum;
    }

    public final Integer component52()
    {
        return this.collateNum;
    }

    public final Integer component53()
    {
        return this.linkNum;
    }

    public final Integer component54()
    {
        return this.docmsgNum;
    }

    public final Integer component55()
    {
        return this.meetingNum;
    }

    public final Integer component56()
    {
        return this.voteNum;
    }

    public final Integer component57()
    {
        return this.todoNum;
    }

    public final String component6()
    {
        return this.content;
    }

    public final String component7()
    {
        return this.userName;
    }

    public final java.util.List component8()
    {
        return this.modifyDetail;
    }

    public final Integer component9()
    {
        return this.callDuration;
    }

    public final com.yunke.module_api.bean.TimeLineBean copy(Integer p59, String p60, String p61, String p62, String p63, String p64, String p65, java.util.List p66, Integer p67, String p68, String p69, String p70, String p71, String p72, String p73, String p74, String p75, String p76, String p77, String p78, String p79, String p80, Integer p81, String p82, Integer p83, String p84, String p85, String p86, String p87, String p88, String p89, String p90, String p91, String p92, String p93, String p94, String p95, String p96, java.util.List p97, java.util.List p98, Integer p99, Integer p100, Integer p101, Integer p102, Integer p103, String p104, Integer p105, Integer p106, Integer p107, Integer p108, Integer p109, Integer p110, Integer p111, Integer p112, Integer p113, Integer p114, Integer p115)
    {
        return new com.yunke.module_api.bean.TimeLineBean(p59, p60, p61, p62, p63, p64, p65, p66, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77, p78, p79, p80, p81, p82, p83, p84, p85, p86, p87, p88, p89, p90, p91, p92, p93, p94, p95, p96, p97, p98, p99, p100, p101, p102, p103, p104, p105, p106, p107, p108, p109, p110, p111, p112, p113, p114, p115);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TimeLineBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.timeLineType, ((com.yunke.module_api.bean.TimeLineBean) p5).timeLineType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.timeLineTypeName, ((com.yunke.module_api.bean.TimeLineBean) p5).timeLineTypeName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createdTime, ((com.yunke.module_api.bean.TimeLineBean) p5).createdTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_api.bean.TimeLineBean) p5).remark)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.TimeLineBean) p5).title)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_api.bean.TimeLineBean) p5).content)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_api.bean.TimeLineBean) p5).userName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.modifyDetail, ((com.yunke.module_api.bean.TimeLineBean) p5).modifyDetail)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callDuration, ((com.yunke.module_api.bean.TimeLineBean) p5).callDuration)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordFile, ((com.yunke.module_api.bean.TimeLineBean) p5).recordFile)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.talkerDetailUrl, ((com.yunke.module_api.bean.TimeLineBean) p5).talkerDetailUrl)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatId, ((com.yunke.module_api.bean.TimeLineBean) p5).wechatId)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.talker, ((com.yunke.module_api.bean.TimeLineBean) p5).talker)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.module_api.bean.TimeLineBean) p5).startTime)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.module_api.bean.TimeLineBean) p5).endTime)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sensitiveWord, ((com.yunke.module_api.bean.TimeLineBean) p5).sensitiveWord)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.showRecord, ((com.yunke.module_api.bean.TimeLineBean) p5).showRecord)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.TimeLineBean) p5).userId)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.summary, ((com.yunke.module_api.bean.TimeLineBean) p5).summary)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.callUrl, ((com.yunke.module_api.bean.TimeLineBean) p5).callUrl)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callDurationDesc, ((com.yunke.module_api.bean.TimeLineBean) p5).callDurationDesc)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callDurationStr, ((com.yunke.module_api.bean.TimeLineBean) p5).callDurationStr)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callDirection, ((com.yunke.module_api.bean.TimeLineBean) p5).callDirection)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.TimeLineBean) p5).id)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ai, ((com.yunke.module_api.bean.TimeLineBean) p5).ai)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.remarkRecord, ((com.yunke.module_api.bean.TimeLineBean) p5).remarkRecord)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.module_api.bean.TimeLineBean) p5).msgId)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.hideHourTime, ((com.yunke.module_api.bean.TimeLineBean) p5).hideHourTime)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.modifyBeforeName, ((com.yunke.module_api.bean.TimeLineBean) p5).modifyBeforeName)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.modifyAfterName, ((com.yunke.module_api.bean.TimeLineBean) p5).modifyAfterName)) {
                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.timeLineShow, ((com.yunke.module_api.bean.TimeLineBean) p5).timeLineShow)) {
                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.TimeLineBean) p5).customerName)) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.module_api.bean.TimeLineBean) p5).keyword)) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendNickName, ((com.yunke.module_api.bean.TimeLineBean) p5).friendNickName)) {
                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.refStatusMsg, ((com.yunke.module_api.bean.TimeLineBean) p5).refStatusMsg)) {
                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.errMsg, ((com.yunke.module_api.bean.TimeLineBean) p5).errMsg)) {
                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.module_api.bean.TimeLineBean) p5).label)) {
                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.TimeLineBean) p5).status)) {
                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.atUserNames, ((com.yunke.module_api.bean.TimeLineBean) p5).atUserNames)) {
                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileV, ((com.yunke.module_api.bean.TimeLineBean) p5).fileV)) {
                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.imagesNum, ((com.yunke.module_api.bean.TimeLineBean) p5).imagesNum)) {
                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceCallsNum, ((com.yunke.module_api.bean.TimeLineBean) p5).voiceCallsNum)) {
                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoCallsNum, ((com.yunke.module_api.bean.TimeLineBean) p5).videoCallsNum)) {
                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.redPacketsNum, ((com.yunke.module_api.bean.TimeLineBean) p5).redPacketsNum)) {
                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.transferNum, ((com.yunke.module_api.bean.TimeLineBean) p5).transferNum)) {
                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.transferAmount, ((com.yunke.module_api.bean.TimeLineBean) p5).transferAmount)) {
                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoNum, ((com.yunke.module_api.bean.TimeLineBean) p5).videoNum)) {
                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceNum, ((com.yunke.module_api.bean.TimeLineBean) p5).voiceNum)) {
                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendLocationNum, ((com.yunke.module_api.bean.TimeLineBean) p5).sendLocationNum)) {
                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.visitingCard, ((com.yunke.module_api.bean.TimeLineBean) p5).visitingCard)) {
                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileNum, ((com.yunke.module_api.bean.TimeLineBean) p5).fileNum)) {
                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.collateNum, ((com.yunke.module_api.bean.TimeLineBean) p5).collateNum)) {
                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.linkNum, ((com.yunke.module_api.bean.TimeLineBean) p5).linkNum)) {
                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.docmsgNum, ((com.yunke.module_api.bean.TimeLineBean) p5).docmsgNum)) {
                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.meetingNum, ((com.yunke.module_api.bean.TimeLineBean) p5).meetingNum)) {
                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.voteNum, ((com.yunke.module_api.bean.TimeLineBean) p5).voteNum)) {
                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.todoNum, ((com.yunke.module_api.bean.TimeLineBean) p5).todoNum)) {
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

    public final Integer getAi()
    {
        return this.ai;
    }

    public final java.util.List getAtUserNames()
    {
        return this.atUserNames;
    }

    public final Integer getCallDirection()
    {
        return this.callDirection;
    }

    public final Integer getCallDuration()
    {
        return this.callDuration;
    }

    public final String getCallDurationDesc()
    {
        return this.callDurationDesc;
    }

    public final String getCallDurationStr()
    {
        return this.callDurationStr;
    }

    public final String getCallUrl()
    {
        return this.callUrl;
    }

    public final Integer getCollateNum()
    {
        return this.collateNum;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getCreatedTime()
    {
        return this.createdTime;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final Integer getDocmsgNum()
    {
        return this.docmsgNum;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final String getErrMsg()
    {
        return this.errMsg;
    }

    public final Integer getFileNum()
    {
        return this.fileNum;
    }

    public final java.util.List getFileV()
    {
        return this.fileV;
    }

    public final String getFriendNickName()
    {
        return this.friendNickName;
    }

    public final String getHideHourTime()
    {
        return this.hideHourTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final Integer getImagesNum()
    {
        return this.imagesNum;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public final Integer getLinkNum()
    {
        return this.linkNum;
    }

    public final Integer getMeetingNum()
    {
        return this.meetingNum;
    }

    public final String getModifyAfterName()
    {
        return this.modifyAfterName;
    }

    public final String getModifyBeforeName()
    {
        return this.modifyBeforeName;
    }

    public final java.util.List getModifyDetail()
    {
        return this.modifyDetail;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final String getRecordFile()
    {
        return this.recordFile;
    }

    public final Integer getRedPacketsNum()
    {
        return this.redPacketsNum;
    }

    public final String getRefStatusMsg()
    {
        return this.refStatusMsg;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getRemarkRecord()
    {
        return this.remarkRecord;
    }

    public final Integer getSendLocationNum()
    {
        return this.sendLocationNum;
    }

    public final String getSensitiveWord()
    {
        return this.sensitiveWord;
    }

    public final String getShowRecord()
    {
        return this.showRecord;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getSummary()
    {
        return this.summary;
    }

    public final String getTalker()
    {
        return this.talker;
    }

    public final String getTalkerDetailUrl()
    {
        return this.talkerDetailUrl;
    }

    public final String getTimeLineShow()
    {
        return this.timeLineShow;
    }

    public final Integer getTimeLineType()
    {
        return this.timeLineType;
    }

    public final String getTimeLineTypeName()
    {
        return this.timeLineTypeName;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final Integer getTodoNum()
    {
        return this.todoNum;
    }

    public final String getTransferAmount()
    {
        return this.transferAmount;
    }

    public final Integer getTransferNum()
    {
        return this.transferNum;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserName()
    {
        return this.userName;
    }

    public final Integer getVideoCallsNum()
    {
        return this.videoCallsNum;
    }

    public final Integer getVideoNum()
    {
        return this.videoNum;
    }

    public final Integer getVisitingCard()
    {
        return this.visitingCard;
    }

    public final Integer getVoiceCallsNum()
    {
        return this.voiceCallsNum;
    }

    public final Integer getVoiceNum()
    {
        return this.voiceNum;
    }

    public final Integer getVoteNum()
    {
        return this.voteNum;
    }

    public final String getWechatId()
    {
        return this.wechatId;
    }

    public int hashCode()
    {
        int v0_94;
        int v0_0 = this.timeLineType;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_94 = v0_0.hashCode();
        } else {
            v0_94 = 0;
        }
        int v2_0;
        int v0_101 = (v0_94 * 31);
        int v2_100 = this.timeLineTypeName;
        if (v2_100 != 0) {
            v2_0 = v2_100.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_22;
        int v0_10 = ((v0_101 + v2_0) * 31);
        int v2_12 = this.createdTime;
        if (v2_12 != 0) {
            v2_22 = v2_12.hashCode();
        } else {
            v2_22 = 0;
        }
        int v2_44;
        int v0_32 = ((v0_10 + v2_22) * 31);
        int v2_34 = this.remark;
        if (v2_34 != 0) {
            v2_44 = v2_34.hashCode();
        } else {
            v2_44 = 0;
        }
        int v2_66;
        int v0_54 = ((v0_32 + v2_44) * 31);
        int v2_56 = this.title;
        if (v2_56 != 0) {
            v2_66 = v2_56.hashCode();
        } else {
            v2_66 = 0;
        }
        int v2_88;
        int v0_76 = ((v0_54 + v2_66) * 31);
        int v2_78 = this.content;
        if (v2_78 != 0) {
            v2_88 = v2_78.hashCode();
        } else {
            v2_88 = 0;
        }
        int v2_93;
        int v0_96 = ((v0_76 + v2_88) * 31);
        int v2_92 = this.userName;
        if (v2_92 != 0) {
            v2_93 = v2_92.hashCode();
        } else {
            v2_93 = 0;
        }
        int v2_95;
        int v0_98 = ((v0_96 + v2_93) * 31);
        int v2_94 = this.modifyDetail;
        if (v2_94 != 0) {
            v2_95 = v2_94.hashCode();
        } else {
            v2_95 = 0;
        }
        int v2_97;
        int v0_100 = ((v0_98 + v2_95) * 31);
        int v2_96 = this.callDuration;
        if (v2_96 != 0) {
            v2_97 = v2_96.hashCode();
        } else {
            v2_97 = 0;
        }
        int v2_99;
        int v0_103 = ((v0_100 + v2_97) * 31);
        int v2_98 = this.recordFile;
        if (v2_98 != 0) {
            v2_99 = v2_98.hashCode();
        } else {
            v2_99 = 0;
        }
        int v2_102;
        int v0_105 = ((v0_103 + v2_99) * 31);
        int v2_101 = this.talkerDetailUrl;
        if (v2_101 != 0) {
            v2_102 = v2_101.hashCode();
        } else {
            v2_102 = 0;
        }
        int v2_104;
        int v0_107 = ((v0_105 + v2_102) * 31);
        int v2_103 = this.wechatId;
        if (v2_103 != 0) {
            v2_104 = v2_103.hashCode();
        } else {
            v2_104 = 0;
        }
        int v2_106;
        int v0_109 = ((v0_107 + v2_104) * 31);
        int v2_105 = this.talker;
        if (v2_105 != 0) {
            v2_106 = v2_105.hashCode();
        } else {
            v2_106 = 0;
        }
        int v2_108;
        int v0_111 = ((v0_109 + v2_106) * 31);
        int v2_107 = this.startTime;
        if (v2_107 != 0) {
            v2_108 = v2_107.hashCode();
        } else {
            v2_108 = 0;
        }
        int v2_1;
        int v0_113 = ((v0_111 + v2_108) * 31);
        int v2_109 = this.endTime;
        if (v2_109 != 0) {
            v2_1 = v2_109.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_113 + v2_1) * 31);
        int v2_2 = this.sensitiveWord;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_4 = ((v0_2 + v2_3) * 31);
        int v2_4 = this.showRecord;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_6 = ((v0_4 + v2_5) * 31);
        int v2_6 = this.userId;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_9 = ((v0_6 + v2_7) * 31);
        int v2_8 = this.summary;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_12 = ((v0_9 + v2_9) * 31);
        int v2_10 = this.callUrl;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_14;
        int v0_14 = ((v0_12 + v2_11) * 31);
        int v2_13 = this.callDurationDesc;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_16 = ((v0_14 + v2_14) * 31);
        int v2_15 = this.callDurationStr;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_18;
        int v0_18 = ((v0_16 + v2_16) * 31);
        int v2_17 = this.callDirection;
        if (v2_17 != 0) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        int v2_20;
        int v0_20 = ((v0_18 + v2_18) * 31);
        int v2_19 = this.id;
        if (v2_19 != 0) {
            v2_20 = v2_19.hashCode();
        } else {
            v2_20 = 0;
        }
        int v2_23;
        int v0_22 = ((v0_20 + v2_20) * 31);
        int v2_21 = this.ai;
        if (v2_21 != 0) {
            v2_23 = v2_21.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v0_24 = ((v0_22 + v2_23) * 31);
        int v2_24 = this.remarkRecord;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_27;
        int v0_26 = ((v0_24 + v2_25) * 31);
        int v2_26 = this.msgId;
        if (v2_26 != 0) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v2_29;
        int v0_28 = ((v0_26 + v2_27) * 31);
        int v2_28 = this.hideHourTime;
        if (v2_28 != 0) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        int v2_31;
        int v0_31 = ((v0_28 + v2_29) * 31);
        int v2_30 = this.modifyBeforeName;
        if (v2_30 != 0) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        int v2_33;
        int v0_34 = ((v0_31 + v2_31) * 31);
        int v2_32 = this.modifyAfterName;
        if (v2_32 != 0) {
            v2_33 = v2_32.hashCode();
        } else {
            v2_33 = 0;
        }
        int v2_36;
        int v0_36 = ((v0_34 + v2_33) * 31);
        int v2_35 = this.timeLineShow;
        if (v2_35 != 0) {
            v2_36 = v2_35.hashCode();
        } else {
            v2_36 = 0;
        }
        int v2_38;
        int v0_38 = ((v0_36 + v2_36) * 31);
        int v2_37 = this.customerName;
        if (v2_37 != 0) {
            v2_38 = v2_37.hashCode();
        } else {
            v2_38 = 0;
        }
        int v2_40;
        int v0_40 = ((v0_38 + v2_38) * 31);
        int v2_39 = this.keyword;
        if (v2_39 != 0) {
            v2_40 = v2_39.hashCode();
        } else {
            v2_40 = 0;
        }
        int v2_42;
        int v0_42 = ((v0_40 + v2_40) * 31);
        int v2_41 = this.friendNickName;
        if (v2_41 != 0) {
            v2_42 = v2_41.hashCode();
        } else {
            v2_42 = 0;
        }
        int v2_45;
        int v0_44 = ((v0_42 + v2_42) * 31);
        int v2_43 = this.refStatusMsg;
        if (v2_43 != 0) {
            v2_45 = v2_43.hashCode();
        } else {
            v2_45 = 0;
        }
        int v2_47;
        int v0_46 = ((v0_44 + v2_45) * 31);
        int v2_46 = this.errMsg;
        if (v2_46 != 0) {
            v2_47 = v2_46.hashCode();
        } else {
            v2_47 = 0;
        }
        int v2_49;
        int v0_48 = ((v0_46 + v2_47) * 31);
        int v2_48 = this.label;
        if (v2_48 != 0) {
            v2_49 = v2_48.hashCode();
        } else {
            v2_49 = 0;
        }
        int v2_51;
        int v0_50 = ((v0_48 + v2_49) * 31);
        int v2_50 = this.status;
        if (v2_50 != 0) {
            v2_51 = v2_50.hashCode();
        } else {
            v2_51 = 0;
        }
        int v2_53;
        int v0_53 = ((v0_50 + v2_51) * 31);
        int v2_52 = this.atUserNames;
        if (v2_52 != 0) {
            v2_53 = v2_52.hashCode();
        } else {
            v2_53 = 0;
        }
        int v2_55;
        int v0_56 = ((v0_53 + v2_53) * 31);
        int v2_54 = this.fileV;
        if (v2_54 != 0) {
            v2_55 = v2_54.hashCode();
        } else {
            v2_55 = 0;
        }
        int v2_58;
        int v0_58 = ((v0_56 + v2_55) * 31);
        int v2_57 = this.imagesNum;
        if (v2_57 != 0) {
            v2_58 = v2_57.hashCode();
        } else {
            v2_58 = 0;
        }
        int v2_60;
        int v0_60 = ((v0_58 + v2_58) * 31);
        int v2_59 = this.voiceCallsNum;
        if (v2_59 != 0) {
            v2_60 = v2_59.hashCode();
        } else {
            v2_60 = 0;
        }
        int v2_62;
        int v0_62 = ((v0_60 + v2_60) * 31);
        int v2_61 = this.videoCallsNum;
        if (v2_61 != 0) {
            v2_62 = v2_61.hashCode();
        } else {
            v2_62 = 0;
        }
        int v2_64;
        int v0_64 = ((v0_62 + v2_62) * 31);
        int v2_63 = this.redPacketsNum;
        if (v2_63 != 0) {
            v2_64 = v2_63.hashCode();
        } else {
            v2_64 = 0;
        }
        int v2_67;
        int v0_66 = ((v0_64 + v2_64) * 31);
        int v2_65 = this.transferNum;
        if (v2_65 != 0) {
            v2_67 = v2_65.hashCode();
        } else {
            v2_67 = 0;
        }
        int v2_69;
        int v0_68 = ((v0_66 + v2_67) * 31);
        int v2_68 = this.transferAmount;
        if (v2_68 != 0) {
            v2_69 = v2_68.hashCode();
        } else {
            v2_69 = 0;
        }
        int v2_71;
        int v0_70 = ((v0_68 + v2_69) * 31);
        int v2_70 = this.videoNum;
        if (v2_70 != 0) {
            v2_71 = v2_70.hashCode();
        } else {
            v2_71 = 0;
        }
        int v2_73;
        int v0_72 = ((v0_70 + v2_71) * 31);
        int v2_72 = this.voiceNum;
        if (v2_72 != 0) {
            v2_73 = v2_72.hashCode();
        } else {
            v2_73 = 0;
        }
        int v2_75;
        int v0_75 = ((v0_72 + v2_73) * 31);
        int v2_74 = this.sendLocationNum;
        if (v2_74 != 0) {
            v2_75 = v2_74.hashCode();
        } else {
            v2_75 = 0;
        }
        int v2_77;
        int v0_78 = ((v0_75 + v2_75) * 31);
        int v2_76 = this.visitingCard;
        if (v2_76 != 0) {
            v2_77 = v2_76.hashCode();
        } else {
            v2_77 = 0;
        }
        int v2_80;
        int v0_80 = ((v0_78 + v2_77) * 31);
        int v2_79 = this.fileNum;
        if (v2_79 != 0) {
            v2_80 = v2_79.hashCode();
        } else {
            v2_80 = 0;
        }
        int v2_82;
        int v0_82 = ((v0_80 + v2_80) * 31);
        int v2_81 = this.collateNum;
        if (v2_81 != 0) {
            v2_82 = v2_81.hashCode();
        } else {
            v2_82 = 0;
        }
        int v2_84;
        int v0_84 = ((v0_82 + v2_82) * 31);
        int v2_83 = this.linkNum;
        if (v2_83 != 0) {
            v2_84 = v2_83.hashCode();
        } else {
            v2_84 = 0;
        }
        int v2_86;
        int v0_86 = ((v0_84 + v2_84) * 31);
        int v2_85 = this.docmsgNum;
        if (v2_85 != 0) {
            v2_86 = v2_85.hashCode();
        } else {
            v2_86 = 0;
        }
        int v2_89;
        int v0_88 = ((v0_86 + v2_86) * 31);
        int v2_87 = this.meetingNum;
        if (v2_87 != 0) {
            v2_89 = v2_87.hashCode();
        } else {
            v2_89 = 0;
        }
        int v2_91;
        int v0_90 = ((v0_88 + v2_89) * 31);
        int v2_90 = this.voteNum;
        if (v2_90 != 0) {
            v2_91 = v2_90.hashCode();
        } else {
            v2_91 = 0;
        }
        int v0_92 = ((v0_90 + v2_91) * 31);
        Integer v3_1 = this.todoNum;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_92 + v1);
    }

    public String toString()
    {
        String v1_0 = this.timeLineType;
        String v2_17 = this.timeLineTypeName;
        Integer v3_20 = this.createdTime;
        Integer v4_20 = this.remark;
        String v5 = this.title;
        String v6 = this.content;
        String v7 = this.userName;
        java.util.List v8 = this.modifyDetail;
        Integer v9 = this.callDuration;
        String v10 = this.recordFile;
        String v11 = this.talkerDetailUrl;
        String v12 = this.wechatId;
        String v13 = this.talker;
        String v14 = this.startTime;
        String v16 = this.endTime;
        String v17 = this.sensitiveWord;
        String v18 = this.showRecord;
        String v19 = this.userId;
        String v20 = this.summary;
        String v21 = this.callUrl;
        String v22 = this.callDurationDesc;
        String v23 = this.callDurationStr;
        Integer v24 = this.callDirection;
        String v25 = this.id;
        Integer v26 = this.ai;
        String v27 = this.remarkRecord;
        String v28 = this.msgId;
        String v29 = this.hideHourTime;
        String v30 = this.modifyBeforeName;
        String v31 = this.modifyAfterName;
        String v32 = this.timeLineShow;
        String v33 = this.customerName;
        String v34 = this.keyword;
        String v35 = this.friendNickName;
        String v36 = this.refStatusMsg;
        String v37 = this.errMsg;
        String v38 = this.label;
        String v39 = this.status;
        java.util.List v40 = this.atUserNames;
        java.util.List v41 = this.fileV;
        Integer v42 = this.imagesNum;
        Integer v43 = this.voiceCallsNum;
        Integer v44 = this.videoCallsNum;
        Integer v45 = this.redPacketsNum;
        Integer v46 = this.transferNum;
        String v47 = this.transferAmount;
        Integer v48 = this.videoNum;
        Integer v49 = this.voiceNum;
        Integer v50 = this.sendLocationNum;
        Integer v51 = this.visitingCard;
        Integer v52 = this.fileNum;
        Integer v53 = this.collateNum;
        Integer v54 = this.linkNum;
        Integer v55 = this.docmsgNum;
        Integer v56 = this.meetingNum;
        Integer v58_1 = this.todoNum;
        Integer v57 = this.voteNum;
        String v0_2 = new StringBuilder("TimeLineBean(timeLineType=");
        v0_2.append(v1_0);
        v0_2.append(", timeLineTypeName=");
        v0_2.append(v2_17);
        v0_2.append(", createdTime=");
        qq0.x(v0_2, v3_20, ", remark=", v4_20, ", title=");
        qq0.x(v0_2, v5, ", content=", v6, ", userName=");
        v0_2.append(v7);
        v0_2.append(", modifyDetail=");
        v0_2.append(v8);
        v0_2.append(", callDuration=");
        qq0.u(v0_2, v9, ", recordFile=", v10, ", talkerDetailUrl=");
        qq0.x(v0_2, v11, ", wechatId=", v12, ", talker=");
        qq0.x(v0_2, v13, ", startTime=", v14, ", endTime=");
        qq0.x(v0_2, v16, ", sensitiveWord=", v17, ", showRecord=");
        qq0.x(v0_2, v18, ", userId=", v19, ", summary=");
        qq0.x(v0_2, v20, ", callUrl=", v21, ", callDurationDesc=");
        qq0.x(v0_2, v22, ", callDurationStr=", v23, ", callDirection=");
        qq0.u(v0_2, v24, ", id=", v25, ", ai=");
        qq0.u(v0_2, v26, ", remarkRecord=", v27, ", msgId=");
        qq0.x(v0_2, v28, ", hideHourTime=", v29, ", modifyBeforeName=");
        qq0.x(v0_2, v30, ", modifyAfterName=", v31, ", timeLineShow=");
        qq0.x(v0_2, v32, ", customerName=", v33, ", keyword=");
        qq0.x(v0_2, v34, ", friendNickName=", v35, ", refStatusMsg=");
        qq0.x(v0_2, v36, ", errMsg=", v37, ", label=");
        qq0.x(v0_2, v38, ", status=", v39, ", atUserNames=");
        v0_2.append(v40);
        v0_2.append(", fileV=");
        v0_2.append(v41);
        v0_2.append(", imagesNum=");
        s12.x(v0_2, v42, ", voiceCallsNum=", v43, ", videoCallsNum=");
        s12.x(v0_2, v44, ", redPacketsNum=", v45, ", transferNum=");
        qq0.u(v0_2, v46, ", transferAmount=", v47, ", videoNum=");
        s12.x(v0_2, v48, ", voiceNum=", v49, ", sendLocationNum=");
        s12.x(v0_2, v50, ", visitingCard=", v51, ", fileNum=");
        s12.x(v0_2, v52, ", collateNum=", v53, ", linkNum=");
        s12.x(v0_2, v54, ", docmsgNum=", v55, ", meetingNum=");
        s12.x(v0_2, v56, ", voteNum=", v57, ", todoNum=");
        v0_2.append(v58_1);
        v0_2.append(")");
        return v0_2.toString();
    }
}
