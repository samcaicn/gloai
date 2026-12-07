package com.yunke.repository.db.table;
public final class AutoReplySchemeModel {
    private long count;
    private long endTime;
    private String groupName;
    private int id;
    private boolean messageSwitch;
    private long startTime;

    public AutoReplySchemeModel(int p2, String p3, boolean p4, long p5, long p7, long p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupName");
        this.id = p2;
        this.groupName = p3;
        this.messageSwitch = p4;
        this.startTime = p5;
        this.endTime = p7;
        this.count = p9;
        return;
    }

    public static synthetic com.yunke.repository.db.table.AutoReplySchemeModel copy$default(com.yunke.repository.db.table.AutoReplySchemeModel p0, int p1, String p2, boolean p3, long p4, long p6, long p8, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.groupName;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.messageSwitch;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.startTime;
        }
        if ((p10 & 16) != 0) {
            p6 = p0.endTime;
        }
        if ((p10 & 32) != 0) {
            p8 = p0.count;
        }
        return p0.copy(p1, p2, p3, p4, p6, p8);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.groupName;
    }

    public final boolean component3()
    {
        return this.messageSwitch;
    }

    public final long component4()
    {
        return this.startTime;
    }

    public final long component5()
    {
        return this.endTime;
    }

    public final long component6()
    {
        return this.count;
    }

    public final com.yunke.repository.db.table.AutoReplySchemeModel copy(int p12, String p13, boolean p14, long p15, long p17, long p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "groupName");
        return new com.yunke.repository.db.table.AutoReplySchemeModel(p12, p13, p14, p15, p17, p19);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.AutoReplySchemeModel)) {
                if (this.id == ((com.yunke.repository.db.table.AutoReplySchemeModel) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.repository.db.table.AutoReplySchemeModel) p8).groupName)) {
                        if (this.messageSwitch == ((com.yunke.repository.db.table.AutoReplySchemeModel) p8).messageSwitch) {
                            if (this.startTime == ((com.yunke.repository.db.table.AutoReplySchemeModel) p8).startTime) {
                                if (this.endTime == ((com.yunke.repository.db.table.AutoReplySchemeModel) p8).endTime) {
                                    if (this.count == ((com.yunke.repository.db.table.AutoReplySchemeModel) p8).count) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long getCount()
    {
        return this.count;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final boolean getMessageSwitch()
    {
        return this.messageSwitch;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public int hashCode()
    {
        int v0_10 = ((Integer.hashCode(this.id) * 31) + this.groupName.hashCode());
        int v1_0 = this.messageSwitch;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return ((((((((v0_10 * 31) + v1_0) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.count));
    }

    public final void setCount(long p1)
    {
        this.count = p1;
        return;
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setGroupName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupName = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setMessageSwitch(boolean p1)
    {
        this.messageSwitch = p1;
        return;
    }

    public final void setStartTime(long p1)
    {
        this.startTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.groupName;
        boolean v2 = this.messageSwitch;
        long v3 = this.startTime;
        long v5 = this.endTime;
        long v7 = this.count;
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("AutoReplySchemeModel(id=");
        v9_1.append(v0_0);
        v9_1.append(", groupName=");
        v9_1.append(v1);
        v9_1.append(", messageSwitch=");
        v9_1.append(v2);
        v9_1.append(", startTime=");
        v9_1.append(v3);
        v9_1.append(", endTime=");
        v9_1.append(v5);
        v9_1.append(", count=");
        v9_1.append(v7);
        v9_1.append(")");
        return v9_1.toString();
    }
}
