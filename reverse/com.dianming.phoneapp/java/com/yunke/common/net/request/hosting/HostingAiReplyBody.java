package com.yunke.common.net.request.hosting;
public final class HostingAiReplyBody implements com.yunke.common.net.request.Body {
    private String hostingFuncIds;
    private int idleTime;
    private int intervalTime;
    private java.util.List msgReplyConfigs;
    private int multiSwitch;
    private String occlusionStatus;
    private String platform;
    private String workEnd;
    private String workStart;

    public HostingAiReplyBody()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public HostingAiReplyBody(String p2, String p3, int p4, int p5, String p6, String p7, String p8, int p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "hostingFuncIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "occlusionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "msgReplyConfigs");
        this.workStart = p2;
        this.workEnd = p3;
        this.idleTime = p4;
        this.multiSwitch = p5;
        this.hostingFuncIds = p6;
        this.occlusionStatus = p7;
        this.platform = p8;
        this.intervalTime = p9;
        this.msgReplyConfigs = p10;
        return;
    }

    public synthetic HostingAiReplyBody(String p2, String p3, int p4, int p5, String p6, String p7, String p8, int p9, java.util.List p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = 15;
        }
        if ((p11 & 8) != 0) {
            p5 = 1;
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "0";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = 5;
        }
        if ((p11 & 256) != 0) {
            p10 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.common.net.request.hosting.HostingAiReplyBody copy$default(com.yunke.common.net.request.hosting.HostingAiReplyBody p0, String p1, String p2, int p3, int p4, String p5, String p6, String p7, int p8, java.util.List p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.workStart;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.workEnd;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.idleTime;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.multiSwitch;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.hostingFuncIds;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.occlusionStatus;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.platform;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.intervalTime;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.msgReplyConfigs;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.workStart;
    }

    public final String component2()
    {
        return this.workEnd;
    }

    public final int component3()
    {
        return this.idleTime;
    }

    public final int component4()
    {
        return this.multiSwitch;
    }

    public final String component5()
    {
        return this.hostingFuncIds;
    }

    public final String component6()
    {
        return this.occlusionStatus;
    }

    public final String component7()
    {
        return this.platform;
    }

    public final int component8()
    {
        return this.intervalTime;
    }

    public final java.util.List component9()
    {
        return this.msgReplyConfigs;
    }

    public final com.yunke.common.net.request.hosting.HostingAiReplyBody copy(String p12, String p13, int p14, int p15, String p16, String p17, String p18, int p19, java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "hostingFuncIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "occlusionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "msgReplyConfigs");
        return new com.yunke.common.net.request.hosting.HostingAiReplyBody(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.hosting.HostingAiReplyBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workStart, ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).workStart)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.workEnd, ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).workEnd)) {
                        if (this.idleTime == ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).idleTime) {
                            if (this.multiSwitch == ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).multiSwitch) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncIds, ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).hostingFuncIds)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.occlusionStatus, ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).occlusionStatus)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).platform)) {
                                            if (this.intervalTime == ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).intervalTime) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgReplyConfigs, ((com.yunke.common.net.request.hosting.HostingAiReplyBody) p5).msgReplyConfigs)) {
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
            return 1;
        }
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
        return ((((((((((((((((this.workStart.hashCode() * 31) + this.workEnd.hashCode()) * 31) + Integer.hashCode(this.idleTime)) * 31) + Integer.hashCode(this.multiSwitch)) * 31) + this.hostingFuncIds.hashCode()) * 31) + this.occlusionStatus.hashCode()) * 31) + this.platform.hashCode()) * 31) + Integer.hashCode(this.intervalTime)) * 31) + this.msgReplyConfigs.hashCode());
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
        v0_1.append("HostingAiReplyBody(workStart=");
        v0_1.append(this.workStart);
        v0_1.append(", workEnd=");
        v0_1.append(this.workEnd);
        v0_1.append(", idleTime=");
        v0_1.append(this.idleTime);
        v0_1.append(", multiSwitch=");
        v0_1.append(this.multiSwitch);
        v0_1.append(", hostingFuncIds=");
        v0_1.append(this.hostingFuncIds);
        v0_1.append(", occlusionStatus=");
        v0_1.append(this.occlusionStatus);
        v0_1.append(", platform=");
        v0_1.append(this.platform);
        v0_1.append(", intervalTime=");
        v0_1.append(this.intervalTime);
        v0_1.append(", msgReplyConfigs=");
        v0_1.append(this.msgReplyConfigs);
        v0_1.append(41);
        return v0_1.toString();
    }
}
