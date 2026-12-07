package com.yunke.common.net.request;
public final class UsageStatsBody implements com.yunke.common.net.request.Body {
    private int clickCount;
    private int executeCompleted;
    private int executeCount;
    private int executeFailed;
    private int executeInterrupted;
    private String funcId;
    private String statDate;
    private int type;

    public UsageStatsBody()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public UsageStatsBody(String p2, int p3, String p4, int p5, int p6, int p7, int p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "statDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "funcId");
        this.statDate = p2;
        this.type = p3;
        this.funcId = p4;
        this.clickCount = p5;
        this.executeCount = p6;
        this.executeInterrupted = p7;
        this.executeCompleted = p8;
        this.executeFailed = p9;
        return;
    }

    public synthetic UsageStatsBody(String p3, int p4, String p5, int p6, int p7, int p8, int p9, int p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = "";
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = "";
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = 0;
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        int v11_2;
        if ((p11 & 128) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.common.net.request.UsageStatsBody copy$default(com.yunke.common.net.request.UsageStatsBody p0, String p1, int p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.statDate;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.funcId;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.clickCount;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.executeCount;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.executeInterrupted;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.executeCompleted;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.executeFailed;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.statDate;
    }

    public final int component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.funcId;
    }

    public final int component4()
    {
        return this.clickCount;
    }

    public final int component5()
    {
        return this.executeCount;
    }

    public final int component6()
    {
        return this.executeInterrupted;
    }

    public final int component7()
    {
        return this.executeCompleted;
    }

    public final int component8()
    {
        return this.executeFailed;
    }

    public final com.yunke.common.net.request.UsageStatsBody copy(String p11, int p12, String p13, int p14, int p15, int p16, int p17, int p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "statDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "funcId");
        return new com.yunke.common.net.request.UsageStatsBody(p11, p12, p13, p14, p15, p16, p17, p18);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.UsageStatsBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.statDate, ((com.yunke.common.net.request.UsageStatsBody) p5).statDate)) {
                    if (this.type == ((com.yunke.common.net.request.UsageStatsBody) p5).type) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.funcId, ((com.yunke.common.net.request.UsageStatsBody) p5).funcId)) {
                            if (this.clickCount == ((com.yunke.common.net.request.UsageStatsBody) p5).clickCount) {
                                if (this.executeCount == ((com.yunke.common.net.request.UsageStatsBody) p5).executeCount) {
                                    if (this.executeInterrupted == ((com.yunke.common.net.request.UsageStatsBody) p5).executeInterrupted) {
                                        if (this.executeCompleted == ((com.yunke.common.net.request.UsageStatsBody) p5).executeCompleted) {
                                            if (this.executeFailed == ((com.yunke.common.net.request.UsageStatsBody) p5).executeFailed) {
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
            return 1;
        }
    }

    public final int getClickCount()
    {
        return this.clickCount;
    }

    public final int getExecuteCompleted()
    {
        return this.executeCompleted;
    }

    public final int getExecuteCount()
    {
        return this.executeCount;
    }

    public final int getExecuteFailed()
    {
        return this.executeFailed;
    }

    public final int getExecuteInterrupted()
    {
        return this.executeInterrupted;
    }

    public final String getFuncId()
    {
        return this.funcId;
    }

    public final String getStatDate()
    {
        return this.statDate;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((((((((this.statDate.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + this.funcId.hashCode()) * 31) + Integer.hashCode(this.clickCount)) * 31) + Integer.hashCode(this.executeCount)) * 31) + Integer.hashCode(this.executeInterrupted)) * 31) + Integer.hashCode(this.executeCompleted)) * 31) + Integer.hashCode(this.executeFailed));
    }

    public final void setClickCount(int p1)
    {
        this.clickCount = p1;
        return;
    }

    public final void setExecuteCompleted(int p1)
    {
        this.executeCompleted = p1;
        return;
    }

    public final void setExecuteCount(int p1)
    {
        this.executeCount = p1;
        return;
    }

    public final void setExecuteFailed(int p1)
    {
        this.executeFailed = p1;
        return;
    }

    public final void setExecuteInterrupted(int p1)
    {
        this.executeInterrupted = p1;
        return;
    }

    public final void setFuncId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.funcId = p2;
        return;
    }

    public final void setStatDate(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.statDate = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("UsageStatsBody(statDate=");
        v0_1.append(this.statDate);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", funcId=");
        v0_1.append(this.funcId);
        v0_1.append(", clickCount=");
        v0_1.append(this.clickCount);
        v0_1.append(", executeCount=");
        v0_1.append(this.executeCount);
        v0_1.append(", executeInterrupted=");
        v0_1.append(this.executeInterrupted);
        v0_1.append(", executeCompleted=");
        v0_1.append(this.executeCompleted);
        v0_1.append(", executeFailed=");
        v0_1.append(this.executeFailed);
        v0_1.append(41);
        return v0_1.toString();
    }
}
