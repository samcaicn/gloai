package com.yunke.home.model.response;
public final class GoodsBean implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String companyCode;
    private final String createTime;
    private final java.util.List detailPicPaths;
    private final String discounts;
    private final String firstCategory;
    private final long id;
    private final java.util.List mainPicPaths;
    private final String name;
    private final int originPrice;
    private final int price;
    private final String saleTips;
    private final String salesGuarantee;
    private final String secondCategory;
    private final String updateTime;

    static GoodsBean()
    {
        com.yunke.home.model.response.GoodsBean.CREATOR = new com.yunke.home.model.response.GoodsBean$Creator();
        return;
    }

    public GoodsBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
        return;
    }

    public GoodsBean(long p2, String p4, String p5, int p6, int p7, java.util.List p8, java.util.List p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.id = p2;
        this.name = p4;
        this.companyCode = p5;
        this.price = p6;
        this.originPrice = p7;
        this.mainPicPaths = p8;
        this.detailPicPaths = p9;
        this.firstCategory = p10;
        this.secondCategory = p11;
        this.saleTips = p12;
        this.discounts = p13;
        this.salesGuarantee = p14;
        this.createTime = p15;
        this.updateTime = p16;
        return;
    }

    public synthetic GoodsBean(long p17, String p19, String p20, int p21, int p22, java.util.List p23, java.util.List p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        long v1_1;
        if ((p32 & 1) == 0) {
            v1_1 = p17;
        } else {
            v1_1 = 0;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = "";
        }
        String v4_0;
        if ((p32 & 4) == 0) {
            v4_0 = p20;
        } else {
            v4_0 = 0;
        }
        int v6_1;
        int v7 = 0;
        if ((p32 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = 0;
        }
        if ((p32 & 16) == 0) {
            v7 = p22;
        }
        java.util.List v8_2;
        if ((p32 & 32) == 0) {
            v8_2 = p23;
        } else {
            v8_2 = 0;
        }
        java.util.List v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = 0;
        }
        String v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = 0;
        }
        String v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p32 & 1024) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = 0;
        }
        String v14_1;
        if ((p32 & 2048) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = 0;
        }
        String v15_1;
        if ((p32 & 4096) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = 0;
        }
        String v32_1;
        if ((p32 & 8192) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = 0;
        }
        this(v1_1, v3_1, v4_0, v6_1, v7, v8_2, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
        return;
    }

    public static synthetic com.yunke.home.model.response.GoodsBean copy$default(com.yunke.home.model.response.GoodsBean p16, long p17, String p19, String p20, int p21, int p22, java.util.List p23, java.util.List p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, Object p33)
    {
        long v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        String v4_1;
        if ((p32 & 2) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.name;
        }
        String v5_1;
        if ((p32 & 4) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.companyCode;
        }
        int v6_1;
        if ((p32 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.price;
        }
        int v7_1;
        if ((p32 & 16) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.originPrice;
        }
        java.util.List v8_1;
        if ((p32 & 32) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.mainPicPaths;
        }
        java.util.List v9_1;
        if ((p32 & 64) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.detailPicPaths;
        }
        String v10_1;
        if ((p32 & 128) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.firstCategory;
        }
        String v11_1;
        if ((p32 & 256) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.secondCategory;
        }
        String v12_1;
        if ((p32 & 512) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.saleTips;
        }
        String v13_1;
        if ((p32 & 1024) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.discounts;
        }
        String v14_1;
        if ((p32 & 2048) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.salesGuarantee;
        }
        String v15_1;
        if ((p32 & 4096) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.createTime;
        }
        String v32_1;
        if ((p32 & 8192) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.updateTime;
        }
        return p16.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.saleTips;
    }

    public final String component11()
    {
        return this.discounts;
    }

    public final String component12()
    {
        return this.salesGuarantee;
    }

    public final String component13()
    {
        return this.createTime;
    }

    public final String component14()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.companyCode;
    }

    public final int component4()
    {
        return this.price;
    }

    public final int component5()
    {
        return this.originPrice;
    }

    public final java.util.List component6()
    {
        return this.mainPicPaths;
    }

    public final java.util.List component7()
    {
        return this.detailPicPaths;
    }

    public final String component8()
    {
        return this.firstCategory;
    }

    public final String component9()
    {
        return this.secondCategory;
    }

    public final com.yunke.home.model.response.GoodsBean copy(long p18, String p20, String p21, int p22, int p23, java.util.List p24, java.util.List p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "name");
        return new com.yunke.home.model.response.GoodsBean(p18, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.GoodsBean)) {
                if (this.id == ((com.yunke.home.model.response.GoodsBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.GoodsBean) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.home.model.response.GoodsBean) p8).companyCode)) {
                            if (this.price == ((com.yunke.home.model.response.GoodsBean) p8).price) {
                                if (this.originPrice == ((com.yunke.home.model.response.GoodsBean) p8).originPrice) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.mainPicPaths, ((com.yunke.home.model.response.GoodsBean) p8).mainPicPaths)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.detailPicPaths, ((com.yunke.home.model.response.GoodsBean) p8).detailPicPaths)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstCategory, ((com.yunke.home.model.response.GoodsBean) p8).firstCategory)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.secondCategory, ((com.yunke.home.model.response.GoodsBean) p8).secondCategory)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.saleTips, ((com.yunke.home.model.response.GoodsBean) p8).saleTips)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.discounts, ((com.yunke.home.model.response.GoodsBean) p8).discounts)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesGuarantee, ((com.yunke.home.model.response.GoodsBean) p8).salesGuarantee)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.GoodsBean) p8).createTime)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.response.GoodsBean) p8).updateTime)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final java.util.List getDetailPicPaths()
    {
        return this.detailPicPaths;
    }

    public final String getDiscounts()
    {
        return this.discounts;
    }

    public final String getFirstCategory()
    {
        return this.firstCategory;
    }

    public final long getId()
    {
        return this.id;
    }

    public final java.util.List getMainPicPaths()
    {
        return this.mainPicPaths;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getOriginPrice()
    {
        return this.originPrice;
    }

    public final int getPrice()
    {
        return this.price;
    }

    public final String getSaleTips()
    {
        return this.saleTips;
    }

    public final String getSalesGuarantee()
    {
        return this.salesGuarantee;
    }

    public final String getSecondCategory()
    {
        return this.secondCategory;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_24 = (((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31);
        int v1_23 = this.companyCode;
        int v2 = 0;
        if (v1_23 != 0) {
            v1_0 = v1_23.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_6;
        int v0_7 = ((((((v0_24 + v1_0) * 31) + Integer.hashCode(this.price)) * 31) + Integer.hashCode(this.originPrice)) * 31);
        int v1_5 = this.mainPicPaths;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.detailPicPaths;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.firstCategory;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.secondCategory;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.saleTips;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v1_18;
        int v0_18 = ((v0_16 + v1_15) * 31);
        int v1_17 = this.discounts;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_20;
        int v0_20 = ((v0_18 + v1_18) * 31);
        int v1_19 = this.salesGuarantee;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v1_22;
        int v0_23 = ((v0_20 + v1_20) * 31);
        int v1_21 = this.createTime;
        if (v1_21 != 0) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        int v0_26 = ((v0_23 + v1_22) * 31);
        String v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_26 + v2);
    }

    public String toString()
    {
        long v1 = this.id;
        String v3 = this.name;
        String v4 = this.companyCode;
        int v5 = this.price;
        int v6 = this.originPrice;
        java.util.List v7 = this.mainPicPaths;
        java.util.List v8 = this.detailPicPaths;
        String v9 = this.firstCategory;
        String v10 = this.secondCategory;
        String v11 = this.saleTips;
        String v12 = this.discounts;
        String v13 = this.salesGuarantee;
        String v14 = this.createTime;
        String v0_1 = this.updateTime;
        StringBuilder v15_1 = new StringBuilder();
        String v16_1 = v0_1;
        v15_1.append("GoodsBean(id=");
        v15_1.append(v1);
        v15_1.append(", name=");
        v15_1.append(v3);
        v15_1.append(", companyCode=");
        v15_1.append(v4);
        v15_1.append(", price=");
        v15_1.append(v5);
        v15_1.append(", originPrice=");
        v15_1.append(v6);
        v15_1.append(", mainPicPaths=");
        v15_1.append(v7);
        v15_1.append(", detailPicPaths=");
        v15_1.append(v8);
        v15_1.append(", firstCategory=");
        v15_1.append(v9);
        v15_1.append(", secondCategory=");
        v15_1.append(v10);
        v15_1.append(", saleTips=");
        v15_1.append(v11);
        v15_1.append(", discounts=");
        v15_1.append(v12);
        v15_1.append(", salesGuarantee=");
        v15_1.append(v13);
        v15_1.append(", createTime=");
        v15_1.append(v14);
        v15_1.append(", updateTime=");
        v15_1.append(v16_1);
        v15_1.append(")");
        return v15_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.name);
        p3.writeString(this.companyCode);
        p3.writeInt(this.price);
        p3.writeInt(this.originPrice);
        p3.writeStringList(this.mainPicPaths);
        p3.writeStringList(this.detailPicPaths);
        p3.writeString(this.firstCategory);
        p3.writeString(this.secondCategory);
        p3.writeString(this.saleTips);
        p3.writeString(this.discounts);
        p3.writeString(this.salesGuarantee);
        p3.writeString(this.createTime);
        p3.writeString(this.updateTime);
        return;
    }
}
