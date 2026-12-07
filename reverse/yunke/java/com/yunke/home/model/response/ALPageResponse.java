package com.yunke.home.model.response;
public final class ALPageResponse {
    private final java.util.List list;
    private final int total;

    public ALPageResponse(java.util.List p1, int p2)
    {
        this.list = p1;
        this.total = p2;
        return;
    }

    public synthetic ALPageResponse(java.util.List p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.response.ALPageResponse copy$default(com.yunke.home.model.response.ALPageResponse p0, java.util.List p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.total;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final int component2()
    {
        return this.total;
    }

    public final com.yunke.home.model.response.ALPageResponse copy(java.util.List p1, int p2)
    {
        this = new com.yunke.home.model.response.ALPageResponse;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.ALPageResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.home.model.response.ALPageResponse) p5).list)) {
                    if (this.total == ((com.yunke.home.model.response.ALPageResponse) p5).total) {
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

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.list;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + Integer.hashCode(this.total));
    }

    public String toString()
    {
        String v0_0 = this.list;
        String v3_1 = this.total;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ALPageResponse(list=");
        v1_1.append(v0_0);
        v1_1.append(", total=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
