package com.yunke.home.model.response;
public final class GoodsExt implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String api_miss_fields;
    private final String big_category;
    private final String details;
    private final String discounts;
    private final String first_category;
    private final String land_url;
    private final int level;
    private final boolean no_update;
    private final String sale_tips;
    private final String sales_guarantee;
    private final String tags;
    private final String text_details;

    static GoodsExt()
    {
        com.yunke.home.model.response.GoodsExt.CREATOR = new com.yunke.home.model.response.GoodsExt$Creator();
        return;
    }

    public GoodsExt()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public GoodsExt(String p1, String p2, String p3, String p4, String p5, String p6, int p7, boolean p8, String p9, String p10, String p11, String p12)
    {
        this.api_miss_fields = p1;
        this.big_category = p2;
        this.details = p3;
        this.discounts = p4;
        this.first_category = p5;
        this.land_url = p6;
        this.level = p7;
        this.no_update = p8;
        this.sale_tips = p9;
        this.sales_guarantee = p10;
        this.tags = p11;
        this.text_details = p12;
        return;
    }

    public synthetic GoodsExt(String p12, String p13, String p14, String p15, String p16, String p17, int p18, boolean p19, String p20, String p21, String p22, String p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        if ((p24 & 1) != 0) {
            p12 = 0;
        }
        if ((p24 & 2) != 0) {
            p13 = 0;
        }
        String v1_1;
        if ((p24 & 4) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p24 & 8) == 0) {
            v3_1 = p15;
        } else {
            v3_1 = 0;
        }
        String v4_1;
        if ((p24 & 16) == 0) {
            v4_1 = p16;
        } else {
            v4_1 = 0;
        }
        String v5_1;
        if ((p24 & 32) == 0) {
            v5_1 = p17;
        } else {
            v5_1 = 0;
        }
        int v6_1;
        boolean v7 = 0;
        if ((p24 & 64) == 0) {
            v6_1 = p18;
        } else {
            v6_1 = 0;
        }
        if ((p24 & 128) == 0) {
            v7 = p19;
        }
        String v8_2;
        if ((p24 & 256) == 0) {
            v8_2 = p20;
        } else {
            v8_2 = 0;
        }
        String v9_1;
        if ((p24 & 512) == 0) {
            v9_1 = p21;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p24 & 1024) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = 0;
        }
        String v24_1;
        if ((p24 & 2048) == 0) {
            v24_1 = p23;
        } else {
            v24_1 = 0;
        }
        this(p12, p13, v1_1, v3_1, v4_1, v5_1, v6_1, v7, v8_2, v9_1, v10_1, v24_1);
        return;
    }

    public static synthetic com.yunke.home.model.response.GoodsExt copy$default(com.yunke.home.model.response.GoodsExt p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, boolean p8, String p9, String p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0.api_miss_fields;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.big_category;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.details;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.discounts;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.first_category;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.land_url;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.level;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.no_update;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.sale_tips;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.sales_guarantee;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.tags;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.text_details;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final String component1()
    {
        return this.api_miss_fields;
    }

    public final String component10()
    {
        return this.sales_guarantee;
    }

    public final String component11()
    {
        return this.tags;
    }

    public final String component12()
    {
        return this.text_details;
    }

    public final String component2()
    {
        return this.big_category;
    }

    public final String component3()
    {
        return this.details;
    }

    public final String component4()
    {
        return this.discounts;
    }

    public final String component5()
    {
        return this.first_category;
    }

    public final String component6()
    {
        return this.land_url;
    }

    public final int component7()
    {
        return this.level;
    }

    public final boolean component8()
    {
        return this.no_update;
    }

    public final String component9()
    {
        return this.sale_tips;
    }

    public final com.yunke.home.model.response.GoodsExt copy(String p1, String p2, String p3, String p4, String p5, String p6, int p7, boolean p8, String p9, String p10, String p11, String p12)
    {
        return new com.yunke.home.model.response.GoodsExt(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.GoodsExt)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.api_miss_fields, ((com.yunke.home.model.response.GoodsExt) p5).api_miss_fields)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.big_category, ((com.yunke.home.model.response.GoodsExt) p5).big_category)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.details, ((com.yunke.home.model.response.GoodsExt) p5).details)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.discounts, ((com.yunke.home.model.response.GoodsExt) p5).discounts)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.first_category, ((com.yunke.home.model.response.GoodsExt) p5).first_category)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.land_url, ((com.yunke.home.model.response.GoodsExt) p5).land_url)) {
                                        if (this.level == ((com.yunke.home.model.response.GoodsExt) p5).level) {
                                            if (this.no_update == ((com.yunke.home.model.response.GoodsExt) p5).no_update) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sale_tips, ((com.yunke.home.model.response.GoodsExt) p5).sale_tips)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sales_guarantee, ((com.yunke.home.model.response.GoodsExt) p5).sales_guarantee)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tags, ((com.yunke.home.model.response.GoodsExt) p5).tags)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.text_details, ((com.yunke.home.model.response.GoodsExt) p5).text_details)) {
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

    public final String getApi_miss_fields()
    {
        return this.api_miss_fields;
    }

    public final String getBig_category()
    {
        return this.big_category;
    }

    public final String getDetails()
    {
        return this.details;
    }

    public final String getDiscounts()
    {
        return this.discounts;
    }

    public final String getFirst_category()
    {
        return this.first_category;
    }

    public final String getLand_url()
    {
        return this.land_url;
    }

    public final int getLevel()
    {
        return this.level;
    }

    public final boolean getNo_update()
    {
        return this.no_update;
    }

    public final String getSale_tips()
    {
        return this.sale_tips;
    }

    public final String getSales_guarantee()
    {
        return this.sales_guarantee;
    }

    public final String getTags()
    {
        return this.tags;
    }

    public final String getText_details()
    {
        return this.text_details;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.api_miss_fields;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_18 = (v0_9 * 31);
        int v2_19 = this.big_category;
        if (v2_19 != 0) {
            v2_0 = v2_19.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_18 + v2_0) * 31);
        int v2_1 = this.details;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.discounts;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.first_category;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.land_url;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_14;
        int v0_15 = ((((((v0_8 + v2_8) * 31) + Integer.hashCode(this.level)) * 31) + Boolean.hashCode(this.no_update)) * 31);
        int v2_13 = this.sale_tips;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_17 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.sales_guarantee;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_18;
        int v0_20 = ((v0_17 + v2_16) * 31);
        int v2_17 = this.tags;
        if (v2_17 != 0) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        int v0_22 = ((v0_20 + v2_18) * 31);
        String v3_1 = this.text_details;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_22 + v1);
    }

    public String toString()
    {
        String v0_0 = this.api_miss_fields;
        String v1 = this.big_category;
        String v2 = this.details;
        String v3 = this.discounts;
        String v4 = this.first_category;
        String v5 = this.land_url;
        int v6 = this.level;
        boolean v7 = this.no_update;
        String v8 = this.sale_tips;
        String v9 = this.sales_guarantee;
        String v10 = this.tags;
        String v13_1 = this.text_details;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("GoodsExt(api_miss_fields=");
        v11_1.append(v0_0);
        v11_1.append(", big_category=");
        v11_1.append(v1);
        v11_1.append(", details=");
        v11_1.append(v2);
        v11_1.append(", discounts=");
        v11_1.append(v3);
        v11_1.append(", first_category=");
        v11_1.append(v4);
        v11_1.append(", land_url=");
        v11_1.append(v5);
        v11_1.append(", level=");
        v11_1.append(v6);
        v11_1.append(", no_update=");
        v11_1.append(v7);
        v11_1.append(", sale_tips=");
        v11_1.append(v8);
        v11_1.append(", sales_guarantee=");
        v11_1.append(v9);
        v11_1.append(", tags=");
        v11_1.append(v10);
        v11_1.append(", text_details=");
        v11_1.append(v13_1);
        v11_1.append(")");
        return v11_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.api_miss_fields);
        p1.writeString(this.big_category);
        p1.writeString(this.details);
        p1.writeString(this.discounts);
        p1.writeString(this.first_category);
        p1.writeString(this.land_url);
        p1.writeInt(this.level);
        p1.writeInt(this.no_update);
        p1.writeString(this.sale_tips);
        p1.writeString(this.sales_guarantee);
        p1.writeString(this.tags);
        p1.writeString(this.text_details);
        return;
    }
}
