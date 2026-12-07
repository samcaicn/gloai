package com.yunke.common.net.request.hosting;
public final class HostingWorkTimeBody implements com.yunke.common.net.request.Body {
    private String hostingFuncIds;
    private int idleTime;
    private String workEnd;
    private String workStart;

    public HostingWorkTimeBody()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public HostingWorkTimeBody(String p2, String p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "hostingFuncIds");
        this.workStart = p2;
        this.workEnd = p3;
        this.idleTime = p4;
        this.hostingFuncIds = p5;
        return;
    }

    public synthetic HostingWorkTimeBody(String p2, String p3, int p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 15;
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.request.hosting.HostingWorkTimeBody copy$default(com.yunke.common.net.request.hosting.HostingWorkTimeBody p0, String p1, String p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.workStart;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.workEnd;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.idleTime;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.hostingFuncIds;
        }
        return p0.copy(p1, p2, p3, p4);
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

    public final String component4()
    {
        return this.hostingFuncIds;
    }

    public final com.yunke.common.net.request.hosting.HostingWorkTimeBody copy(String p2, String p3, int p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "workStart");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workEnd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "hostingFuncIds");
        return new com.yunke.common.net.request.hosting.HostingWorkTimeBody(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.hosting.HostingWorkTimeBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workStart, ((com.yunke.common.net.request.hosting.HostingWorkTimeBody) p5).workStart)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.workEnd, ((com.yunke.common.net.request.hosting.HostingWorkTimeBody) p5).workEnd)) {
                        if (this.idleTime == ((com.yunke.common.net.request.hosting.HostingWorkTimeBody) p5).idleTime) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.hostingFuncIds, ((com.yunke.common.net.request.hosting.HostingWorkTimeBody) p5).hostingFuncIds)) {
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
        return ((((((this.workStart.hashCode() * 31) + this.workEnd.hashCode()) * 31) + Integer.hashCode(this.idleTime)) * 31) + this.hostingFuncIds.hashCode());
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
        v0_1.append("HostingWorkTimeBody(workStart=");
        v0_1.append(this.workStart);
        v0_1.append(", workEnd=");
        v0_1.append(this.workEnd);
        v0_1.append(", idleTime=");
        v0_1.append(this.idleTime);
        v0_1.append(", hostingFuncIds=");
        v0_1.append(this.hostingFuncIds);
        v0_1.append(41);
        return v0_1.toString();
    }
}
