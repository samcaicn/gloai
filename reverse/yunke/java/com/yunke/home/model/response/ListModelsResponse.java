package com.yunke.home.model.response;
public final class ListModelsResponse {
    private final java.util.List items;
    private final int total;

    public ListModelsResponse(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "items");
        this.items = p2;
        this.total = p3;
        return;
    }

    public static synthetic com.yunke.home.model.response.ListModelsResponse copy$default(com.yunke.home.model.response.ListModelsResponse p0, java.util.List p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.items;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.total;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.items;
    }

    public final int component2()
    {
        return this.total;
    }

    public final com.yunke.home.model.response.ListModelsResponse copy(java.util.List p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "items");
        com.yunke.home.model.response.ListModelsResponse v0_1 = new com.yunke.home.model.response.ListModelsResponse;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.ListModelsResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.items, ((com.yunke.home.model.response.ListModelsResponse) p5).items)) {
                    if (this.total == ((com.yunke.home.model.response.ListModelsResponse) p5).total) {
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

    public final java.util.List getItems()
    {
        return this.items;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public int hashCode()
    {
        return ((this.items.hashCode() * 31) + Integer.hashCode(this.total));
    }

    public String toString()
    {
        String v0_0 = this.items;
        String v3_1 = this.total;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ListModelsResponse(items=");
        v1_1.append(v0_0);
        v1_1.append(", total=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
