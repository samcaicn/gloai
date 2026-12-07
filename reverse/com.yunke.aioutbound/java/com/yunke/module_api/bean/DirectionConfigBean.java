package com.yunke.module_api.bean;
public final class DirectionConfigBean implements java.io.Serializable {
    private int aiStartDelaySec;
    private boolean allowIncomingDuringTask;
    private boolean autoAiDialog;
    private boolean blockRiskNumber;
    private int callType;
    private int dialInterval;
    private String dialMode;
    private boolean holidayFilter;
    private int noAnswerTimeout;
    private int simStrategy;
    private boolean takeoverEnabled;
    private String takeoverMode;
    private java.util.ArrayList takeoverPeriod;

    public DirectionConfigBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public DirectionConfigBean(boolean p1, boolean p2, String p3, java.util.ArrayList p4, boolean p5, boolean p6, int p7, int p8, int p9, boolean p10, String p11, int p12)
    {
        p11.getClass();
        this.autoAiDialog = p1;
        this.takeoverEnabled = p2;
        this.takeoverMode = p3;
        this.takeoverPeriod = p4;
        this.holidayFilter = p5;
        this.allowIncomingDuringTask = p6;
        this.dialInterval = p7;
        this.noAnswerTimeout = p8;
        this.aiStartDelaySec = p9;
        this.blockRiskNumber = p10;
        this.dialMode = p11;
        this.simStrategy = p12;
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public synthetic DirectionConfigBean(boolean p2, boolean p3, String p4, java.util.ArrayList p5, boolean p6, boolean p7, int p8, int p9, int p10, boolean p11, String p12, int p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p2 = 0;
        }
        if ((p14 & 2) != 0) {
            p3 = 0;
        }
        if ((p14 & 4) != 0) {
            p4 = "all";
        }
        if ((p14 & 8) != 0) {
            p5 = new java.util.ArrayList();
        }
        if ((p14 & 16) != 0) {
            p6 = 0;
        }
        if ((p14 & 32) != 0) {
            p7 = 0;
        }
        if ((p14 & 64) != 0) {
            p8 = 5;
        }
        if ((p14 & 128) != 0) {
            p9 = 0;
        }
        if ((p14 & 256) != 0) {
            p10 = 0;
        }
        if ((p14 & 512) != 0) {
            p11 = 1;
        }
        if ((p14 & 1024) != 0) {
            p12 = com.yunke.module_api.bean.DialModeEnum.SIM.getCode();
        }
        if ((p14 & 2048) != 0) {
            p13 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.module_api.bean.DirectionConfigBean copy$default(com.yunke.module_api.bean.DirectionConfigBean p0, boolean p1, boolean p2, String p3, java.util.ArrayList p4, boolean p5, boolean p6, int p7, int p8, int p9, boolean p10, String p11, int p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.autoAiDialog;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.takeoverEnabled;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.takeoverMode;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.takeoverPeriod;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.holidayFilter;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.allowIncomingDuringTask;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.dialInterval;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.noAnswerTimeout;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.aiStartDelaySec;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.blockRiskNumber;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.dialMode;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.simStrategy;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final boolean component1()
    {
        return this.autoAiDialog;
    }

    public final boolean component10()
    {
        return this.blockRiskNumber;
    }

    public final String component11()
    {
        return this.dialMode;
    }

    public final int component12()
    {
        return this.simStrategy;
    }

    public final boolean component2()
    {
        return this.takeoverEnabled;
    }

    public final String component3()
    {
        return this.takeoverMode;
    }

    public final java.util.ArrayList component4()
    {
        return this.takeoverPeriod;
    }

    public final boolean component5()
    {
        return this.holidayFilter;
    }

    public final boolean component6()
    {
        return this.allowIncomingDuringTask;
    }

    public final int component7()
    {
        return this.dialInterval;
    }

    public final int component8()
    {
        return this.noAnswerTimeout;
    }

    public final int component9()
    {
        return this.aiStartDelaySec;
    }

    public final com.yunke.module_api.bean.DirectionConfigBean copy(boolean p1, boolean p2, String p3, java.util.ArrayList p4, boolean p5, boolean p6, int p7, int p8, int p9, boolean p10, String p11, int p12)
    {
        p11.getClass();
        return new com.yunke.module_api.bean.DirectionConfigBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.DirectionConfigBean)) {
                if (this.autoAiDialog == ((com.yunke.module_api.bean.DirectionConfigBean) p5).autoAiDialog) {
                    if (this.takeoverEnabled == ((com.yunke.module_api.bean.DirectionConfigBean) p5).takeoverEnabled) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.takeoverMode, ((com.yunke.module_api.bean.DirectionConfigBean) p5).takeoverMode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.takeoverPeriod, ((com.yunke.module_api.bean.DirectionConfigBean) p5).takeoverPeriod)) {
                                if (this.holidayFilter == ((com.yunke.module_api.bean.DirectionConfigBean) p5).holidayFilter) {
                                    if (this.allowIncomingDuringTask == ((com.yunke.module_api.bean.DirectionConfigBean) p5).allowIncomingDuringTask) {
                                        if (this.dialInterval == ((com.yunke.module_api.bean.DirectionConfigBean) p5).dialInterval) {
                                            if (this.noAnswerTimeout == ((com.yunke.module_api.bean.DirectionConfigBean) p5).noAnswerTimeout) {
                                                if (this.aiStartDelaySec == ((com.yunke.module_api.bean.DirectionConfigBean) p5).aiStartDelaySec) {
                                                    if (this.blockRiskNumber == ((com.yunke.module_api.bean.DirectionConfigBean) p5).blockRiskNumber) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.dialMode, ((com.yunke.module_api.bean.DirectionConfigBean) p5).dialMode)) {
                                                            if (this.simStrategy == ((com.yunke.module_api.bean.DirectionConfigBean) p5).simStrategy) {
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
            return 1;
        }
    }

    public final int getAiStartDelaySec()
    {
        return this.aiStartDelaySec;
    }

    public final boolean getAllowIncomingDuringTask()
    {
        return this.allowIncomingDuringTask;
    }

    public final boolean getAutoAiDialog()
    {
        return this.autoAiDialog;
    }

    public final boolean getBlockRiskNumber()
    {
        return this.blockRiskNumber;
    }

    public final int getCallType()
    {
        return this.callType;
    }

    public final int getDialInterval()
    {
        return this.dialInterval;
    }

    public final String getDialMode()
    {
        return this.dialMode;
    }

    public final boolean getHolidayFilter()
    {
        return this.holidayFilter;
    }

    public final int getNoAnswerTimeout()
    {
        return this.noAnswerTimeout;
    }

    public final int getSimStrategy()
    {
        return this.simStrategy;
    }

    public final boolean getTakeoverEnabled()
    {
        return this.takeoverEnabled;
    }

    public final String getTakeoverMode()
    {
        return this.takeoverMode;
    }

    public final java.util.ArrayList getTakeoverPeriod()
    {
        return this.takeoverPeriod;
    }

    public int hashCode()
    {
        String v2_0;
        int v0_14 = qq0.c((Boolean.hashCode(this.autoAiDialog) * 31), 31, this.takeoverEnabled);
        String v2_10 = this.takeoverMode;
        int v3 = 0;
        if (v2_10 != null) {
            v2_0 = v2_10.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_14 + v2_0) * 31);
        String v2_1 = this.takeoverPeriod;
        if (v2_1 != null) {
            v3 = v2_1.hashCode();
        }
        return (Integer.hashCode(this.simStrategy) + ax3.b(qq0.c(s12.c(this.aiStartDelaySec, s12.c(this.noAnswerTimeout, s12.c(this.dialInterval, qq0.c(qq0.c(((v0_2 + v3) * 31), 31, this.holidayFilter), 31, this.allowIncomingDuringTask), 31), 31), 31), 31, this.blockRiskNumber), 31, this.dialMode));
    }

    public final void setAiStartDelaySec(int p1)
    {
        this.aiStartDelaySec = p1;
        return;
    }

    public final void setAllowIncomingDuringTask(boolean p1)
    {
        this.allowIncomingDuringTask = p1;
        return;
    }

    public final void setAutoAiDialog(boolean p1)
    {
        this.autoAiDialog = p1;
        return;
    }

    public final void setBlockRiskNumber(boolean p1)
    {
        this.blockRiskNumber = p1;
        return;
    }

    public final void setCallType(int p1)
    {
        this.callType = p1;
        return;
    }

    public final void setDialInterval(int p1)
    {
        this.dialInterval = p1;
        return;
    }

    public final void setDialMode(String p1)
    {
        p1.getClass();
        this.dialMode = p1;
        return;
    }

    public final void setHolidayFilter(boolean p1)
    {
        this.holidayFilter = p1;
        return;
    }

    public final void setNoAnswerTimeout(int p1)
    {
        this.noAnswerTimeout = p1;
        return;
    }

    public final void setSimStrategy(int p1)
    {
        this.simStrategy = p1;
        return;
    }

    public final void setTakeoverEnabled(boolean p1)
    {
        this.takeoverEnabled = p1;
        return;
    }

    public final void setTakeoverMode(String p1)
    {
        this.takeoverMode = p1;
        return;
    }

    public final void setTakeoverPeriod(java.util.ArrayList p1)
    {
        this.takeoverPeriod = p1;
        return;
    }

    public String toString()
    {
        String v2_0 = this.takeoverMode;
        java.util.ArrayList v3 = this.takeoverPeriod;
        boolean v4 = this.holidayFilter;
        boolean v5 = this.allowIncomingDuringTask;
        int v6 = this.dialInterval;
        int v7 = this.noAnswerTimeout;
        int v8 = this.aiStartDelaySec;
        boolean v9 = this.blockRiskNumber;
        String v10 = this.dialMode;
        String v14_1 = this.simStrategy;
        StringBuilder v0_1 = s12.o("DirectionConfigBean(autoAiDialog=", this.autoAiDialog, ", takeoverEnabled=", this.takeoverEnabled, ", takeoverMode=");
        v0_1.append(v2_0);
        v0_1.append(", takeoverPeriod=");
        v0_1.append(v3);
        v0_1.append(", holidayFilter=");
        qq0.z(v0_1, v4, ", allowIncomingDuringTask=", v5, ", dialInterval=");
        ax3.B(v0_1, v6, ", noAnswerTimeout=", v7, ", aiStartDelaySec=");
        v0_1.append(v8);
        v0_1.append(", blockRiskNumber=");
        v0_1.append(v9);
        v0_1.append(", dialMode=");
        v0_1.append(v10);
        v0_1.append(", simStrategy=");
        v0_1.append(v14_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
