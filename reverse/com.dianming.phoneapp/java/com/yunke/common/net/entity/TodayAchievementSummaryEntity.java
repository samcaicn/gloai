package com.yunke.common.net.entity;
public final class TodayAchievementSummaryEntity implements x2.b {
    private int customerCommunicateCount;
    private int newFriendCount;
    private int todayCompletedTaskCount;

    public TodayAchievementSummaryEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TodayAchievementSummaryEntity(int p1, int p2, int p3)
    {
        this.todayCompletedTaskCount = p1;
        this.customerCommunicateCount = p2;
        this.newFriendCount = p3;
        return;
    }

    public synthetic TodayAchievementSummaryEntity(int p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TodayAchievementSummaryEntity copy$default(com.yunke.common.net.entity.TodayAchievementSummaryEntity p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.todayCompletedTaskCount;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.customerCommunicateCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.newFriendCount;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.todayCompletedTaskCount;
    }

    public final int component2()
    {
        return this.customerCommunicateCount;
    }

    public final int component3()
    {
        return this.newFriendCount;
    }

    public final com.yunke.common.net.entity.TodayAchievementSummaryEntity copy(int p2, int p3, int p4)
    {
        return new com.yunke.common.net.entity.TodayAchievementSummaryEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TodayAchievementSummaryEntity)) {
                if (this.todayCompletedTaskCount == ((com.yunke.common.net.entity.TodayAchievementSummaryEntity) p5).todayCompletedTaskCount) {
                    if (this.customerCommunicateCount == ((com.yunke.common.net.entity.TodayAchievementSummaryEntity) p5).customerCommunicateCount) {
                        if (this.newFriendCount == ((com.yunke.common.net.entity.TodayAchievementSummaryEntity) p5).newFriendCount) {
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
            return 1;
        }
    }

    public final int getCustomerCommunicateCount()
    {
        return this.customerCommunicateCount;
    }

    public final int getNewFriendCount()
    {
        return this.newFriendCount;
    }

    public final int getTodayCompletedTaskCount()
    {
        return this.todayCompletedTaskCount;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.todayCompletedTaskCount) * 31) + Integer.hashCode(this.customerCommunicateCount)) * 31) + Integer.hashCode(this.newFriendCount));
    }

    public final void setCustomerCommunicateCount(int p1)
    {
        this.customerCommunicateCount = p1;
        return;
    }

    public final void setNewFriendCount(int p1)
    {
        this.newFriendCount = p1;
        return;
    }

    public final void setTodayCompletedTaskCount(int p1)
    {
        this.todayCompletedTaskCount = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TodayAchievementSummaryEntity(todayCompletedTaskCount=");
        v0_1.append(this.todayCompletedTaskCount);
        v0_1.append(", customerCommunicateCount=");
        v0_1.append(this.customerCommunicateCount);
        v0_1.append(", newFriendCount=");
        v0_1.append(this.newFriendCount);
        v0_1.append(41);
        return v0_1.toString();
    }
}
