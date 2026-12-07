package com.yunke.common.net.entity;
public final class AIWeChatGrowthLocalityTimeEntity {
    private int allNumber;
    private String today;
    private int todayNumber;

    public AIWeChatGrowthLocalityTimeEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public AIWeChatGrowthLocalityTimeEntity(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "today");
        this.today = p2;
        this.allNumber = p3;
        this.todayNumber = p4;
        return;
    }

    public synthetic AIWeChatGrowthLocalityTimeEntity(String p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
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

    public static synthetic com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity copy$default(com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.today;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.allNumber;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.todayNumber;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.today;
    }

    public final int component2()
    {
        return this.allNumber;
    }

    public final int component3()
    {
        return this.todayNumber;
    }

    public final com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity copy(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "today");
        return new com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.today, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity) p5).today)) {
                    if (this.allNumber == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity) p5).allNumber) {
                        if (this.todayNumber == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity) p5).todayNumber) {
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

    public final int getAllNumber()
    {
        return this.allNumber;
    }

    public final String getToday()
    {
        return this.today;
    }

    public final int getTodayNumber()
    {
        return this.todayNumber;
    }

    public int hashCode()
    {
        return ((((this.today.hashCode() * 31) + Integer.hashCode(this.allNumber)) * 31) + Integer.hashCode(this.todayNumber));
    }

    public final void setAllNumber(int p1)
    {
        this.allNumber = p1;
        return;
    }

    public final void setToday(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.today = p2;
        return;
    }

    public final void setTodayNumber(int p1)
    {
        this.todayNumber = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AIWeChatGrowthLocalityTimeEntity(today=");
        v0_1.append(this.today);
        v0_1.append(", allNumber=");
        v0_1.append(this.allNumber);
        v0_1.append(", todayNumber=");
        v0_1.append(this.todayNumber);
        v0_1.append(41);
        return v0_1.toString();
    }
}
