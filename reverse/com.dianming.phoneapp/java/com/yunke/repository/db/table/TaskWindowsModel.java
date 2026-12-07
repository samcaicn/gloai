package com.yunke.repository.db.table;
public final class TaskWindowsModel {
    private long createTime;
    private final String taskEntityJson;
    private final String taskKey;
    private final String taskTypeQ;
    private final String userId;

    public TaskWindowsModel(String p2, String p3, String p4, long p5, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskTypeQ");
        this.userId = p2;
        this.taskKey = p3;
        this.taskEntityJson = p4;
        this.createTime = p5;
        this.taskTypeQ = p7;
        return;
    }

    public synthetic TaskWindowsModel(String p8, String p9, String p10, long p11, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 4) != 0) {
            p10 = "";
        }
        if ((p14 & 8) != 0) {
            p11 = System.currentTimeMillis();
        }
        if ((p14 & 16) != 0) {
            p13 = "1";
        }
        this(p8, p9, p10, p11, p13);
        return;
    }

    public static synthetic com.yunke.repository.db.table.TaskWindowsModel copy$default(com.yunke.repository.db.table.TaskWindowsModel p0, String p1, String p2, String p3, long p4, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.userId;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.taskKey;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.taskEntityJson;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.createTime;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.taskTypeQ;
        }
        return p0.copy(p1, p2, p3, p4, p6);
    }

    public final String component1()
    {
        return this.userId;
    }

    public final String component2()
    {
        return this.taskKey;
    }

    public final String component3()
    {
        return this.taskEntityJson;
    }

    public final long component4()
    {
        return this.createTime;
    }

    public final String component5()
    {
        return this.taskTypeQ;
    }

    public final com.yunke.repository.db.table.TaskWindowsModel copy(String p9, String p10, String p11, long p12, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskTypeQ");
        return new com.yunke.repository.db.table.TaskWindowsModel(p9, p10, p11, p12, p14);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.TaskWindowsModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.repository.db.table.TaskWindowsModel) p8).userId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskKey, ((com.yunke.repository.db.table.TaskWindowsModel) p8).taskKey)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskEntityJson, ((com.yunke.repository.db.table.TaskWindowsModel) p8).taskEntityJson)) {
                            if (this.createTime == ((com.yunke.repository.db.table.TaskWindowsModel) p8).createTime) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskTypeQ, ((com.yunke.repository.db.table.TaskWindowsModel) p8).taskTypeQ)) {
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
            return 1;
        }
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getTaskEntityJson()
    {
        return this.taskEntityJson;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskTypeQ()
    {
        return this.taskTypeQ;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_9 = (((this.userId.hashCode() * 31) + this.taskKey.hashCode()) * 31);
        int v1_7 = this.taskEntityJson;
        if (v1_7 != 0) {
            v1_0 = v1_7.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((((v0_9 + v1_0) * 31) + Long.hashCode(this.createTime)) * 31) + this.taskTypeQ.hashCode());
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.userId;
        String v1 = this.taskKey;
        String v2 = this.taskEntityJson;
        long v3 = this.createTime;
        String v5 = this.taskTypeQ;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("TaskWindowsModel(userId=");
        v6_1.append(v0_0);
        v6_1.append(", taskKey=");
        v6_1.append(v1);
        v6_1.append(", taskEntityJson=");
        v6_1.append(v2);
        v6_1.append(", createTime=");
        v6_1.append(v3);
        v6_1.append(", taskTypeQ=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
