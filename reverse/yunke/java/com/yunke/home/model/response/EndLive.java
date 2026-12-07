package com.yunke.home.model.response;
public final class EndLive {
    private final String taskId;

    public EndLive(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.taskId = p2;
        return;
    }

    public static synthetic com.yunke.home.model.response.EndLive copy$default(com.yunke.home.model.response.EndLive p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.taskId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final com.yunke.home.model.response.EndLive copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskId");
        com.yunke.home.model.response.EndLive v0_1 = new com.yunke.home.model.response.EndLive;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.response.EndLive)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.home.model.response.EndLive) p4).taskId)) {
                    return 1;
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

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        return this.taskId.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.taskId;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("EndLive(taskId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
