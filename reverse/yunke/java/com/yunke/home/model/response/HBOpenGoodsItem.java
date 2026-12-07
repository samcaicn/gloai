package com.yunke.home.model.response;
public final class HBOpenGoodsItem implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final Long id;
    private final String name;
    private final Long originPrice;
    private final String preview;
    private final Long price;
    private final String thirdId;

    static HBOpenGoodsItem()
    {
        com.yunke.home.model.response.HBOpenGoodsItem.CREATOR = new com.yunke.home.model.response.HBOpenGoodsItem$Creator();
        return;
    }

    public HBOpenGoodsItem()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public HBOpenGoodsItem(Long p1, String p2, String p3, String p4, Long p5, Long p6)
    {
        this.id = p1;
        this.thirdId = p2;
        this.name = p3;
        this.preview = p4;
        this.originPrice = p5;
        this.price = p6;
        return;
    }

    public synthetic HBOpenGoodsItem(Long p2, String p3, String p4, String p5, Long p6, Long p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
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

    public static synthetic com.yunke.home.model.response.HBOpenGoodsItem copy$default(com.yunke.home.model.response.HBOpenGoodsItem p0, Long p1, String p2, String p3, String p4, Long p5, Long p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.thirdId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.preview;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.originPrice;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.price;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.thirdId;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.preview;
    }

    public final Long component5()
    {
        return this.originPrice;
    }

    public final Long component6()
    {
        return this.price;
    }

    public final com.yunke.home.model.response.HBOpenGoodsItem copy(Long p1, String p2, String p3, String p4, Long p5, Long p6)
    {
        return new com.yunke.home.model.response.HBOpenGoodsItem(p1, p2, p3, p4, p5, p6);
    }

    public final String coverUrl()
    {
        String v2_1 = this.preview;
        if ((v2_1 == null) || (kotlin.text.StringsKt__StringsKt.W(v2_1))) {
            return 0;
        } else {
            return v2_1;
        }
    }

    public int describeContents()
    {
        return 0;
    }

    public final String displayName()
    {
        int v0 = this.name;
        if (v0 != 0) {
            if (kotlin.text.StringsKt__StringsKt.W(v0)) {
                v0 = 0;
            }
            if (v0 != 0) {
                return v0;
            }
        }
        String v2_1 = this.resolvedId();
        if (v2_1 == null) {
            v2_1 = "";
        }
        return v2_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.HBOpenGoodsItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.HBOpenGoodsItem) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdId, ((com.yunke.home.model.response.HBOpenGoodsItem) p5).thirdId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.HBOpenGoodsItem) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.preview, ((com.yunke.home.model.response.HBOpenGoodsItem) p5).preview)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.originPrice, ((com.yunke.home.model.response.HBOpenGoodsItem) p5).originPrice)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.price, ((com.yunke.home.model.response.HBOpenGoodsItem) p5).price)) {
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

    public final Long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final Long getOriginPrice()
    {
        return this.originPrice;
    }

    public final String getPreview()
    {
        return this.preview;
    }

    public final Long getPrice()
    {
        return this.price;
    }

    public final String getThirdId()
    {
        return this.thirdId;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.thirdId;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.name;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.preview;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.originPrice;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        Long v3_1 = this.price;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public final String originPriceDisplay()
    {
        StringBuilder v0_0 = this.originPrice;
        if (v0_0 != null) {
            long v6;
            long v2_1 = v0_0.longValue();
            String v8_8 = this.price;
            if (v8_8 == null) {
                v6 = 0;
            } else {
                v6 = v8_8.longValue();
            }
            if ((v2_1 > 0) && (v2_1 > v6)) {
                String v8_6 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v2_1) / 4636737291354636288))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "format(...)");
                StringBuilder v0_7 = new StringBuilder();
                v0_7.append("¥");
                v0_7.append(v8_6);
                return v0_7.toString();
            }
        }
        return 0;
    }

    public final String priceDisplay()
    {
        int v4_1 = this.price;
        if (v4_1 == 0) {
            return 0;
        } else {
            int v4_5 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v4_1.longValue()) / 4636737291354636288))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "format(...)");
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("¥");
            v0_4.append(v4_5);
            return v0_4.toString();
        }
    }

    public final String resolvedId()
    {
        String v2_1 = this.thirdId;
        if ((v2_1 == null) || (kotlin.text.StringsKt__StringsKt.W(v2_1))) {
            return 0;
        } else {
            return v2_1;
        }
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.thirdId;
        String v2 = this.name;
        String v3 = this.preview;
        Long v4 = this.originPrice;
        String v7_3 = this.price;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("HBOpenGoodsItem(id=");
        v5_1.append(v0_0);
        v5_1.append(", thirdId=");
        v5_1.append(v1);
        v5_1.append(", name=");
        v5_1.append(v2);
        v5_1.append(", preview=");
        v5_1.append(v3);
        v5_1.append(", originPrice=");
        v5_1.append(v4);
        v5_1.append(", price=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        Long v6_5 = this.id;
        if (v6_5 != null) {
            p5.writeInt(1);
            p5.writeLong(v6_5.longValue());
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.thirdId);
        p5.writeString(this.name);
        p5.writeString(this.preview);
        Long v6_4 = this.originPrice;
        if (v6_4 != null) {
            p5.writeInt(1);
            p5.writeLong(v6_4.longValue());
        } else {
            p5.writeInt(0);
        }
        Long v4_1 = this.price;
        if (v4_1 != null) {
            p5.writeInt(1);
            p5.writeLong(v4_1.longValue());
            return;
        } else {
            p5.writeInt(0);
            return;
        }
    }
}
