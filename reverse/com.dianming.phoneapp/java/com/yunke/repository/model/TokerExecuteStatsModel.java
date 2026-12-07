package com.yunke.repository.model;
public final class TokerExecuteStatsModel {
    private final int executeCount;
    private final int todayExecuteCount;

    public TokerExecuteStatsModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TokerExecuteStatsModel(int p1, int p2)
    {
        this.executeCount = p1;
        this.todayExecuteCount = p2;
        return;
    }

    public synthetic TokerExecuteStatsModel(int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerExecuteStatsModel copy$default(com.yunke.repository.model.TokerExecuteStatsModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.executeCount;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.todayExecuteCount;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.executeCount;
    }

    public final int component2()
    {
        return this.todayExecuteCount;
    }

    public final com.yunke.repository.model.TokerExecuteStatsModel copy(int p2, int p3)
    {
        return new com.yunke.repository.model.TokerExecuteStatsModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerExecuteStatsModel)) {
                if (this.executeCount == ((com.yunke.repository.model.TokerExecuteStatsModel) p5).executeCount) {
                    if (this.todayExecuteCount == ((com.yunke.repository.model.TokerExecuteStatsModel) p5).todayExecuteCount) {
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

    public final int getExecuteCount()
    {
        return this.executeCount;
    }

    public final int getTodayExecuteCount()
    {
        return this.todayExecuteCount;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.executeCount) * 31) + Integer.hashCode(this.todayExecuteCount));
    }

    public String toString()
    {
        String v0_0 = this.executeCount;
        int v1 = this.todayExecuteCount;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TokerExecuteStatsModel(executeCount=");
        v2_1.append(v0_0);
        v2_1.append(", todayExecuteCount=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
