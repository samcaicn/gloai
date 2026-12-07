package com.yunke.repository.model;
public final class GetEnterpriseAiListBaseModel {
    private java.util.List items;

    public GetEnterpriseAiListBaseModel()
    {
        this(0, 1, 0);
        return;
    }

    public GetEnterpriseAiListBaseModel(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        this.items = p2;
        return;
    }

    public synthetic GetEnterpriseAiListBaseModel(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = new java.util.ArrayList();
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.GetEnterpriseAiListBaseModel copy$default(com.yunke.repository.model.GetEnterpriseAiListBaseModel p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.items;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.items;
    }

    public final com.yunke.repository.model.GetEnterpriseAiListBaseModel copy(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        return new com.yunke.repository.model.GetEnterpriseAiListBaseModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.GetEnterpriseAiListBaseModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.items, ((com.yunke.repository.model.GetEnterpriseAiListBaseModel) p4).items)) {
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

    public final java.util.List getItems()
    {
        return this.items;
    }

    public int hashCode()
    {
        return this.items.hashCode();
    }

    public final void setItems(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.items = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.items;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("GetEnterpriseAiListBaseModel(items=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
