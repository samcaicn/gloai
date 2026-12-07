package com.yunke.repository.model;
public final class GetEnterpriseBodyDetailsModel {
    private String dailyLimit;
    private int dailyLimitSwitch;
    private String hostingFuncIds;
    private final java.util.List hostingFuncs;
    private String id;
    private int idleTime;
    private int intervalTime;
    private boolean isModify;
    private final java.util.List libraryIds;
    private final java.util.List msgReplyConfigs;
    private int multiSwitch;
    private String occlusionStatus;
    private String platform;
    private String robotId;
    private final com.yunke.repository.model.GetEnterpriseDetailsModel robotInfo;
    private int type;
    private String workEnd;
    private String workStart;
    private final com.yunke.repository.model.GetEnterpriseDetailsTwoModel yxzRobotInfo;

    public GetEnterpriseBodyDetailsModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 524287, 0);
        return;
    }

    public GetEnterpriseBodyDetailsModel(String p8, String p9, int p10, String p11, String p12, String p13, int p14, int p15, int p16, String p17, java.util.List p18, java.util.List p19, com.yunke.repository.model.GetEnterpriseDetailsModel p20, java.util.List p21, com.yunke.repository.model.GetEnterpriseDetailsTwoModel p22, String p23, int p24, boolean p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "dailyLimit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "hostingFuncIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "hostingFuncs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "libraryIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "msgReplyConfigs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "occlusionStatus");
        this.id = p8;
        this.robotId = p9;
        this.dailyLimitSwitch = p10;
        this.dailyLimit = p11;
        this.workStart = p12;
        this.workEnd = p13;
        this.idleTime = p14;
        this.multiSwitch = p15;
        this.type = p16;
        this.hostingFuncIds = p17;
        this.hostingFuncs = p18;
        this.libraryIds = p19;
        this.robotInfo = p20;
        this.msgReplyConfigs = p21;
        this.yxzRobotInfo = p22;
        this.platform = p23;
        this.intervalTime = p24;
        this.isModify = p25;
        this.occlusionStatus = p26;
        return;
    }

    public synthetic GetEnterpriseBodyDetailsModel(String p20, String p21, int p22, String p23, String p24, String p25, int p26, int p27, int p28, String p29, java.util.List p30, java.util.List p31, com.yunke.repository.model.GetEnterpriseDetailsModel p32, java.util.List p33, com.yunke.repository.model.GetEnterpriseDetailsTwoModel p34, String p35, int p36, boolean p37, String p38, int p39, kotlin.jvm.internal.DefaultConstructorMarker p40)
    {
        int v1_1;
        String v2 = "";
        if ((p39 & 1) == 0) {
            v1_1 = p20;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p39 & 2) == 0) {
            v3_1 = p21;
        } else {
            v3_1 = "";
        }
        int v4_1;
        int v5 = 0;
        if ((p39 & 4) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = 0;
        }
        String v6_1;
        if ((p39 & 8) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p39 & 16) == 0) {
            v7_1 = p24;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p39 & 32) == 0) {
            v8_1 = p25;
        } else {
            v8_1 = "";
        }
        int v9_1;
        if ((p39 & 64) == 0) {
            v9_1 = p26;
        } else {
            v9_1 = 5;
        }
        if ((p39 & 128) == 0) {
            v5 = p27;
        }
        int v11_2;
        if ((p39 & 256) == 0) {
            v11_2 = p28;
        } else {
            v11_2 = 1;
        }
        String v13_1;
        if ((p39 & 512) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = "";
        }
        java.util.List v14_1;
        if ((p39 & 1024) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = new java.util.ArrayList();
        }
        java.util.List v15_1;
        if ((p39 & 2048) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = new java.util.ArrayList();
        }
        com.yunke.repository.model.GetEnterpriseDetailsModel v10_1;
        com.yunke.repository.model.GetEnterpriseDetailsTwoModel v16 = 0;
        if ((p39 & 4096) == 0) {
            v10_1 = p32;
        } else {
            v10_1 = 0;
        }
        java.util.List v12_1;
        if ((p39 & 8192) == 0) {
            v12_1 = p33;
        } else {
            v12_1 = new java.util.ArrayList();
        }
        if ((p39 & 16384) == 0) {
            v16 = p34;
        }
        if ((32768 & p39) == 0) {
            v2 = p35;
        }
        int v1_7;
        if ((65536 & p39) == 0) {
            v1_7 = p36;
        } else {
            v1_7 = 5;
        }
        boolean v17_2;
        if ((p39 & 131072) == 0) {
            v17_2 = p37;
        } else {
            v17_2 = 1;
        }
        String v39_1;
        if ((p39 & 262144) == 0) {
            v39_1 = p38;
        } else {
            v39_1 = "0";
        }
        this(v1_1, v3_1, v4_1, v6_1, v7_1, v8_1, v9_1, v5, v11_2, v13_1, v14_1, v15_1, v10_1, v12_1, v16, v2, v1_7, v17_2, v39_1);
        return;
    }

    public static synthetic com.yunke.repository.model.GetEnterpriseBodyDetailsModel copy$default(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p17, String p18, String p19, int p20, String p21, String p22, String p23, int p24, int p25, int p26, String p27, java.util.List p28, java.util.List p29, com.yunke.repository.model.GetEnterpriseDetailsModel p30, java.util.List p31, com.yunke.repository.model.GetEnterpriseDetailsTwoModel p32, String p33, int p34, boolean p35, String p36, int p37, Object p38)
    {
        com.yunke.repository.model.GetEnterpriseDetailsTwoModel v2_1;
        if ((p37 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p37 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.robotId;
        }
        int v4_1;
        if ((p37 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.dailyLimitSwitch;
        }
        String v5_1;
        if ((p37 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.dailyLimit;
        }
        String v6_1;
        if ((p37 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.workStart;
        }
        String v7_1;
        if ((p37 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.workEnd;
        }
        int v8_1;
        if ((p37 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.idleTime;
        }
        int v9_1;
        if ((p37 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.multiSwitch;
        }
        int v10_1;
        if ((p37 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.type;
        }
        String v11_1;
        if ((p37 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.hostingFuncIds;
        }
        java.util.List v12_1;
        if ((p37 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.hostingFuncs;
        }
        java.util.List v13_1;
        if ((p37 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.libraryIds;
        }
        com.yunke.repository.model.GetEnterpriseDetailsModel v14_1;
        if ((p37 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.robotInfo;
        }
        java.util.List v15_1;
        if ((p37 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.msgReplyConfigs;
        }
        com.yunke.repository.model.GetEnterpriseDetailsTwoModel v2_3;
        if ((p37 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.yxzRobotInfo;
        }
        String v1_1;
        if ((p37 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.platform;
        }
        String v1_2;
        if ((p37 & 65536) == 0) {
            v1_2 = p34;
        } else {
            v1_2 = p17.intervalTime;
        }
        String v1_3;
        if ((p37 & 131072) == 0) {
            v1_3 = p35;
        } else {
            v1_3 = p17.isModify;
        }
        boolean v37_1;
        String v36_1;
        if ((p37 & 262144) == 0) {
            v37_1 = p36;
            v36_1 = v1_3;
        } else {
            v36_1 = v1_3;
            v37_1 = p17.occlusionStatus;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v36_1, v37_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.hostingFuncIds;
    }

    public final java.util.List component11()
    {
        return this.hostingFuncs;
    }

    public final java.util.List component12()
    {
        return this.libraryIds;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsModel component13()
    {
        return this.robotInfo;
    }

    public final java.util.List component14()
    {
        return this.msgReplyConfigs;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsTwoModel component15()
    {
        return this.yxzRobotInfo;
    }

    public final String component16()
    {
        return this.platform;
    }

    public final int component17()
    {
        return this.intervalTime;
    }

    public final boolean component18()
    {
        return this.isModify;
    }

    public final String component19()
    {
        return this.occlusionStatus;
    }

    public final String component2()
    {
        return this.robotId;
    }

    public final int component3()
    {
        return this.dailyLimitSwitch;
    }

    public final String component4()
    {
        return this.dailyLimit;
    }

    public final String component5()
    {
        return this.workStart;
    }

    public final String component6()
    {
        return this.workEnd;
    }

    public final int component7()
    {
        return this.idleTime;
    }

    public final int component8()
    {
        return this.multiSwitch;
    }

    public final int component9()
    {
        return this.type;
    }

    public final com.yunke.repository.model.GetEnterpriseBodyDetailsModel copy(String p22, String p23, int p24, String p25, String p26, String p27, int p28, int p29, int p30, String p31, java.util.List p32, java.util.List p33, com.yunke.repository.model.GetEnterpriseDetailsModel p34, java.util.List p35, com.yunke.repository.model.GetEnterpriseDetailsTwoModel p36, String p37, int p38, boolean p39, String p40)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "dailyLimit");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "hostingFuncIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "hostingFuncs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "libraryIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "msgReplyConfigs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "occlusionStatus");
        return new com.yunke.repository.model.GetEnterpriseBodyDetailsModel(p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetEnterpriseBodyDetailsModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).robotId)) {
                        if (this.dailyLimitSwitch == ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).dailyLimitSwitch) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.dailyLimit, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).dailyLimit)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workStart, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).workStart)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.workEnd, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).workEnd)) {
                                        if (this.idleTime == ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).idleTime) {
                                            if (this.multiSwitch == ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).multiSwitch) {
                                                if (this.type == ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).type) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncIds, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).hostingFuncIds)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncs, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).hostingFuncs)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.libraryIds, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).libraryIds)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotInfo, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).robotInfo)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgReplyConfigs, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).msgReplyConfigs)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.yxzRobotInfo, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).yxzRobotInfo)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).platform)) {
                                                                                if (this.intervalTime == ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).intervalTime) {
                                                                                    if (this.isModify == ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).isModify) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.occlusionStatus, ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) p5).occlusionStatus)) {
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
            return 1;
        }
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

    public final java.util.List getLibraryIds()
    {
        return this.libraryIds;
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

    public final String getRobotId()
    {
        return this.robotId;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsModel getRobotInfo()
    {
        return this.robotInfo;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getWorkEnd()
    {
        return this.workEnd;
    }

    public final String getWorkStart()
    {
        return this.workStart;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsTwoModel getYxzRobotInfo()
    {
        return this.yxzRobotInfo;
    }

    public int hashCode()
    {
        int v1_22;
        int v0_22 = (((((((((((((((((((((((this.id.hashCode() * 31) + this.robotId.hashCode()) * 31) + Integer.hashCode(this.dailyLimitSwitch)) * 31) + this.dailyLimit.hashCode()) * 31) + this.workStart.hashCode()) * 31) + this.workEnd.hashCode()) * 31) + Integer.hashCode(this.idleTime)) * 31) + Integer.hashCode(this.multiSwitch)) * 31) + Integer.hashCode(this.type)) * 31) + this.hostingFuncIds.hashCode()) * 31) + this.hostingFuncs.hashCode()) * 31) + this.libraryIds.hashCode()) * 31);
        int v1_20 = this.robotInfo;
        int v2 = 0;
        if (v1_20 != 0) {
            v1_22 = v1_20.hashCode();
        } else {
            v1_22 = 0;
        }
        int v0_27 = ((((v0_22 + v1_22) * 31) + this.msgReplyConfigs.hashCode()) * 31);
        int v1_25 = this.yxzRobotInfo;
        if (v1_25 != 0) {
            v2 = v1_25.hashCode();
        }
        int v0_33 = (((((v0_27 + v2) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.intervalTime));
        int v1_30 = this.isModify;
        if (v1_30 != 0) {
            v1_30 = 1;
        }
        return ((((v0_33 * 31) + v1_30) * 31) + this.occlusionStatus.hashCode());
    }

    public final boolean isModify()
    {
        return this.isModify;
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

    public final void setHostingFuncIds(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.hostingFuncIds = p2;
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

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setRobotId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.robotId = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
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
        String v1_0 = this.id;
        String v2 = this.robotId;
        int v3 = this.dailyLimitSwitch;
        String v4 = this.dailyLimit;
        String v5 = this.workStart;
        String v6 = this.workEnd;
        int v7 = this.idleTime;
        int v8 = this.multiSwitch;
        int v9 = this.type;
        String v10 = this.hostingFuncIds;
        java.util.List v11 = this.hostingFuncs;
        java.util.List v12 = this.libraryIds;
        com.yunke.repository.model.GetEnterpriseDetailsModel v13 = this.robotInfo;
        java.util.List v14 = this.msgReplyConfigs;
        com.yunke.repository.model.GetEnterpriseDetailsTwoModel v16 = this.yxzRobotInfo;
        String v17 = this.platform;
        int v18 = this.intervalTime;
        boolean v19 = this.isModify;
        String v15_4 = this.occlusionStatus;
        String v0_2 = new StringBuilder();
        String v20 = v15_4;
        v0_2.append("GetEnterpriseBodyDetailsModel(id=");
        v0_2.append(v1_0);
        v0_2.append(", robotId=");
        v0_2.append(v2);
        v0_2.append(", dailyLimitSwitch=");
        v0_2.append(v3);
        v0_2.append(", dailyLimit=");
        v0_2.append(v4);
        v0_2.append(", workStart=");
        v0_2.append(v5);
        v0_2.append(", workEnd=");
        v0_2.append(v6);
        v0_2.append(", idleTime=");
        v0_2.append(v7);
        v0_2.append(", multiSwitch=");
        v0_2.append(v8);
        v0_2.append(", type=");
        v0_2.append(v9);
        v0_2.append(", hostingFuncIds=");
        v0_2.append(v10);
        v0_2.append(", hostingFuncs=");
        v0_2.append(v11);
        v0_2.append(", libraryIds=");
        v0_2.append(v12);
        v0_2.append(", robotInfo=");
        v0_2.append(v13);
        v0_2.append(", msgReplyConfigs=");
        v0_2.append(v14);
        v0_2.append(", yxzRobotInfo=");
        v0_2.append(v16);
        v0_2.append(", platform=");
        v0_2.append(v17);
        v0_2.append(", intervalTime=");
        v0_2.append(v18);
        v0_2.append(", isModify=");
        v0_2.append(v19);
        v0_2.append(", occlusionStatus=");
        v0_2.append(v20);
        v0_2.append(")");
        return v0_2.toString();
    }
}
