package com.yunke.api.live.model;
public final class ExecuteJob {
    private final int executeStatus;
    private final String executeType;

    public ExecuteJob(String p1, int p2)
    {
        this.executeType = p1;
        this.executeStatus = p2;
        return;
    }

    public synthetic ExecuteJob(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.api.live.model.ExecuteJob copy$default(com.yunke.api.live.model.ExecuteJob p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.executeType;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.executeStatus;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.executeType;
    }

    public final int component2()
    {
        return this.executeStatus;
    }

    public final com.yunke.api.live.model.ExecuteJob copy(String p1, int p2)
    {
        this = new com.yunke.api.live.model.ExecuteJob;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.ExecuteJob)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeType, ((com.yunke.api.live.model.ExecuteJob) p5).executeType)) {
                    if (this.executeStatus == ((com.yunke.api.live.model.ExecuteJob) p5).executeStatus) {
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
            return 1;
        }
    }

    public final int getExecuteStatus()
    {
        return this.executeStatus;
    }

    public final String getExecuteType()
    {
        return this.executeType;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.executeType;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + Integer.hashCode(this.executeStatus));
    }

    public String toString()
    {
        String v0_0 = this.executeType;
        String v3_1 = this.executeStatus;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ExecuteJob(executeType=");
        v1_1.append(v0_0);
        v1_1.append(", executeStatus=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
