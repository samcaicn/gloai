package com.yunke.api.rpa.model;
public final class DigitalGoodsBinding implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String cover;
    private final String goodsId;
    private final String goodsName;
    private String productIndex;

    static DigitalGoodsBinding()
    {
        com.yunke.api.rpa.model.DigitalGoodsBinding.CREATOR = new com.yunke.api.rpa.model.DigitalGoodsBinding$Creator();
        return;
    }

    public DigitalGoodsBinding(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "goodsId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "goodsName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "productIndex");
        this.goodsId = p2;
        this.goodsName = p3;
        this.cover = p4;
        this.productIndex = p5;
        return;
    }

    public synthetic DigitalGoodsBinding(String p1, String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.api.rpa.model.DigitalGoodsBinding copy$default(com.yunke.api.rpa.model.DigitalGoodsBinding p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.goodsId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.goodsName;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.cover;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.productIndex;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.goodsId;
    }

    public final String component2()
    {
        return this.goodsName;
    }

    public final String component3()
    {
        return this.cover;
    }

    public final String component4()
    {
        return this.productIndex;
    }

    public final com.yunke.api.rpa.model.DigitalGoodsBinding copy(String p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "goodsId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "goodsName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "productIndex");
        com.yunke.api.rpa.model.DigitalGoodsBinding v0_3 = new com.yunke.api.rpa.model.DigitalGoodsBinding;
        v0_3(p1, p2, p3, p4);
        return v0_3;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.DigitalGoodsBinding)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsId, ((com.yunke.api.rpa.model.DigitalGoodsBinding) p5).goodsId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsName, ((com.yunke.api.rpa.model.DigitalGoodsBinding) p5).goodsName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cover, ((com.yunke.api.rpa.model.DigitalGoodsBinding) p5).cover)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.productIndex, ((com.yunke.api.rpa.model.DigitalGoodsBinding) p5).productIndex)) {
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
            return 1;
        }
    }

    public final String getCover()
    {
        return this.cover;
    }

    public final String getGoodsId()
    {
        return this.goodsId;
    }

    public final String getGoodsName()
    {
        return this.goodsName;
    }

    public final String getProductIndex()
    {
        return this.productIndex;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((this.goodsId.hashCode() * 31) + this.goodsName.hashCode()) * 31);
        int v1_3 = this.cover;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((v0_7 + v1_0) * 31) + this.productIndex.hashCode());
    }

    public final void setProductIndex(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.productIndex = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.goodsId;
        String v1 = this.goodsName;
        String v2 = this.cover;
        String v5_3 = this.productIndex;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("DigitalGoodsBinding(goodsId=");
        v3_1.append(v0_0);
        v3_1.append(", goodsName=");
        v3_1.append(v1);
        v3_1.append(", cover=");
        v3_1.append(v2);
        v3_1.append(", productIndex=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.goodsId);
        p1.writeString(this.goodsName);
        p1.writeString(this.cover);
        p1.writeString(this.productIndex);
        return;
    }
}
