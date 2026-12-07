package com.yunke.common.net.entity;
public final class GetBackId implements x2.b {
    private final String id;

    public GetBackId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        return;
    }

    public static synthetic com.yunke.common.net.entity.GetBackId copy$default(com.yunke.common.net.entity.GetBackId p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.id;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final com.yunke.common.net.entity.GetBackId copy(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.common.net.entity.GetBackId(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.common.net.entity.GetBackId)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.net.entity.GetBackId) p4).id)) {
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

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return this.id.hashCode();
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GetBackId(id=");
        v0_1.append(this.id);
        v0_1.append(41);
        return v0_1.toString();
    }
}
