package com.yunke.module_api.bean;
public final class RelationContactPage implements java.io.Serializable {
    private final java.util.List list;

    public RelationContactPage()
    {
        this(0, 1, 0);
        return;
    }

    public RelationContactPage(java.util.List p1)
    {
        this.list = p1;
        return;
    }

    public synthetic RelationContactPage(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.RelationContactPage copy$default(com.yunke.module_api.bean.RelationContactPage p0, java.util.List p1, int p2, Object p3)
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

    public final com.yunke.module_api.bean.RelationContactPage copy(java.util.List p1)
    {
        this = new com.yunke.module_api.bean.RelationContactPage;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.RelationContactPage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.module_api.bean.RelationContactPage) p4).list)) {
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
        int v0_1 = this.list;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.list;
        StringBuilder v0_1 = new StringBuilder("RelationContactPage(list=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
