package com.yunke.api.rpa.model;
public final class ShopCarByMaterial implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String materialId;
    private final java.util.List productIndexList;

    static ShopCarByMaterial()
    {
        com.yunke.api.rpa.model.ShopCarByMaterial.CREATOR = new com.yunke.api.rpa.model.ShopCarByMaterial$Creator();
        return;
    }

    public ShopCarByMaterial(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "productIndexList");
        this.materialId = p2;
        this.productIndexList = p3;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.ShopCarByMaterial copy$default(com.yunke.api.rpa.model.ShopCarByMaterial p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.materialId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.productIndexList;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.materialId;
    }

    public final java.util.List component2()
    {
        return this.productIndexList;
    }

    public final com.yunke.api.rpa.model.ShopCarByMaterial copy(String p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "productIndexList");
        com.yunke.api.rpa.model.ShopCarByMaterial v0_2 = new com.yunke.api.rpa.model.ShopCarByMaterial;
        v0_2(p1, p2);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.ShopCarByMaterial)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.api.rpa.model.ShopCarByMaterial) p5).materialId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.productIndexList, ((com.yunke.api.rpa.model.ShopCarByMaterial) p5).productIndexList)) {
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

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final java.util.List getProductIndexList()
    {
        return this.productIndexList;
    }

    public int hashCode()
    {
        return ((this.materialId.hashCode() * 31) + this.productIndexList.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.materialId;
        String v3_1 = this.productIndexList;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ShopCarByMaterial(materialId=");
        v1_1.append(v0_0);
        v1_1.append(", productIndexList=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.materialId);
        java.util.Iterator v0_1 = this.productIndexList;
        p1.writeInt(v0_1.size());
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            p1.writeInt(((Number) v0_2.next()).intValue());
        }
        return;
    }
}
