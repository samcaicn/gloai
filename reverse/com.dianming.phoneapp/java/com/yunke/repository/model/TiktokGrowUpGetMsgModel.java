package com.yunke.repository.model;
public final class TiktokGrowUpGetMsgModel {
    private java.util.List comments;
    private java.util.List dms;

    public TiktokGrowUpGetMsgModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TiktokGrowUpGetMsgModel(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "comments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dms");
        this.comments = p2;
        this.dms = p3;
        return;
    }

    public synthetic TiktokGrowUpGetMsgModel(java.util.List p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = new java.util.ArrayList();
        }
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpGetMsgModel copy$default(com.yunke.repository.model.TiktokGrowUpGetMsgModel p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.comments;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.dms;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.comments;
    }

    public final java.util.List component2()
    {
        return this.dms;
    }

    public final com.yunke.repository.model.TiktokGrowUpGetMsgModel copy(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "comments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "dms");
        return new com.yunke.repository.model.TiktokGrowUpGetMsgModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpGetMsgModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.comments, ((com.yunke.repository.model.TiktokGrowUpGetMsgModel) p5).comments)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.dms, ((com.yunke.repository.model.TiktokGrowUpGetMsgModel) p5).dms)) {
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

    public final java.util.List getComments()
    {
        return this.comments;
    }

    public final java.util.List getDms()
    {
        return this.dms;
    }

    public int hashCode()
    {
        return ((this.comments.hashCode() * 31) + this.dms.hashCode());
    }

    public final void setComments(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.comments = p2;
        return;
    }

    public final void setDms(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.dms = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.comments;
        java.util.List v1 = this.dms;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TiktokGrowUpGetMsgModel(comments=");
        v2_1.append(v0_0);
        v2_1.append(", dms=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
