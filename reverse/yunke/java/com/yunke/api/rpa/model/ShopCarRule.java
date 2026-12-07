package com.yunke.api.rpa.model;
public final class ShopCarRule implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.api.rpa.model.ShopCarRule$Companion Companion = None;
    public static final int TYPE_GROUP = 1;
    public static final int TYPE_NONE = 255;
    public static final int TYPE_PRODUCT = 0;
    public static final int TYPE_WINDMILL = 2;
    private java.util.List byKeywords;
    private com.yunke.api.rpa.model.MaterialType byMaterialType;
    private java.util.List byMaterials;
    private java.util.List byTime;
    private java.util.List digitalGoodsBindings;
    private int type;

    static ShopCarRule()
    {
        com.yunke.api.rpa.model.ShopCarRule.Companion = new com.yunke.api.rpa.model.ShopCarRule$Companion(0);
        com.yunke.api.rpa.model.ShopCarRule.CREATOR = new com.yunke.api.rpa.model.ShopCarRule$Creator();
        return;
    }

    public ShopCarRule()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ShopCarRule(java.util.List p2, com.yunke.api.rpa.model.MaterialType p3, java.util.List p4, java.util.List p5, int p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "byMaterialType");
        this.byMaterials = p2;
        this.byMaterialType = p3;
        this.byKeywords = p4;
        this.byTime = p5;
        this.type = p6;
        this.digitalGoodsBindings = p7;
        return;
    }

    public synthetic ShopCarRule(java.util.List p2, com.yunke.api.rpa.model.MaterialType p3, java.util.List p4, java.util.List p5, int p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = com.yunke.api.rpa.model.MaterialType.BACK;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.api.rpa.model.ShopCarRule copy$default(com.yunke.api.rpa.model.ShopCarRule p0, java.util.List p1, com.yunke.api.rpa.model.MaterialType p2, java.util.List p3, java.util.List p4, int p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.byMaterials;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.byMaterialType;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.byKeywords;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.byTime;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.type;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.digitalGoodsBindings;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final java.util.List component1()
    {
        return this.byMaterials;
    }

    public final com.yunke.api.rpa.model.MaterialType component2()
    {
        return this.byMaterialType;
    }

    public final java.util.List component3()
    {
        return this.byKeywords;
    }

    public final java.util.List component4()
    {
        return this.byTime;
    }

    public final int component5()
    {
        return this.type;
    }

    public final java.util.List component6()
    {
        return this.digitalGoodsBindings;
    }

    public final com.yunke.api.rpa.model.ShopCarRule copy(java.util.List p8, com.yunke.api.rpa.model.MaterialType p9, java.util.List p10, java.util.List p11, int p12, java.util.List p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "byMaterialType");
        return new com.yunke.api.rpa.model.ShopCarRule(p8, p9, p10, p11, p12, p13);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.ShopCarRule)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.byMaterials, ((com.yunke.api.rpa.model.ShopCarRule) p5).byMaterials)) {
                    if (this.byMaterialType == ((com.yunke.api.rpa.model.ShopCarRule) p5).byMaterialType) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.byKeywords, ((com.yunke.api.rpa.model.ShopCarRule) p5).byKeywords)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.byTime, ((com.yunke.api.rpa.model.ShopCarRule) p5).byTime)) {
                                if (this.type == ((com.yunke.api.rpa.model.ShopCarRule) p5).type) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.digitalGoodsBindings, ((com.yunke.api.rpa.model.ShopCarRule) p5).digitalGoodsBindings)) {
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

    public final Integer findProductIndexByGoodsId(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "goodsId");
        Integer v3_1 = this.digitalGoodsBindings;
        if (v3_1 != null) {
            Integer v3_4 = v3_1.iterator();
            while (v3_4.hasNext()) {
                int v1_0 = v3_4.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.rpa.model.DigitalGoodsBinding) v1_0).getGoodsId(), p4)) {
                }
                int v1_1 = ((com.yunke.api.rpa.model.DigitalGoodsBinding) v1_0);
                if (v1_1 != 0) {
                    Integer v3_2 = v1_1.getProductIndex();
                    if (v3_2 != null) {
                        Integer v3_3 = kotlin.text.s.l(v3_2);
                        if (v3_3 != null) {
                            int v4_1 = v3_3.intValue();
                            if ((1 <= v4_1) && (v4_1 < 201)) {
                                return v3_3;
                            }
                        }
                    }
                }
            }
            v1_0 = 0;
        }
        return 0;
    }

    public final java.util.List getByKeywords()
    {
        return this.byKeywords;
    }

    public final com.yunke.api.rpa.model.MaterialType getByMaterialType()
    {
        return this.byMaterialType;
    }

    public final java.util.List getByMaterials()
    {
        return this.byMaterials;
    }

    public final java.util.List getByTime()
    {
        return this.byTime;
    }

    public final java.util.List getDigitalGoodsBindings()
    {
        return this.digitalGoodsBindings;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.byMaterials;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_1;
        int v0_2 = (((v0_10 * 31) + this.byMaterialType.hashCode()) * 31);
        int v2_0 = this.byKeywords;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_4 = ((v0_2 + v2_1) * 31);
        int v2_2 = this.byTime;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v0_8 = ((((v0_4 + v2_3) * 31) + Integer.hashCode(this.type)) * 31);
        java.util.List v3_1 = this.digitalGoodsBindings;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public final void setByKeywords(java.util.List p1)
    {
        this.byKeywords = p1;
        return;
    }

    public final void setByMaterialType(com.yunke.api.rpa.model.MaterialType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.byMaterialType = p2;
        return;
    }

    public final void setByMaterials(java.util.List p1)
    {
        this.byMaterials = p1;
        return;
    }

    public final void setByTime(java.util.List p1)
    {
        this.byTime = p1;
        return;
    }

    public final void setDigitalGoodsBindings(java.util.List p1)
    {
        this.digitalGoodsBindings = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.byMaterials;
        com.yunke.api.rpa.model.MaterialType v1 = this.byMaterialType;
        java.util.List v2 = this.byKeywords;
        java.util.List v3 = this.byTime;
        int v4 = this.type;
        String v7_3 = this.digitalGoodsBindings;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("ShopCarRule(byMaterials=");
        v5_1.append(v0_0);
        v5_1.append(", byMaterialType=");
        v5_1.append(v1);
        v5_1.append(", byKeywords=");
        v5_1.append(v2);
        v5_1.append(", byTime=");
        v5_1.append(v3);
        v5_1.append(", type=");
        v5_1.append(v4);
        v5_1.append(", digitalGoodsBindings=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        com.yunke.api.rpa.model.DigitalGoodsBinding v0_2 = this.byMaterials;
        if (v0_2 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_2.size());
            com.yunke.api.rpa.model.DigitalGoodsBinding v0_1 = v0_2.iterator();
            while (v0_1.hasNext()) {
                ((com.yunke.api.rpa.model.ShopCarByMaterial) v0_1.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.byMaterialType.name());
        com.yunke.api.rpa.model.DigitalGoodsBinding v0_5 = this.byKeywords;
        if (v0_5 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_5.size());
            com.yunke.api.rpa.model.DigitalGoodsBinding v0_6 = v0_5.iterator();
            while (v0_6.hasNext()) {
                ((com.yunke.api.rpa.model.ShopCarByKeyword) v0_6.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        com.yunke.api.rpa.model.DigitalGoodsBinding v0_7 = this.byTime;
        if (v0_7 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_7.size());
            com.yunke.api.rpa.model.DigitalGoodsBinding v0_8 = v0_7.iterator();
            while (v0_8.hasNext()) {
                ((com.yunke.api.rpa.model.ShopCarByTime) v0_8.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeInt(this.type);
        java.util.Iterator v4_1 = this.digitalGoodsBindings;
        if (v4_1 != null) {
            p5.writeInt(1);
            p5.writeInt(v4_1.size());
            java.util.Iterator v4_2 = v4_1.iterator();
            while (v4_2.hasNext()) {
                ((com.yunke.api.rpa.model.DigitalGoodsBinding) v4_2.next()).writeToParcel(p5, p6);
            }
            return;
        } else {
            p5.writeInt(0);
            return;
        }
    }
}
