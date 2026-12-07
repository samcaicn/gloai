package com.yunke.api.rpa.model;
public final class ExecuteUserReportRequest {
    private final int executeStatus;
    private final String nickname;
    private final String taskId;
    private final String userId;

    public ExecuteUserReportRequest(String p2, String p3, String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        this.taskId = p2;
        this.userId = p3;
        this.nickname = p4;
        this.executeStatus = p5;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.ExecuteUserReportRequest copy$default(com.yunke.api.rpa.model.ExecuteUserReportRequest p0, String p1, String p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.taskId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.userId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.nickname;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.executeStatus;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.userId;
    }

    public final String component3()
    {
        return this.nickname;
    }

    public final int component4()
    {
        return this.executeStatus;
    }

    public final com.yunke.api.rpa.model.ExecuteUserReportRequest copy(String p1, String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        com.yunke.api.rpa.model.ExecuteUserReportRequest v0_2 = new com.yunke.api.rpa.model.ExecuteUserReportRequest;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.ExecuteUserReportRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.api.rpa.model.ExecuteUserReportRequest) p5).taskId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.api.rpa.model.ExecuteUserReportRequest) p5).userId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.api.rpa.model.ExecuteUserReportRequest) p5).nickname)) {
                            if (this.executeStatus == ((com.yunke.api.rpa.model.ExecuteUserReportRequest) p5).executeStatus) {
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

    public final int getExecuteStatus()
    {
        return this.executeStatus;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((this.taskId.hashCode() * 31) + this.userId.hashCode()) * 31);
        int v1_3 = this.nickname;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((v0_7 + v1_0) * 31) + Integer.hashCode(this.executeStatus));
    }

    public String toString()
    {
        String v0_0 = this.taskId;
        String v1 = this.userId;
        String v2 = this.nickname;
        String v5_3 = this.executeStatus;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ExecuteUserReportRequest(taskId=");
        v3_1.append(v0_0);
        v3_1.append(", userId=");
        v3_1.append(v1);
        v3_1.append(", nickname=");
        v3_1.append(v2);
        v3_1.append(", executeStatus=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
