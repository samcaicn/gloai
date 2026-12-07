package com.yunke.api.live.model;
public final class ProductKeyword {
    private final String keyword;
    private final String product;

    public ProductKeyword(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "product");
        this.keyword = p2;
        this.product = p3;
        return;
    }

    public static synthetic com.yunke.api.live.model.ProductKeyword copy$default(com.yunke.api.live.model.ProductKeyword p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.keyword;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.product;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.keyword;
    }

    public final String component2()
    {
        return this.product;
    }

    public final com.yunke.api.live.model.ProductKeyword copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "product");
        com.yunke.api.live.model.ProductKeyword v0_2 = new com.yunke.api.live.model.ProductKeyword;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.ProductKeyword)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.api.live.model.ProductKeyword) p5).keyword)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.product, ((com.yunke.api.live.model.ProductKeyword) p5).product)) {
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

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getProduct()
    {
        return this.product;
    }

    public int hashCode()
    {
        return ((this.keyword.hashCode() * 31) + this.product.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.keyword;
        String v3_1 = this.product;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ProductKeyword(keyword=");
        v1_1.append(v0_0);
        v1_1.append(", product=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
