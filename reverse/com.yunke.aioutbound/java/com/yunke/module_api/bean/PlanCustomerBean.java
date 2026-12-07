package com.yunke.module_api.bean;
public final class PlanCustomerBean implements java.io.Serializable {
    private final String adAccountId;
    private final String adPlatform;
    private final String adPlatformCode;
    private final String adPlatformName;
    private final String birthday;
    private final String bookingTime;
    private final String cellPhone;
    private final String comAdress;
    private final String comInfo;
    private final String comType;
    private final String company;
    private final String createTimeStr;
    private final String createdTime;
    private final Integer custLevel;
    private final String customValues;
    private final String customerName;
    private final Integer customerSerial;
    private final String customerSource;
    private final String econKind;
    private final String editorID;
    private final String editorName;
    private final String email;
    private final String employeesNum;
    private final String flowUpRecord;
    private final String gender;
    private final String groupId;
    private final String groupName;
    private final String groups;
    private final String id;
    private final String industry;
    private final String lastAction;
    private final String lastActionTime;
    private final String lastConnectTime;
    private final String mainProduce;
    private final Object multiCustLevel;
    private final String operName;
    private final String position;
    private final Integer progress;
    private final Integer progressType;
    private final String qq;
    private final String region;
    private final String regionName;
    private final String registCapi;
    private final String remark;
    private final String scope;
    private final String telephone;
    private final String tracerIsReadModify;
    private final String userId;
    private final String userKey;
    private final String userName;
    private final String wechatID;

    public PlanCustomerBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 524287, 0);
        return;
    }

    public PlanCustomerBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41, String p42, Integer p43, Object p44, Integer p45, Integer p46, String p47, String p48, String p49, String p50, Integer p51)
    {
        this.id = p1;
        this.customerName = p2;
        this.cellPhone = p3;
        this.email = p4;
        this.qq = p5;
        this.wechatID = p6;
        this.position = p7;
        this.birthday = p8;
        this.gender = p9;
        this.groups = p10;
        this.company = p11;
        this.comAdress = p12;
        this.econKind = p13;
        this.scope = p14;
        this.registCapi = p15;
        this.operName = p16;
        this.createTimeStr = p17;
        this.employeesNum = p18;
        this.telephone = p19;
        this.comType = p20;
        this.industry = p21;
        this.mainProduce = p22;
        this.comInfo = p23;
        this.customValues = p24;
        this.userKey = p25;
        this.editorID = p26;
        this.userId = p27;
        this.userName = p28;
        this.editorName = p29;
        this.lastAction = p30;
        this.lastActionTime = p31;
        this.lastConnectTime = p32;
        this.regionName = p33;
        this.adPlatformName = p34;
        this.region = p35;
        this.adPlatform = p36;
        this.adPlatformCode = p37;
        this.adAccountId = p38;
        this.groupId = p39;
        this.groupName = p40;
        this.flowUpRecord = p41;
        this.customerSource = p42;
        this.custLevel = p43;
        this.multiCustLevel = p44;
        this.progress = p45;
        this.progressType = p46;
        this.remark = p47;
        this.bookingTime = p48;
        this.tracerIsReadModify = p49;
        this.createdTime = p50;
        this.customerSerial = p51;
        return;
    }

    public synthetic PlanCustomerBean(String p44, String p45, String p46, String p47, String p48, String p49, String p50, String p51, String p52, String p53, String p54, String p55, String p56, String p57, String p58, String p59, String p60, String p61, String p62, String p63, String p64, String p65, String p66, String p67, String p68, String p69, String p70, String p71, String p72, String p73, String p74, String p75, String p76, String p77, String p78, String p79, String p80, String p81, String p82, String p83, String p84, String p85, Integer p86, Object p87, Integer p88, Integer p89, String p90, String p91, String p92, String p93, Integer p94, int p95, int p96, kotlin.jvm.internal.DefaultConstructorMarker p97)
    {
        String v2_1;
        if ((p95 & 1) == 0) {
            v2_1 = p44;
        } else {
            v2_1 = 0;
        }
        String v4_1;
        if ((p95 & 2) == 0) {
            v4_1 = p45;
        } else {
            v4_1 = 0;
        }
        String v5_1;
        if ((p95 & 4) == 0) {
            v5_1 = p46;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p95 & 8) == 0) {
            v6_1 = p47;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p95 & 16) == 0) {
            v7_1 = p48;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p95 & 32) == 0) {
            v8_1 = p49;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p95 & 64) == 0) {
            v9_1 = p50;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p95 & 128) == 0) {
            v10_1 = p51;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p95 & 256) == 0) {
            v11_1 = p52;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p95 & 512) == 0) {
            v12_1 = p53;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p95 & 1024) == 0) {
            v13_1 = p54;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p95 & 2048) == 0) {
            v14_1 = p55;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p95 & 4096) == 0) {
            v15_1 = p56;
        } else {
            v15_1 = 0;
        }
        String v3_1;
        if ((p95 & 8192) == 0) {
            v3_1 = p57;
        } else {
            v3_1 = 0;
        }
        String v2_3;
        if ((p95 & 16384) == 0) {
            v2_3 = p58;
        } else {
            v2_3 = 0;
        }
        String v17_1;
        if ((p95 & 32768) == 0) {
            v17_1 = p59;
        } else {
            v17_1 = 0;
        }
        String v19_1;
        if ((p95 & 65536) == 0) {
            v19_1 = p60;
        } else {
            v19_1 = 0;
        }
        String v21_1;
        if ((p95 & 131072) == 0) {
            v21_1 = p61;
        } else {
            v21_1 = 0;
        }
        String v23_1;
        if ((p95 & 262144) == 0) {
            v23_1 = p62;
        } else {
            v23_1 = 0;
        }
        String v24_2;
        if ((p95 & 524288) == 0) {
            v24_2 = p63;
        } else {
            v24_2 = 0;
        }
        String v25_2;
        if ((p95 & 1048576) == 0) {
            v25_2 = p64;
        } else {
            v25_2 = 0;
        }
        String v26_2;
        if ((p95 & 2097152) == 0) {
            v26_2 = p65;
        } else {
            v26_2 = 0;
        }
        String v27_0;
        if ((p95 & 4194304) == 0) {
            v27_0 = p66;
        } else {
            v27_0 = 0;
        }
        String v28_2;
        if ((p95 & 8388608) == 0) {
            v28_2 = p67;
        } else {
            v28_2 = 0;
        }
        String v29_2;
        if ((p95 & 16777216) == 0) {
            v29_2 = p68;
        } else {
            v29_2 = 0;
        }
        String v30_2;
        if ((p95 & 33554432) == 0) {
            v30_2 = p69;
        } else {
            v30_2 = 0;
        }
        String v31_2;
        if ((p95 & 67108864) == 0) {
            v31_2 = p70;
        } else {
            v31_2 = 0;
        }
        String v32_2;
        if ((p95 & 134217728) == 0) {
            v32_2 = p71;
        } else {
            v32_2 = 0;
        }
        String v33_2;
        if ((p95 & 268435456) == 0) {
            v33_2 = p72;
        } else {
            v33_2 = 0;
        }
        String v34_2;
        if ((p95 & 536870912) == 0) {
            v34_2 = p73;
        } else {
            v34_2 = 0;
        }
        String v35_2;
        if ((p95 & 1073741824) == 0) {
            v35_2 = p74;
        } else {
            v35_2 = 0;
        }
        String v0_2;
        if ((p95 & -2147483648) == 0) {
            v0_2 = p75;
        } else {
            v0_2 = 0;
        }
        String v36_2;
        if ((p96 & 1) == 0) {
            v36_2 = p76;
        } else {
            v36_2 = 0;
        }
        String v37_1;
        if ((p96 & 2) == 0) {
            v37_1 = p77;
        } else {
            v37_1 = 0;
        }
        String v38_1;
        if ((p96 & 4) == 0) {
            v38_1 = p78;
        } else {
            v38_1 = 0;
        }
        String v39_1;
        if ((p96 & 8) == 0) {
            v39_1 = p79;
        } else {
            v39_1 = 0;
        }
        String v40_1;
        if ((p96 & 16) == 0) {
            v40_1 = p80;
        } else {
            v40_1 = 0;
        }
        String v41_1;
        if ((p96 & 32) == 0) {
            v41_1 = p81;
        } else {
            v41_1 = 0;
        }
        String v42_1;
        if ((p96 & 64) == 0) {
            v42_1 = p82;
        } else {
            v42_1 = 0;
        }
        String v0_4;
        if ((p96 & 128) == 0) {
            v0_4 = p83;
        } else {
            v0_4 = 0;
        }
        String v0_6;
        if ((p96 & 256) == 0) {
            v0_6 = p84;
        } else {
            v0_6 = 0;
        }
        String v0_8;
        if ((p96 & 512) == 0) {
            v0_8 = p85;
        } else {
            v0_8 = 0;
        }
        String v0_10;
        if ((p96 & 1024) == 0) {
            v0_10 = p86;
        } else {
            v0_10 = 0;
        }
        String v0_12;
        if ((p96 & 2048) == 0) {
            v0_12 = p87;
        } else {
            v0_12 = 0;
        }
        String v0_14;
        if ((p96 & 4096) == 0) {
            v0_14 = p88;
        } else {
            v0_14 = 0;
        }
        String v0_16;
        if ((p96 & 8192) == 0) {
            v0_16 = p89;
        } else {
            v0_16 = 0;
        }
        String v0_18;
        if ((p96 & 16384) == 0) {
            v0_18 = p90;
        } else {
            v0_18 = 0;
        }
        String v16_1;
        if ((p96 & 32768) == 0) {
            v16_1 = p91;
        } else {
            v16_1 = 0;
        }
        String v18_1;
        if ((p96 & 65536) == 0) {
            v18_1 = p92;
        } else {
            v18_1 = 0;
        }
        String v20_1;
        if ((p96 & 131072) == 0) {
            v20_1 = p93;
        } else {
            v20_1 = 0;
        }
        Integer v95_1;
        if ((p96 & 262144) == 0) {
            v95_1 = p94;
        } else {
            v95_1 = 0;
        }
        this(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_1, v2_3, v17_1, v19_1, v21_1, v23_1, v24_2, v25_2, v26_2, v27_0, v28_2, v29_2, v30_2, v31_2, v32_2, v33_2, v34_2, v35_2, v0_2, v36_2, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v0_4, v0_6, v0_8, v0_10, v0_12, v0_14, v0_16, v0_18, v16_1, v18_1, v20_1, v95_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.PlanCustomerBean copy$default(com.yunke.module_api.bean.PlanCustomerBean p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, String p39, String p40, String p41, String p42, String p43, String p44, String p45, String p46, String p47, String p48, String p49, String p50, String p51, String p52, String p53, String p54, String p55, String p56, String p57, String p58, String p59, String p60, String p61, String p62, String p63, Integer p64, Object p65, Integer p66, Integer p67, String p68, String p69, String p70, String p71, Integer p72, int p73, int p74, Object p75)
    {
        String v3_1;
        if ((p73 & 1) == 0) {
            v3_1 = p22;
        } else {
            v3_1 = p21.id;
        }
        String v4_0;
        if ((p73 & 2) == 0) {
            v4_0 = p23;
        } else {
            v4_0 = p21.customerName;
        }
        String v5_1;
        if ((p73 & 4) == 0) {
            v5_1 = p24;
        } else {
            v5_1 = p21.cellPhone;
        }
        String v6_1;
        if ((p73 & 8) == 0) {
            v6_1 = p25;
        } else {
            v6_1 = p21.email;
        }
        String v7_1;
        if ((p73 & 16) == 0) {
            v7_1 = p26;
        } else {
            v7_1 = p21.qq;
        }
        String v8_1;
        if ((p73 & 32) == 0) {
            v8_1 = p27;
        } else {
            v8_1 = p21.wechatID;
        }
        String v9_1;
        if ((p73 & 64) == 0) {
            v9_1 = p28;
        } else {
            v9_1 = p21.position;
        }
        String v10_1;
        if ((p73 & 128) == 0) {
            v10_1 = p29;
        } else {
            v10_1 = p21.birthday;
        }
        String v11_1;
        if ((p73 & 256) == 0) {
            v11_1 = p30;
        } else {
            v11_1 = p21.gender;
        }
        String v12_1;
        if ((p73 & 512) == 0) {
            v12_1 = p31;
        } else {
            v12_1 = p21.groups;
        }
        String v13_1;
        if ((p73 & 1024) == 0) {
            v13_1 = p32;
        } else {
            v13_1 = p21.company;
        }
        String v14_1;
        if ((p73 & 2048) == 0) {
            v14_1 = p33;
        } else {
            v14_1 = p21.comAdress;
        }
        String v15_1;
        if ((p73 & 4096) == 0) {
            v15_1 = p34;
        } else {
            v15_1 = p21.econKind;
        }
        String v3_3;
        if ((p73 & 8192) == 0) {
            v3_3 = p35;
        } else {
            v3_3 = p21.scope;
        }
        String v3_5;
        if ((p73 & 16384) == 0) {
            v3_5 = p36;
        } else {
            v3_5 = p21.registCapi;
        }
        String v1_38;
        if ((p73 & 32768) == 0) {
            v1_38 = p37;
        } else {
            v1_38 = p21.operName;
        }
        String v1_39;
        if ((p73 & 65536) == 0) {
            v1_39 = p38;
        } else {
            v1_39 = p21.createTimeStr;
        }
        String v1_40;
        if ((p73 & 131072) == 0) {
            v1_40 = p39;
        } else {
            v1_40 = p21.employeesNum;
        }
        String v1_41;
        if ((p73 & 262144) == 0) {
            v1_41 = p40;
        } else {
            v1_41 = p21.telephone;
        }
        String v1_42;
        if ((p73 & 524288) == 0) {
            v1_42 = p41;
        } else {
            v1_42 = p21.comType;
        }
        String v1_43;
        if ((p73 & 1048576) == 0) {
            v1_43 = p42;
        } else {
            v1_43 = p21.industry;
        }
        String v1_1;
        if ((p73 & 2097152) == 0) {
            v1_1 = p43;
        } else {
            v1_1 = p21.mainProduce;
        }
        String v1_2;
        if ((p73 & 4194304) == 0) {
            v1_2 = p44;
        } else {
            v1_2 = p21.comInfo;
        }
        String v1_3;
        if ((p73 & 8388608) == 0) {
            v1_3 = p45;
        } else {
            v1_3 = p21.customValues;
        }
        String v1_4;
        if ((p73 & 16777216) == 0) {
            v1_4 = p46;
        } else {
            v1_4 = p21.userKey;
        }
        String v1_5;
        if ((p73 & 33554432) == 0) {
            v1_5 = p47;
        } else {
            v1_5 = p21.editorID;
        }
        String v1_6;
        if ((p73 & 67108864) == 0) {
            v1_6 = p48;
        } else {
            v1_6 = p21.userId;
        }
        String v1_7;
        if ((p73 & 134217728) == 0) {
            v1_7 = p49;
        } else {
            v1_7 = p21.userName;
        }
        String v1_8;
        if ((p73 & 268435456) == 0) {
            v1_8 = p50;
        } else {
            v1_8 = p21.editorName;
        }
        String v1_9;
        if ((p73 & 536870912) == 0) {
            v1_9 = p51;
        } else {
            v1_9 = p21.lastAction;
        }
        String v1_10;
        if ((p73 & 1073741824) == 0) {
            v1_10 = p52;
        } else {
            v1_10 = p21.lastActionTime;
        }
        String v1_11;
        if ((p73 & -2147483648) == 0) {
            v1_11 = p53;
        } else {
            v1_11 = p21.lastConnectTime;
        }
        String v1_12;
        if ((p74 & 1) == 0) {
            v1_12 = p54;
        } else {
            v1_12 = p21.regionName;
        }
        String v1_13;
        if ((p74 & 2) == 0) {
            v1_13 = p55;
        } else {
            v1_13 = p21.adPlatformName;
        }
        String v1_14;
        if ((p74 & 4) == 0) {
            v1_14 = p56;
        } else {
            v1_14 = p21.region;
        }
        String v1_15;
        if ((p74 & 8) == 0) {
            v1_15 = p57;
        } else {
            v1_15 = p21.adPlatform;
        }
        String v1_16;
        if ((p74 & 16) == 0) {
            v1_16 = p58;
        } else {
            v1_16 = p21.adPlatformCode;
        }
        String v1_17;
        if ((p74 & 32) == 0) {
            v1_17 = p59;
        } else {
            v1_17 = p21.adAccountId;
        }
        String v1_18;
        if ((p74 & 64) == 0) {
            v1_18 = p60;
        } else {
            v1_18 = p21.groupId;
        }
        String v1_20;
        if ((p74 & 128) == 0) {
            v1_20 = p61;
        } else {
            v1_20 = p21.groupName;
        }
        String v1_22;
        if ((p74 & 256) == 0) {
            v1_22 = p62;
        } else {
            v1_22 = p21.flowUpRecord;
        }
        String v1_24;
        if ((p74 & 512) == 0) {
            v1_24 = p63;
        } else {
            v1_24 = p21.customerSource;
        }
        String v1_26;
        if ((p74 & 1024) == 0) {
            v1_26 = p64;
        } else {
            v1_26 = p21.custLevel;
        }
        String v1_28;
        if ((p74 & 2048) == 0) {
            v1_28 = p65;
        } else {
            v1_28 = p21.multiCustLevel;
        }
        String v1_30;
        if ((p74 & 4096) == 0) {
            v1_30 = p66;
        } else {
            v1_30 = p21.progress;
        }
        String v1_32;
        if ((p74 & 8192) == 0) {
            v1_32 = p67;
        } else {
            v1_32 = p21.progressType;
        }
        String v1_34;
        if ((p74 & 16384) == 0) {
            v1_34 = p68;
        } else {
            v1_34 = p21.remark;
        }
        String v1_35;
        if ((p74 & 32768) == 0) {
            v1_35 = p69;
        } else {
            v1_35 = p21.bookingTime;
        }
        String v1_36;
        if ((p74 & 65536) == 0) {
            v1_36 = p70;
        } else {
            v1_36 = p21.tracerIsReadModify;
        }
        String v1_37;
        if ((p74 & 131072) == 0) {
            v1_37 = p71;
        } else {
            v1_37 = p21.createdTime;
        }
        Integer v73_1;
        if ((p74 & 262144) == 0) {
            v73_1 = p72;
        } else {
            v73_1 = p21.customerSerial;
        }
        return p21.copy(v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_3, v3_5, v1_38, v1_39, v1_40, v1_41, v1_42, v1_43, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_16, v1_17, v1_18, v1_20, v1_22, v1_24, v1_26, v1_28, v1_30, v1_32, v1_34, v1_35, v1_36, v1_37, v73_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.groups;
    }

    public final String component11()
    {
        return this.company;
    }

    public final String component12()
    {
        return this.comAdress;
    }

    public final String component13()
    {
        return this.econKind;
    }

    public final String component14()
    {
        return this.scope;
    }

    public final String component15()
    {
        return this.registCapi;
    }

    public final String component16()
    {
        return this.operName;
    }

    public final String component17()
    {
        return this.createTimeStr;
    }

    public final String component18()
    {
        return this.employeesNum;
    }

    public final String component19()
    {
        return this.telephone;
    }

    public final String component2()
    {
        return this.customerName;
    }

    public final String component20()
    {
        return this.comType;
    }

    public final String component21()
    {
        return this.industry;
    }

    public final String component22()
    {
        return this.mainProduce;
    }

    public final String component23()
    {
        return this.comInfo;
    }

    public final String component24()
    {
        return this.customValues;
    }

    public final String component25()
    {
        return this.userKey;
    }

    public final String component26()
    {
        return this.editorID;
    }

    public final String component27()
    {
        return this.userId;
    }

    public final String component28()
    {
        return this.userName;
    }

    public final String component29()
    {
        return this.editorName;
    }

    public final String component3()
    {
        return this.cellPhone;
    }

    public final String component30()
    {
        return this.lastAction;
    }

    public final String component31()
    {
        return this.lastActionTime;
    }

    public final String component32()
    {
        return this.lastConnectTime;
    }

    public final String component33()
    {
        return this.regionName;
    }

    public final String component34()
    {
        return this.adPlatformName;
    }

    public final String component35()
    {
        return this.region;
    }

    public final String component36()
    {
        return this.adPlatform;
    }

    public final String component37()
    {
        return this.adPlatformCode;
    }

    public final String component38()
    {
        return this.adAccountId;
    }

    public final String component39()
    {
        return this.groupId;
    }

    public final String component4()
    {
        return this.email;
    }

    public final String component40()
    {
        return this.groupName;
    }

    public final String component41()
    {
        return this.flowUpRecord;
    }

    public final String component42()
    {
        return this.customerSource;
    }

    public final Integer component43()
    {
        return this.custLevel;
    }

    public final Object component44()
    {
        return this.multiCustLevel;
    }

    public final Integer component45()
    {
        return this.progress;
    }

    public final Integer component46()
    {
        return this.progressType;
    }

    public final String component47()
    {
        return this.remark;
    }

    public final String component48()
    {
        return this.bookingTime;
    }

    public final String component49()
    {
        return this.tracerIsReadModify;
    }

    public final String component5()
    {
        return this.qq;
    }

    public final String component50()
    {
        return this.createdTime;
    }

    public final Integer component51()
    {
        return this.customerSerial;
    }

    public final String component6()
    {
        return this.wechatID;
    }

    public final String component7()
    {
        return this.position;
    }

    public final String component8()
    {
        return this.birthday;
    }

    public final String component9()
    {
        return this.gender;
    }

    public final com.yunke.module_api.bean.PlanCustomerBean copy(String p53, String p54, String p55, String p56, String p57, String p58, String p59, String p60, String p61, String p62, String p63, String p64, String p65, String p66, String p67, String p68, String p69, String p70, String p71, String p72, String p73, String p74, String p75, String p76, String p77, String p78, String p79, String p80, String p81, String p82, String p83, String p84, String p85, String p86, String p87, String p88, String p89, String p90, String p91, String p92, String p93, String p94, Integer p95, Object p96, Integer p97, Integer p98, String p99, String p100, String p101, String p102, Integer p103)
    {
        return new com.yunke.module_api.bean.PlanCustomerBean(p53, p54, p55, p56, p57, p58, p59, p60, p61, p62, p63, p64, p65, p66, p67, p68, p69, p70, p71, p72, p73, p74, p75, p76, p77, p78, p79, p80, p81, p82, p83, p84, p85, p86, p87, p88, p89, p90, p91, p92, p93, p94, p95, p96, p97, p98, p99, p100, p101, p102, p103);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PlanCustomerBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.PlanCustomerBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.PlanCustomerBean) p5).cellPhone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.email, ((com.yunke.module_api.bean.PlanCustomerBean) p5).email)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.qq, ((com.yunke.module_api.bean.PlanCustomerBean) p5).qq)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatID, ((com.yunke.module_api.bean.PlanCustomerBean) p5).wechatID)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.PlanCustomerBean) p5).position)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.birthday, ((com.yunke.module_api.bean.PlanCustomerBean) p5).birthday)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.gender, ((com.yunke.module_api.bean.PlanCustomerBean) p5).gender)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groups, ((com.yunke.module_api.bean.PlanCustomerBean) p5).groups)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.PlanCustomerBean) p5).company)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comAdress, ((com.yunke.module_api.bean.PlanCustomerBean) p5).comAdress)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.econKind, ((com.yunke.module_api.bean.PlanCustomerBean) p5).econKind)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scope, ((com.yunke.module_api.bean.PlanCustomerBean) p5).scope)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.registCapi, ((com.yunke.module_api.bean.PlanCustomerBean) p5).registCapi)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.operName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).operName)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTimeStr, ((com.yunke.module_api.bean.PlanCustomerBean) p5).createTimeStr)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.employeesNum, ((com.yunke.module_api.bean.PlanCustomerBean) p5).employeesNum)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.telephone, ((com.yunke.module_api.bean.PlanCustomerBean) p5).telephone)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comType, ((com.yunke.module_api.bean.PlanCustomerBean) p5).comType)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.industry, ((com.yunke.module_api.bean.PlanCustomerBean) p5).industry)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.mainProduce, ((com.yunke.module_api.bean.PlanCustomerBean) p5).mainProduce)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comInfo, ((com.yunke.module_api.bean.PlanCustomerBean) p5).comInfo)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customValues, ((com.yunke.module_api.bean.PlanCustomerBean) p5).customValues)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userKey, ((com.yunke.module_api.bean.PlanCustomerBean) p5).userKey)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.editorID, ((com.yunke.module_api.bean.PlanCustomerBean) p5).editorID)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.PlanCustomerBean) p5).userId)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).userName)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.editorName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).editorName)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastAction, ((com.yunke.module_api.bean.PlanCustomerBean) p5).lastAction)) {
                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastActionTime, ((com.yunke.module_api.bean.PlanCustomerBean) p5).lastActionTime)) {
                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastConnectTime, ((com.yunke.module_api.bean.PlanCustomerBean) p5).lastConnectTime)) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.regionName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).regionName)) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.adPlatformName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).adPlatformName)) {
                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.region, ((com.yunke.module_api.bean.PlanCustomerBean) p5).region)) {
                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.adPlatform, ((com.yunke.module_api.bean.PlanCustomerBean) p5).adPlatform)) {
                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.adPlatformCode, ((com.yunke.module_api.bean.PlanCustomerBean) p5).adPlatformCode)) {
                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.adAccountId, ((com.yunke.module_api.bean.PlanCustomerBean) p5).adAccountId)) {
                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.module_api.bean.PlanCustomerBean) p5).groupId)) {
                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.module_api.bean.PlanCustomerBean) p5).groupName)) {
                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.flowUpRecord, ((com.yunke.module_api.bean.PlanCustomerBean) p5).flowUpRecord)) {
                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerSource, ((com.yunke.module_api.bean.PlanCustomerBean) p5).customerSource)) {
                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.custLevel, ((com.yunke.module_api.bean.PlanCustomerBean) p5).custLevel)) {
                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.multiCustLevel, ((com.yunke.module_api.bean.PlanCustomerBean) p5).multiCustLevel)) {
                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.progress, ((com.yunke.module_api.bean.PlanCustomerBean) p5).progress)) {
                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.progressType, ((com.yunke.module_api.bean.PlanCustomerBean) p5).progressType)) {
                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_api.bean.PlanCustomerBean) p5).remark)) {
                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.bookingTime, ((com.yunke.module_api.bean.PlanCustomerBean) p5).bookingTime)) {
                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tracerIsReadModify, ((com.yunke.module_api.bean.PlanCustomerBean) p5).tracerIsReadModify)) {
                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createdTime, ((com.yunke.module_api.bean.PlanCustomerBean) p5).createdTime)) {
                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerSerial, ((com.yunke.module_api.bean.PlanCustomerBean) p5).customerSerial)) {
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
            return 1;
        }
    }

    public final String getAdAccountId()
    {
        return this.adAccountId;
    }

    public final String getAdPlatform()
    {
        return this.adPlatform;
    }

    public final String getAdPlatformCode()
    {
        return this.adPlatformCode;
    }

    public final String getAdPlatformName()
    {
        return this.adPlatformName;
    }

    public final String getBirthday()
    {
        return this.birthday;
    }

    public final String getBookingTime()
    {
        return this.bookingTime;
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getComAdress()
    {
        return this.comAdress;
    }

    public final String getComInfo()
    {
        return this.comInfo;
    }

    public final String getComType()
    {
        return this.comType;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCreateTimeStr()
    {
        return this.createTimeStr;
    }

    public final String getCreatedTime()
    {
        return this.createdTime;
    }

    public final Integer getCustLevel()
    {
        return this.custLevel;
    }

    public final String getCustomValues()
    {
        return this.customValues;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final Integer getCustomerSerial()
    {
        return this.customerSerial;
    }

    public final String getCustomerSource()
    {
        return this.customerSource;
    }

    public final String getEconKind()
    {
        return this.econKind;
    }

    public final String getEditorID()
    {
        return this.editorID;
    }

    public final String getEditorName()
    {
        return this.editorName;
    }

    public final String getEmail()
    {
        return this.email;
    }

    public final String getEmployeesNum()
    {
        return this.employeesNum;
    }

    public final String getFlowUpRecord()
    {
        return this.flowUpRecord;
    }

    public final String getGender()
    {
        return this.gender;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final String getGroups()
    {
        return this.groups;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getIndustry()
    {
        return this.industry;
    }

    public final String getLastAction()
    {
        return this.lastAction;
    }

    public final String getLastActionTime()
    {
        return this.lastActionTime;
    }

    public final String getLastConnectTime()
    {
        return this.lastConnectTime;
    }

    public final String getMainProduce()
    {
        return this.mainProduce;
    }

    public final Object getMultiCustLevel()
    {
        return this.multiCustLevel;
    }

    public final String getOperName()
    {
        return this.operName;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final Integer getProgress()
    {
        return this.progress;
    }

    public final Integer getProgressType()
    {
        return this.progressType;
    }

    public final String getQq()
    {
        return this.qq;
    }

    public final String getRegion()
    {
        return this.region;
    }

    public final String getRegionName()
    {
        return this.regionName;
    }

    public final String getRegistCapi()
    {
        return this.registCapi;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getScope()
    {
        return this.scope;
    }

    public final String getTelephone()
    {
        return this.telephone;
    }

    public final String getTracerIsReadModify()
    {
        return this.tracerIsReadModify;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserKey()
    {
        return this.userKey;
    }

    public final String getUserName()
    {
        return this.userName;
    }

    public final String getWechatID()
    {
        return this.wechatID;
    }

    public int hashCode()
    {
        int v0_82;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_82 = v0_0.hashCode();
        } else {
            v0_82 = 0;
        }
        int v2_0;
        int v0_89 = (v0_82 * 31);
        int v2_88 = this.customerName;
        if (v2_88 != 0) {
            v2_0 = v2_88.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_22;
        int v0_10 = ((v0_89 + v2_0) * 31);
        int v2_12 = this.cellPhone;
        if (v2_12 != 0) {
            v2_22 = v2_12.hashCode();
        } else {
            v2_22 = 0;
        }
        int v2_44;
        int v0_32 = ((v0_10 + v2_22) * 31);
        int v2_34 = this.email;
        if (v2_34 != 0) {
            v2_44 = v2_34.hashCode();
        } else {
            v2_44 = 0;
        }
        int v2_66;
        int v0_54 = ((v0_32 + v2_44) * 31);
        int v2_56 = this.qq;
        if (v2_56 != 0) {
            v2_66 = v2_56.hashCode();
        } else {
            v2_66 = 0;
        }
        int v2_79;
        int v0_76 = ((v0_54 + v2_66) * 31);
        int v2_78 = this.wechatID;
        if (v2_78 != 0) {
            v2_79 = v2_78.hashCode();
        } else {
            v2_79 = 0;
        }
        int v2_81;
        int v0_84 = ((v0_76 + v2_79) * 31);
        int v2_80 = this.position;
        if (v2_80 != 0) {
            v2_81 = v2_80.hashCode();
        } else {
            v2_81 = 0;
        }
        int v2_83;
        int v0_86 = ((v0_84 + v2_81) * 31);
        int v2_82 = this.birthday;
        if (v2_82 != 0) {
            v2_83 = v2_82.hashCode();
        } else {
            v2_83 = 0;
        }
        int v2_85;
        int v0_88 = ((v0_86 + v2_83) * 31);
        int v2_84 = this.gender;
        if (v2_84 != 0) {
            v2_85 = v2_84.hashCode();
        } else {
            v2_85 = 0;
        }
        int v2_87;
        int v0_91 = ((v0_88 + v2_85) * 31);
        int v2_86 = this.groups;
        if (v2_86 != 0) {
            v2_87 = v2_86.hashCode();
        } else {
            v2_87 = 0;
        }
        int v2_90;
        int v0_93 = ((v0_91 + v2_87) * 31);
        int v2_89 = this.company;
        if (v2_89 != 0) {
            v2_90 = v2_89.hashCode();
        } else {
            v2_90 = 0;
        }
        int v2_92;
        int v0_95 = ((v0_93 + v2_90) * 31);
        int v2_91 = this.comAdress;
        if (v2_91 != 0) {
            v2_92 = v2_91.hashCode();
        } else {
            v2_92 = 0;
        }
        int v2_94;
        int v0_97 = ((v0_95 + v2_92) * 31);
        int v2_93 = this.econKind;
        if (v2_93 != 0) {
            v2_94 = v2_93.hashCode();
        } else {
            v2_94 = 0;
        }
        int v2_96;
        int v0_99 = ((v0_97 + v2_94) * 31);
        int v2_95 = this.scope;
        if (v2_95 != 0) {
            v2_96 = v2_95.hashCode();
        } else {
            v2_96 = 0;
        }
        int v2_1;
        int v0_101 = ((v0_99 + v2_96) * 31);
        int v2_97 = this.registCapi;
        if (v2_97 != 0) {
            v2_1 = v2_97.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_101 + v2_1) * 31);
        int v2_2 = this.operName;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_4 = ((v0_2 + v2_3) * 31);
        int v2_4 = this.createTimeStr;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_6 = ((v0_4 + v2_5) * 31);
        int v2_6 = this.employeesNum;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_9 = ((v0_6 + v2_7) * 31);
        int v2_8 = this.telephone;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_12 = ((v0_9 + v2_9) * 31);
        int v2_10 = this.comType;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_14;
        int v0_14 = ((v0_12 + v2_11) * 31);
        int v2_13 = this.industry;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_16 = ((v0_14 + v2_14) * 31);
        int v2_15 = this.mainProduce;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_18;
        int v0_18 = ((v0_16 + v2_16) * 31);
        int v2_17 = this.comInfo;
        if (v2_17 != 0) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        int v2_20;
        int v0_20 = ((v0_18 + v2_18) * 31);
        int v2_19 = this.customValues;
        if (v2_19 != 0) {
            v2_20 = v2_19.hashCode();
        } else {
            v2_20 = 0;
        }
        int v2_23;
        int v0_22 = ((v0_20 + v2_20) * 31);
        int v2_21 = this.userKey;
        if (v2_21 != 0) {
            v2_23 = v2_21.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v0_24 = ((v0_22 + v2_23) * 31);
        int v2_24 = this.editorID;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_27;
        int v0_26 = ((v0_24 + v2_25) * 31);
        int v2_26 = this.userId;
        if (v2_26 != 0) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v2_29;
        int v0_28 = ((v0_26 + v2_27) * 31);
        int v2_28 = this.userName;
        if (v2_28 != 0) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        int v2_31;
        int v0_31 = ((v0_28 + v2_29) * 31);
        int v2_30 = this.editorName;
        if (v2_30 != 0) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        int v2_33;
        int v0_34 = ((v0_31 + v2_31) * 31);
        int v2_32 = this.lastAction;
        if (v2_32 != 0) {
            v2_33 = v2_32.hashCode();
        } else {
            v2_33 = 0;
        }
        int v2_36;
        int v0_36 = ((v0_34 + v2_33) * 31);
        int v2_35 = this.lastActionTime;
        if (v2_35 != 0) {
            v2_36 = v2_35.hashCode();
        } else {
            v2_36 = 0;
        }
        int v2_38;
        int v0_38 = ((v0_36 + v2_36) * 31);
        int v2_37 = this.lastConnectTime;
        if (v2_37 != 0) {
            v2_38 = v2_37.hashCode();
        } else {
            v2_38 = 0;
        }
        int v2_40;
        int v0_40 = ((v0_38 + v2_38) * 31);
        int v2_39 = this.regionName;
        if (v2_39 != 0) {
            v2_40 = v2_39.hashCode();
        } else {
            v2_40 = 0;
        }
        int v2_42;
        int v0_42 = ((v0_40 + v2_40) * 31);
        int v2_41 = this.adPlatformName;
        if (v2_41 != 0) {
            v2_42 = v2_41.hashCode();
        } else {
            v2_42 = 0;
        }
        int v2_45;
        int v0_44 = ((v0_42 + v2_42) * 31);
        int v2_43 = this.region;
        if (v2_43 != 0) {
            v2_45 = v2_43.hashCode();
        } else {
            v2_45 = 0;
        }
        int v2_47;
        int v0_46 = ((v0_44 + v2_45) * 31);
        int v2_46 = this.adPlatform;
        if (v2_46 != 0) {
            v2_47 = v2_46.hashCode();
        } else {
            v2_47 = 0;
        }
        int v2_49;
        int v0_48 = ((v0_46 + v2_47) * 31);
        int v2_48 = this.adPlatformCode;
        if (v2_48 != 0) {
            v2_49 = v2_48.hashCode();
        } else {
            v2_49 = 0;
        }
        int v2_51;
        int v0_50 = ((v0_48 + v2_49) * 31);
        int v2_50 = this.adAccountId;
        if (v2_50 != 0) {
            v2_51 = v2_50.hashCode();
        } else {
            v2_51 = 0;
        }
        int v2_53;
        int v0_53 = ((v0_50 + v2_51) * 31);
        int v2_52 = this.groupId;
        if (v2_52 != 0) {
            v2_53 = v2_52.hashCode();
        } else {
            v2_53 = 0;
        }
        int v2_55;
        int v0_56 = ((v0_53 + v2_53) * 31);
        int v2_54 = this.groupName;
        if (v2_54 != 0) {
            v2_55 = v2_54.hashCode();
        } else {
            v2_55 = 0;
        }
        int v2_58;
        int v0_58 = ((v0_56 + v2_55) * 31);
        int v2_57 = this.flowUpRecord;
        if (v2_57 != 0) {
            v2_58 = v2_57.hashCode();
        } else {
            v2_58 = 0;
        }
        int v2_60;
        int v0_60 = ((v0_58 + v2_58) * 31);
        int v2_59 = this.customerSource;
        if (v2_59 != 0) {
            v2_60 = v2_59.hashCode();
        } else {
            v2_60 = 0;
        }
        int v2_62;
        int v0_62 = ((v0_60 + v2_60) * 31);
        int v2_61 = this.custLevel;
        if (v2_61 != 0) {
            v2_62 = v2_61.hashCode();
        } else {
            v2_62 = 0;
        }
        int v2_64;
        int v0_64 = ((v0_62 + v2_62) * 31);
        int v2_63 = this.multiCustLevel;
        if (v2_63 != 0) {
            v2_64 = v2_63.hashCode();
        } else {
            v2_64 = 0;
        }
        int v2_67;
        int v0_66 = ((v0_64 + v2_64) * 31);
        int v2_65 = this.progress;
        if (v2_65 != 0) {
            v2_67 = v2_65.hashCode();
        } else {
            v2_67 = 0;
        }
        int v2_69;
        int v0_68 = ((v0_66 + v2_67) * 31);
        int v2_68 = this.progressType;
        if (v2_68 != 0) {
            v2_69 = v2_68.hashCode();
        } else {
            v2_69 = 0;
        }
        int v2_71;
        int v0_70 = ((v0_68 + v2_69) * 31);
        int v2_70 = this.remark;
        if (v2_70 != 0) {
            v2_71 = v2_70.hashCode();
        } else {
            v2_71 = 0;
        }
        int v2_73;
        int v0_72 = ((v0_70 + v2_71) * 31);
        int v2_72 = this.bookingTime;
        if (v2_72 != 0) {
            v2_73 = v2_72.hashCode();
        } else {
            v2_73 = 0;
        }
        int v2_75;
        int v0_75 = ((v0_72 + v2_73) * 31);
        int v2_74 = this.tracerIsReadModify;
        if (v2_74 != 0) {
            v2_75 = v2_74.hashCode();
        } else {
            v2_75 = 0;
        }
        int v2_77;
        int v0_78 = ((v0_75 + v2_75) * 31);
        int v2_76 = this.createdTime;
        if (v2_76 != 0) {
            v2_77 = v2_76.hashCode();
        } else {
            v2_77 = 0;
        }
        int v0_80 = ((v0_78 + v2_77) * 31);
        Integer v3_1 = this.customerSerial;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_80 + v1);
    }

    public String toString()
    {
        String v3_18 = this.cellPhone;
        String v4_17 = this.email;
        String v5 = this.qq;
        String v6 = this.wechatID;
        String v7 = this.position;
        String v8 = this.birthday;
        String v9 = this.gender;
        String v10 = this.groups;
        String v11 = this.company;
        String v12 = this.comAdress;
        String v14 = this.scope;
        String v16 = this.registCapi;
        String v17 = this.operName;
        String v18 = this.createTimeStr;
        String v19 = this.employeesNum;
        String v20 = this.telephone;
        String v21 = this.comType;
        String v22 = this.industry;
        String v23 = this.mainProduce;
        String v24 = this.comInfo;
        String v25 = this.customValues;
        String v26 = this.userKey;
        String v27 = this.editorID;
        String v28 = this.userId;
        String v29 = this.userName;
        String v30 = this.editorName;
        String v31 = this.lastAction;
        String v32 = this.lastActionTime;
        String v33 = this.lastConnectTime;
        String v34 = this.regionName;
        String v35 = this.adPlatformName;
        String v36 = this.region;
        String v37 = this.adPlatform;
        String v38 = this.adPlatformCode;
        String v39 = this.adAccountId;
        String v40 = this.groupId;
        String v41 = this.groupName;
        String v42 = this.flowUpRecord;
        String v43 = this.customerSource;
        Integer v44 = this.custLevel;
        Object v45 = this.multiCustLevel;
        Integer v46 = this.progress;
        Integer v47 = this.progressType;
        String v48 = this.remark;
        String v49 = this.bookingTime;
        String v50 = this.tracerIsReadModify;
        Integer v53_1 = this.customerSerial;
        String v51 = this.createdTime;
        String v52 = this.econKind;
        String v0_4 = qq0.m("PlanCustomerBean(id=", this.id, ", customerName=", this.customerName, ", cellPhone=");
        qq0.x(v0_4, v3_18, ", email=", v4_17, ", qq=");
        qq0.x(v0_4, v5, ", wechatID=", v6, ", position=");
        qq0.x(v0_4, v7, ", birthday=", v8, ", gender=");
        qq0.x(v0_4, v9, ", groups=", v10, ", company=");
        qq0.x(v0_4, v11, ", comAdress=", v12, ", econKind=");
        qq0.x(v0_4, v52, ", scope=", v14, ", registCapi=");
        qq0.x(v0_4, v16, ", operName=", v17, ", createTimeStr=");
        qq0.x(v0_4, v18, ", employeesNum=", v19, ", telephone=");
        qq0.x(v0_4, v20, ", comType=", v21, ", industry=");
        qq0.x(v0_4, v22, ", mainProduce=", v23, ", comInfo=");
        qq0.x(v0_4, v24, ", customValues=", v25, ", userKey=");
        qq0.x(v0_4, v26, ", editorID=", v27, ", userId=");
        qq0.x(v0_4, v28, ", userName=", v29, ", editorName=");
        qq0.x(v0_4, v30, ", lastAction=", v31, ", lastActionTime=");
        qq0.x(v0_4, v32, ", lastConnectTime=", v33, ", regionName=");
        qq0.x(v0_4, v34, ", adPlatformName=", v35, ", region=");
        qq0.x(v0_4, v36, ", adPlatform=", v37, ", adPlatformCode=");
        qq0.x(v0_4, v38, ", adAccountId=", v39, ", groupId=");
        qq0.x(v0_4, v40, ", groupName=", v41, ", flowUpRecord=");
        qq0.x(v0_4, v42, ", customerSource=", v43, ", custLevel=");
        v0_4.append(v44);
        v0_4.append(", multiCustLevel=");
        v0_4.append(v45);
        v0_4.append(", progress=");
        s12.x(v0_4, v46, ", progressType=", v47, ", remark=");
        qq0.x(v0_4, v48, ", bookingTime=", v49, ", tracerIsReadModify=");
        qq0.x(v0_4, v50, ", createdTime=", v51, ", customerSerial=");
        v0_4.append(v53_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
