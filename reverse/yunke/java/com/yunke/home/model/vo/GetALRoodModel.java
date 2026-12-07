package com.yunke.home.model.vo;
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

    public static synthetic com.yunke.home.model.vo.GetALRoodModel copy$default(com.yunke.home.model.vo.GetALRoodModel p0, java.util.List p1, int p2, Object p3)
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

    public final com.yunke.home.model.vo.GetALRoodModel copy(java.util.List p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "list");
        com.yunke.home.model.vo.GetALRoodModel v0_1 = new com.yunke.home.model.vo.GetALRoodModel;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.vo.GetALRoodModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.home.model.vo.GetALRoodModel) p4).list)) {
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
        String v2_1 = this.list;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("GetALRoodModel(list=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
