package com.yunke.common.net.entity.phrasery;
public final class NewPhraserySyncEntity implements x2.b {
    private java.util.List deletedIds;
    private java.util.List list;
    private String nextCursor;
    private String pullTime;

    public NewPhraserySyncEntity()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public NewPhraserySyncEntity(java.util.List p1, String p2, String p3, java.util.List p4)
    {
        this.list = p1;
        this.nextCursor = p2;
        this.pullTime = p3;
        this.deletedIds = p4;
        return;
    }

    public synthetic NewPhraserySyncEntity(java.util.List p2, String p3, String p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity copy$default(com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity p0, java.util.List p1, String p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.nextCursor;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.pullTime;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.deletedIds;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final String component2()
    {
        return this.nextCursor;
    }

    public final String component3()
    {
        return this.pullTime;
    }

    public final java.util.List component4()
    {
        return this.deletedIds;
    }

    public final com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity copy(java.util.List p2, String p3, String p4, java.util.List p5)
    {
        return new com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) p5).list)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nextCursor, ((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) p5).nextCursor)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pullTime, ((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) p5).pullTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.deletedIds, ((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) p5).deletedIds)) {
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

    public final java.util.List getDeletedIds()
    {
        return this.deletedIds;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public final String getNextCursor()
    {
        return this.nextCursor;
    }

    public final String getPullTime()
    {
        return this.pullTime;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.list;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        java.util.List v2_0;
        int v0_7 = (v0_6 * 31);
        java.util.List v2_4 = this.nextCursor;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        java.util.List v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        java.util.List v2_1 = this.pullTime;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        java.util.List v2_3 = this.deletedIds;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public final void setDeletedIds(java.util.List p1)
    {
        this.deletedIds = p1;
        return;
    }

    public final void setList(java.util.List p1)
    {
        this.list = p1;
        return;
    }

    public final void setNextCursor(String p1)
    {
        this.nextCursor = p1;
        return;
    }

    public final void setPullTime(String p1)
    {
        this.pullTime = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("NewPhraserySyncEntity(list=");
        v0_1.append(this.list);
        v0_1.append(", nextCursor=");
        v0_1.append(this.nextCursor);
        v0_1.append(", pullTime=");
        v0_1.append(this.pullTime);
        v0_1.append(", deletedIds=");
        v0_1.append(this.deletedIds);
        v0_1.append(41);
        return v0_1.toString();
    }
}
