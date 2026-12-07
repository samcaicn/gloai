package com.yunke.repository.model;
public final class TiktokGrowUpGetIdModel {
    private String id;

    public TiktokGrowUpGetIdModel()
    {
        this(0, 1, 0);
        return;
    }

    public TiktokGrowUpGetIdModel(String p1)
    {
        this.id = p1;
        return;
    }

    public synthetic TiktokGrowUpGetIdModel(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpGetIdModel copy$default(com.yunke.repository.model.TiktokGrowUpGetIdModel p0, String p1, int p2, Object p3)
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

    public final com.yunke.repository.model.TiktokGrowUpGetIdModel copy(String p2)
    {
        return new com.yunke.repository.model.TiktokGrowUpGetIdModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.model.TiktokGrowUpGetIdModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.TiktokGrowUpGetIdModel) p4).id)) {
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
        int v0_0 = this.id;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("TiktokGrowUpGetIdModel(id=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
