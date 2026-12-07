package com.yunke.repository.model;
public final class TiktokTaskConfigModel {
    private int ageGroupMax;
    private int ageGroupMin;
    private int ageGroupSwitch;
    private int commentAiSwitch;
    private int commentDay;
    private int commentFilterSwitch;
    private int commentSwitch;
    private java.util.List comments;
    private String consumedPoints;
    private String customerCount;
    private int directMsgAiSwitch;
    private int directMsgSwitch;
    private java.util.List directMsgs;
    private int executeFrequencyMax;
    private int executeFrequencyMin;
    private int filterAdsSponsor;
    private int filterExecutedSwitch;
    private int followFrequency;
    private int followMax;
    private String follower;
    private String followerDelta;
    private int followerDeltaType;
    private int followerMin;
    private int followerMinSwitch;
    private boolean generateReply;
    private int huntingZone;
    private String id;
    private String identity;
    private String industry;
    private int industryStrategy;
    private java.util.List keywords;
    private int likeFrequency;
    private java.util.List locations;
    private int messageFrequency;
    private int pmMethod;
    private String pmScript;
    private String position;
    private int publicationDay;
    private int replyFrequency;
    private int searchContentType;
    private int searchSortCriteria;
    private int sex;
    private int skipAuthorSwitch;
    private int source;
    private String style;
    private String taskId;
    private int todayCustomerCount;
    private int todayFollowMax;
    private int todayMatch;
    private String type;

    public TiktokTaskConfigModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 262143, 0);
        return;
    }

    public TiktokTaskConfigModel(String p17, int p18, String p19, String p20, int p21, String p22, int p23, String p24, String p25, String p26, String p27, String p28, String p29, int p30, int p31, int p32, int p33, int p34, int p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42, int p43, int p44, int p45, int p46, int p47, int p48, java.util.List p49, java.util.List p50, int p51, int p52, int p53, int p54, int p55, int p56, int p57, String p58, boolean p59, int p60, String p61, int p62, int p63, int p64, java.util.List p65, java.util.List p66)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "customerCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "followerDelta");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "consumedPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "industry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "style");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "position");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "locations");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "pmScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "comments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p66, "directMsgs");
        com.yunke.repository.model.TiktokTaskConfigModel v0_16 = ;
v0_16.customerCount = p17;
        v0_16.todayCustomerCount = p18;
        v0_16.follower = p19;
        v0_16.followerDelta = p20;
        v0_16.followerDeltaType = p21;
        v0_16.consumedPoints = p22;
        v0_16.source = p23;
        v0_16.id = p24;
        v0_16.type = p25;
        v0_16.industry = p26;
        v0_16.identity = p27;
        v0_16.style = p28;
        v0_16.position = p29;
        v0_16.publicationDay = p30;
        v0_16.commentDay = p31;
        v0_16.followMax = p32;
        v0_16.todayMatch = p33;
        v0_16.skipAuthorSwitch = p34;
        v0_16.filterExecutedSwitch = p35;
        v0_16.filterAdsSponsor = p36;
        v0_16.followerMinSwitch = p37;
        v0_16.followerMin = p38;
        v0_16.ageGroupSwitch = p39;
        v0_16.ageGroupMin = p40;
        v0_16.ageGroupMax = p41;
        v0_16.directMsgSwitch = p42;
        v0_16.sex = p43;
        v0_16.searchContentType = p44;
        v0_16.huntingZone = p45;
        v0_16.searchSortCriteria = p46;
        v0_16.commentSwitch = p47;
        v0_16.commentFilterSwitch = p48;
        v0_16.keywords = p49;
        v0_16.locations = p50;
        v0_16.todayFollowMax = p51;
        v0_16.likeFrequency = p52;
        v0_16.replyFrequency = p53;
        v0_16.followFrequency = p54;
        v0_16.messageFrequency = p55;
        v0_16.executeFrequencyMin = p56;
        v0_16.executeFrequencyMax = p57;
        v0_16.taskId = p58;
        v0_16.generateReply = p59;
        v0_16.pmMethod = p60;
        v0_16.pmScript = p61;
        v0_16.commentAiSwitch = p62;
        v0_16.industryStrategy = p63;
        v0_16.directMsgAiSwitch = p64;
        v0_16.comments = p65;
        v0_16.directMsgs = p66;
        return;
    }

    public synthetic TiktokTaskConfigModel(String p45, int p46, String p47, String p48, int p49, String p50, int p51, String p52, String p53, String p54, String p55, String p56, String p57, int p58, int p59, int p60, int p61, int p62, int p63, int p64, int p65, int p66, int p67, int p68, int p69, int p70, int p71, int p72, int p73, int p74, int p75, int p76, java.util.List p77, java.util.List p78, int p79, int p80, int p81, int p82, int p83, int p84, int p85, String p86, boolean p87, int p88, String p89, int p90, int p91, int p92, java.util.List p93, java.util.List p94, int p95, int p96, kotlin.jvm.internal.DefaultConstructorMarker p97)
    {
        int v2_4;
        String v3 = "0";
        if ((p95 & 1) == 0) {
            v2_4 = p45;
        } else {
            v2_4 = "0";
        }
        int v4_0;
        if ((p95 & 2) == 0) {
            v4_0 = p46;
        } else {
            v4_0 = 0;
        }
        String v6_1;
        if ((p95 & 4) == 0) {
            v6_1 = p47;
        } else {
            v6_1 = "0";
        }
        String v7_1;
        if ((p95 & 8) == 0) {
            v7_1 = p48;
        } else {
            v7_1 = "0";
        }
        int v8_1;
        if ((p95 & 16) == 0) {
            v8_1 = p49;
        } else {
            v8_1 = 0;
        }
        if ((p95 & 32) == 0) {
            v3 = p50;
        }
        int v9_2;
        if ((p95 & 64) == 0) {
            v9_2 = p51;
        } else {
            v9_2 = 1;
        }
        String v11_1;
        String v12 = "";
        if ((p95 & 128) == 0) {
            v11_1 = p52;
        } else {
            v11_1 = "";
        }
        String v13_1;
        if ((p95 & 256) == 0) {
            v13_1 = p53;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p95 & 512) == 0) {
            v14_1 = p54;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p95 & 1024) == 0) {
            v15_1 = p55;
        } else {
            v15_1 = "";
        }
        String v5_1;
        if ((p95 & 2048) == 0) {
            v5_1 = p56;
        } else {
            v5_1 = "";
        }
        String v10_1;
        if ((p95 & 4096) == 0) {
            v10_1 = p57;
        } else {
            v10_1 = "";
        }
        int v2_6;
        p97 = v2_4;
        int v16 = -1;
        if ((p95 & 8192) == 0) {
            v2_6 = p58;
        } else {
            v2_6 = -1;
        }
        int v47_2 = v2_6;
        if ((p95 & 16384) == 0) {
            v16 = p59;
        }
        int v17_1;
        if ((p95 & 32768) == 0) {
            v17_1 = p60;
        } else {
            v17_1 = 500;
        }
        int v19_1;
        if ((p95 & 65536) == 0) {
            v19_1 = p61;
        } else {
            v19_1 = 0;
        }
        int v20_2;
        if ((p95 & 131072) == 0) {
            v20_2 = p62;
        } else {
            v20_2 = 1;
        }
        int v21_2;
        if ((p95 & 262144) == 0) {
            v21_2 = p63;
        } else {
            v21_2 = 1;
        }
        int v22_2;
        if ((p95 & 524288) == 0) {
            v22_2 = p64;
        } else {
            v22_2 = 1;
        }
        int v23_2;
        if ((p95 & 1048576) == 0) {
            v23_2 = p65;
        } else {
            v23_2 = 0;
        }
        int v24_2;
        if ((p95 & 2097152) == 0) {
            v24_2 = p66;
        } else {
            v24_2 = 0;
        }
        int v25_2;
        if ((p95 & 4194304) == 0) {
            v25_2 = p67;
        } else {
            v25_2 = 0;
        }
        int v26_2;
        if ((p95 & 8388608) == 0) {
            v26_2 = p68;
        } else {
            v26_2 = 0;
        }
        int v27_2;
        if ((p95 & 16777216) == 0) {
            v27_2 = p69;
        } else {
            v27_2 = 0;
        }
        int v28_2;
        if ((p95 & 33554432) == 0) {
            v28_2 = p70;
        } else {
            v28_2 = 0;
        }
        int v29_2;
        if ((p95 & 67108864) == 0) {
            v29_2 = p71;
        } else {
            v29_2 = 0;
        }
        int v30_2;
        if ((p95 & 134217728) == 0) {
            v30_2 = p72;
        } else {
            v30_2 = 0;
        }
        int v31_2;
        if ((p95 & 268435456) == 0) {
            v31_2 = p73;
        } else {
            v31_2 = 0;
        }
        int v32_2;
        if ((p95 & 536870912) == 0) {
            v32_2 = p74;
        } else {
            v32_2 = 0;
        }
        int v33_2;
        if ((p95 & 1073741824) == 0) {
            v33_2 = p75;
        } else {
            v33_2 = 0;
        }
        int v0_2;
        if ((p95 & -2147483648) == 0) {
            v0_2 = p76;
        } else {
            v0_2 = 1;
        }
        java.util.List v34_2;
        if ((p96 & 1) == 0) {
            v34_2 = p77;
        } else {
            v34_2 = new java.util.ArrayList();
        }
        java.util.List v35_1;
        if ((p96 & 2) == 0) {
            v35_1 = p78;
        } else {
            v35_1 = new java.util.ArrayList();
        }
        int v36_1;
        if ((p96 & 4) == 0) {
            v36_1 = p79;
        } else {
            v36_1 = 10;
        }
        int v37_1;
        int v38 = 2;
        if ((p96 & 8) == 0) {
            v37_1 = p80;
        } else {
            v37_1 = 2;
        }
        int v39_1;
        if ((p96 & 16) == 0) {
            v39_1 = p81;
        } else {
            v39_1 = 1;
        }
        int v40_1;
        int v41 = 3;
        if ((p96 & 32) == 0) {
            v40_1 = p82;
        } else {
            v40_1 = 3;
        }
        int v42_1;
        if ((p96 & 64) == 0) {
            v42_1 = p83;
        } else {
            v42_1 = 3;
        }
        if ((p96 & 128) == 0) {
            v41 = p84;
        }
        int v2_2;
        if ((p96 & 256) == 0) {
            v2_2 = p85;
        } else {
            v2_2 = 5;
        }
        int v0_4;
        String v49_1 = v0_2;
        if ((p96 & 512) == 0) {
            v0_4 = p86;
        } else {
            v0_4 = "";
        }
        int v0_6;
        int v50_1 = v0_4;
        if ((p96 & 1024) == 0) {
            v0_6 = p87;
        } else {
            v0_6 = 0;
        }
        int v0_8;
        com.yunke.repository.model.TiktokTaskConfigModel v45_1 = v0_6;
        if ((p96 & 2048) == 0) {
            v0_8 = p88;
        } else {
            v0_8 = 2;
        }
        String v51_1 = v0_8;
        if ((p96 & 4096) == 0) {
            v12 = p89;
        }
        int v0_11;
        if ((p96 & 8192) == 0) {
            v0_11 = p90;
        } else {
            v0_11 = 2;
        }
        int v0_13;
        int v52_1 = v0_11;
        if ((p96 & 16384) == 0) {
            v0_13 = p91;
        } else {
            v0_13 = 1;
        }
        if ((p96 & 32768) == 0) {
            v38 = p92;
        }
        java.util.List v18_1;
        if ((p96 & 65536) == 0) {
            v18_1 = p93;
        } else {
            v18_1 = new java.util.ArrayList();
        }
        java.util.List v95_1;
        if ((p96 & 131072) == 0) {
            v95_1 = p94;
        } else {
            v95_1 = new java.util.ArrayList();
        }
        this(p97, v4_0, v6_1, v7_1, v8_1, v3, v9_2, v11_1, v13_1, v14_1, v15_1, v5_1, v10_1, v47_2, v16, v17_1, v19_1, v20_2, v21_2, v22_2, v23_2, v24_2, v25_2, v26_2, v27_2, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v49_1, v34_2, v35_1, v36_1, v37_1, v39_1, v40_1, v42_1, v41, v2_2, v50_1, v45_1, v51_1, v12, v52_1, v0_13, v38, v18_1, v95_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokTaskConfigModel copy$default(com.yunke.repository.model.TiktokTaskConfigModel p20, String p21, int p22, String p23, String p24, int p25, String p26, int p27, String p28, String p29, String p30, String p31, String p32, String p33, int p34, int p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42, int p43, int p44, int p45, int p46, int p47, int p48, int p49, int p50, int p51, int p52, java.util.List p53, java.util.List p54, int p55, int p56, int p57, int p58, int p59, int p60, int p61, String p62, boolean p63, int p64, String p65, int p66, int p67, int p68, java.util.List p69, java.util.List p70, int p71, int p72, Object p73)
    {
        int v3_1;
        if ((p71 & 1) == 0) {
            v3_1 = p21;
        } else {
            v3_1 = p20.customerCount;
        }
        int v4_0;
        if ((p71 & 2) == 0) {
            v4_0 = p22;
        } else {
            v4_0 = p20.todayCustomerCount;
        }
        String v5_1;
        if ((p71 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = p20.follower;
        }
        String v6_1;
        if ((p71 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p20.followerDelta;
        }
        int v7_1;
        if ((p71 & 16) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = p20.followerDeltaType;
        }
        String v8_1;
        if ((p71 & 32) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = p20.consumedPoints;
        }
        int v9_1;
        if ((p71 & 64) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p20.source;
        }
        String v10_1;
        if ((p71 & 128) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = p20.id;
        }
        String v11_1;
        if ((p71 & 256) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p20.type;
        }
        String v12_1;
        if ((p71 & 512) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = p20.industry;
        }
        String v13_1;
        if ((p71 & 1024) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p20.identity;
        }
        String v14_1;
        if ((p71 & 2048) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p20.style;
        }
        String v15_1;
        if ((p71 & 4096) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p20.position;
        }
        int v3_3;
        if ((p71 & 8192) == 0) {
            v3_3 = p34;
        } else {
            v3_3 = p20.publicationDay;
        }
        int v3_5;
        if ((p71 & 16384) == 0) {
            v3_5 = p35;
        } else {
            v3_5 = p20.commentDay;
        }
        java.util.List v1_37;
        if ((p71 & 32768) == 0) {
            v1_37 = p36;
        } else {
            v1_37 = p20.followMax;
        }
        java.util.List v1_38;
        if ((p71 & 65536) == 0) {
            v1_38 = p37;
        } else {
            v1_38 = p20.todayMatch;
        }
        java.util.List v1_39;
        if ((p71 & 131072) == 0) {
            v1_39 = p38;
        } else {
            v1_39 = p20.skipAuthorSwitch;
        }
        java.util.List v1_40;
        if ((p71 & 262144) == 0) {
            v1_40 = p39;
        } else {
            v1_40 = p20.filterExecutedSwitch;
        }
        java.util.List v1_41;
        if ((p71 & 524288) == 0) {
            v1_41 = p40;
        } else {
            v1_41 = p20.filterAdsSponsor;
        }
        java.util.List v1_42;
        if ((p71 & 1048576) == 0) {
            v1_42 = p41;
        } else {
            v1_42 = p20.followerMinSwitch;
        }
        java.util.List v1_1;
        if ((p71 & 2097152) == 0) {
            v1_1 = p42;
        } else {
            v1_1 = p20.followerMin;
        }
        java.util.List v1_2;
        if ((p71 & 4194304) == 0) {
            v1_2 = p43;
        } else {
            v1_2 = p20.ageGroupSwitch;
        }
        java.util.List v1_3;
        if ((p71 & 8388608) == 0) {
            v1_3 = p44;
        } else {
            v1_3 = p20.ageGroupMin;
        }
        java.util.List v1_4;
        if ((p71 & 16777216) == 0) {
            v1_4 = p45;
        } else {
            v1_4 = p20.ageGroupMax;
        }
        java.util.List v1_5;
        if ((p71 & 33554432) == 0) {
            v1_5 = p46;
        } else {
            v1_5 = p20.directMsgSwitch;
        }
        java.util.List v1_6;
        if ((p71 & 67108864) == 0) {
            v1_6 = p47;
        } else {
            v1_6 = p20.sex;
        }
        java.util.List v1_7;
        if ((p71 & 134217728) == 0) {
            v1_7 = p48;
        } else {
            v1_7 = p20.searchContentType;
        }
        java.util.List v1_8;
        if ((p71 & 268435456) == 0) {
            v1_8 = p49;
        } else {
            v1_8 = p20.huntingZone;
        }
        java.util.List v1_9;
        if ((p71 & 536870912) == 0) {
            v1_9 = p50;
        } else {
            v1_9 = p20.searchSortCriteria;
        }
        java.util.List v1_10;
        if ((p71 & 1073741824) == 0) {
            v1_10 = p51;
        } else {
            v1_10 = p20.commentSwitch;
        }
        java.util.List v1_11;
        if ((p71 & -2147483648) == 0) {
            v1_11 = p52;
        } else {
            v1_11 = p20.commentFilterSwitch;
        }
        java.util.List v1_12;
        if ((p72 & 1) == 0) {
            v1_12 = p53;
        } else {
            v1_12 = p20.keywords;
        }
        java.util.List v1_13;
        if ((p72 & 2) == 0) {
            v1_13 = p54;
        } else {
            v1_13 = p20.locations;
        }
        java.util.List v1_14;
        if ((p72 & 4) == 0) {
            v1_14 = p55;
        } else {
            v1_14 = p20.todayFollowMax;
        }
        java.util.List v1_15;
        if ((p72 & 8) == 0) {
            v1_15 = p56;
        } else {
            v1_15 = p20.likeFrequency;
        }
        java.util.List v1_16;
        if ((p72 & 16) == 0) {
            v1_16 = p57;
        } else {
            v1_16 = p20.replyFrequency;
        }
        java.util.List v1_17;
        if ((p72 & 32) == 0) {
            v1_17 = p58;
        } else {
            v1_17 = p20.followFrequency;
        }
        java.util.List v1_18;
        if ((p72 & 64) == 0) {
            v1_18 = p59;
        } else {
            v1_18 = p20.messageFrequency;
        }
        java.util.List v1_20;
        if ((p72 & 128) == 0) {
            v1_20 = p60;
        } else {
            v1_20 = p20.executeFrequencyMin;
        }
        java.util.List v1_22;
        if ((p72 & 256) == 0) {
            v1_22 = p61;
        } else {
            v1_22 = p20.executeFrequencyMax;
        }
        java.util.List v1_24;
        if ((p72 & 512) == 0) {
            v1_24 = p62;
        } else {
            v1_24 = p20.taskId;
        }
        java.util.List v1_26;
        if ((p72 & 1024) == 0) {
            v1_26 = p63;
        } else {
            v1_26 = p20.generateReply;
        }
        java.util.List v1_28;
        if ((p72 & 2048) == 0) {
            v1_28 = p64;
        } else {
            v1_28 = p20.pmMethod;
        }
        java.util.List v1_30;
        if ((p72 & 4096) == 0) {
            v1_30 = p65;
        } else {
            v1_30 = p20.pmScript;
        }
        java.util.List v1_32;
        if ((p72 & 8192) == 0) {
            v1_32 = p66;
        } else {
            v1_32 = p20.commentAiSwitch;
        }
        java.util.List v1_34;
        if ((p72 & 16384) == 0) {
            v1_34 = p67;
        } else {
            v1_34 = p20.industryStrategy;
        }
        java.util.List v1_35;
        if ((p72 & 32768) == 0) {
            v1_35 = p68;
        } else {
            v1_35 = p20.directMsgAiSwitch;
        }
        java.util.List v1_36;
        if ((p72 & 65536) == 0) {
            v1_36 = p69;
        } else {
            v1_36 = p20.comments;
        }
        java.util.List v71_1;
        if ((p72 & 131072) == 0) {
            v71_1 = p70;
        } else {
            v71_1 = p20.directMsgs;
        }
        return p20.copy(v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_3, v3_5, v1_37, v1_38, v1_39, v1_40, v1_41, v1_42, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_16, v1_17, v1_18, v1_20, v1_22, v1_24, v1_26, v1_28, v1_30, v1_32, v1_34, v1_35, v1_36, v71_1);
    }

    public final String component1()
    {
        return this.customerCount;
    }

    public final String component10()
    {
        return this.industry;
    }

    public final String component11()
    {
        return this.identity;
    }

    public final String component12()
    {
        return this.style;
    }

    public final String component13()
    {
        return this.position;
    }

    public final int component14()
    {
        return this.publicationDay;
    }

    public final int component15()
    {
        return this.commentDay;
    }

    public final int component16()
    {
        return this.followMax;
    }

    public final int component17()
    {
        return this.todayMatch;
    }

    public final int component18()
    {
        return this.skipAuthorSwitch;
    }

    public final int component19()
    {
        return this.filterExecutedSwitch;
    }

    public final int component2()
    {
        return this.todayCustomerCount;
    }

    public final int component20()
    {
        return this.filterAdsSponsor;
    }

    public final int component21()
    {
        return this.followerMinSwitch;
    }

    public final int component22()
    {
        return this.followerMin;
    }

    public final int component23()
    {
        return this.ageGroupSwitch;
    }

    public final int component24()
    {
        return this.ageGroupMin;
    }

    public final int component25()
    {
        return this.ageGroupMax;
    }

    public final int component26()
    {
        return this.directMsgSwitch;
    }

    public final int component27()
    {
        return this.sex;
    }

    public final int component28()
    {
        return this.searchContentType;
    }

    public final int component29()
    {
        return this.huntingZone;
    }

    public final String component3()
    {
        return this.follower;
    }

    public final int component30()
    {
        return this.searchSortCriteria;
    }

    public final int component31()
    {
        return this.commentSwitch;
    }

    public final int component32()
    {
        return this.commentFilterSwitch;
    }

    public final java.util.List component33()
    {
        return this.keywords;
    }

    public final java.util.List component34()
    {
        return this.locations;
    }

    public final int component35()
    {
        return this.todayFollowMax;
    }

    public final int component36()
    {
        return this.likeFrequency;
    }

    public final int component37()
    {
        return this.replyFrequency;
    }

    public final int component38()
    {
        return this.followFrequency;
    }

    public final int component39()
    {
        return this.messageFrequency;
    }

    public final String component4()
    {
        return this.followerDelta;
    }

    public final int component40()
    {
        return this.executeFrequencyMin;
    }

    public final int component41()
    {
        return this.executeFrequencyMax;
    }

    public final String component42()
    {
        return this.taskId;
    }

    public final boolean component43()
    {
        return this.generateReply;
    }

    public final int component44()
    {
        return this.pmMethod;
    }

    public final String component45()
    {
        return this.pmScript;
    }

    public final int component46()
    {
        return this.commentAiSwitch;
    }

    public final int component47()
    {
        return this.industryStrategy;
    }

    public final int component48()
    {
        return this.directMsgAiSwitch;
    }

    public final java.util.List component49()
    {
        return this.comments;
    }

    public final int component5()
    {
        return this.followerDeltaType;
    }

    public final java.util.List component50()
    {
        return this.directMsgs;
    }

    public final String component6()
    {
        return this.consumedPoints;
    }

    public final int component7()
    {
        return this.source;
    }

    public final String component8()
    {
        return this.id;
    }

    public final String component9()
    {
        return this.type;
    }

    public final com.yunke.repository.model.TiktokTaskConfigModel copy(String p53, int p54, String p55, String p56, int p57, String p58, int p59, String p60, String p61, String p62, String p63, String p64, String p65, int p66, int p67, int p68, int p69, int p70, int p71, int p72, int p73, int p74, int p75, int p76, int p77, int p78, int p79, int p80, int p81, int p82, int p83, int p84, java.util.List p85, java.util.List p86, int p87, int p88, int p89, int p90, int p91, int p92, int p93, String p94, boolean p95, int p96, String p97, int p98, int p99, int p100, java.util.List p101, java.util.List p102)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "customerCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "follower");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "followerDelta");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "consumedPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p60, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p62, "industry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p63, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p64, "style");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "position");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p85, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p86, "locations");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p94, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p97, "pmScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p101, "comments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p102, "directMsgs");
        return new com.yunke.repository.model.TiktokTaskConfigModel(p53, p54, p55, p56, p57, p58, p59, p60, p61, p62, p63, p64, p65, p66, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77, p78, p79, p80, p81, p82, p83, p84, p85, p86, p87, p88, p89, p90, p91, p92, p93, p94, p95, p96, p97, p98, p99, p100, p101, p102);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokTaskConfigModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCount, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).customerCount)) {
                    if (this.todayCustomerCount == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).todayCustomerCount) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.follower, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).follower)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.followerDelta, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).followerDelta)) {
                                if (this.followerDeltaType == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).followerDeltaType) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.consumedPoints, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).consumedPoints)) {
                                        if (this.source == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).source) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).id)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).type)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.industry, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).industry)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.identity, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).identity)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.style, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).style)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).position)) {
                                                                    if (this.publicationDay == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).publicationDay) {
                                                                        if (this.commentDay == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).commentDay) {
                                                                            if (this.followMax == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).followMax) {
                                                                                if (this.todayMatch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).todayMatch) {
                                                                                    if (this.skipAuthorSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).skipAuthorSwitch) {
                                                                                        if (this.filterExecutedSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).filterExecutedSwitch) {
                                                                                            if (this.filterAdsSponsor == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).filterAdsSponsor) {
                                                                                                if (this.followerMinSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).followerMinSwitch) {
                                                                                                    if (this.followerMin == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).followerMin) {
                                                                                                        if (this.ageGroupSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).ageGroupSwitch) {
                                                                                                            if (this.ageGroupMin == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).ageGroupMin) {
                                                                                                                if (this.ageGroupMax == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).ageGroupMax) {
                                                                                                                    if (this.directMsgSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).directMsgSwitch) {
                                                                                                                        if (this.sex == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).sex) {
                                                                                                                            if (this.searchContentType == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).searchContentType) {
                                                                                                                                if (this.huntingZone == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).huntingZone) {
                                                                                                                                    if (this.searchSortCriteria == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).searchSortCriteria) {
                                                                                                                                        if (this.commentSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).commentSwitch) {
                                                                                                                                            if (this.commentFilterSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).commentFilterSwitch) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).keywords)) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.locations, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).locations)) {
                                                                                                                                                        if (this.todayFollowMax == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).todayFollowMax) {
                                                                                                                                                            if (this.likeFrequency == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).likeFrequency) {
                                                                                                                                                                if (this.replyFrequency == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).replyFrequency) {
                                                                                                                                                                    if (this.followFrequency == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).followFrequency) {
                                                                                                                                                                        if (this.messageFrequency == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).messageFrequency) {
                                                                                                                                                                            if (this.executeFrequencyMin == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).executeFrequencyMin) {
                                                                                                                                                                                if (this.executeFrequencyMax == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).executeFrequencyMax) {
                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).taskId)) {
                                                                                                                                                                                        if (this.generateReply == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).generateReply) {
                                                                                                                                                                                            if (this.pmMethod == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).pmMethod) {
                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pmScript, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).pmScript)) {
                                                                                                                                                                                                    if (this.commentAiSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).commentAiSwitch) {
                                                                                                                                                                                                        if (this.industryStrategy == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).industryStrategy) {
                                                                                                                                                                                                            if (this.directMsgAiSwitch == ((com.yunke.repository.model.TiktokTaskConfigModel) p5).directMsgAiSwitch) {
                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.comments, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).comments)) {
                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.directMsgs, ((com.yunke.repository.model.TiktokTaskConfigModel) p5).directMsgs)) {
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
            return 1;
        }
    }

    public final int getAgeGroupMax()
    {
        return this.ageGroupMax;
    }

    public final int getAgeGroupMin()
    {
        return this.ageGroupMin;
    }

    public final int getAgeGroupSwitch()
    {
        return this.ageGroupSwitch;
    }

    public final int getCommentAiSwitch()
    {
        return this.commentAiSwitch;
    }

    public final int getCommentDay()
    {
        return this.commentDay;
    }

    public final int getCommentFilterSwitch()
    {
        return this.commentFilterSwitch;
    }

    public final int getCommentSwitch()
    {
        return this.commentSwitch;
    }

    public final java.util.List getComments()
    {
        return this.comments;
    }

    public final String getConsumedPoints()
    {
        return this.consumedPoints;
    }

    public final String getCustomerCount()
    {
        return this.customerCount;
    }

    public final int getDirectMsgAiSwitch()
    {
        return this.directMsgAiSwitch;
    }

    public final int getDirectMsgSwitch()
    {
        return this.directMsgSwitch;
    }

    public final java.util.List getDirectMsgs()
    {
        return this.directMsgs;
    }

    public final int getExecuteFrequencyMax()
    {
        return this.executeFrequencyMax;
    }

    public final int getExecuteFrequencyMin()
    {
        return this.executeFrequencyMin;
    }

    public final int getFilterAdsSponsor()
    {
        return this.filterAdsSponsor;
    }

    public final int getFilterExecutedSwitch()
    {
        return this.filterExecutedSwitch;
    }

    public final int getFollowFrequency()
    {
        return this.followFrequency;
    }

    public final int getFollowMax()
    {
        return this.followMax;
    }

    public final String getFollower()
    {
        return this.follower;
    }

    public final String getFollowerDelta()
    {
        return this.followerDelta;
    }

    public final int getFollowerDeltaType()
    {
        return this.followerDeltaType;
    }

    public final int getFollowerMin()
    {
        return this.followerMin;
    }

    public final int getFollowerMinSwitch()
    {
        return this.followerMinSwitch;
    }

    public final boolean getGenerateReply()
    {
        return this.generateReply;
    }

    public final int getHuntingZone()
    {
        return this.huntingZone;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getIdentity()
    {
        return this.identity;
    }

    public final String getIndustry()
    {
        return this.industry;
    }

    public final int getIndustryStrategy()
    {
        return this.industryStrategy;
    }

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final int getLikeFrequency()
    {
        return this.likeFrequency;
    }

    public final java.util.List getLocations()
    {
        return this.locations;
    }

    public final int getMessageFrequency()
    {
        return this.messageFrequency;
    }

    public final int getPmMethod()
    {
        return this.pmMethod;
    }

    public final String getPmScript()
    {
        return this.pmScript;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final int getPublicationDay()
    {
        return this.publicationDay;
    }

    public final int getReplyFrequency()
    {
        return this.replyFrequency;
    }

    public final int getSearchContentType()
    {
        return this.searchContentType;
    }

    public final int getSearchSortCriteria()
    {
        return this.searchSortCriteria;
    }

    public final int getSex()
    {
        return this.sex;
    }

    public final int getSkipAuthorSwitch()
    {
        return this.skipAuthorSwitch;
    }

    public final int getSource()
    {
        return this.source;
    }

    public final String getStyle()
    {
        return this.style;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final int getTodayCustomerCount()
    {
        return this.todayCustomerCount;
    }

    public final int getTodayFollowMax()
    {
        return this.todayFollowMax;
    }

    public final int getTodayMatch()
    {
        return this.todayMatch;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_48 = ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.customerCount.hashCode() * 31) + Integer.hashCode(this.todayCustomerCount)) * 31) + this.follower.hashCode()) * 31) + this.followerDelta.hashCode()) * 31) + Integer.hashCode(this.followerDeltaType)) * 31) + this.consumedPoints.hashCode()) * 31) + Integer.hashCode(this.source)) * 31) + this.id.hashCode()) * 31) + this.type.hashCode()) * 31) + this.industry.hashCode()) * 31) + this.identity.hashCode()) * 31) + this.style.hashCode()) * 31) + this.position.hashCode()) * 31) + Integer.hashCode(this.publicationDay)) * 31) + Integer.hashCode(this.commentDay)) * 31) + Integer.hashCode(this.followMax)) * 31) + Integer.hashCode(this.todayMatch)) * 31) + Integer.hashCode(this.skipAuthorSwitch)) * 31) + Integer.hashCode(this.filterExecutedSwitch)) * 31) + Integer.hashCode(this.filterAdsSponsor)) * 31) + Integer.hashCode(this.followerMinSwitch)) * 31) + Integer.hashCode(this.followerMin)) * 31) + Integer.hashCode(this.ageGroupSwitch)) * 31) + Integer.hashCode(this.ageGroupMin)) * 31) + Integer.hashCode(this.ageGroupMax)) * 31) + Integer.hashCode(this.directMsgSwitch)) * 31) + Integer.hashCode(this.sex)) * 31) + Integer.hashCode(this.searchContentType)) * 31) + Integer.hashCode(this.huntingZone)) * 31) + Integer.hashCode(this.searchSortCriteria)) * 31) + Integer.hashCode(this.commentSwitch)) * 31) + Integer.hashCode(this.commentFilterSwitch)) * 31) + this.keywords.hashCode()) * 31) + this.locations.hashCode()) * 31) + Integer.hashCode(this.todayFollowMax)) * 31) + Integer.hashCode(this.likeFrequency)) * 31) + Integer.hashCode(this.replyFrequency)) * 31) + Integer.hashCode(this.followFrequency)) * 31) + Integer.hashCode(this.messageFrequency)) * 31) + Integer.hashCode(this.executeFrequencyMin)) * 31) + Integer.hashCode(this.executeFrequencyMax)) * 31) + this.taskId.hashCode());
        int v1_47 = this.generateReply;
        if (v1_47 != 0) {
            v1_47 = 1;
        }
        return ((((((((((((((((v0_48 * 31) + v1_47) * 31) + Integer.hashCode(this.pmMethod)) * 31) + this.pmScript.hashCode()) * 31) + Integer.hashCode(this.commentAiSwitch)) * 31) + Integer.hashCode(this.industryStrategy)) * 31) + Integer.hashCode(this.directMsgAiSwitch)) * 31) + this.comments.hashCode()) * 31) + this.directMsgs.hashCode());
    }

    public final void setAgeGroupMax(int p1)
    {
        this.ageGroupMax = p1;
        return;
    }

    public final void setAgeGroupMin(int p1)
    {
        this.ageGroupMin = p1;
        return;
    }

    public final void setAgeGroupSwitch(int p1)
    {
        this.ageGroupSwitch = p1;
        return;
    }

    public final void setCommentAiSwitch(int p1)
    {
        this.commentAiSwitch = p1;
        return;
    }

    public final void setCommentDay(int p1)
    {
        this.commentDay = p1;
        return;
    }

    public final void setCommentFilterSwitch(int p1)
    {
        this.commentFilterSwitch = p1;
        return;
    }

    public final void setCommentSwitch(int p1)
    {
        this.commentSwitch = p1;
        return;
    }

    public final void setComments(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comments = p2;
        return;
    }

    public final void setConsumedPoints(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.consumedPoints = p2;
        return;
    }

    public final void setCustomerCount(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.customerCount = p2;
        return;
    }

    public final void setDirectMsgAiSwitch(int p1)
    {
        this.directMsgAiSwitch = p1;
        return;
    }

    public final void setDirectMsgSwitch(int p1)
    {
        this.directMsgSwitch = p1;
        return;
    }

    public final void setDirectMsgs(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.directMsgs = p2;
        return;
    }

    public final void setExecuteFrequencyMax(int p1)
    {
        this.executeFrequencyMax = p1;
        return;
    }

    public final void setExecuteFrequencyMin(int p1)
    {
        this.executeFrequencyMin = p1;
        return;
    }

    public final void setFilterAdsSponsor(int p1)
    {
        this.filterAdsSponsor = p1;
        return;
    }

    public final void setFilterExecutedSwitch(int p1)
    {
        this.filterExecutedSwitch = p1;
        return;
    }

    public final void setFollowFrequency(int p1)
    {
        this.followFrequency = p1;
        return;
    }

    public final void setFollowMax(int p1)
    {
        this.followMax = p1;
        return;
    }

    public final void setFollower(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.follower = p2;
        return;
    }

    public final void setFollowerDelta(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.followerDelta = p2;
        return;
    }

    public final void setFollowerDeltaType(int p1)
    {
        this.followerDeltaType = p1;
        return;
    }

    public final void setFollowerMin(int p1)
    {
        this.followerMin = p1;
        return;
    }

    public final void setFollowerMinSwitch(int p1)
    {
        this.followerMinSwitch = p1;
        return;
    }

    public final void setGenerateReply(boolean p1)
    {
        this.generateReply = p1;
        return;
    }

    public final void setHuntingZone(int p1)
    {
        this.huntingZone = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setIdentity(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.identity = p2;
        return;
    }

    public final void setIndustry(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.industry = p2;
        return;
    }

    public final void setIndustryStrategy(int p1)
    {
        this.industryStrategy = p1;
        return;
    }

    public final void setKeywords(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public final void setLikeFrequency(int p1)
    {
        this.likeFrequency = p1;
        return;
    }

    public final void setLocations(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.locations = p2;
        return;
    }

    public final void setMessageFrequency(int p1)
    {
        this.messageFrequency = p1;
        return;
    }

    public final void setPmMethod(int p1)
    {
        this.pmMethod = p1;
        return;
    }

    public final void setPmScript(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pmScript = p2;
        return;
    }

    public final void setPosition(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.position = p2;
        return;
    }

    public final void setPublicationDay(int p1)
    {
        this.publicationDay = p1;
        return;
    }

    public final void setReplyFrequency(int p1)
    {
        this.replyFrequency = p1;
        return;
    }

    public final void setSearchContentType(int p1)
    {
        this.searchContentType = p1;
        return;
    }

    public final void setSearchSortCriteria(int p1)
    {
        this.searchSortCriteria = p1;
        return;
    }

    public final void setSex(int p1)
    {
        this.sex = p1;
        return;
    }

    public final void setSkipAuthorSwitch(int p1)
    {
        this.skipAuthorSwitch = p1;
        return;
    }

    public final void setSource(int p1)
    {
        this.source = p1;
        return;
    }

    public final void setStyle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.style = p2;
        return;
    }

    public final void setTaskId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskId = p2;
        return;
    }

    public final void setTodayCustomerCount(int p1)
    {
        this.todayCustomerCount = p1;
        return;
    }

    public final void setTodayFollowMax(int p1)
    {
        this.todayFollowMax = p1;
        return;
    }

    public final void setTodayMatch(int p1)
    {
        this.todayMatch = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v1_0 = this.customerCount;
        int v2 = this.todayCustomerCount;
        String v3 = this.follower;
        String v4 = this.followerDelta;
        int v5 = this.followerDeltaType;
        String v6 = this.consumedPoints;
        int v7 = this.source;
        String v8 = this.id;
        String v9 = this.type;
        String v10 = this.industry;
        String v11 = this.identity;
        String v12 = this.style;
        String v13 = this.position;
        int v14 = this.publicationDay;
        int v16 = this.commentDay;
        int v17 = this.followMax;
        int v18 = this.todayMatch;
        int v19 = this.skipAuthorSwitch;
        int v20 = this.filterExecutedSwitch;
        int v21 = this.filterAdsSponsor;
        int v22 = this.followerMinSwitch;
        int v23 = this.followerMin;
        int v24 = this.ageGroupSwitch;
        int v25 = this.ageGroupMin;
        int v26 = this.ageGroupMax;
        int v27 = this.directMsgSwitch;
        int v28 = this.sex;
        int v29 = this.searchContentType;
        int v30 = this.huntingZone;
        int v31 = this.searchSortCriteria;
        int v32 = this.commentSwitch;
        int v33 = this.commentFilterSwitch;
        java.util.List v34 = this.keywords;
        java.util.List v35 = this.locations;
        int v36 = this.todayFollowMax;
        int v37 = this.likeFrequency;
        int v38 = this.replyFrequency;
        int v39 = this.followFrequency;
        int v40 = this.messageFrequency;
        int v41 = this.executeFrequencyMin;
        int v42 = this.executeFrequencyMax;
        String v43 = this.taskId;
        boolean v44 = this.generateReply;
        int v45 = this.pmMethod;
        String v46 = this.pmScript;
        int v47 = this.commentAiSwitch;
        int v48 = this.industryStrategy;
        int v49 = this.directMsgAiSwitch;
        java.util.List v50 = this.comments;
        String v15_35 = this.directMsgs;
        String v0_3 = new StringBuilder();
        java.util.List v51 = v15_35;
        v0_3.append("TiktokTaskConfigModel(customerCount=");
        v0_3.append(v1_0);
        v0_3.append(", todayCustomerCount=");
        v0_3.append(v2);
        v0_3.append(", follower=");
        v0_3.append(v3);
        v0_3.append(", followerDelta=");
        v0_3.append(v4);
        v0_3.append(", followerDeltaType=");
        v0_3.append(v5);
        v0_3.append(", consumedPoints=");
        v0_3.append(v6);
        v0_3.append(", source=");
        v0_3.append(v7);
        v0_3.append(", id=");
        v0_3.append(v8);
        v0_3.append(", type=");
        v0_3.append(v9);
        v0_3.append(", industry=");
        v0_3.append(v10);
        v0_3.append(", identity=");
        v0_3.append(v11);
        v0_3.append(", style=");
        v0_3.append(v12);
        v0_3.append(", position=");
        v0_3.append(v13);
        v0_3.append(", publicationDay=");
        v0_3.append(v14);
        v0_3.append(", commentDay=");
        v0_3.append(v16);
        v0_3.append(", followMax=");
        v0_3.append(v17);
        v0_3.append(", todayMatch=");
        v0_3.append(v18);
        v0_3.append(", skipAuthorSwitch=");
        v0_3.append(v19);
        v0_3.append(", filterExecutedSwitch=");
        v0_3.append(v20);
        v0_3.append(", filterAdsSponsor=");
        v0_3.append(v21);
        v0_3.append(", followerMinSwitch=");
        v0_3.append(v22);
        v0_3.append(", followerMin=");
        v0_3.append(v23);
        v0_3.append(", ageGroupSwitch=");
        v0_3.append(v24);
        v0_3.append(", ageGroupMin=");
        v0_3.append(v25);
        v0_3.append(", ageGroupMax=");
        v0_3.append(v26);
        v0_3.append(", directMsgSwitch=");
        v0_3.append(v27);
        v0_3.append(", sex=");
        v0_3.append(v28);
        v0_3.append(", searchContentType=");
        v0_3.append(v29);
        v0_3.append(", huntingZone=");
        v0_3.append(v30);
        v0_3.append(", searchSortCriteria=");
        v0_3.append(v31);
        v0_3.append(", commentSwitch=");
        v0_3.append(v32);
        v0_3.append(", commentFilterSwitch=");
        v0_3.append(v33);
        v0_3.append(", keywords=");
        v0_3.append(v34);
        v0_3.append(", locations=");
        v0_3.append(v35);
        v0_3.append(", todayFollowMax=");
        v0_3.append(v36);
        v0_3.append(", likeFrequency=");
        v0_3.append(v37);
        v0_3.append(", replyFrequency=");
        v0_3.append(v38);
        v0_3.append(", followFrequency=");
        v0_3.append(v39);
        v0_3.append(", messageFrequency=");
        v0_3.append(v40);
        v0_3.append(", executeFrequencyMin=");
        v0_3.append(v41);
        v0_3.append(", executeFrequencyMax=");
        v0_3.append(v42);
        v0_3.append(", taskId=");
        v0_3.append(v43);
        v0_3.append(", generateReply=");
        v0_3.append(v44);
        v0_3.append(", pmMethod=");
        v0_3.append(v45);
        v0_3.append(", pmScript=");
        v0_3.append(v46);
        v0_3.append(", commentAiSwitch=");
        v0_3.append(v47);
        v0_3.append(", industryStrategy=");
        v0_3.append(v48);
        v0_3.append(", directMsgAiSwitch=");
        v0_3.append(v49);
        v0_3.append(", comments=");
        v0_3.append(v50);
        v0_3.append(", directMsgs=");
        v0_3.append(v51);
        v0_3.append(")");
        return v0_3.toString();
    }
}
