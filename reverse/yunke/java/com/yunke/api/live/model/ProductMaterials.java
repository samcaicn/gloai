package com.yunke.api.live.model;
public final class ProductMaterials {
    private final String materialId;
    private final String materialName;
    private final String product;

    public ProductMaterials(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "product");
        this.materialId = p2;
        this.materialName = p3;
        this.product = p4;
        return;
    }

    public static synthetic com.yunke.api.live.model.ProductMaterials copy$default(com.yunke.api.live.model.ProductMaterials p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.materialId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.materialName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.product;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.materialId;
    }

    public final String component2()
    {
        return this.materialName;
    }

    public final String component3()
    {
        return this.product;
    }

    public final com.yunke.api.live.model.ProductMaterials copy(String p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "product");
        com.yunke.api.live.model.ProductMaterials v0_2 = new com.yunke.api.live.model.ProductMaterials;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.ProductMaterials)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.api.live.model.ProductMaterials) p5).materialId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialName, ((com.yunke.api.live.model.ProductMaterials) p5).materialName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.product, ((com.yunke.api.live.model.ProductMaterials) p5).product)) {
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

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final String getMaterialName()
    {
        return this.materialName;
    }

    public final String getProduct()
    {
        return this.product;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_4 = (this.materialId.hashCode() * 31);
        int v1_0 = this.materialName;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        return (((v0_4 + v1_1) * 31) + this.product.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.materialId;
        String v1 = this.materialName;
        String v4_3 = this.product;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ProductMaterials(materialId=");
        v2_1.append(v0_0);
        v2_1.append(", materialName=");
        v2_1.append(v1);
        v2_1.append(", product=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
