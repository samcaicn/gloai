package com.yunke.repository.model;
public final class UpdateEnterpriseSettingBodyModel {
    private int dailyLimit;
    private int dailyLimitSwitch;
    private String hostingFuncIds;
    private int idleTime;
    private int intervalTime;
    private final java.util.List libraryIds;
    private java.util.List msgReplyConfigs;
    private int multiSwitch;
    private String occlusionStatus;
    private String platform;
    private String robotId;
    private com.yunke.repository.model.GetEnterpriseDetailsModel robotInfo;
    private int robotType;
    private String workEnd;
    private String workStart;

    public UpdateEnterpriseSettingBodyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        return;
    }

    public UpdateEnterpriseSettingBodyModel(String p5, int p6, int p7, String p8, String p9, int p10, int p11, String p12, com.yunke.repository.model.GetEnterpriseDetailsModel p13, java.util.List p14, java.util.List p15, String p16, int p17, int p18, String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "hostingFuncIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "libraryIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "msgReplyConfigs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "occlusionStatus");
        this.robotId = p5;
        this.dailyLimitSwitch = p6;
        this.dailyLimit = p7;
        this.workStart = p8;
        this.workEnd = p9;
        this.idleTime = p10;
        this.multiSwitch = p11;
        this.hostingFuncIds = p12;
        this.robotInfo = p13;
        this.libraryIds = p14;
        this.msgReplyConfigs = p15;
        this.platform = p16;
        this.intervalTime = p17;
        this.robotType = p18;
        this.occlusionStatus = p19;
        return;
    }

    public synthetic UpdateEnterpriseSettingBodyModel(String p16, int p17, int p18, String p19, String p20, int p21, int p22, String p23, com.yunke.repository.model.GetEnterpriseDetailsModel p24, java.util.List p25, java.util.List p26, String p27, int p28, int p29, String p30, int p31, kotlin.jvm.internal.DefaultConstructorMarker p32)
    {
        String v1_1;
        String v2 = "";
        if ((p31 & 1) == 0) {
            v1_1 = p16;
        } else {
            v1_1 = "";
        }
        int v3_0;
        int v4 = 0;
        if ((p31 & 2) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = 0;
        }
        int v5_1;
        if ((p31 & 4) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p31 & 8) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = "";
        }
        String v7_1;
        if ((p31 & 16) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = "";
        }
        int v8_1;
        if ((p31 & 32) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = 0;
        }
        if ((p31 & 64) == 0) {
            v4 = p22;
        }
        String v9_2;
        if ((p31 & 128) == 0) {
            v9_2 = p23;
        } else {
            v9_2 = "";
        }
        com.yunke.repository.model.GetEnterpriseDetailsModel v10_1;
        if ((p31 & 256) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = 0;
        }
        java.util.List v11_1;
        if ((p31 & 512) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = new java.util.ArrayList();
        }
        java.util.List v12_1;
        if ((p31 & 1024) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = new java.util.ArrayList();
        }
        if ((p31 & 2048) == 0) {
            v2 = p27;
        }
        int v13_2;
        if ((p31 & 4096) == 0) {
            v13_2 = p28;
        } else {
            v13_2 = 5;
        }
        int v14_1;
        if ((p31 & 8192) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = 2;
        }
        String v31_1;
        if ((p31 & 16384) == 0) {
            v31_1 = p30;
        } else {
            v31_1 = "0";
        }
        this(v1_1, v3_0, v5_1, v6_1, v7_1, v8_1, v4, v9_2, v10_1, v11_1, v12_1, v2, v13_2, v14_1, v31_1);
        return;
    }

    public static synthetic com.yunke.repository.model.UpdateEnterpriseSettingBodyModel copy$default(com.yunke.repository.model.UpdateEnterpriseSettingBodyModel p16, String p17, int p18, int p19, String p20, String p21, int p22, int p23, String p24, com.yunke.repository.model.GetEnterpriseDetailsModel p25, java.util.List p26, java.util.List p27, String p28, int p29, int p30, String p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.robotId;
        }
        int v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.dailyLimitSwitch;
        }
        int v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.dailyLimit;
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.workStart;
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.workEnd;
        }
        int v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.idleTime;
        }
        int v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.multiSwitch;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.hostingFuncIds;
        }
        com.yunke.repository.model.GetEnterpriseDetailsModel v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.robotInfo;
        }
        java.util.List v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.libraryIds;
        }
        java.util.List v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.msgReplyConfigs;
        }
        String v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.platform;
        }
        int v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.intervalTime;
        }
        int v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.robotType;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.occlusionStatus;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.robotId;
    }

    public final java.util.List component10()
    {
        return this.libraryIds;
    }

    public final java.util.List component11()
    {
        return this.msgReplyConfigs;
    }

    public final String component12()
    {
        return this.platform;
    }

    public final int component13()
    {
        return this.intervalTime;
    }

    public final int component14()
    {
        return this.robotType;
    }

    public final String component15()
    {
        return this.occlusionStatus;
    }

    public final int component2()
    {
        return this.dailyLimitSwitch;
    }

    public final int component3()
    {
        return this.dailyLimit;
    }

    public final String component4()
    {
        return this.workStart;
    }

    public final String component5()
    {
        return this.workEnd;
    }

    public final int component6()
    {
        return this.idleTime;
    }

    public final int component7()
    {
        return this.multiSwitch;
    }

    public final String component8()
    {
        return this.hostingFuncIds;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsModel component9()
    {
        return this.robotInfo;
    }

    public final com.yunke.repository.model.UpdateEnterpriseSettingBodyModel copy(String p18, int p19, int p20, String p21, String p22, int p23, int p24, String p25, com.yunke.repository.model.GetEnterpriseDetailsModel p26, java.util.List p27, java.util.List p28, String p29, int p30, int p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "hostingFuncIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "libraryIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "msgReplyConfigs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "occlusionStatus");
        return new com.yunke.repository.model.UpdateEnterpriseSettingBodyModel(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.UpdateEnterpriseSettingBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotId, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).robotId)) {
                    if (this.dailyLimitSwitch == ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).dailyLimitSwitch) {
                        if (this.dailyLimit == ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).dailyLimit) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.workStart, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).workStart)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workEnd, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).workEnd)) {
                                    if (this.idleTime == ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).idleTime) {
                                        if (this.multiSwitch == ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).multiSwitch) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncIds, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).hostingFuncIds)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotInfo, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).robotInfo)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.libraryIds, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).libraryIds)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgReplyConfigs, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).msgReplyConfigs)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).platform)) {
                                                                if (this.intervalTime == ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).intervalTime) {
                                                                    if (this.robotType == ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).robotType) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.occlusionStatus, ((com.yunke.repository.model.UpdateEnterpriseSettingBodyModel) p5).occlusionStatus)) {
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
            return 1;
        }
    }

    public final int getDailyLimit()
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

    public final int getRobotType()
    {
        return this.robotType;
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
        int v1_13;
        int v0_14 = (((((((((((((((this.robotId.hashCode() * 31) + Integer.hashCode(this.dailyLimitSwitch)) * 31) + Integer.hashCode(this.dailyLimit)) * 31) + this.workStart.hashCode()) * 31) + this.workEnd.hashCode()) * 31) + Integer.hashCode(this.idleTime)) * 31) + Integer.hashCode(this.multiSwitch)) * 31) + this.hostingFuncIds.hashCode()) * 31);
        int v1_11 = this.robotInfo;
        if (v1_11 != 0) {
            v1_13 = v1_11.hashCode();
        } else {
            v1_13 = 0;
        }
        return (((((((((((((v0_14 + v1_13) * 31) + this.libraryIds.hashCode()) * 31) + this.msgReplyConfigs.hashCode()) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.intervalTime)) * 31) + Integer.hashCode(this.robotType)) * 31) + this.occlusionStatus.hashCode());
    }

    public final void setDailyLimit(int p1)
    {
        this.dailyLimit = p1;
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

    public final void setMsgReplyConfigs(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgReplyConfigs = p2;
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

    public final void setRobotInfo(com.yunke.repository.model.GetEnterpriseDetailsModel p1)
    {
        this.robotInfo = p1;
        return;
    }

    public final void setRobotType(int p1)
    {
        this.robotType = p1;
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
        String v1_0 = this.robotId;
        int v2 = this.dailyLimitSwitch;
        int v3 = this.dailyLimit;
        String v4 = this.workStart;
        String v5 = this.workEnd;
        int v6 = this.idleTime;
        int v7 = this.multiSwitch;
        String v8 = this.hostingFuncIds;
        com.yunke.repository.model.GetEnterpriseDetailsModel v9 = this.robotInfo;
        java.util.List v10 = this.libraryIds;
        java.util.List v11 = this.msgReplyConfigs;
        String v12 = this.platform;
        int v13 = this.intervalTime;
        int v14 = this.robotType;
        String v15_0 = this.occlusionStatus;
        String v0_2 = new StringBuilder();
        String v16 = v15_0;
        v0_2.append("UpdateEnterpriseSettingBodyModel(robotId=");
        v0_2.append(v1_0);
        v0_2.append(", dailyLimitSwitch=");
        v0_2.append(v2);
        v0_2.append(", dailyLimit=");
        v0_2.append(v3);
        v0_2.append(", workStart=");
        v0_2.append(v4);
        v0_2.append(", workEnd=");
        v0_2.append(v5);
        v0_2.append(", idleTime=");
        v0_2.append(v6);
        v0_2.append(", multiSwitch=");
        v0_2.append(v7);
        v0_2.append(", hostingFuncIds=");
        v0_2.append(v8);
        v0_2.append(", robotInfo=");
        v0_2.append(v9);
        v0_2.append(", libraryIds=");
        v0_2.append(v10);
        v0_2.append(", msgReplyConfigs=");
        v0_2.append(v11);
        v0_2.append(", platform=");
        v0_2.append(v12);
        v0_2.append(", intervalTime=");
        v0_2.append(v13);
        v0_2.append(", robotType=");
        v0_2.append(v14);
        v0_2.append(", occlusionStatus=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }
}
