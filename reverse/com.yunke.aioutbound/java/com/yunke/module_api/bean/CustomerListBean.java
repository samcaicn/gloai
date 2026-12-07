package com.yunke.module_api.bean;
public final class CustomerListBean implements java.io.Serializable {
    private final Integer actState;
    private final Integer areaFlag;
    private final String beforeUserKey;
    private final String beforeUserName;
    private final Integer bookingNotice;
    private final String bookingTime;
    private final String callDuration;
    private final Integer callSeconds;
    private final Integer callType;
    private final Boolean canCall;
    private final Boolean canReceive;
    private final String cellPhone;
    private final String clueId;
    private final Integer comActiveScore;
    private final String comAdress;
    private final Integer comDistance;
    private final String comIndustryId;
    private final Integer comMatchScore;
    private final String comSite;
    private final Integer comTycScore;
    private final Integer comValidity;
    private final String company;
    private final String companyCode;
    private final String contactState;
    private final String createUserName;
    private final String createdTime;
    private final Integer custLevel;
    private final String customerCallPickupUserIds;
    private final String customerCallUserIds;
    private final String customerName;
    private final String customerSource;
    private final Boolean delPhone;
    private final String departmentId;
    private final String departmentName;
    private final Integer designatedStatus;
    private final String editorID;
    private final String editorName;
    private String firstChar;
    private final String followTime;
    private final String friendWxIds;
    private final Integer groupId;
    private final String groupName;
    private final String id;
    private final Integer inRecycle;
    private boolean isCheck;
    private final Integer isCloudPlan;
    private final Integer isCustomerPush;
    private final Integer isDelete;
    private final Integer isDistribution;
    private boolean isEdit;
    private final Integer isInPlan;
    private final Integer isMsgPlan;
    private final Integer isPush;
    private final String lastActionTime;
    private final String lastConnectTime;
    private final Integer lastConnectTimeDays;
    private final String lastToSeaTime;
    private final String mailState;
    private final String msgPlanId;
    private final String msgState;
    private final String multiCustLevel;
    private final Boolean ourCompany;
    private final Integer page;
    private final String phoneRegistAddress_ik;
    private final Integer phoneRegistCityId_na;
    private final Integer phoneRegistProvinceId_na;
    private final Boolean planComplete;
    private final String planId;
    private final String position;
    private final Integer progress;
    private final String progressName;
    private final Integer qixinMatch;
    private final String remark;
    private final String smsMessageSid;
    private final String spare4;
    private final String spare5;
    private final Integer toSeaNum;
    private final String tracerIsReadModify;
    private final String updateTime;
    private final String updateUserName;
    private final String url;
    private final String userId;
    private final String userKey;
    private final String userName;
    private final Integer validNum_na;
    private final String version;
    private final String wechatID;
    private final Integer wechatMatch;

    public CustomerListBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, Integer p8, String p9, String p10, String p11, Integer p12, String p13, String p14, Integer p15, String p16, Integer p17, String p18, String p19, Integer p20, String p21, Integer p22, String p23, String p24, String p25, String p26, String p27, Integer p28, String p29, String p30, Integer p31, Integer p32, Integer p33, Integer p34, Integer p35, String p36, Integer p37, String p38, Integer p39, String p40, String p41, String p42, Integer p43, Integer p44, String p45, String p46, Integer p47, Integer p48, Integer p49, Integer p50, Integer p51, String p52, String p53, Boolean p54, String p55, String p56, String p57, Integer p58, Integer p59, Integer p60, String p61, String p62, String p63, String p64, Integer p65, Integer p66, String p67, String p68, Boolean p69, Integer p70, Boolean p71, Boolean p72, Boolean p73, String p74, String p75, Integer p76, String p77, Integer p78, String p79, String p80, String p81, Integer p82, String p83, String p84, String p85)
    {
        p1.getClass();
        this.id = p1;
        this.customerName = p2;
        this.cellPhone = p3;
        this.company = p4;
        this.position = p5;
        this.comAdress = p6;
        this.createdTime = p7;
        this.bookingNotice = p8;
        this.companyCode = p9;
        this.userId = p10;
        this.userName = p11;
        this.actState = p12;
        this.clueId = p13;
        this.planId = p14;
        this.wechatMatch = p15;
        this.lastActionTime = p16;
        this.progress = p17;
        this.progressName = p18;
        this.customerSource = p19;
        this.isDistribution = p20;
        this.callDuration = p21;
        this.callSeconds = p22;
        this.spare4 = p23;
        this.spare5 = p24;
        this.msgState = p25;
        this.userKey = p26;
        this.url = p27;
        this.qixinMatch = p28;
        this.msgPlanId = p29;
        this.mailState = p30;
        this.inRecycle = p31;
        this.isCloudPlan = p32;
        this.custLevel = p33;
        this.isInPlan = p34;
        this.isPush = p35;
        this.followTime = p36;
        this.isMsgPlan = p37;
        this.smsMessageSid = p38;
        this.isDelete = p39;
        this.editorID = p40;
        this.tracerIsReadModify = p41;
        this.multiCustLevel = p42;
        this.callType = p43;
        this.designatedStatus = p44;
        this.version = p45;
        this.editorName = p46;
        this.comMatchScore = p47;
        this.comActiveScore = p48;
        this.comTycScore = p49;
        this.comValidity = p50;
        this.comDistance = p51;
        this.comIndustryId = p52;
        this.comSite = p53;
        this.canCall = p54;
        this.departmentName = p55;
        this.departmentId = p56;
        this.createUserName = p57;
        this.validNum_na = p58;
        this.phoneRegistProvinceId_na = p59;
        this.phoneRegistCityId_na = p60;
        this.phoneRegistAddress_ik = p61;
        this.beforeUserKey = p62;
        this.lastToSeaTime = p63;
        this.bookingTime = p64;
        this.toSeaNum = p65;
        this.areaFlag = p66;
        this.updateTime = p67;
        this.updateUserName = p68;
        this.planComplete = p69;
        this.page = p70;
        this.canReceive = p71;
        this.delPhone = p72;
        this.ourCompany = p73;
        this.beforeUserName = p74;
        this.lastConnectTime = p75;
        this.lastConnectTimeDays = p76;
        this.friendWxIds = p77;
        this.isCustomerPush = p78;
        this.customerCallUserIds = p79;
        this.customerCallPickupUserIds = p80;
        this.contactState = p81;
        this.groupId = p82;
        this.groupName = p83;
        this.wechatID = p84;
        this.remark = p85;
        this.firstChar = "#";
        return;
    }

    public static synthetic com.yunke.module_api.bean.CustomerListBean copy$default(com.yunke.module_api.bean.CustomerListBean p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, Integer p32, String p33, String p34, String p35, Integer p36, String p37, String p38, Integer p39, String p40, Integer p41, String p42, String p43, Integer p44, String p45, Integer p46, String p47, String p48, String p49, String p50, String p51, Integer p52, String p53, String p54, Integer p55, Integer p56, Integer p57, Integer p58, Integer p59, String p60, Integer p61, String p62, Integer p63, String p64, String p65, String p66, Integer p67, Integer p68, String p69, String p70, Integer p71, Integer p72, Integer p73, Integer p74, Integer p75, String p76, String p77, Boolean p78, String p79, String p80, String p81, Integer p82, Integer p83, Integer p84, String p85, String p86, String p87, String p88, Integer p89, Integer p90, String p91, String p92, Boolean p93, Integer p94, Boolean p95, Boolean p96, Boolean p97, String p98, String p99, Integer p100, String p101, Integer p102, String p103, String p104, String p105, Integer p106, String p107, String p108, String p109, int p110, int p111, int p112, Object p113)
    {
        Integer v4_4;
        if ((p110 & 1) == 0) {
            v4_4 = p25;
        } else {
            v4_4 = p24.id;
        }
        String v5_0;
        if ((p110 & 2) == 0) {
            v5_0 = p26;
        } else {
            v5_0 = p24.customerName;
        }
        String v6_1;
        if ((p110 & 4) == 0) {
            v6_1 = p27;
        } else {
            v6_1 = p24.cellPhone;
        }
        String v7_1;
        if ((p110 & 8) == 0) {
            v7_1 = p28;
        } else {
            v7_1 = p24.company;
        }
        String v8_1;
        if ((p110 & 16) == 0) {
            v8_1 = p29;
        } else {
            v8_1 = p24.position;
        }
        String v9_1;
        if ((p110 & 32) == 0) {
            v9_1 = p30;
        } else {
            v9_1 = p24.comAdress;
        }
        String v10_1;
        if ((p110 & 64) == 0) {
            v10_1 = p31;
        } else {
            v10_1 = p24.createdTime;
        }
        Integer v11_1;
        if ((p110 & 128) == 0) {
            v11_1 = p32;
        } else {
            v11_1 = p24.bookingNotice;
        }
        String v12_1;
        if ((p110 & 256) == 0) {
            v12_1 = p33;
        } else {
            v12_1 = p24.companyCode;
        }
        String v13_1;
        if ((p110 & 512) == 0) {
            v13_1 = p34;
        } else {
            v13_1 = p24.userId;
        }
        String v14_1;
        if ((p110 & 1024) == 0) {
            v14_1 = p35;
        } else {
            v14_1 = p24.userName;
        }
        Integer v15_1;
        if ((p110 & 2048) == 0) {
            v15_1 = p36;
        } else {
            v15_1 = p24.actState;
        }
        Integer v4_2;
        if ((p110 & 4096) == 0) {
            v4_2 = p37;
        } else {
            v4_2 = p24.clueId;
        }
        Integer v4_5;
        if ((p110 & 8192) == 0) {
            v4_5 = p38;
        } else {
            v4_5 = p24.planId;
        }
        Integer v4_7;
        if ((p110 & 16384) == 0) {
            v4_7 = p39;
        } else {
            v4_7 = p24.wechatMatch;
        }
        String v1_80;
        if ((p110 & 32768) == 0) {
            v1_80 = p40;
        } else {
            v1_80 = p24.lastActionTime;
        }
        String v1_81;
        if ((p110 & 65536) == 0) {
            v1_81 = p41;
        } else {
            v1_81 = p24.progress;
        }
        String v1_82;
        if ((p110 & 131072) == 0) {
            v1_82 = p42;
        } else {
            v1_82 = p24.progressName;
        }
        String v1_83;
        if ((p110 & 262144) == 0) {
            v1_83 = p43;
        } else {
            v1_83 = p24.customerSource;
        }
        String v1_84;
        if ((p110 & 524288) == 0) {
            v1_84 = p44;
        } else {
            v1_84 = p24.isDistribution;
        }
        String v1_1;
        if ((p110 & 1048576) == 0) {
            v1_1 = p45;
        } else {
            v1_1 = p24.callDuration;
        }
        String v1_2;
        if ((p110 & 2097152) == 0) {
            v1_2 = p46;
        } else {
            v1_2 = p24.callSeconds;
        }
        String v1_3;
        if ((p110 & 4194304) == 0) {
            v1_3 = p47;
        } else {
            v1_3 = p24.spare4;
        }
        String v1_4;
        if ((p110 & 8388608) == 0) {
            v1_4 = p48;
        } else {
            v1_4 = p24.spare5;
        }
        String v1_5;
        if ((p110 & 16777216) == 0) {
            v1_5 = p49;
        } else {
            v1_5 = p24.msgState;
        }
        String v1_6;
        if ((p110 & 33554432) == 0) {
            v1_6 = p50;
        } else {
            v1_6 = p24.userKey;
        }
        String v1_7;
        if ((p110 & 67108864) == 0) {
            v1_7 = p51;
        } else {
            v1_7 = p24.url;
        }
        String v1_8;
        if ((p110 & 134217728) == 0) {
            v1_8 = p52;
        } else {
            v1_8 = p24.qixinMatch;
        }
        String v1_9;
        if ((p110 & 268435456) == 0) {
            v1_9 = p53;
        } else {
            v1_9 = p24.msgPlanId;
        }
        String v1_10;
        if ((p110 & 536870912) == 0) {
            v1_10 = p54;
        } else {
            v1_10 = p24.mailState;
        }
        String v1_11;
        if ((p110 & 1073741824) == 0) {
            v1_11 = p55;
        } else {
            v1_11 = p24.inRecycle;
        }
        String v1_12;
        if ((p110 & -2147483648) == 0) {
            v1_12 = p56;
        } else {
            v1_12 = p24.isCloudPlan;
        }
        String v1_13;
        if ((p111 & 1) == 0) {
            v1_13 = p57;
        } else {
            v1_13 = p24.custLevel;
        }
        String v1_14;
        if ((p111 & 2) == 0) {
            v1_14 = p58;
        } else {
            v1_14 = p24.isInPlan;
        }
        String v1_15;
        if ((p111 & 4) == 0) {
            v1_15 = p59;
        } else {
            v1_15 = p24.isPush;
        }
        String v1_16;
        if ((p111 & 8) == 0) {
            v1_16 = p60;
        } else {
            v1_16 = p24.followTime;
        }
        String v1_17;
        if ((p111 & 16) == 0) {
            v1_17 = p61;
        } else {
            v1_17 = p24.isMsgPlan;
        }
        String v1_18;
        if ((p111 & 32) == 0) {
            v1_18 = p62;
        } else {
            v1_18 = p24.smsMessageSid;
        }
        String v1_19;
        if ((p111 & 64) == 0) {
            v1_19 = p63;
        } else {
            v1_19 = p24.isDelete;
        }
        String v1_21;
        if ((p111 & 128) == 0) {
            v1_21 = p64;
        } else {
            v1_21 = p24.editorID;
        }
        String v1_23;
        if ((p111 & 256) == 0) {
            v1_23 = p65;
        } else {
            v1_23 = p24.tracerIsReadModify;
        }
        String v1_25;
        if ((p111 & 512) == 0) {
            v1_25 = p66;
        } else {
            v1_25 = p24.multiCustLevel;
        }
        String v1_27;
        if ((p111 & 1024) == 0) {
            v1_27 = p67;
        } else {
            v1_27 = p24.callType;
        }
        String v1_29;
        if ((p111 & 2048) == 0) {
            v1_29 = p68;
        } else {
            v1_29 = p24.designatedStatus;
        }
        String v1_31;
        if ((p111 & 4096) == 0) {
            v1_31 = p69;
        } else {
            v1_31 = p24.version;
        }
        String v1_33;
        if ((p111 & 8192) == 0) {
            v1_33 = p70;
        } else {
            v1_33 = p24.editorName;
        }
        String v1_35;
        if ((p111 & 16384) == 0) {
            v1_35 = p71;
        } else {
            v1_35 = p24.comMatchScore;
        }
        String v1_36;
        if ((p111 & 32768) == 0) {
            v1_36 = p72;
        } else {
            v1_36 = p24.comActiveScore;
        }
        String v1_37;
        if ((p111 & 65536) == 0) {
            v1_37 = p73;
        } else {
            v1_37 = p24.comTycScore;
        }
        String v1_38;
        if ((p111 & 131072) == 0) {
            v1_38 = p74;
        } else {
            v1_38 = p24.comValidity;
        }
        String v1_39;
        if ((p111 & 262144) == 0) {
            v1_39 = p75;
        } else {
            v1_39 = p24.comDistance;
        }
        String v1_40;
        if ((p111 & 524288) == 0) {
            v1_40 = p76;
        } else {
            v1_40 = p24.comIndustryId;
        }
        String v1_41;
        if ((p111 & 1048576) == 0) {
            v1_41 = p77;
        } else {
            v1_41 = p24.comSite;
        }
        String v1_42;
        if ((p111 & 2097152) == 0) {
            v1_42 = p78;
        } else {
            v1_42 = p24.canCall;
        }
        String v1_43;
        if ((p111 & 4194304) == 0) {
            v1_43 = p79;
        } else {
            v1_43 = p24.departmentName;
        }
        String v1_44;
        if ((p111 & 8388608) == 0) {
            v1_44 = p80;
        } else {
            v1_44 = p24.departmentId;
        }
        String v1_45;
        if ((p111 & 16777216) == 0) {
            v1_45 = p81;
        } else {
            v1_45 = p24.createUserName;
        }
        String v1_46;
        if ((p111 & 33554432) == 0) {
            v1_46 = p82;
        } else {
            v1_46 = p24.validNum_na;
        }
        String v1_47;
        if ((p111 & 67108864) == 0) {
            v1_47 = p83;
        } else {
            v1_47 = p24.phoneRegistProvinceId_na;
        }
        String v1_48;
        if ((p111 & 134217728) == 0) {
            v1_48 = p84;
        } else {
            v1_48 = p24.phoneRegistCityId_na;
        }
        String v1_49;
        if ((p111 & 268435456) == 0) {
            v1_49 = p85;
        } else {
            v1_49 = p24.phoneRegistAddress_ik;
        }
        String v1_50;
        if ((p111 & 536870912) == 0) {
            v1_50 = p86;
        } else {
            v1_50 = p24.beforeUserKey;
        }
        String v1_51;
        if ((p111 & 1073741824) == 0) {
            v1_51 = p87;
        } else {
            v1_51 = p24.lastToSeaTime;
        }
        String v2_2;
        if ((p111 & -2147483648) == 0) {
            v2_2 = p88;
        } else {
            v2_2 = p24.bookingTime;
        }
        String v1_52;
        if ((p112 & 1) == 0) {
            v1_52 = p89;
        } else {
            v1_52 = p24.toSeaNum;
        }
        String v1_53;
        if ((p112 & 2) == 0) {
            v1_53 = p90;
        } else {
            v1_53 = p24.areaFlag;
        }
        String v1_54;
        if ((p112 & 4) == 0) {
            v1_54 = p91;
        } else {
            v1_54 = p24.updateTime;
        }
        String v1_55;
        if ((p112 & 8) == 0) {
            v1_55 = p92;
        } else {
            v1_55 = p24.updateUserName;
        }
        String v1_56;
        if ((p112 & 16) == 0) {
            v1_56 = p93;
        } else {
            v1_56 = p24.planComplete;
        }
        String v1_57;
        if ((p112 & 32) == 0) {
            v1_57 = p94;
        } else {
            v1_57 = p24.page;
        }
        String v1_58;
        if ((p112 & 64) == 0) {
            v1_58 = p95;
        } else {
            v1_58 = p24.canReceive;
        }
        String v1_60;
        if ((p112 & 128) == 0) {
            v1_60 = p96;
        } else {
            v1_60 = p24.delPhone;
        }
        String v1_62;
        if ((p112 & 256) == 0) {
            v1_62 = p97;
        } else {
            v1_62 = p24.ourCompany;
        }
        String v1_64;
        if ((p112 & 512) == 0) {
            v1_64 = p98;
        } else {
            v1_64 = p24.beforeUserName;
        }
        String v1_66;
        if ((p112 & 1024) == 0) {
            v1_66 = p99;
        } else {
            v1_66 = p24.lastConnectTime;
        }
        String v1_68;
        if ((p112 & 2048) == 0) {
            v1_68 = p100;
        } else {
            v1_68 = p24.lastConnectTimeDays;
        }
        String v1_70;
        if ((p112 & 4096) == 0) {
            v1_70 = p101;
        } else {
            v1_70 = p24.friendWxIds;
        }
        String v1_72;
        if ((p112 & 8192) == 0) {
            v1_72 = p102;
        } else {
            v1_72 = p24.isCustomerPush;
        }
        String v1_74;
        if ((p112 & 16384) == 0) {
            v1_74 = p103;
        } else {
            v1_74 = p24.customerCallUserIds;
        }
        String v1_75;
        if ((p112 & 32768) == 0) {
            v1_75 = p104;
        } else {
            v1_75 = p24.customerCallPickupUserIds;
        }
        String v1_76;
        if ((p112 & 65536) == 0) {
            v1_76 = p105;
        } else {
            v1_76 = p24.contactState;
        }
        String v1_77;
        if ((p112 & 131072) == 0) {
            v1_77 = p106;
        } else {
            v1_77 = p24.groupId;
        }
        String v1_78;
        if ((p112 & 262144) == 0) {
            v1_78 = p107;
        } else {
            v1_78 = p24.groupName;
        }
        String v1_79;
        if ((p112 & 524288) == 0) {
            v1_79 = p108;
        } else {
            v1_79 = p24.wechatID;
        }
        String v110_1;
        if ((p112 & 1048576) == 0) {
            v110_1 = p109;
        } else {
            v110_1 = p24.remark;
        }
        return p24.copy(v4_4, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v4_2, v4_5, v4_7, v1_80, v1_81, v1_82, v1_83, v1_84, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_16, v1_17, v1_18, v1_19, v1_21, v1_23, v1_25, v1_27, v1_29, v1_31, v1_33, v1_35, v1_36, v1_37, v1_38, v1_39, v1_40, v1_41, v1_42, v1_43, v1_44, v1_45, v1_46, v1_47, v1_48, v1_49, v1_50, v1_51, v2_2, v1_52, v1_53, v1_54, v1_55, v1_56, v1_57, v1_58, v1_60, v1_62, v1_64, v1_66, v1_68, v1_70, v1_72, v1_74, v1_75, v1_76, v1_77, v1_78, v1_79, v110_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.userId;
    }

    public final String component11()
    {
        return this.userName;
    }

    public final Integer component12()
    {
        return this.actState;
    }

    public final String component13()
    {
        return this.clueId;
    }

    public final String component14()
    {
        return this.planId;
    }

    public final Integer component15()
    {
        return this.wechatMatch;
    }

    public final String component16()
    {
        return this.lastActionTime;
    }

    public final Integer component17()
    {
        return this.progress;
    }

    public final String component18()
    {
        return this.progressName;
    }

    public final String component19()
    {
        return this.customerSource;
    }

    public final String component2()
    {
        return this.customerName;
    }

    public final Integer component20()
    {
        return this.isDistribution;
    }

    public final String component21()
    {
        return this.callDuration;
    }

    public final Integer component22()
    {
        return this.callSeconds;
    }

    public final String component23()
    {
        return this.spare4;
    }

    public final String component24()
    {
        return this.spare5;
    }

    public final String component25()
    {
        return this.msgState;
    }

    public final String component26()
    {
        return this.userKey;
    }

    public final String component27()
    {
        return this.url;
    }

    public final Integer component28()
    {
        return this.qixinMatch;
    }

    public final String component29()
    {
        return this.msgPlanId;
    }

    public final String component3()
    {
        return this.cellPhone;
    }

    public final String component30()
    {
        return this.mailState;
    }

    public final Integer component31()
    {
        return this.inRecycle;
    }

    public final Integer component32()
    {
        return this.isCloudPlan;
    }

    public final Integer component33()
    {
        return this.custLevel;
    }

    public final Integer component34()
    {
        return this.isInPlan;
    }

    public final Integer component35()
    {
        return this.isPush;
    }

    public final String component36()
    {
        return this.followTime;
    }

    public final Integer component37()
    {
        return this.isMsgPlan;
    }

    public final String component38()
    {
        return this.smsMessageSid;
    }

    public final Integer component39()
    {
        return this.isDelete;
    }

    public final String component4()
    {
        return this.company;
    }

    public final String component40()
    {
        return this.editorID;
    }

    public final String component41()
    {
        return this.tracerIsReadModify;
    }

    public final String component42()
    {
        return this.multiCustLevel;
    }

    public final Integer component43()
    {
        return this.callType;
    }

    public final Integer component44()
    {
        return this.designatedStatus;
    }

    public final String component45()
    {
        return this.version;
    }

    public final String component46()
    {
        return this.editorName;
    }

    public final Integer component47()
    {
        return this.comMatchScore;
    }

    public final Integer component48()
    {
        return this.comActiveScore;
    }

    public final Integer component49()
    {
        return this.comTycScore;
    }

    public final String component5()
    {
        return this.position;
    }

    public final Integer component50()
    {
        return this.comValidity;
    }

    public final Integer component51()
    {
        return this.comDistance;
    }

    public final String component52()
    {
        return this.comIndustryId;
    }

    public final String component53()
    {
        return this.comSite;
    }

    public final Boolean component54()
    {
        return this.canCall;
    }

    public final String component55()
    {
        return this.departmentName;
    }

    public final String component56()
    {
        return this.departmentId;
    }

    public final String component57()
    {
        return this.createUserName;
    }

    public final Integer component58()
    {
        return this.validNum_na;
    }

    public final Integer component59()
    {
        return this.phoneRegistProvinceId_na;
    }

    public final String component6()
    {
        return this.comAdress;
    }

    public final Integer component60()
    {
        return this.phoneRegistCityId_na;
    }

    public final String component61()
    {
        return this.phoneRegistAddress_ik;
    }

    public final String component62()
    {
        return this.beforeUserKey;
    }

    public final String component63()
    {
        return this.lastToSeaTime;
    }

    public final String component64()
    {
        return this.bookingTime;
    }

    public final Integer component65()
    {
        return this.toSeaNum;
    }

    public final Integer component66()
    {
        return this.areaFlag;
    }

    public final String component67()
    {
        return this.updateTime;
    }

    public final String component68()
    {
        return this.updateUserName;
    }

    public final Boolean component69()
    {
        return this.planComplete;
    }

    public final String component7()
    {
        return this.createdTime;
    }

    public final Integer component70()
    {
        return this.page;
    }

    public final Boolean component71()
    {
        return this.canReceive;
    }

    public final Boolean component72()
    {
        return this.delPhone;
    }

    public final Boolean component73()
    {
        return this.ourCompany;
    }

    public final String component74()
    {
        return this.beforeUserName;
    }

    public final String component75()
    {
        return this.lastConnectTime;
    }

    public final Integer component76()
    {
        return this.lastConnectTimeDays;
    }

    public final String component77()
    {
        return this.friendWxIds;
    }

    public final Integer component78()
    {
        return this.isCustomerPush;
    }

    public final String component79()
    {
        return this.customerCallUserIds;
    }

    public final Integer component8()
    {
        return this.bookingNotice;
    }

    public final String component80()
    {
        return this.customerCallPickupUserIds;
    }

    public final String component81()
    {
        return this.contactState;
    }

    public final Integer component82()
    {
        return this.groupId;
    }

    public final String component83()
    {
        return this.groupName;
    }

    public final String component84()
    {
        return this.wechatID;
    }

    public final String component85()
    {
        return this.remark;
    }

    public final String component9()
    {
        return this.companyCode;
    }

    public final com.yunke.module_api.bean.CustomerListBean copy(String p87, String p88, String p89, String p90, String p91, String p92, String p93, Integer p94, String p95, String p96, String p97, Integer p98, String p99, String p100, Integer p101, String p102, Integer p103, String p104, String p105, Integer p106, String p107, Integer p108, String p109, String p110, String p111, String p112, String p113, Integer p114, String p115, String p116, Integer p117, Integer p118, Integer p119, Integer p120, Integer p121, String p122, Integer p123, String p124, Integer p125, String p126, String p127, String p128, Integer p129, Integer p130, String p131, String p132, Integer p133, Integer p134, Integer p135, Integer p136, Integer p137, String p138, String p139, Boolean p140, String p141, String p142, String p143, Integer p144, Integer p145, Integer p146, String p147, String p148, String p149, String p150, Integer p151, Integer p152, String p153, String p154, Boolean p155, Integer p156, Boolean p157, Boolean p158, Boolean p159, String p160, String p161, Integer p162, String p163, Integer p164, String p165, String p166, String p167, Integer p168, String p169, String p170, String p171)
    {
        p87.getClass();
        return new com.yunke.module_api.bean.CustomerListBean(p87, p88, p89, p90, p91, p92, p93, p94, p95, p96, p97, p98, p99, p100, p101, p102, p103, p104, p105, p106, p107, p108, p109, p110, p111, p112, p113, p114, p115, p116, p117, p118, p119, p120, p121, p122, p123, p124, p125, p126, p127, p128, p129, p130, p131, p132, p133, p134, p135, p136, p137, p138, p139, p140, p141, p142, p143, p144, p145, p146, p147, p148, p149, p150, p151, p152, p153, p154, p155, p156, p157, p158, p159, p160, p161, p162, p163, p164, p165, p166, p167, p168, p169, p170, p171);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CustomerListBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.CustomerListBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.CustomerListBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_api.bean.CustomerListBean) p5).cellPhone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_api.bean.CustomerListBean) p5).company)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.CustomerListBean) p5).position)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.comAdress, ((com.yunke.module_api.bean.CustomerListBean) p5).comAdress)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createdTime, ((com.yunke.module_api.bean.CustomerListBean) p5).createdTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.bookingNotice, ((com.yunke.module_api.bean.CustomerListBean) p5).bookingNotice)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.CustomerListBean) p5).companyCode)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.CustomerListBean) p5).userId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_api.bean.CustomerListBean) p5).userName)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.actState, ((com.yunke.module_api.bean.CustomerListBean) p5).actState)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.clueId, ((com.yunke.module_api.bean.CustomerListBean) p5).clueId)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.planId, ((com.yunke.module_api.bean.CustomerListBean) p5).planId)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatMatch, ((com.yunke.module_api.bean.CustomerListBean) p5).wechatMatch)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastActionTime, ((com.yunke.module_api.bean.CustomerListBean) p5).lastActionTime)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.progress, ((com.yunke.module_api.bean.CustomerListBean) p5).progress)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.progressName, ((com.yunke.module_api.bean.CustomerListBean) p5).progressName)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerSource, ((com.yunke.module_api.bean.CustomerListBean) p5).customerSource)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isDistribution, ((com.yunke.module_api.bean.CustomerListBean) p5).isDistribution)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callDuration, ((com.yunke.module_api.bean.CustomerListBean) p5).callDuration)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callSeconds, ((com.yunke.module_api.bean.CustomerListBean) p5).callSeconds)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.spare4, ((com.yunke.module_api.bean.CustomerListBean) p5).spare4)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.spare5, ((com.yunke.module_api.bean.CustomerListBean) p5).spare5)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgState, ((com.yunke.module_api.bean.CustomerListBean) p5).msgState)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userKey, ((com.yunke.module_api.bean.CustomerListBean) p5).userKey)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.CustomerListBean) p5).url)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.qixinMatch, ((com.yunke.module_api.bean.CustomerListBean) p5).qixinMatch)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgPlanId, ((com.yunke.module_api.bean.CustomerListBean) p5).msgPlanId)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.mailState, ((com.yunke.module_api.bean.CustomerListBean) p5).mailState)) {
                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.inRecycle, ((com.yunke.module_api.bean.CustomerListBean) p5).inRecycle)) {
                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCloudPlan, ((com.yunke.module_api.bean.CustomerListBean) p5).isCloudPlan)) {
                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.custLevel, ((com.yunke.module_api.bean.CustomerListBean) p5).custLevel)) {
                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isInPlan, ((com.yunke.module_api.bean.CustomerListBean) p5).isInPlan)) {
                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isPush, ((com.yunke.module_api.bean.CustomerListBean) p5).isPush)) {
                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.followTime, ((com.yunke.module_api.bean.CustomerListBean) p5).followTime)) {
                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isMsgPlan, ((com.yunke.module_api.bean.CustomerListBean) p5).isMsgPlan)) {
                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.smsMessageSid, ((com.yunke.module_api.bean.CustomerListBean) p5).smsMessageSid)) {
                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isDelete, ((com.yunke.module_api.bean.CustomerListBean) p5).isDelete)) {
                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.editorID, ((com.yunke.module_api.bean.CustomerListBean) p5).editorID)) {
                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tracerIsReadModify, ((com.yunke.module_api.bean.CustomerListBean) p5).tracerIsReadModify)) {
                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.multiCustLevel, ((com.yunke.module_api.bean.CustomerListBean) p5).multiCustLevel)) {
                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callType, ((com.yunke.module_api.bean.CustomerListBean) p5).callType)) {
                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.designatedStatus, ((com.yunke.module_api.bean.CustomerListBean) p5).designatedStatus)) {
                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.module_api.bean.CustomerListBean) p5).version)) {
                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.editorName, ((com.yunke.module_api.bean.CustomerListBean) p5).editorName)) {
                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comMatchScore, ((com.yunke.module_api.bean.CustomerListBean) p5).comMatchScore)) {
                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comActiveScore, ((com.yunke.module_api.bean.CustomerListBean) p5).comActiveScore)) {
                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.comTycScore, ((com.yunke.module_api.bean.CustomerListBean) p5).comTycScore)) {
                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.comValidity, ((com.yunke.module_api.bean.CustomerListBean) p5).comValidity)) {
                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comDistance, ((com.yunke.module_api.bean.CustomerListBean) p5).comDistance)) {
                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comIndustryId, ((com.yunke.module_api.bean.CustomerListBean) p5).comIndustryId)) {
                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.comSite, ((com.yunke.module_api.bean.CustomerListBean) p5).comSite)) {
                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.canCall, ((com.yunke.module_api.bean.CustomerListBean) p5).canCall)) {
                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.departmentName, ((com.yunke.module_api.bean.CustomerListBean) p5).departmentName)) {
                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.departmentId, ((com.yunke.module_api.bean.CustomerListBean) p5).departmentId)) {
                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserName, ((com.yunke.module_api.bean.CustomerListBean) p5).createUserName)) {
                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.validNum_na, ((com.yunke.module_api.bean.CustomerListBean) p5).validNum_na)) {
                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneRegistProvinceId_na, ((com.yunke.module_api.bean.CustomerListBean) p5).phoneRegistProvinceId_na)) {
                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneRegistCityId_na, ((com.yunke.module_api.bean.CustomerListBean) p5).phoneRegistCityId_na)) {
                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneRegistAddress_ik, ((com.yunke.module_api.bean.CustomerListBean) p5).phoneRegistAddress_ik)) {
                                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.beforeUserKey, ((com.yunke.module_api.bean.CustomerListBean) p5).beforeUserKey)) {
                                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastToSeaTime, ((com.yunke.module_api.bean.CustomerListBean) p5).lastToSeaTime)) {
                                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.bookingTime, ((com.yunke.module_api.bean.CustomerListBean) p5).bookingTime)) {
                                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.toSeaNum, ((com.yunke.module_api.bean.CustomerListBean) p5).toSeaNum)) {
                                                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.areaFlag, ((com.yunke.module_api.bean.CustomerListBean) p5).areaFlag)) {
                                                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.module_api.bean.CustomerListBean) p5).updateTime)) {
                                                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateUserName, ((com.yunke.module_api.bean.CustomerListBean) p5).updateUserName)) {
                                                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.planComplete, ((com.yunke.module_api.bean.CustomerListBean) p5).planComplete)) {
                                                                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.page, ((com.yunke.module_api.bean.CustomerListBean) p5).page)) {
                                                                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.canReceive, ((com.yunke.module_api.bean.CustomerListBean) p5).canReceive)) {
                                                                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.delPhone, ((com.yunke.module_api.bean.CustomerListBean) p5).delPhone)) {
                                                                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ourCompany, ((com.yunke.module_api.bean.CustomerListBean) p5).ourCompany)) {
                                                                                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.beforeUserName, ((com.yunke.module_api.bean.CustomerListBean) p5).beforeUserName)) {
                                                                                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastConnectTime, ((com.yunke.module_api.bean.CustomerListBean) p5).lastConnectTime)) {
                                                                                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.lastConnectTimeDays, ((com.yunke.module_api.bean.CustomerListBean) p5).lastConnectTimeDays)) {
                                                                                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendWxIds, ((com.yunke.module_api.bean.CustomerListBean) p5).friendWxIds)) {
                                                                                                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCustomerPush, ((com.yunke.module_api.bean.CustomerListBean) p5).isCustomerPush)) {
                                                                                                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCallUserIds, ((com.yunke.module_api.bean.CustomerListBean) p5).customerCallUserIds)) {
                                                                                                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCallPickupUserIds, ((com.yunke.module_api.bean.CustomerListBean) p5).customerCallPickupUserIds)) {
                                                                                                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contactState, ((com.yunke.module_api.bean.CustomerListBean) p5).contactState)) {
                                                                                                                                                                                                                                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.module_api.bean.CustomerListBean) p5).groupId)) {
                                                                                                                                                                                                                                                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.module_api.bean.CustomerListBean) p5).groupName)) {
                                                                                                                                                                                                                                                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatID, ((com.yunke.module_api.bean.CustomerListBean) p5).wechatID)) {
                                                                                                                                                                                                                                                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_api.bean.CustomerListBean) p5).remark)) {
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
                                                                                                                            return 0;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return 0;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return 0;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return 0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return 0;
                                                                                                    }
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            } else {
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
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

    public final Integer getActState()
    {
        return this.actState;
    }

    public final Integer getAreaFlag()
    {
        return this.areaFlag;
    }

    public final String getBeforeUserKey()
    {
        return this.beforeUserKey;
    }

    public final String getBeforeUserName()
    {
        return this.beforeUserName;
    }

    public final Integer getBookingNotice()
    {
        return this.bookingNotice;
    }

    public final String getBookingTime()
    {
        return this.bookingTime;
    }

    public final String getCallDuration()
    {
        return this.callDuration;
    }

    public final Integer getCallSeconds()
    {
        return this.callSeconds;
    }

    public final Integer getCallType()
    {
        return this.callType;
    }

    public final Boolean getCanCall()
    {
        return this.canCall;
    }

    public final Boolean getCanReceive()
    {
        return this.canReceive;
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getClueId()
    {
        return this.clueId;
    }

    public final Integer getComActiveScore()
    {
        return this.comActiveScore;
    }

    public final String getComAdress()
    {
        return this.comAdress;
    }

    public final Integer getComDistance()
    {
        return this.comDistance;
    }

    public final String getComIndustryId()
    {
        return this.comIndustryId;
    }

    public final Integer getComMatchScore()
    {
        return this.comMatchScore;
    }

    public final String getComSite()
    {
        return this.comSite;
    }

    public final Integer getComTycScore()
    {
        return this.comTycScore;
    }

    public final Integer getComValidity()
    {
        return this.comValidity;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getContactState()
    {
        return this.contactState;
    }

    public final String getCreateUserName()
    {
        return this.createUserName;
    }

    public final String getCreatedTime()
    {
        return this.createdTime;
    }

    public final Integer getCustLevel()
    {
        return this.custLevel;
    }

    public final String getCustomerCallPickupUserIds()
    {
        return this.customerCallPickupUserIds;
    }

    public final String getCustomerCallUserIds()
    {
        return this.customerCallUserIds;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final String getCustomerSource()
    {
        return this.customerSource;
    }

    public final Boolean getDelPhone()
    {
        return this.delPhone;
    }

    public final String getDepartmentId()
    {
        return this.departmentId;
    }

    public final String getDepartmentName()
    {
        return this.departmentName;
    }

    public final Integer getDesignatedStatus()
    {
        return this.designatedStatus;
    }

    public final String getEditorID()
    {
        return this.editorID;
    }

    public final String getEditorName()
    {
        return this.editorName;
    }

    public final String getFirstChar()
    {
        return this.firstChar;
    }

    public final String getFollowTime()
    {
        return this.followTime;
    }

    public final String getFriendWxIds()
    {
        return this.friendWxIds;
    }

    public final Integer getGroupId()
    {
        return this.groupId;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final String getId()
    {
        return this.id;
    }

    public final Integer getInRecycle()
    {
        return this.inRecycle;
    }

    public final String getLastActionTime()
    {
        return this.lastActionTime;
    }

    public final String getLastConnectTime()
    {
        return this.lastConnectTime;
    }

    public final Integer getLastConnectTimeDays()
    {
        return this.lastConnectTimeDays;
    }

    public final String getLastToSeaTime()
    {
        return this.lastToSeaTime;
    }

    public final String getMailState()
    {
        return this.mailState;
    }

    public final String getMsgPlanId()
    {
        return this.msgPlanId;
    }

    public final String getMsgState()
    {
        return this.msgState;
    }

    public final String getMultiCustLevel()
    {
        return this.multiCustLevel;
    }

    public final Boolean getOurCompany()
    {
        return this.ourCompany;
    }

    public final Integer getPage()
    {
        return this.page;
    }

    public final String getPhoneRegistAddress_ik()
    {
        return this.phoneRegistAddress_ik;
    }

    public final Integer getPhoneRegistCityId_na()
    {
        return this.phoneRegistCityId_na;
    }

    public final Integer getPhoneRegistProvinceId_na()
    {
        return this.phoneRegistProvinceId_na;
    }

    public final Boolean getPlanComplete()
    {
        return this.planComplete;
    }

    public final String getPlanId()
    {
        return this.planId;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final Integer getProgress()
    {
        return this.progress;
    }

    public final String getProgressName()
    {
        return this.progressName;
    }

    public final Integer getQixinMatch()
    {
        return this.qixinMatch;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getSmsMessageSid()
    {
        return this.smsMessageSid;
    }

    public final String getSpare4()
    {
        return this.spare4;
    }

    public final String getSpare5()
    {
        return this.spare5;
    }

    public final Integer getToSeaNum()
    {
        return this.toSeaNum;
    }

    public final String getTracerIsReadModify()
    {
        return this.tracerIsReadModify;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUpdateUserName()
    {
        return this.updateUserName;
    }

    public final String getUrl()
    {
        return this.url;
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

    public final Integer getValidNum_na()
    {
        return this.validNum_na;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public final String getWechatID()
    {
        return this.wechatID;
    }

    public final Integer getWechatMatch()
    {
        return this.wechatMatch;
    }

    public int hashCode()
    {
        int v1_160;
        int v0_66 = (this.id.hashCode() * 31);
        int v1_94 = this.customerName;
        int v2 = 0;
        if (v1_94 != 0) {
            v1_160 = v1_94.hashCode();
        } else {
            v1_160 = 0;
        }
        int v1_16;
        int v0_6 = ((v0_66 + v1_160) * 31);
        int v1_6 = this.cellPhone;
        if (v1_6 != 0) {
            v1_16 = v1_6.hashCode();
        } else {
            v1_16 = 0;
        }
        int v1_38;
        int v0_28 = ((v0_6 + v1_16) * 31);
        int v1_28 = this.company;
        if (v1_28 != 0) {
            v1_38 = v1_28.hashCode();
        } else {
            v1_38 = 0;
        }
        int v1_60;
        int v0_51 = ((v0_28 + v1_38) * 31);
        int v1_50 = this.position;
        if (v1_50 != 0) {
            v1_60 = v1_50.hashCode();
        } else {
            v1_60 = 0;
        }
        int v1_82;
        int v0_74 = ((v0_51 + v1_60) * 31);
        int v1_72 = this.comAdress;
        if (v1_72 != 0) {
            v1_82 = v1_72.hashCode();
        } else {
            v1_82 = 0;
        }
        int v1_105;
        int v0_96 = ((v0_74 + v1_82) * 31);
        int v1_95 = this.createdTime;
        if (v1_95 != 0) {
            v1_105 = v1_95.hashCode();
        } else {
            v1_105 = 0;
        }
        int v1_127;
        int v0_118 = ((v0_96 + v1_105) * 31);
        int v1_117 = this.bookingNotice;
        if (v1_117 != 0) {
            v1_127 = v1_117.hashCode();
        } else {
            v1_127 = 0;
        }
        int v1_149;
        int v0_140 = ((v0_118 + v1_127) * 31);
        int v1_139 = this.companyCode;
        if (v1_139 != 0) {
            v1_149 = v1_139.hashCode();
        } else {
            v1_149 = 0;
        }
        int v1_155;
        int v0_159 = ((v0_140 + v1_149) * 31);
        int v1_154 = this.userId;
        if (v1_154 != 0) {
            v1_155 = v1_154.hashCode();
        } else {
            v1_155 = 0;
        }
        int v1_157;
        int v0_161 = ((v0_159 + v1_155) * 31);
        int v1_156 = this.userName;
        if (v1_156 != 0) {
            v1_157 = v1_156.hashCode();
        } else {
            v1_157 = 0;
        }
        int v1_159;
        int v0_163 = ((v0_161 + v1_157) * 31);
        int v1_158 = this.actState;
        if (v1_158 != 0) {
            v1_159 = v1_158.hashCode();
        } else {
            v1_159 = 0;
        }
        int v1_162;
        int v0_165 = ((v0_163 + v1_159) * 31);
        int v1_161 = this.clueId;
        if (v1_161 != 0) {
            v1_162 = v1_161.hashCode();
        } else {
            v1_162 = 0;
        }
        int v1_164;
        int v0_167 = ((v0_165 + v1_162) * 31);
        int v1_163 = this.planId;
        if (v1_163 != 0) {
            v1_164 = v1_163.hashCode();
        } else {
            v1_164 = 0;
        }
        int v1_0;
        int v0_169 = ((v0_167 + v1_164) * 31);
        int v1_165 = this.wechatMatch;
        if (v1_165 != 0) {
            v1_0 = v1_165.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_3 = ((v0_169 + v1_0) * 31);
        int v1_1 = this.lastActionTime;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_3 + v1_2) * 31);
        int v1_3 = this.progress;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_7;
        int v0_8 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.progressName;
        if (v1_5 != 0) {
            v1_7 = v1_5.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_9;
        int v0_10 = ((v0_8 + v1_7) * 31);
        int v1_8 = this.customerSource;
        if (v1_8 != 0) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_9) * 31);
        int v1_10 = this.isDistribution;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.callDuration;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.callSeconds;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v1_18;
        int v0_18 = ((v0_16 + v1_15) * 31);
        int v1_17 = this.spare4;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_20;
        int v0_20 = ((v0_18 + v1_18) * 31);
        int v1_19 = this.spare5;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v1_22;
        int v0_22 = ((v0_20 + v1_20) * 31);
        int v1_21 = this.msgState;
        if (v1_21 != 0) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        int v1_24;
        int v0_25 = ((v0_22 + v1_22) * 31);
        int v1_23 = this.userKey;
        if (v1_23 != 0) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v1_26;
        int v0_27 = ((v0_25 + v1_24) * 31);
        int v1_25 = this.url;
        if (v1_25 != 0) {
            v1_26 = v1_25.hashCode();
        } else {
            v1_26 = 0;
        }
        int v1_29;
        int v0_30 = ((v0_27 + v1_26) * 31);
        int v1_27 = this.qixinMatch;
        if (v1_27 != 0) {
            v1_29 = v1_27.hashCode();
        } else {
            v1_29 = 0;
        }
        int v1_31;
        int v0_32 = ((v0_30 + v1_29) * 31);
        int v1_30 = this.msgPlanId;
        if (v1_30 != 0) {
            v1_31 = v1_30.hashCode();
        } else {
            v1_31 = 0;
        }
        int v1_33;
        int v0_35 = ((v0_32 + v1_31) * 31);
        int v1_32 = this.mailState;
        if (v1_32 != 0) {
            v1_33 = v1_32.hashCode();
        } else {
            v1_33 = 0;
        }
        int v1_35;
        int v0_37 = ((v0_35 + v1_33) * 31);
        int v1_34 = this.inRecycle;
        if (v1_34 != 0) {
            v1_35 = v1_34.hashCode();
        } else {
            v1_35 = 0;
        }
        int v1_37;
        int v0_39 = ((v0_37 + v1_35) * 31);
        int v1_36 = this.isCloudPlan;
        if (v1_36 != 0) {
            v1_37 = v1_36.hashCode();
        } else {
            v1_37 = 0;
        }
        int v1_40;
        int v0_41 = ((v0_39 + v1_37) * 31);
        int v1_39 = this.custLevel;
        if (v1_39 != 0) {
            v1_40 = v1_39.hashCode();
        } else {
            v1_40 = 0;
        }
        int v1_42;
        int v0_43 = ((v0_41 + v1_40) * 31);
        int v1_41 = this.isInPlan;
        if (v1_41 != 0) {
            v1_42 = v1_41.hashCode();
        } else {
            v1_42 = 0;
        }
        int v1_44;
        int v0_45 = ((v0_43 + v1_42) * 31);
        int v1_43 = this.isPush;
        if (v1_43 != 0) {
            v1_44 = v1_43.hashCode();
        } else {
            v1_44 = 0;
        }
        int v1_46;
        int v0_48 = ((v0_45 + v1_44) * 31);
        int v1_45 = this.followTime;
        if (v1_45 != 0) {
            v1_46 = v1_45.hashCode();
        } else {
            v1_46 = 0;
        }
        int v1_48;
        int v0_50 = ((v0_48 + v1_46) * 31);
        int v1_47 = this.isMsgPlan;
        if (v1_47 != 0) {
            v1_48 = v1_47.hashCode();
        } else {
            v1_48 = 0;
        }
        int v1_51;
        int v0_53 = ((v0_50 + v1_48) * 31);
        int v1_49 = this.smsMessageSid;
        if (v1_49 != 0) {
            v1_51 = v1_49.hashCode();
        } else {
            v1_51 = 0;
        }
        int v1_53;
        int v0_55 = ((v0_53 + v1_51) * 31);
        int v1_52 = this.isDelete;
        if (v1_52 != 0) {
            v1_53 = v1_52.hashCode();
        } else {
            v1_53 = 0;
        }
        int v1_55;
        int v0_57 = ((v0_55 + v1_53) * 31);
        int v1_54 = this.editorID;
        if (v1_54 != 0) {
            v1_55 = v1_54.hashCode();
        } else {
            v1_55 = 0;
        }
        int v1_57;
        int v0_59 = ((v0_57 + v1_55) * 31);
        int v1_56 = this.tracerIsReadModify;
        if (v1_56 != 0) {
            v1_57 = v1_56.hashCode();
        } else {
            v1_57 = 0;
        }
        int v1_59;
        int v0_61 = ((v0_59 + v1_57) * 31);
        int v1_58 = this.multiCustLevel;
        if (v1_58 != 0) {
            v1_59 = v1_58.hashCode();
        } else {
            v1_59 = 0;
        }
        int v1_62;
        int v0_63 = ((v0_61 + v1_59) * 31);
        int v1_61 = this.callType;
        if (v1_61 != 0) {
            v1_62 = v1_61.hashCode();
        } else {
            v1_62 = 0;
        }
        int v1_64;
        int v0_65 = ((v0_63 + v1_62) * 31);
        int v1_63 = this.designatedStatus;
        if (v1_63 != 0) {
            v1_64 = v1_63.hashCode();
        } else {
            v1_64 = 0;
        }
        int v1_66;
        int v0_68 = ((v0_65 + v1_64) * 31);
        int v1_65 = this.version;
        if (v1_65 != 0) {
            v1_66 = v1_65.hashCode();
        } else {
            v1_66 = 0;
        }
        int v1_68;
        int v0_71 = ((v0_68 + v1_66) * 31);
        int v1_67 = this.editorName;
        if (v1_67 != 0) {
            v1_68 = v1_67.hashCode();
        } else {
            v1_68 = 0;
        }
        int v1_70;
        int v0_73 = ((v0_71 + v1_68) * 31);
        int v1_69 = this.comMatchScore;
        if (v1_69 != 0) {
            v1_70 = v1_69.hashCode();
        } else {
            v1_70 = 0;
        }
        int v1_73;
        int v0_76 = ((v0_73 + v1_70) * 31);
        int v1_71 = this.comActiveScore;
        if (v1_71 != 0) {
            v1_73 = v1_71.hashCode();
        } else {
            v1_73 = 0;
        }
        int v1_75;
        int v0_78 = ((v0_76 + v1_73) * 31);
        int v1_74 = this.comTycScore;
        if (v1_74 != 0) {
            v1_75 = v1_74.hashCode();
        } else {
            v1_75 = 0;
        }
        int v1_77;
        int v0_80 = ((v0_78 + v1_75) * 31);
        int v1_76 = this.comValidity;
        if (v1_76 != 0) {
            v1_77 = v1_76.hashCode();
        } else {
            v1_77 = 0;
        }
        int v1_79;
        int v0_82 = ((v0_80 + v1_77) * 31);
        int v1_78 = this.comDistance;
        if (v1_78 != 0) {
            v1_79 = v1_78.hashCode();
        } else {
            v1_79 = 0;
        }
        int v1_81;
        int v0_84 = ((v0_82 + v1_79) * 31);
        int v1_80 = this.comIndustryId;
        if (v1_80 != 0) {
            v1_81 = v1_80.hashCode();
        } else {
            v1_81 = 0;
        }
        int v1_84;
        int v0_86 = ((v0_84 + v1_81) * 31);
        int v1_83 = this.comSite;
        if (v1_83 != 0) {
            v1_84 = v1_83.hashCode();
        } else {
            v1_84 = 0;
        }
        int v1_86;
        int v0_88 = ((v0_86 + v1_84) * 31);
        int v1_85 = this.canCall;
        if (v1_85 != 0) {
            v1_86 = v1_85.hashCode();
        } else {
            v1_86 = 0;
        }
        int v1_88;
        int v0_90 = ((v0_88 + v1_86) * 31);
        int v1_87 = this.departmentName;
        if (v1_87 != 0) {
            v1_88 = v1_87.hashCode();
        } else {
            v1_88 = 0;
        }
        int v1_90;
        int v0_93 = ((v0_90 + v1_88) * 31);
        int v1_89 = this.departmentId;
        if (v1_89 != 0) {
            v1_90 = v1_89.hashCode();
        } else {
            v1_90 = 0;
        }
        int v1_92;
        int v0_95 = ((v0_93 + v1_90) * 31);
        int v1_91 = this.createUserName;
        if (v1_91 != 0) {
            v1_92 = v1_91.hashCode();
        } else {
            v1_92 = 0;
        }
        int v1_96;
        int v0_98 = ((v0_95 + v1_92) * 31);
        int v1_93 = this.validNum_na;
        if (v1_93 != 0) {
            v1_96 = v1_93.hashCode();
        } else {
            v1_96 = 0;
        }
        int v1_98;
        int v0_100 = ((v0_98 + v1_96) * 31);
        int v1_97 = this.phoneRegistProvinceId_na;
        if (v1_97 != 0) {
            v1_98 = v1_97.hashCode();
        } else {
            v1_98 = 0;
        }
        int v1_100;
        int v0_102 = ((v0_100 + v1_98) * 31);
        int v1_99 = this.phoneRegistCityId_na;
        if (v1_99 != 0) {
            v1_100 = v1_99.hashCode();
        } else {
            v1_100 = 0;
        }
        int v1_102;
        int v0_104 = ((v0_102 + v1_100) * 31);
        int v1_101 = this.phoneRegistAddress_ik;
        if (v1_101 != 0) {
            v1_102 = v1_101.hashCode();
        } else {
            v1_102 = 0;
        }
        int v1_104;
        int v0_106 = ((v0_104 + v1_102) * 31);
        int v1_103 = this.beforeUserKey;
        if (v1_103 != 0) {
            v1_104 = v1_103.hashCode();
        } else {
            v1_104 = 0;
        }
        int v1_107;
        int v0_108 = ((v0_106 + v1_104) * 31);
        int v1_106 = this.lastToSeaTime;
        if (v1_106 != 0) {
            v1_107 = v1_106.hashCode();
        } else {
            v1_107 = 0;
        }
        int v1_109;
        int v0_110 = ((v0_108 + v1_107) * 31);
        int v1_108 = this.bookingTime;
        if (v1_108 != 0) {
            v1_109 = v1_108.hashCode();
        } else {
            v1_109 = 0;
        }
        int v1_111;
        int v0_112 = ((v0_110 + v1_109) * 31);
        int v1_110 = this.toSeaNum;
        if (v1_110 != 0) {
            v1_111 = v1_110.hashCode();
        } else {
            v1_111 = 0;
        }
        int v1_113;
        int v0_115 = ((v0_112 + v1_111) * 31);
        int v1_112 = this.areaFlag;
        if (v1_112 != 0) {
            v1_113 = v1_112.hashCode();
        } else {
            v1_113 = 0;
        }
        int v1_115;
        int v0_117 = ((v0_115 + v1_113) * 31);
        int v1_114 = this.updateTime;
        if (v1_114 != 0) {
            v1_115 = v1_114.hashCode();
        } else {
            v1_115 = 0;
        }
        int v1_118;
        int v0_120 = ((v0_117 + v1_115) * 31);
        int v1_116 = this.updateUserName;
        if (v1_116 != 0) {
            v1_118 = v1_116.hashCode();
        } else {
            v1_118 = 0;
        }
        int v1_120;
        int v0_122 = ((v0_120 + v1_118) * 31);
        int v1_119 = this.planComplete;
        if (v1_119 != 0) {
            v1_120 = v1_119.hashCode();
        } else {
            v1_120 = 0;
        }
        int v1_122;
        int v0_124 = ((v0_122 + v1_120) * 31);
        int v1_121 = this.page;
        if (v1_121 != 0) {
            v1_122 = v1_121.hashCode();
        } else {
            v1_122 = 0;
        }
        int v1_124;
        int v0_126 = ((v0_124 + v1_122) * 31);
        int v1_123 = this.canReceive;
        if (v1_123 != 0) {
            v1_124 = v1_123.hashCode();
        } else {
            v1_124 = 0;
        }
        int v1_126;
        int v0_128 = ((v0_126 + v1_124) * 31);
        int v1_125 = this.delPhone;
        if (v1_125 != 0) {
            v1_126 = v1_125.hashCode();
        } else {
            v1_126 = 0;
        }
        int v1_129;
        int v0_130 = ((v0_128 + v1_126) * 31);
        int v1_128 = this.ourCompany;
        if (v1_128 != 0) {
            v1_129 = v1_128.hashCode();
        } else {
            v1_129 = 0;
        }
        int v1_131;
        int v0_132 = ((v0_130 + v1_129) * 31);
        int v1_130 = this.beforeUserName;
        if (v1_130 != 0) {
            v1_131 = v1_130.hashCode();
        } else {
            v1_131 = 0;
        }
        int v1_133;
        int v0_134 = ((v0_132 + v1_131) * 31);
        int v1_132 = this.lastConnectTime;
        if (v1_132 != 0) {
            v1_133 = v1_132.hashCode();
        } else {
            v1_133 = 0;
        }
        int v1_135;
        int v0_137 = ((v0_134 + v1_133) * 31);
        int v1_134 = this.lastConnectTimeDays;
        if (v1_134 != 0) {
            v1_135 = v1_134.hashCode();
        } else {
            v1_135 = 0;
        }
        int v1_137;
        int v0_139 = ((v0_137 + v1_135) * 31);
        int v1_136 = this.friendWxIds;
        if (v1_136 != 0) {
            v1_137 = v1_136.hashCode();
        } else {
            v1_137 = 0;
        }
        int v1_140;
        int v0_142 = ((v0_139 + v1_137) * 31);
        int v1_138 = this.isCustomerPush;
        if (v1_138 != 0) {
            v1_140 = v1_138.hashCode();
        } else {
            v1_140 = 0;
        }
        int v1_142;
        int v0_144 = ((v0_142 + v1_140) * 31);
        int v1_141 = this.customerCallUserIds;
        if (v1_141 != 0) {
            v1_142 = v1_141.hashCode();
        } else {
            v1_142 = 0;
        }
        int v1_144;
        int v0_146 = ((v0_144 + v1_142) * 31);
        int v1_143 = this.customerCallPickupUserIds;
        if (v1_143 != 0) {
            v1_144 = v1_143.hashCode();
        } else {
            v1_144 = 0;
        }
        int v1_146;
        int v0_148 = ((v0_146 + v1_144) * 31);
        int v1_145 = this.contactState;
        if (v1_145 != 0) {
            v1_146 = v1_145.hashCode();
        } else {
            v1_146 = 0;
        }
        int v1_148;
        int v0_150 = ((v0_148 + v1_146) * 31);
        int v1_147 = this.groupId;
        if (v1_147 != 0) {
            v1_148 = v1_147.hashCode();
        } else {
            v1_148 = 0;
        }
        int v1_151;
        int v0_152 = ((v0_150 + v1_148) * 31);
        int v1_150 = this.groupName;
        if (v1_150 != 0) {
            v1_151 = v1_150.hashCode();
        } else {
            v1_151 = 0;
        }
        int v1_153;
        int v0_154 = ((v0_152 + v1_151) * 31);
        int v1_152 = this.wechatID;
        if (v1_152 != 0) {
            v1_153 = v1_152.hashCode();
        } else {
            v1_153 = 0;
        }
        int v0_156 = ((v0_154 + v1_153) * 31);
        String v3_1 = this.remark;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_156 + v2);
    }

    public final boolean isCheck()
    {
        return this.isCheck;
    }

    public final Integer isCloudPlan()
    {
        return this.isCloudPlan;
    }

    public final Integer isCustomerPush()
    {
        return this.isCustomerPush;
    }

    public final Integer isDelete()
    {
        return this.isDelete;
    }

    public final Integer isDistribution()
    {
        return this.isDistribution;
    }

    public final boolean isEdit()
    {
        return this.isEdit;
    }

    public final Integer isInPlan()
    {
        return this.isInPlan;
    }

    public final Integer isMsgPlan()
    {
        return this.isMsgPlan;
    }

    public final Integer isPush()
    {
        return this.isPush;
    }

    public final void setCheck(boolean p1)
    {
        this.isCheck = p1;
        return;
    }

    public final void setEdit(boolean p1)
    {
        this.isEdit = p1;
        return;
    }

    public final void setFirstChar(String p1)
    {
        p1.getClass();
        this.firstChar = p1;
        return;
    }

    public String toString()
    {
        String v3_23 = this.cellPhone;
        String v4_31 = this.company;
        String v5 = this.position;
        String v6 = this.comAdress;
        String v7 = this.createdTime;
        Integer v8 = this.bookingNotice;
        String v9 = this.companyCode;
        String v10 = this.userId;
        String v11 = this.userName;
        Integer v12 = this.actState;
        String v14 = this.planId;
        Integer v16 = this.wechatMatch;
        String v17 = this.lastActionTime;
        Integer v18 = this.progress;
        String v19 = this.progressName;
        String v20 = this.customerSource;
        Integer v21 = this.isDistribution;
        String v22 = this.callDuration;
        Integer v23 = this.callSeconds;
        String v24 = this.spare4;
        String v25 = this.spare5;
        String v26 = this.msgState;
        String v27 = this.userKey;
        String v28 = this.url;
        Integer v29 = this.qixinMatch;
        String v30 = this.msgPlanId;
        String v31 = this.mailState;
        Integer v32 = this.inRecycle;
        Integer v33 = this.isCloudPlan;
        Integer v34 = this.custLevel;
        Integer v35 = this.isInPlan;
        Integer v36 = this.isPush;
        String v37 = this.followTime;
        Integer v38 = this.isMsgPlan;
        String v39 = this.smsMessageSid;
        Integer v40 = this.isDelete;
        String v41 = this.editorID;
        String v42 = this.tracerIsReadModify;
        String v43 = this.multiCustLevel;
        Integer v44 = this.callType;
        Integer v45 = this.designatedStatus;
        String v46 = this.version;
        String v47 = this.editorName;
        Integer v48 = this.comMatchScore;
        Integer v49 = this.comActiveScore;
        Integer v50 = this.comTycScore;
        Integer v51 = this.comValidity;
        Integer v52 = this.comDistance;
        String v53 = this.comIndustryId;
        String v54 = this.comSite;
        Boolean v55 = this.canCall;
        String v56 = this.departmentName;
        String v57 = this.departmentId;
        String v58 = this.createUserName;
        Integer v59 = this.validNum_na;
        Integer v60 = this.phoneRegistProvinceId_na;
        Integer v61 = this.phoneRegistCityId_na;
        String v62 = this.phoneRegistAddress_ik;
        String v63 = this.beforeUserKey;
        String v64 = this.lastToSeaTime;
        String v65 = this.bookingTime;
        Integer v66 = this.toSeaNum;
        Integer v67 = this.areaFlag;
        String v68 = this.updateTime;
        String v69 = this.updateUserName;
        Boolean v70 = this.planComplete;
        Integer v71 = this.page;
        Boolean v72 = this.canReceive;
        Boolean v73 = this.delPhone;
        Boolean v74 = this.ourCompany;
        String v75 = this.beforeUserName;
        String v76 = this.lastConnectTime;
        Integer v77 = this.lastConnectTimeDays;
        String v78 = this.friendWxIds;
        Integer v79 = this.isCustomerPush;
        String v80 = this.customerCallUserIds;
        String v81 = this.customerCallPickupUserIds;
        String v82 = this.contactState;
        Integer v83 = this.groupId;
        String v84 = this.groupName;
        String v87_1 = this.remark;
        String v85 = this.wechatID;
        String v86 = this.clueId;
        String v0_3 = qq0.m("CustomerListBean(id=", this.id, ", customerName=", this.customerName, ", cellPhone=");
        qq0.x(v0_3, v3_23, ", company=", v4_31, ", position=");
        qq0.x(v0_3, v5, ", comAdress=", v6, ", createdTime=");
        qq0.w(v0_3, v7, ", bookingNotice=", v8, ", companyCode=");
        qq0.x(v0_3, v9, ", userId=", v10, ", userName=");
        qq0.w(v0_3, v11, ", actState=", v12, ", clueId=");
        qq0.x(v0_3, v86, ", planId=", v14, ", wechatMatch=");
        qq0.u(v0_3, v16, ", lastActionTime=", v17, ", progress=");
        qq0.u(v0_3, v18, ", progressName=", v19, ", customerSource=");
        qq0.w(v0_3, v20, ", isDistribution=", v21, ", callDuration=");
        qq0.w(v0_3, v22, ", callSeconds=", v23, ", spare4=");
        qq0.x(v0_3, v24, ", spare5=", v25, ", msgState=");
        qq0.x(v0_3, v26, ", userKey=", v27, ", url=");
        qq0.w(v0_3, v28, ", qixinMatch=", v29, ", msgPlanId=");
        qq0.x(v0_3, v30, ", mailState=", v31, ", inRecycle=");
        s12.x(v0_3, v32, ", isCloudPlan=", v33, ", custLevel=");
        s12.x(v0_3, v34, ", isInPlan=", v35, ", isPush=");
        qq0.u(v0_3, v36, ", followTime=", v37, ", isMsgPlan=");
        qq0.u(v0_3, v38, ", smsMessageSid=", v39, ", isDelete=");
        qq0.u(v0_3, v40, ", editorID=", v41, ", tracerIsReadModify=");
        qq0.x(v0_3, v42, ", multiCustLevel=", v43, ", callType=");
        s12.x(v0_3, v44, ", designatedStatus=", v45, ", version=");
        qq0.x(v0_3, v46, ", editorName=", v47, ", comMatchScore=");
        s12.x(v0_3, v48, ", comActiveScore=", v49, ", comTycScore=");
        s12.x(v0_3, v50, ", comValidity=", v51, ", comDistance=");
        qq0.u(v0_3, v52, ", comIndustryId=", v53, ", comSite=");
        v0_3.append(v54);
        v0_3.append(", canCall=");
        v0_3.append(v55);
        v0_3.append(", departmentName=");
        qq0.x(v0_3, v56, ", departmentId=", v57, ", createUserName=");
        qq0.w(v0_3, v58, ", validNum_na=", v59, ", phoneRegistProvinceId_na=");
        s12.x(v0_3, v60, ", phoneRegistCityId_na=", v61, ", phoneRegistAddress_ik=");
        qq0.x(v0_3, v62, ", beforeUserKey=", v63, ", lastToSeaTime=");
        qq0.x(v0_3, v64, ", bookingTime=", v65, ", toSeaNum=");
        s12.x(v0_3, v66, ", areaFlag=", v67, ", updateTime=");
        qq0.x(v0_3, v68, ", updateUserName=", v69, ", planComplete=");
        v0_3.append(v70);
        v0_3.append(", page=");
        v0_3.append(v71);
        v0_3.append(", canReceive=");
        v0_3.append(v72);
        v0_3.append(", delPhone=");
        v0_3.append(v73);
        v0_3.append(", ourCompany=");
        v0_3.append(v74);
        v0_3.append(", beforeUserName=");
        v0_3.append(v75);
        v0_3.append(", lastConnectTime=");
        qq0.w(v0_3, v76, ", lastConnectTimeDays=", v77, ", friendWxIds=");
        qq0.w(v0_3, v78, ", isCustomerPush=", v79, ", customerCallUserIds=");
        qq0.x(v0_3, v80, ", customerCallPickupUserIds=", v81, ", contactState=");
        qq0.w(v0_3, v82, ", groupId=", v83, ", groupName=");
        qq0.x(v0_3, v84, ", wechatID=", v85, ", remark=");
        return ee.k(v0_3, v87_1, ")");
    }
}
