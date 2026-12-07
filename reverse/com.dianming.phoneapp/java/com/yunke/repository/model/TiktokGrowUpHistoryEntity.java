package com.yunke.repository.model;
public final class TiktokGrowUpHistoryEntity {
    private long endTime;
    private int lookNumber;
    private java.util.List lookTypeName;
    private long startTime;
    private String taskContent;

    public TiktokGrowUpHistoryEntity()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public TiktokGrowUpHistoryEntity(java.util.List p2, int p3, long p4, long p6, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "lookTypeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskContent");
        this.lookTypeName = p2;
        this.lookNumber = p3;
        this.startTime = p4;
        this.endTime = p6;
        this.taskContent = p8;
        return;
    }

    public synthetic TiktokGrowUpHistoryEntity(java.util.List p3, int p4, long p5, long p7, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = new java.util.ArrayList();
        }
        if ((p10 & 2) != 0) {
            p4 = 0;
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p7 = 0;
        }
        if ((p10 & 16) != 0) {
            p9 = "";
        }
        this(p3, p4, p5, p7, p9);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpHistoryEntity copy$default(com.yunke.repository.model.TiktokGrowUpHistoryEntity p0, java.util.List p1, int p2, long p3, long p5, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.lookTypeName;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.lookNumber;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.startTime;
        }
        if ((p8 & 8) != 0) {
            p5 = p0.endTime;
        }
        if ((p8 & 16) != 0) {
            p7 = p0.taskContent;
        }
        return p0.copy(p1, p2, p3, p5, p7);
    }

    public final java.util.List component1()
    {
        return this.lookTypeName;
    }

    public final int component2()
    {
        return this.lookNumber;
    }

    public final long component3()
    {
        return this.startTime;
    }

    public final long component4()
    {
        return this.endTime;
    }

    public final String component5()
    {
        return this.taskContent;
    }

    public final com.yunke.repository.model.TiktokGrowUpHistoryEntity copy(java.util.List p10, int p11, long p12, long p14, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "lookTypeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "taskContent");
        return new com.yunke.repository.model.TiktokGrowUpHistoryEntity(p10, p11, p12, p14, p16);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.model.TiktokGrowUpHistoryEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.lookTypeName, ((com.yunke.repository.model.TiktokGrowUpHistoryEntity) p8).lookTypeName)) {
                    if (this.lookNumber == ((com.yunke.repository.model.TiktokGrowUpHistoryEntity) p8).lookNumber) {
                        if (this.startTime == ((com.yunke.repository.model.TiktokGrowUpHistoryEntity) p8).startTime) {
                            if (this.endTime == ((com.yunke.repository.model.TiktokGrowUpHistoryEntity) p8).endTime) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskContent, ((com.yunke.repository.model.TiktokGrowUpHistoryEntity) p8).taskContent)) {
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

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final int getLookNumber()
    {
        return this.lookNumber;
    }

    public final java.util.List getLookTypeName()
    {
        return this.lookTypeName;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public final String getTaskContent()
    {
        return this.taskContent;
    }

    public int hashCode()
    {
        return ((((((((this.lookTypeName.hashCode() * 31) + Integer.hashCode(this.lookNumber)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + this.taskContent.hashCode());
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setLookNumber(int p1)
    {
        this.lookNumber = p1;
        return;
    }

    public final void setLookTypeName(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.lookTypeName = p2;
        return;
    }

    public final void setStartTime(long p1)
    {
        this.startTime = p1;
        return;
    }

    public final void setTaskContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskContent = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.lookTypeName;
        int v1 = this.lookNumber;
        long v2 = this.startTime;
        long v4 = this.endTime;
        String v6 = this.taskContent;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("TiktokGrowUpHistoryEntity(lookTypeName=");
        v7_1.append(v0_0);
        v7_1.append(", lookNumber=");
        v7_1.append(v1);
        v7_1.append(", startTime=");
        v7_1.append(v2);
        v7_1.append(", endTime=");
        v7_1.append(v4);
        v7_1.append(", taskContent=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
