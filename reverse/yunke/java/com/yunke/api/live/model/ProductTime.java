package com.yunke.api.live.model;
public final class ProductTime {
    private final String end;
    private final String product;
    private final String start;

    public ProductTime(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "end");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "product");
        this.start = p2;
        this.end = p3;
        this.product = p4;
        return;
    }

    public static synthetic com.yunke.api.live.model.ProductTime copy$default(com.yunke.api.live.model.ProductTime p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.start;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.end;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.product;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.start;
    }

    public final String component2()
    {
        return this.end;
    }

    public final String component3()
    {
        return this.product;
    }

    public final com.yunke.api.live.model.ProductTime copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "end");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "product");
        com.yunke.api.live.model.ProductTime v0_3 = new com.yunke.api.live.model.ProductTime;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.ProductTime)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.start, ((com.yunke.api.live.model.ProductTime) p5).start)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.end, ((com.yunke.api.live.model.ProductTime) p5).end)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.product, ((com.yunke.api.live.model.ProductTime) p5).product)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getEnd()
    {
        return this.end;
    }

    public final int getEndTime()
    {
        try {
            int v7_1 = kotlin.text.StringsKt__StringsKt.z0(this.end, new String[] {":"}), 0, 0, 6, 0);
        } catch (Exception) {
            return 0;
        }
        if (v7_1.size() != 3) {
            return 0;
        } else {
            return (((Integer.parseInt(((String) v7_1.get(0))) * 3600) + (Integer.parseInt(((String) v7_1.get(1))) * 60)) + Integer.parseInt(((String) v7_1.get(2))));
        }
    }

    public final String getProduct()
    {
        return this.product;
    }

    public final String getStart()
    {
        return this.start;
    }

    public final int getStartTime()
    {
        try {
            int v7_1 = kotlin.text.StringsKt__StringsKt.z0(this.start, new String[] {":"}), 0, 0, 6, 0);
        } catch (Exception) {
            return 0;
        }
        if (v7_1.size() != 3) {
            return 0;
        } else {
            return (((Integer.parseInt(((String) v7_1.get(0))) * 3600) + (Integer.parseInt(((String) v7_1.get(1))) * 60)) + Integer.parseInt(((String) v7_1.get(2))));
        }
    }

    public int hashCode()
    {
        return ((((this.start.hashCode() * 31) + this.end.hashCode()) * 31) + this.product.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.start;
        String v1 = this.end;
        String v4_3 = this.product;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ProductTime(start=");
        v2_1.append(v0_0);
        v2_1.append(", end=");
        v2_1.append(v1);
        v2_1.append(", product=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
