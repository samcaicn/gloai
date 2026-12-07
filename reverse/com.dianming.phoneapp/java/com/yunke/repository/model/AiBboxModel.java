package com.yunke.repository.model;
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
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.AiBboxModel copy$default(com.yunke.repository.model.AiBboxModel p0, java.util.List p1, int p2, Object p3)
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

    public final com.yunke.repository.model.AiBboxModel copy(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "bbox_2d");
        return new com.yunke.repository.model.AiBboxModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.AiBboxModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.bbox_2d, ((com.yunke.repository.model.AiBboxModel) p4).bbox_2d)) {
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
        String v0_0 = this.bbox_2d;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("AiBboxModel(bbox_2d=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
