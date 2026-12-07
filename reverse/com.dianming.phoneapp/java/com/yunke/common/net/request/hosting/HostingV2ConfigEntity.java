package com.yunke.common.net.request.hosting;
public final class HostingV2ConfigEntity implements x2.b {
    private String companyCode;
    private String dailyLimit;
    private int dailyLimitSwitch;
    private String hostingFuncIds;
    private final java.util.List hostingFuncs;
    private String id;
    private int idleTime;
    private int intervalTime;
    private boolean isDeleteOther;
    private int isForceDisable;
    private int isForceEnable;
    private boolean isModify;
    private final java.util.List msgReplyConfigs;
    private int multiSwitch;
    private String occlusionStatus;
    private String platform;
    private String robotDescription;
    private String robotId;
    private String robotName;
    private int robotType;
    private int source;
    private int type;
    private String userId;
    private String workEnd;
    private String workStart;

    public HostingV2ConfigEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554431, 0);
        return;
    }

    public HostingV2ConfigEntity(String p8, String p9, String p10, int p11, String p12, String p13, String p14, int p15, int p16, String p17, String p18, String p19, int p20, int p21, int p22, int p23, int p24, int p25, String p26, boolean p27, boolean p28, java.util.List p29, String p30, java.util.List p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "robotDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "companyCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "dailyLimit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "occlusionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "msgReplyConfigs");
        this.id = p8;
        this.userId = p9;
        this.robotId = p10;
        this.robotType = p11;
        this.robotName = p12;
        this.robotDescription = p13;
        this.companyCode = p14;
        this.source = p15;
        this.dailyLimitSwitch = p16;
        this.dailyLimit = p17;
        this.workStart = p18;
        this.workEnd = p19;
        this.idleTime = p20;
        this.multiSwitch = p21;
        this.type = p22;
        this.intervalTime = p23;
        this.isForceEnable = p24;
        this.isForceDisable = p25;
        this.occlusionStatus = p26;
        this.isModify = p27;
        this.isDeleteOther = p28;
        this.msgReplyConfigs = p29;
        this.hostingFuncIds = p30;
        this.hostingFuncs = p31;
        this.platform = p32;
        return;
    }

    public synthetic HostingV2ConfigEntity(String p28, String p29, String p30, int p31, String p32, String p33, String p34, int p35, int p36, String p37, String p38, String p39, int p40, int p41, int p42, int p43, int p44, int p45, String p46, boolean p47, boolean p48, java.util.List p49, String p50, java.util.List p51, String p52, int p53, kotlin.jvm.internal.DefaultConstructorMarker p54)
    {
        String v1_1;
        String v2 = "";
        if ((p53 & 1) == 0) {
            v1_1 = p28;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p53 & 2) == 0) {
            v3_1 = p29;
        } else {
            v3_1 = "";
        }
        String v4_1;
        if ((p53 & 4) == 0) {
            v4_1 = p30;
        } else {
            v4_1 = "";
        }
        int v5_1;
        if ((p53 & 8) == 0) {
            v5_1 = p31;
        } else {
            v5_1 = 2;
        }
        String v6_1;
        if ((p53 & 16) == 0) {
            v6_1 = p32;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p53 & 32) == 0) {
            v7_1 = p33;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p53 & 64) == 0) {
            v8_1 = p34;
        } else {
            v8_1 = "";
        }
        int v9_1;
        if ((p53 & 128) == 0) {
            v9_1 = p35;
        } else {
            v9_1 = 0;
        }
        int v11_1;
        if ((p53 & 256) == 0) {
            v11_1 = p36;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p53 & 512) == 0) {
            v12_1 = p37;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p53 & 1024) == 0) {
            v13_1 = p38;
        } else {
            v13_1 = "";
        }
        if ((p53 & 2048) == 0) {
            v2 = p39;
        }
        int v14_2;
        if ((p53 & 4096) == 0) {
            v14_2 = p40;
        } else {
            v14_2 = 5;
        }
        int v15_1;
        boolean v16 = 1;
        if ((p53 & 8192) == 0) {
            v15_1 = p41;
        } else {
            v15_1 = 1;
        }
        int v10_1;
        if ((p53 & 16384) == 0) {
            v10_1 = p42;
        } else {
            v10_1 = 1;
        }
        int v17_2;
        if ((p53 & 32768) == 0) {
            v17_2 = p43;
        } else {
            v17_2 = 0;
        }
        int v18_2;
        if ((p53 & 65536) == 0) {
            v18_2 = p44;
        } else {
            v18_2 = 0;
        }
        int v19_2;
        if ((p53 & 131072) == 0) {
            v19_2 = p45;
        } else {
            v19_2 = 0;
        }
        String v20_2;
        if ((p53 & 262144) == 0) {
            v20_2 = p46;
        } else {
            v20_2 = "0";
        }
        if ((p53 & 524288) == 0) {
            v16 = p47;
        }
        boolean v21_4;
        if ((p53 & 1048576) == 0) {
            v21_4 = p48;
        } else {
            v21_4 = 0;
        }
        java.util.List v22_2;
        if ((p53 & 2097152) == 0) {
            v22_2 = p49;
        } else {
            v22_2 = new java.util.ArrayList();
        }
        String v23_0;
        if ((p53 & 4194304) == 0) {
            v23_0 = p50;
        } else {
            v23_0 = 0;
        }
        java.util.List v25_2;
        if ((p53 & 8388608) == 0) {
            v25_2 = p51;
        } else {
            v25_2 = 0;
        }
        String v53_1;
        if ((p53 & 16777216) == 0) {
            v53_1 = p52;
        } else {
            v53_1 = 0;
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v11_1, v12_1, v13_1, v2, v14_2, v15_1, v10_1, v17_2, v18_2, v19_2, v20_2, v16, v21_4, v22_2, v23_0, v25_2, v53_1);
        return;
    }

    public static synthetic com.yunke.common.net.request.hosting.HostingV2ConfigEntity copy$default(com.yunke.common.net.request.hosting.HostingV2ConfigEntity p17, String p18, String p19, String p20, int p21, String p22, String p23, String p24, int p25, int p26, String p27, String p28, String p29, int p30, int p31, int p32, int p33, int p34, int p35, String p36, boolean p37, boolean p38, java.util.List p39, String p40, java.util.List p41, String p42, int p43, Object p44)
    {
        int v2_1;
        if ((p43 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p43 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.userId;
        }
        String v4_1;
        if ((p43 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.robotId;
        }
        int v5_1;
        if ((p43 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.robotType;
        }
        String v6_1;
        if ((p43 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.robotName;
        }
        String v7_1;
        if ((p43 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.robotDescription;
        }
        String v8_1;
        if ((p43 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.companyCode;
        }
        int v9_1;
        if ((p43 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.source;
        }
        int v10_1;
        if ((p43 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.dailyLimitSwitch;
        }
        String v11_1;
        if ((p43 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.dailyLimit;
        }
        String v12_1;
        if ((p43 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.workStart;
        }
        String v13_1;
        if ((p43 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.workEnd;
        }
        int v14_1;
        if ((p43 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.idleTime;
        }
        int v15_1;
        if ((p43 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.multiSwitch;
        }
        int v2_3;
        if ((p43 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.type;
        }
        String v1_5;
        if ((p43 & 32768) == 0) {
            v1_5 = p33;
        } else {
            v1_5 = p17.intervalTime;
        }
        String v1_6;
        if ((p43 & 65536) == 0) {
            v1_6 = p34;
        } else {
            v1_6 = p17.isForceEnable;
        }
        String v1_7;
        if ((p43 & 131072) == 0) {
            v1_7 = p35;
        } else {
            v1_7 = p17.isForceDisable;
        }
        String v1_8;
        if ((p43 & 262144) == 0) {
            v1_8 = p36;
        } else {
            v1_8 = p17.occlusionStatus;
        }
        String v1_9;
        if ((p43 & 524288) == 0) {
            v1_9 = p37;
        } else {
            v1_9 = p17.isModify;
        }
        String v1_10;
        if ((p43 & 1048576) == 0) {
            v1_10 = p38;
        } else {
            v1_10 = p17.isDeleteOther;
        }
        String v1_1;
        if ((p43 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.msgReplyConfigs;
        }
        String v1_2;
        if ((p43 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.hostingFuncIds;
        }
        String v1_3;
        if ((p43 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.hostingFuncs;
        }
        String v42_1;
        java.util.List v43_1;
        if ((p43 & 16777216) == 0) {
            v43_1 = p42;
            v42_1 = v1_3;
        } else {
            v42_1 = v1_3;
            v43_1 = p17.platform;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_5, v1_6, v1_7, v1_8, v1_9, v1_10, v1_1, v1_2, v42_1, v43_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.dailyLimit;
    }

    public final String component11()
    {
        return this.workStart;
    }

    public final String component12()
    {
        return this.workEnd;
    }

    public final int component13()
    {
        return this.idleTime;
    }

    public final int component14()
    {
        return this.multiSwitch;
    }

    public final int component15()
    {
        return this.type;
    }

    public final int component16()
    {
        return this.intervalTime;
    }

    public final int component17()
    {
        return this.isForceEnable;
    }

    public final int component18()
    {
        return this.isForceDisable;
    }

    public final String component19()
    {
        return this.occlusionStatus;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final boolean component20()
    {
        return this.isModify;
    }

    public final boolean component21()
    {
        return this.isDeleteOther;
    }

    public final java.util.List component22()
    {
        return this.msgReplyConfigs;
    }

    public final String component23()
    {
        return this.hostingFuncIds;
    }

    public final java.util.List component24()
    {
        return this.hostingFuncs;
    }

    public final String component25()
    {
        return this.platform;
    }

    public final String component3()
    {
        return this.robotId;
    }

    public final int component4()
    {
        return this.robotType;
    }

    public final String component5()
    {
        return this.robotName;
    }

    public final String component6()
    {
        return this.robotDescription;
    }

    public final String component7()
    {
        return this.companyCode;
    }

    public final int component8()
    {
        return this.source;
    }

    public final int component9()
    {
        return this.dailyLimitSwitch;
    }

    public final com.yunke.common.net.request.hosting.HostingV2ConfigEntity copy(String p28, String p29, String p30, int p31, String p32, String p33, String p34, int p35, int p36, String p37, String p38, String p39, int p40, int p41, int p42, int p43, int p44, int p45, String p46, boolean p47, boolean p48, java.util.List p49, String p50, java.util.List p51, String p52)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "robotDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "companyCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "dailyLimit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "occlusionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "msgReplyConfigs");
        return new com.yunke.common.net.request.hosting.HostingV2ConfigEntity(p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.hosting.HostingV2ConfigEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).robotId)) {
                            if (this.robotType == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).robotType) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotName, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).robotName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotDescription, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).robotDescription)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).companyCode)) {
                                            if (this.source == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).source) {
                                                if (this.dailyLimitSwitch == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).dailyLimitSwitch) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dailyLimit, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).dailyLimit)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.workStart, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).workStart)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.workEnd, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).workEnd)) {
                                                                if (this.idleTime == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).idleTime) {
                                                                    if (this.multiSwitch == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).multiSwitch) {
                                                                        if (this.type == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).type) {
                                                                            if (this.intervalTime == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).intervalTime) {
                                                                                if (this.isForceEnable == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).isForceEnable) {
                                                                                    if (this.isForceDisable == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).isForceDisable) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.occlusionStatus, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).occlusionStatus)) {
                                                                                            if (this.isModify == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).isModify) {
                                                                                                if (this.isDeleteOther == ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).isDeleteOther) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgReplyConfigs, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).msgReplyConfigs)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncIds, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).hostingFuncIds)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncs, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).hostingFuncs)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p5).platform)) {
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

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getDailyLimit()
    {
        return this.dailyLimit;
    }

    public final int getDailyLimitSwitch()
    {
        return this.dailyLimitSwitch;
    }

    public final String getHostingFuncIds()
    {
        return this.hostingFuncIds;
    }

    public final java.util.List getHostingFuncs()
    {
        return this.hostingFuncs;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getIdleTime()
    {
        return this.idleTime;
    }

    public final int getIntervalTime()
    {
        return this.intervalTime;
    }

    public final java.util.List getMsgReplyConfigs()
    {
        return this.msgReplyConfigs;
    }

    public final int getMultiSwitch()
    {
        return this.multiSwitch;
    }

    public final String getOcclusionStatus()
    {
        return this.occlusionStatus;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getRobotDescription()
    {
        return this.robotDescription;
    }

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final String getRobotName()
    {
        return this.robotName;
    }

    public final int getRobotType()
    {
        return this.robotType;
    }

    public final int getSource()
    {
        return this.source;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getWorkEnd()
    {
        return this.workEnd;
    }

    public final String getWorkStart()
    {
        return this.workStart;
    }

    public int hashCode()
    {
        int v0_46 = ((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.userId.hashCode()) * 31) + this.robotId.hashCode()) * 31) + Integer.hashCode(this.robotType)) * 31) + this.robotName.hashCode()) * 31) + this.robotDescription.hashCode()) * 31) + this.companyCode.hashCode()) * 31) + Integer.hashCode(this.source)) * 31) + Integer.hashCode(this.dailyLimitSwitch)) * 31) + this.dailyLimit.hashCode()) * 31) + this.workStart.hashCode()) * 31) + this.workEnd.hashCode()) * 31) + Integer.hashCode(this.idleTime)) * 31) + Integer.hashCode(this.multiSwitch)) * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.intervalTime)) * 31) + Integer.hashCode(this.isForceEnable)) * 31) + Integer.hashCode(this.isForceDisable)) * 31) + this.occlusionStatus.hashCode());
        String v1_44 = this.isModify;
        int v2_0 = 1;
        if (v1_44 != null) {
            v1_44 = 1;
        }
        String v1_0 = this.isDeleteOther;
        if (v1_0 == null) {
            v2_0 = v1_0;
        }
        String v1_5;
        int v0_4 = (((((((v0_46 * 31) + v1_44) * 31) + v2_0) * 31) + this.msgReplyConfigs.hashCode()) * 31);
        String v1_4 = this.hostingFuncIds;
        int v2_1 = 0;
        if (v1_4 != null) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        String v1_7;
        int v0_6 = ((v0_4 + v1_5) * 31);
        String v1_6 = this.hostingFuncs;
        if (v1_6 != null) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v0_9 = ((v0_6 + v1_7) * 31);
        String v1_8 = this.platform;
        if (v1_8 != null) {
            v2_1 = v1_8.hashCode();
        }
        return (v0_9 + v2_1);
    }

    public final boolean isDeleteOther()
    {
        return this.isDeleteOther;
    }

    public final int isForceDisable()
    {
        return this.isForceDisable;
    }

    public final int isForceEnable()
    {
        return this.isForceEnable;
    }

    public final boolean isModify()
    {
        return this.isModify;
    }

    public final void setCompanyCode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.companyCode = p2;
        return;
    }

    public final void setDailyLimit(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.dailyLimit = p2;
        return;
    }

    public final void setDailyLimitSwitch(int p1)
    {
        this.dailyLimitSwitch = p1;
        return;
    }

    public final void setDeleteOther(boolean p1)
    {
        this.isDeleteOther = p1;
        return;
    }

    public final void setForceDisable(int p1)
    {
        this.isForceDisable = p1;
        return;
    }

    public final void setForceEnable(int p1)
    {
        this.isForceEnable = p1;
        return;
    }

    public final void setHostingFuncIds(String p1)
    {
        this.hostingFuncIds = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setIdleTime(int p1)
    {
        this.idleTime = p1;
        return;
    }

    public final void setIntervalTime(int p1)
    {
        this.intervalTime = p1;
        return;
    }

    public final void setModify(boolean p1)
    {
        this.isModify = p1;
        return;
    }

    public final void setMultiSwitch(int p1)
    {
        this.multiSwitch = p1;
        return;
    }

    public final void setOcclusionStatus(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.occlusionStatus = p2;
        return;
    }

    public final void setPlatform(String p1)
    {
        this.platform = p1;
        return;
    }

    public final void setRobotDescription(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotDescription = p2;
        return;
    }

    public final void setRobotId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotId = p2;
        return;
    }

    public final void setRobotName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotName = p2;
        return;
    }

    public final void setRobotType(int p1)
    {
        this.robotType = p1;
        return;
    }

    public final void setSource(int p1)
    {
        this.source = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public final void setWorkEnd(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.workEnd = p2;
        return;
    }

    public final void setWorkStart(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.workStart = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("HostingV2ConfigEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", userId=");
        v0_1.append(this.userId);
        v0_1.append(", robotId=");
        v0_1.append(this.robotId);
        v0_1.append(", robotType=");
        v0_1.append(this.robotType);
        v0_1.append(", robotName=");
        v0_1.append(this.robotName);
        v0_1.append(", robotDescription=");
        v0_1.append(this.robotDescription);
        v0_1.append(", companyCode=");
        v0_1.append(this.companyCode);
        v0_1.append(", source=");
        v0_1.append(this.source);
        v0_1.append(", dailyLimitSwitch=");
        v0_1.append(this.dailyLimitSwitch);
        v0_1.append(", dailyLimit=");
        v0_1.append(this.dailyLimit);
        v0_1.append(", workStart=");
        v0_1.append(this.workStart);
        v0_1.append(", workEnd=");
        v0_1.append(this.workEnd);
        v0_1.append(", idleTime=");
        v0_1.append(this.idleTime);
        v0_1.append(", multiSwitch=");
        v0_1.append(this.multiSwitch);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", intervalTime=");
        v0_1.append(this.intervalTime);
        v0_1.append(", isForceEnable=");
        v0_1.append(this.isForceEnable);
        v0_1.append(", isForceDisable=");
        v0_1.append(this.isForceDisable);
        v0_1.append(", occlusionStatus=");
        v0_1.append(this.occlusionStatus);
        v0_1.append(", isModify=");
        v0_1.append(this.isModify);
        v0_1.append(", isDeleteOther=");
        v0_1.append(this.isDeleteOther);
        v0_1.append(", msgReplyConfigs=");
        v0_1.append(this.msgReplyConfigs);
        v0_1.append(", hostingFuncIds=");
        v0_1.append(this.hostingFuncIds);
        v0_1.append(", hostingFuncs=");
        v0_1.append(this.hostingFuncs);
        v0_1.append(", platform=");
        v0_1.append(this.platform);
        v0_1.append(41);
        return v0_1.toString();
    }
}
