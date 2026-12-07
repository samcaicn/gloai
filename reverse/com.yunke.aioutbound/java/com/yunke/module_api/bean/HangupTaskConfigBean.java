package com.yunke.module_api.bean;
public final class HangupTaskConfigBean implements java.io.Serializable {
    private boolean afterTaskEnd;
    private java.util.List aiScript;
    private String areaCode;
    private int dailyLimit;
    private transient int editCallType;
    private boolean enabled;
    private String friendRemarkPrefix;
    private String friendTag;
    private String greeting;
    private java.util.List groups;
    private java.util.List intentions;
    private int interval;
    private String loopStrategy;
    private boolean metricEnabled;
    private String metricType;
    private int metricValue;
    private java.util.List numberStatus;
    private int simCard;
    private int smsChannel;
    private String smsContent;
    private String template;
    private String type;
    private boolean unconnectedTrigger;
    private boolean useBusinessVersion;
    private String verifyMsg;

    public HangupTaskConfigBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
        return;
    }

    public HangupTaskConfigBean(String p1, boolean p2, String p3, String p4, int p5, String p6, String p7, String p8, int p9, String p10, boolean p11, int p12, String p13, java.util.List p14, java.util.List p15, java.util.List p16, java.util.List p17, boolean p18, int p19, boolean p20, String p21, int p22, boolean p23)
    {
        s12.A(p1, p3, p4, p6, p7);
        p8.getClass();
        p10.getClass();
        p13.getClass();
        p14.getClass();
        p15.getClass();
        p16.getClass();
        p17.getClass();
        p21.getClass();
        this.type = p1;
        this.enabled = p2;
        this.greeting = p3;
        this.areaCode = p4;
        this.interval = p5;
        this.verifyMsg = p6;
        this.friendRemarkPrefix = p7;
        this.friendTag = p8;
        this.dailyLimit = p9;
        this.loopStrategy = p10;
        this.afterTaskEnd = p11;
        this.simCard = p12;
        this.template = p13;
        this.intentions = p14;
        this.groups = p15;
        this.aiScript = p16;
        this.numberStatus = p17;
        this.useBusinessVersion = p18;
        this.smsChannel = p19;
        this.metricEnabled = p20;
        this.metricType = p21;
        this.metricValue = p22;
        this.unconnectedTrigger = p23;
        this.smsContent = "";
        this.editCallType = com.yunke.module_api.bean.CallTypeEnum.COMMON.getType();
        return;
    }

    public synthetic HangupTaskConfigBean(String p25, boolean p26, String p27, String p28, int p29, String p30, String p31, String p32, int p33, String p34, boolean p35, int p36, String p37, java.util.List p38, java.util.List p39, java.util.List p40, java.util.List p41, boolean p42, int p43, boolean p44, String p45, int p46, boolean p47, int p48, kotlin.jvm.internal.DefaultConstructorMarker p49)
    {
        String v1_1;
        String v2 = "";
        if ((p48 & 1) == 0) {
            v1_1 = p25;
        } else {
            v1_1 = "";
        }
        boolean v3_1;
        if ((p48 & 2) == 0) {
            v3_1 = p26;
        } else {
            v3_1 = 0;
        }
        String v5_1;
        if ((p48 & 4) == 0) {
            v5_1 = p27;
        } else {
            v5_1 = "";
        }
        String v6_1;
        if ((p48 & 8) == 0) {
            v6_1 = p28;
        } else {
            v6_1 = "86";
        }
        int v7_1;
        if ((p48 & 16) == 0) {
            v7_1 = p29;
        } else {
            v7_1 = 3;
        }
        String v8_1;
        if ((p48 & 32) == 0) {
            v8_1 = p30;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p48 & 64) == 0) {
            v9_1 = p31;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p48 & 128) == 0) {
            v10_1 = p32;
        } else {
            v10_1 = "";
        }
        int v11_1;
        if ((p48 & 256) == 0) {
            v11_1 = p33;
        } else {
            v11_1 = 30;
        }
        String v12_1;
        if ((p48 & 512) == 0) {
            v12_1 = p34;
        } else {
            v12_1 = "1";
        }
        boolean v13_1;
        if ((p48 & 1024) == 0) {
            v13_1 = p35;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p48 & 2048) == 0) {
            v14_1 = p36;
        } else {
            v14_1 = 1;
        }
        if ((p48 & 4096) == 0) {
            v2 = p37;
        }
        java.util.List v15_2;
        if ((p48 & 8192) == 0) {
            v15_2 = p38;
        } else {
            v15_2 = new java.util.ArrayList();
        }
        java.util.List v4_1;
        if ((p48 & 16384) == 0) {
            v4_1 = p39;
        } else {
            v4_1 = new java.util.ArrayList();
        }
        java.util.List v16_2;
        if ((p48 & 32768) == 0) {
            v16_2 = p40;
        } else {
            v16_2 = new java.util.ArrayList();
        }
        java.util.List v17_2;
        if ((p48 & 65536) == 0) {
            v17_2 = p41;
        } else {
            v17_2 = new java.util.ArrayList();
        }
        boolean v18_2;
        if ((p48 & 131072) == 0) {
            v18_2 = p42;
        } else {
            v18_2 = 0;
        }
        int v19_2;
        if ((p48 & 262144) == 0) {
            v19_2 = p43;
        } else {
            v19_2 = 0;
        }
        boolean v20_2;
        if ((p48 & 524288) == 0) {
            v20_2 = p44;
        } else {
            v20_2 = 0;
        }
        String v21_2;
        if ((p48 & 1048576) == 0) {
            v21_2 = p45;
        } else {
            v21_2 = "rounds";
        }
        int v22_2;
        if ((p48 & 2097152) == 0) {
            v22_2 = p46;
        } else {
            v22_2 = 5;
        }
        boolean v48_1;
        if ((p48 & 4194304) == 0) {
            v48_1 = p47;
        } else {
            v48_1 = 0;
        }
        this(v1_1, v3_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v2, v15_2, v4_1, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_2, v48_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.HangupTaskConfigBean copy$default(com.yunke.module_api.bean.HangupTaskConfigBean p17, String p18, boolean p19, String p20, String p21, int p22, String p23, String p24, String p25, int p26, String p27, boolean p28, int p29, String p30, java.util.List p31, java.util.List p32, java.util.List p33, java.util.List p34, boolean p35, int p36, boolean p37, String p38, int p39, boolean p40, int p41, Object p42)
    {
        java.util.List v2_1;
        if ((p41 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.type;
        }
        boolean v3_1;
        if ((p41 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.enabled;
        }
        String v4_1;
        if ((p41 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.greeting;
        }
        String v5_1;
        if ((p41 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.areaCode;
        }
        int v6_1;
        if ((p41 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.interval;
        }
        String v7_1;
        if ((p41 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.verifyMsg;
        }
        String v8_1;
        if ((p41 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.friendRemarkPrefix;
        }
        String v9_1;
        if ((p41 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.friendTag;
        }
        int v10_1;
        if ((p41 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.dailyLimit;
        }
        String v11_1;
        if ((p41 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.loopStrategy;
        }
        boolean v12_1;
        if ((p41 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.afterTaskEnd;
        }
        int v13_1;
        if ((p41 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.simCard;
        }
        String v14_1;
        if ((p41 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.template;
        }
        java.util.List v15_1;
        if ((p41 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.intentions;
        }
        java.util.List v2_3;
        if ((p41 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.groups;
        }
        boolean v1_3;
        if ((p41 & 32768) == 0) {
            v1_3 = p33;
        } else {
            v1_3 = p17.aiScript;
        }
        boolean v1_4;
        if ((p41 & 65536) == 0) {
            v1_4 = p34;
        } else {
            v1_4 = p17.numberStatus;
        }
        boolean v1_5;
        if ((p41 & 131072) == 0) {
            v1_5 = p35;
        } else {
            v1_5 = p17.useBusinessVersion;
        }
        boolean v1_6;
        if ((p41 & 262144) == 0) {
            v1_6 = p36;
        } else {
            v1_6 = p17.smsChannel;
        }
        boolean v1_7;
        if ((p41 & 524288) == 0) {
            v1_7 = p37;
        } else {
            v1_7 = p17.metricEnabled;
        }
        boolean v1_8;
        if ((p41 & 1048576) == 0) {
            v1_8 = p38;
        } else {
            v1_8 = p17.metricType;
        }
        boolean v1_1;
        if ((p41 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.metricValue;
        }
        int v41_1;
        boolean v40_1;
        if ((p41 & 4194304) == 0) {
            v41_1 = p40;
            v40_1 = v1_1;
        } else {
            v40_1 = v1_1;
            v41_1 = p17.unconnectedTrigger;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_3, v1_4, v1_5, v1_6, v1_7, v1_8, v40_1, v41_1);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component10()
    {
        return this.loopStrategy;
    }

    public final boolean component11()
    {
        return this.afterTaskEnd;
    }

    public final int component12()
    {
        return this.simCard;
    }

    public final String component13()
    {
        return this.template;
    }

    public final java.util.List component14()
    {
        return this.intentions;
    }

    public final java.util.List component15()
    {
        return this.groups;
    }

    public final java.util.List component16()
    {
        return this.aiScript;
    }

    public final java.util.List component17()
    {
        return this.numberStatus;
    }

    public final boolean component18()
    {
        return this.useBusinessVersion;
    }

    public final int component19()
    {
        return this.smsChannel;
    }

    public final boolean component2()
    {
        return this.enabled;
    }

    public final boolean component20()
    {
        return this.metricEnabled;
    }

    public final String component21()
    {
        return this.metricType;
    }

    public final int component22()
    {
        return this.metricValue;
    }

    public final boolean component23()
    {
        return this.unconnectedTrigger;
    }

    public final String component3()
    {
        return this.greeting;
    }

    public final String component4()
    {
        return this.areaCode;
    }

    public final int component5()
    {
        return this.interval;
    }

    public final String component6()
    {
        return this.verifyMsg;
    }

    public final String component7()
    {
        return this.friendRemarkPrefix;
    }

    public final String component8()
    {
        return this.friendTag;
    }

    public final int component9()
    {
        return this.dailyLimit;
    }

    public final com.yunke.module_api.bean.HangupTaskConfigBean copy(String p25, boolean p26, String p27, String p28, int p29, String p30, String p31, String p32, int p33, String p34, boolean p35, int p36, String p37, java.util.List p38, java.util.List p39, java.util.List p40, java.util.List p41, boolean p42, int p43, boolean p44, String p45, int p46, boolean p47)
    {
        s12.A(p25, p27, p28, p30, p31);
        p32.getClass();
        p34.getClass();
        p37.getClass();
        p38.getClass();
        p39.getClass();
        p40.getClass();
        p41.getClass();
        p45.getClass();
        return new com.yunke.module_api.bean.HangupTaskConfigBean(p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.HangupTaskConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).type)) {
                    if (this.enabled == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).enabled) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.greeting, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).greeting)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.areaCode, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).areaCode)) {
                                if (this.interval == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).interval) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.verifyMsg, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).verifyMsg)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendRemarkPrefix, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).friendRemarkPrefix)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendTag, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).friendTag)) {
                                                if (this.dailyLimit == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).dailyLimit) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.loopStrategy, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).loopStrategy)) {
                                                        if (this.afterTaskEnd == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).afterTaskEnd) {
                                                            if (this.simCard == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).simCard) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.template, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).template)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.intentions, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).intentions)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groups, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).groups)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiScript, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).aiScript)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.numberStatus, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).numberStatus)) {
                                                                                    if (this.useBusinessVersion == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).useBusinessVersion) {
                                                                                        if (this.smsChannel == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).smsChannel) {
                                                                                            if (this.metricEnabled == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).metricEnabled) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.metricType, ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).metricType)) {
                                                                                                    if (this.metricValue == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).metricValue) {
                                                                                                        if (this.unconnectedTrigger == ((com.yunke.module_api.bean.HangupTaskConfigBean) p5).unconnectedTrigger) {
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
            return 1;
        }
    }

    public final boolean getAfterTaskEnd()
    {
        return this.afterTaskEnd;
    }

    public final java.util.List getAiScript()
    {
        return this.aiScript;
    }

    public final String getAreaCode()
    {
        return this.areaCode;
    }

    public final int getDailyLimit()
    {
        return this.dailyLimit;
    }

    public final int getEditCallType()
    {
        return this.editCallType;
    }

    public final boolean getEnabled()
    {
        return this.enabled;
    }

    public final String getFriendRemarkPrefix()
    {
        return this.friendRemarkPrefix;
    }

    public final String getFriendTag()
    {
        return this.friendTag;
    }

    public final String getGreeting()
    {
        return this.greeting;
    }

    public final java.util.List getGroups()
    {
        return this.groups;
    }

    public final java.util.List getIntentions()
    {
        return this.intentions;
    }

    public final int getInterval()
    {
        return this.interval;
    }

    public final String getLoopStrategy()
    {
        return this.loopStrategy;
    }

    public final boolean getMetricEnabled()
    {
        return this.metricEnabled;
    }

    public final String getMetricType()
    {
        return this.metricType;
    }

    public final int getMetricValue()
    {
        return this.metricValue;
    }

    public final java.util.List getNumberStatus()
    {
        return this.numberStatus;
    }

    public final int getSimCard()
    {
        return this.simCard;
    }

    public final int getSmsChannel()
    {
        return this.smsChannel;
    }

    public final String getSmsContent()
    {
        return this.smsContent;
    }

    public final String getTemplate()
    {
        return this.template;
    }

    public final String getType()
    {
        return this.type;
    }

    public final boolean getUnconnectedTrigger()
    {
        return this.unconnectedTrigger;
    }

    public final boolean getUseBusinessVersion()
    {
        return this.useBusinessVersion;
    }

    public final String getVerifyMsg()
    {
        return this.verifyMsg;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.unconnectedTrigger) + s12.c(this.metricValue, ax3.b(qq0.c(s12.c(this.smsChannel, qq0.c(ax3.d(this.numberStatus, ax3.d(this.aiScript, ax3.d(this.groups, ax3.d(this.intentions, ax3.b(s12.c(this.simCard, qq0.c(ax3.b(s12.c(this.dailyLimit, ax3.b(ax3.b(ax3.b(s12.c(this.interval, ax3.b(ax3.b(qq0.c((this.type.hashCode() * 31), 31, this.enabled), 31, this.greeting), 31, this.areaCode), 31), 31, this.verifyMsg), 31, this.friendRemarkPrefix), 31, this.friendTag), 31), 31, this.loopStrategy), 31, this.afterTaskEnd), 31), 31, this.template), 31), 31), 31), 31), 31, this.useBusinessVersion), 31), 31, this.metricEnabled), 31, this.metricType), 31));
    }

    public final void setAfterTaskEnd(boolean p1)
    {
        this.afterTaskEnd = p1;
        return;
    }

    public final void setAiScript(java.util.List p1)
    {
        p1.getClass();
        this.aiScript = p1;
        return;
    }

    public final void setAreaCode(String p1)
    {
        p1.getClass();
        this.areaCode = p1;
        return;
    }

    public final void setDailyLimit(int p1)
    {
        this.dailyLimit = p1;
        return;
    }

    public final void setEditCallType(int p1)
    {
        this.editCallType = p1;
        return;
    }

    public final void setEnabled(boolean p1)
    {
        this.enabled = p1;
        return;
    }

    public final void setFriendRemarkPrefix(String p1)
    {
        p1.getClass();
        this.friendRemarkPrefix = p1;
        return;
    }

    public final void setFriendTag(String p1)
    {
        p1.getClass();
        this.friendTag = p1;
        return;
    }

    public final void setGreeting(String p1)
    {
        p1.getClass();
        this.greeting = p1;
        return;
    }

    public final void setGroups(java.util.List p1)
    {
        p1.getClass();
        this.groups = p1;
        return;
    }

    public final void setIntentions(java.util.List p1)
    {
        p1.getClass();
        this.intentions = p1;
        return;
    }

    public final void setInterval(int p1)
    {
        this.interval = p1;
        return;
    }

    public final void setLoopStrategy(String p1)
    {
        p1.getClass();
        this.loopStrategy = p1;
        return;
    }

    public final void setMetricEnabled(boolean p1)
    {
        this.metricEnabled = p1;
        return;
    }

    public final void setMetricType(String p1)
    {
        p1.getClass();
        this.metricType = p1;
        return;
    }

    public final void setMetricValue(int p1)
    {
        this.metricValue = p1;
        return;
    }

    public final void setNumberStatus(java.util.List p1)
    {
        p1.getClass();
        this.numberStatus = p1;
        return;
    }

    public final void setSimCard(int p1)
    {
        this.simCard = p1;
        return;
    }

    public final void setSmsChannel(int p1)
    {
        this.smsChannel = p1;
        return;
    }

    public final void setSmsContent(String p1)
    {
        p1.getClass();
        this.smsContent = p1;
        return;
    }

    public final void setTemplate(String p1)
    {
        p1.getClass();
        this.template = p1;
        return;
    }

    public final void setType(String p1)
    {
        p1.getClass();
        this.type = p1;
        return;
    }

    public final void setUnconnectedTrigger(boolean p1)
    {
        this.unconnectedTrigger = p1;
        return;
    }

    public final void setUseBusinessVersion(boolean p1)
    {
        this.useBusinessVersion = p1;
        return;
    }

    public final void setVerifyMsg(String p1)
    {
        p1.getClass();
        this.verifyMsg = p1;
        return;
    }

    public String toString()
    {
        String v3_0 = this.greeting;
        int v4_0 = this.areaCode;
        int v5 = this.interval;
        String v6 = this.verifyMsg;
        String v7 = this.friendRemarkPrefix;
        String v8 = this.friendTag;
        int v9 = this.dailyLimit;
        String v10 = this.loopStrategy;
        boolean v11 = this.afterTaskEnd;
        int v12 = this.simCard;
        String v13 = this.template;
        java.util.List v16 = this.groups;
        java.util.List v17 = this.aiScript;
        java.util.List v18 = this.numberStatus;
        boolean v19 = this.useBusinessVersion;
        int v20 = this.smsChannel;
        boolean v21 = this.metricEnabled;
        String v22 = this.metricType;
        boolean v25_1 = this.unconnectedTrigger;
        int v23 = this.metricValue;
        java.util.List v24 = this.intentions;
        String v0_3 = ec4.j("HangupTaskConfigBean(type=", this.type, ", enabled=", ", greeting=", this.enabled);
        qq0.x(v0_3, v3_0, ", areaCode=", v4_0, ", interval=");
        qq0.t(v0_3, v5, ", verifyMsg=", v6, ", friendRemarkPrefix=");
        qq0.x(v0_3, v7, ", friendTag=", v8, ", dailyLimit=");
        qq0.t(v0_3, v9, ", loopStrategy=", v10, ", afterTaskEnd=");
        v0_3.append(v11);
        v0_3.append(", simCard=");
        v0_3.append(v12);
        v0_3.append(", template=");
        v0_3.append(v13);
        v0_3.append(", intentions=");
        v0_3.append(v24);
        v0_3.append(", groups=");
        v0_3.append(v16);
        v0_3.append(", aiScript=");
        v0_3.append(v17);
        v0_3.append(", numberStatus=");
        v0_3.append(v18);
        v0_3.append(", useBusinessVersion=");
        v0_3.append(v19);
        v0_3.append(", smsChannel=");
        v0_3.append(v20);
        v0_3.append(", metricEnabled=");
        v0_3.append(v21);
        v0_3.append(", metricType=");
        qq0.v(v0_3, v22, ", metricValue=", v23, ", unconnectedTrigger=");
        return ee.m(v0_3, v25_1, ")");
    }
}
