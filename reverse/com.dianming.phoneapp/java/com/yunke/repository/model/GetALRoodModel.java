package com.yunke.repository.model;
public final class GetALRoodModel {
    private final java.util.List list;

    public GetALRoodModel()
    {
        this(0, 1, 0);
        return;
    }

    public GetALRoodModel(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.list = p2;
        return;
    }

    public synthetic GetALRoodModel(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = new java.util.ArrayList();
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.GetALRoodModel copy$default(com.yunke.repository.model.GetALRoodModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.list;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final com.yunke.repository.model.GetALRoodModel copy(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        return new com.yunke.repository.model.GetALRoodModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.GetALRoodModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.repository.model.GetALRoodModel) p4).list)) {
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

    public final java.util.List getList()
    {
        return this.list;
    }

    public int hashCode()
    {
        return this.list.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.list;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GetALRoodModel(list=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
