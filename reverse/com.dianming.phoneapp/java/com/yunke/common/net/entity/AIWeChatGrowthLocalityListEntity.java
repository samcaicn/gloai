package com.yunke.common.net.entity;
public final class AIWeChatGrowthLocalityListEntity {
    private long endTime;
    private String id;
    private java.util.List itemList;
    private long startTime;

    public AIWeChatGrowthLocalityListEntity()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public AIWeChatGrowthLocalityListEntity(String p2, long p3, long p5, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "itemList");
        this.id = p2;
        this.startTime = p3;
        this.endTime = p5;
        this.itemList = p7;
        return;
    }

    public synthetic AIWeChatGrowthLocalityListEntity(String p3, long p4, long p6, java.util.List p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p3 = "";
        }
        if ((p9 & 2) != 0) {
            p4 = 0;
        }
        if ((p9 & 4) != 0) {
            p6 = 0;
        }
        if ((p9 & 8) != 0) {
            p8 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p3, p4, p6, p8);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity copy$default(com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity p0, String p1, long p2, long p4, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.startTime;
        }
        if ((p7 & 4) != 0) {
            p4 = p0.endTime;
        }
        if ((p7 & 8) != 0) {
            p6 = p0.itemList;
        }
        return p0.copy(p1, p2, p4, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final long component2()
    {
        return this.startTime;
    }

    public final long component3()
    {
        return this.endTime;
    }

    public final java.util.List component4()
    {
        return this.itemList;
    }

    public final com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity copy(String p9, long p10, long p12, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "itemList");
        return new com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity(p9, p10, p12, p14);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity) p8).id)) {
                    if (this.startTime == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity) p8).startTime) {
                        if (this.endTime == ((com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity) p8).endTime) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.itemList, ((com.yunke.common.net.entity.AIWeChatGrowthLocalityListEntity) p8).itemList)) {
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

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getItemList()
    {
        return this.itemList;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public int hashCode()
    {
        return ((((((this.id.hashCode() * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + this.itemList.hashCode());
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setItemList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.itemList = p2;
        return;
    }

    public final void setStartTime(long p1)
    {
        this.startTime = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AIWeChatGrowthLocalityListEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", startTime=");
        v0_1.append(this.startTime);
        v0_1.append(", endTime=");
        v0_1.append(this.endTime);
        v0_1.append(", itemList=");
        v0_1.append(this.itemList);
        v0_1.append(41);
        return v0_1.toString();
    }
}
