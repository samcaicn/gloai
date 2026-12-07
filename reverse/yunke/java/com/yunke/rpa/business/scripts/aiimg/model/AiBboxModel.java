package com.yunke.rpa.business.scripts.aiimg.model;
public final class AiBboxModel {
    private final java.util.List bbox_2d;

    public AiBboxModel()
    {
        this(0, 1, 0);
        return;
    }

    public AiBboxModel(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "bbox_2d");
        this.bbox_2d = p2;
        return;
    }

    public synthetic AiBboxModel(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = kotlin.collections.o.j();
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel copy$default(com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.bbox_2d;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.bbox_2d;
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel copy(java.util.List p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "bbox_2d");
        com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel v0_1 = new com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.bbox_2d, ((com.yunke.rpa.business.scripts.aiimg.model.AiBboxModel) p4).bbox_2d)) {
                    return 1;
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

    public final java.util.List getBbox_2d()
    {
        return this.bbox_2d;
    }

    public int hashCode()
    {
        return this.bbox_2d.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.bbox_2d;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("AiBboxModel(bbox_2d=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
