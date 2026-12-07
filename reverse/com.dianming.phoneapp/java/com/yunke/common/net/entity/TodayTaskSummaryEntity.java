package com.yunke.common.net.entity;
public final class TodayTaskSummaryEntity implements x2.b {
    private int pendingWakeupFriendCount;
    private int todayDeadlineTaskCount;
    private java.util.List todayDeadlineTaskList;
    private int todayPendingTaskCount;

    public TodayTaskSummaryEntity()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public TodayTaskSummaryEntity(int p1, java.util.List p2, int p3, int p4)
    {
        this.todayDeadlineTaskCount = p1;
        this.todayDeadlineTaskList = p2;
        this.todayPendingTaskCount = p3;
        this.pendingWakeupFriendCount = p4;
        return;
    }

    public synthetic TodayTaskSummaryEntity(int p2, java.util.List p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TodayTaskSummaryEntity copy$default(com.yunke.common.net.entity.TodayTaskSummaryEntity p0, int p1, java.util.List p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.todayDeadlineTaskCount;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.todayDeadlineTaskList;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.todayPendingTaskCount;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.pendingWakeupFriendCount;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.todayDeadlineTaskCount;
    }

    public final java.util.List component2()
    {
        return this.todayDeadlineTaskList;
    }

    public final int component3()
    {
        return this.todayPendingTaskCount;
    }

    public final int component4()
    {
        return this.pendingWakeupFriendCount;
    }

    public final com.yunke.common.net.entity.TodayTaskSummaryEntity copy(int p2, java.util.List p3, int p4, int p5)
    {
        return new com.yunke.common.net.entity.TodayTaskSummaryEntity(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TodayTaskSummaryEntity)) {
                if (this.todayDeadlineTaskCount == ((com.yunke.common.net.entity.TodayTaskSummaryEntity) p5).todayDeadlineTaskCount) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.todayDeadlineTaskList, ((com.yunke.common.net.entity.TodayTaskSummaryEntity) p5).todayDeadlineTaskList)) {
                        if (this.todayPendingTaskCount == ((com.yunke.common.net.entity.TodayTaskSummaryEntity) p5).todayPendingTaskCount) {
                            if (this.pendingWakeupFriendCount == ((com.yunke.common.net.entity.TodayTaskSummaryEntity) p5).pendingWakeupFriendCount) {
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

    public final int getPendingWakeupFriendCount()
    {
        return this.pendingWakeupFriendCount;
    }

    public final int getTodayDeadlineTaskCount()
    {
        return this.todayDeadlineTaskCount;
    }

    public final java.util.List getTodayDeadlineTaskList()
    {
        return this.todayDeadlineTaskList;
    }

    public final int getTodayPendingTaskCount()
    {
        return this.todayPendingTaskCount;
    }

    public int hashCode()
    {
        int v1_5;
        int v0_6 = (Integer.hashCode(this.todayDeadlineTaskCount) * 31);
        int v1_4 = this.todayDeadlineTaskList;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        return (((((v0_6 + v1_5) * 31) + Integer.hashCode(this.todayPendingTaskCount)) * 31) + Integer.hashCode(this.pendingWakeupFriendCount));
    }

    public final void setPendingWakeupFriendCount(int p1)
    {
        this.pendingWakeupFriendCount = p1;
        return;
    }

    public final void setTodayDeadlineTaskCount(int p1)
    {
        this.todayDeadlineTaskCount = p1;
        return;
    }

    public final void setTodayDeadlineTaskList(java.util.List p1)
    {
        this.todayDeadlineTaskList = p1;
        return;
    }

    public final void setTodayPendingTaskCount(int p1)
    {
        this.todayPendingTaskCount = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayTaskSummaryEntity(todayDeadlineTaskCount=");
        v0_1.append(this.todayDeadlineTaskCount);
        v0_1.append(", todayDeadlineTaskList=");
        v0_1.append(this.todayDeadlineTaskList);
        v0_1.append(", todayPendingTaskCount=");
        v0_1.append(this.todayPendingTaskCount);
        v0_1.append(", pendingWakeupFriendCount=");
        v0_1.append(this.pendingWakeupFriendCount);
        v0_1.append(41);
        return v0_1.toString();
    }
}
