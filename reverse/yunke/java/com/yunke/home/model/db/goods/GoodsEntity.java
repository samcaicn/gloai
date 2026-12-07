package com.yunke.home.model.db.goods;
public final class GoodsEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private long createTime;
    private java.util.List detailPicPaths;
    private String discounts;
    private String firstCategory;
    private String goodsUrl;
    private final long id;
    private java.util.List mainPicPaths;
    private String name;
    private int originPrice;
    private int price;
    private String saleTips;
    private String salesGuarantee;
    private String secondCategory;

    static GoodsEntity()
    {
        com.yunke.home.model.db.goods.GoodsEntity.CREATOR = new com.yunke.home.model.db.goods.GoodsEntity$Creator();
        return;
    }

    public GoodsEntity(long p2, String p4, int p5, int p6, java.util.List p7, java.util.List p8, String p9, String p10, String p11, String p12, String p13, String p14, long p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mainPicPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "detailPicPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "goodsUrl");
        this.id = p2;
        this.name = p4;
        this.price = p5;
        this.originPrice = p6;
        this.mainPicPaths = p7;
        this.detailPicPaths = p8;
        this.goodsUrl = p9;
        this.firstCategory = p10;
        this.secondCategory = p11;
        this.saleTips = p12;
        this.discounts = p13;
        this.salesGuarantee = p14;
        this.createTime = p15;
        return;
    }

    public synthetic GoodsEntity(long p20, String p22, int p23, int p24, java.util.List p25, java.util.List p26, String p27, String p28, String p29, String p30, String p31, String p32, long p33, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        long v4;
        if ((p35 & 1) == 0) {
            v4 = p20;
        } else {
            v4 = 0;
        }
        int v8;
        if ((p35 & 8) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        java.util.List v9;
        if ((p35 & 16) == 0) {
            v9 = p25;
        } else {
            v9 = kotlin.collections.o.j();
        }
        java.util.List v10;
        if ((p35 & 32) == 0) {
            v10 = p26;
        } else {
            v10 = kotlin.collections.o.j();
        }
        String v11;
        if ((p35 & 64) == 0) {
            v11 = p27;
        } else {
            v11 = "";
        }
        String v12;
        if ((p35 & 128) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p35 & 256) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p35 & 512) == 0) {
            v14 = p30;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p35 & 1024) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p35 & 2048) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        long v17;
        if ((p35 & 4096) == 0) {
            v17 = p33;
        } else {
            v17 = System.currentTimeMillis();
        }
        this(v4, p22, p23, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17);
        return;
    }

    public static synthetic com.yunke.home.model.db.goods.GoodsEntity copy$default(com.yunke.home.model.db.goods.GoodsEntity p17, long p18, String p20, int p21, int p22, java.util.List p23, java.util.List p24, String p25, String p26, String p27, String p28, String p29, String p30, long p31, int p33, Object p34)
    {
        long v2_1;
        if ((p33 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v4_1;
        if ((p33 & 2) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.name;
        }
        int v5_1;
        if ((p33 & 4) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.price;
        }
        int v6_1;
        if ((p33 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.originPrice;
        }
        java.util.List v7_1;
        if ((p33 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.mainPicPaths;
        }
        java.util.List v8_1;
        if ((p33 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.detailPicPaths;
        }
        String v9_1;
        if ((p33 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.goodsUrl;
        }
        String v10_1;
        if ((p33 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.firstCategory;
        }
        String v11_1;
        if ((p33 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.secondCategory;
        }
        String v12_1;
        if ((p33 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.saleTips;
        }
        String v13_1;
        if ((p33 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.discounts;
        }
        String v14_1;
        if ((p33 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.salesGuarantee;
        }
        long v32;
        long v19;
        if ((p33 & 4096) == 0) {
            v32 = p31;
            v19 = v2_1;
        } else {
            v32 = p17.createTime;
            v19 = v2_1;
        }
        return p17.copy(v19, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v32);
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

    public final long component13()
    {
        return this.createTime;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.price;
    }

    public final int component4()
    {
        return this.originPrice;
    }

    public final java.util.List component5()
    {
        return this.mainPicPaths;
    }

    public final java.util.List component6()
    {
        return this.detailPicPaths;
    }

    public final String component7()
    {
        return this.goodsUrl;
    }

    public final String component8()
    {
        return this.firstCategory;
    }

    public final String component9()
    {
        return this.secondCategory;
    }

    public final com.yunke.home.model.db.goods.GoodsEntity copy(long p18, String p20, int p21, int p22, java.util.List p23, java.util.List p24, String p25, String p26, String p27, String p28, String p29, String p30, long p31)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "mainPicPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "detailPicPaths");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "goodsUrl");
        return new com.yunke.home.model.db.goods.GoodsEntity(p18, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.goods.GoodsEntity)) {
                if (this.id == ((com.yunke.home.model.db.goods.GoodsEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.goods.GoodsEntity) p8).name)) {
                        if (this.price == ((com.yunke.home.model.db.goods.GoodsEntity) p8).price) {
                            if (this.originPrice == ((com.yunke.home.model.db.goods.GoodsEntity) p8).originPrice) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.mainPicPaths, ((com.yunke.home.model.db.goods.GoodsEntity) p8).mainPicPaths)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.detailPicPaths, ((com.yunke.home.model.db.goods.GoodsEntity) p8).detailPicPaths)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsUrl, ((com.yunke.home.model.db.goods.GoodsEntity) p8).goodsUrl)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstCategory, ((com.yunke.home.model.db.goods.GoodsEntity) p8).firstCategory)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.secondCategory, ((com.yunke.home.model.db.goods.GoodsEntity) p8).secondCategory)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.saleTips, ((com.yunke.home.model.db.goods.GoodsEntity) p8).saleTips)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.discounts, ((com.yunke.home.model.db.goods.GoodsEntity) p8).discounts)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesGuarantee, ((com.yunke.home.model.db.goods.GoodsEntity) p8).salesGuarantee)) {
                                                                if (this.createTime == ((com.yunke.home.model.db.goods.GoodsEntity) p8).createTime) {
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
            return 1;
        }
    }

    public final long getCreateTime()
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

    public final String getGoodsUrl()
    {
        return this.goodsUrl;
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

    public int hashCode()
    {
        long v1_10;
        int v0_12 = (((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.price)) * 31) + Integer.hashCode(this.originPrice)) * 31) + this.mainPicPaths.hashCode()) * 31) + this.detailPicPaths.hashCode()) * 31) + this.goodsUrl.hashCode()) * 31);
        long v1_9 = this.firstCategory;
        int v2 = 0;
        if (v1_9 != 0) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        long v1_13;
        int v0_14 = ((v0_12 + v1_10) * 31);
        long v1_12 = this.secondCategory;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        long v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        long v1_14 = this.saleTips;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        long v1_17;
        int v0_18 = ((v0_16 + v1_15) * 31);
        long v1_16 = this.discounts;
        if (v1_16 != 0) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        int v0_20 = ((v0_18 + v1_17) * 31);
        long v1_19 = this.salesGuarantee;
        if (v1_19 != 0) {
            v2 = v1_19.hashCode();
        }
        return (((v0_20 + v2) * 31) + Long.hashCode(this.createTime));
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setDetailPicPaths(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.detailPicPaths = p2;
        return;
    }

    public final void setDiscounts(String p1)
    {
        this.discounts = p1;
        return;
    }

    public final void setFirstCategory(String p1)
    {
        this.firstCategory = p1;
        return;
    }

    public final void setGoodsUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.goodsUrl = p2;
        return;
    }

    public final void setMainPicPaths(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.mainPicPaths = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setOriginPrice(int p1)
    {
        this.originPrice = p1;
        return;
    }

    public final void setPrice(int p1)
    {
        this.price = p1;
        return;
    }

    public final void setSaleTips(String p1)
    {
        this.saleTips = p1;
        return;
    }

    public final void setSalesGuarantee(String p1)
    {
        this.salesGuarantee = p1;
        return;
    }

    public final void setSecondCategory(String p1)
    {
        this.secondCategory = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v3 = this.name;
        int v4 = this.price;
        int v5 = this.originPrice;
        java.util.List v6 = this.mainPicPaths;
        java.util.List v7 = this.detailPicPaths;
        String v8 = this.goodsUrl;
        String v9 = this.firstCategory;
        String v10 = this.secondCategory;
        String v11 = this.saleTips;
        String v12 = this.discounts;
        String v13 = this.salesGuarantee;
        String v14_0 = this.createTime;
        String v0_2 = new StringBuilder();
        long v16 = v14_0;
        v0_2.append("GoodsEntity(id=");
        v0_2.append(v1_0);
        v0_2.append(", name=");
        v0_2.append(v3);
        v0_2.append(", price=");
        v0_2.append(v4);
        v0_2.append(", originPrice=");
        v0_2.append(v5);
        v0_2.append(", mainPicPaths=");
        v0_2.append(v6);
        v0_2.append(", detailPicPaths=");
        v0_2.append(v7);
        v0_2.append(", goodsUrl=");
        v0_2.append(v8);
        v0_2.append(", firstCategory=");
        v0_2.append(v9);
        v0_2.append(", secondCategory=");
        v0_2.append(v10);
        v0_2.append(", saleTips=");
        v0_2.append(v11);
        v0_2.append(", discounts=");
        v0_2.append(v12);
        v0_2.append(", salesGuarantee=");
        v0_2.append(v13);
        v0_2.append(", createTime=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.name);
        p3.writeInt(this.price);
        p3.writeInt(this.originPrice);
        p3.writeStringList(this.mainPicPaths);
        p3.writeStringList(this.detailPicPaths);
        p3.writeString(this.goodsUrl);
        p3.writeString(this.firstCategory);
        p3.writeString(this.secondCategory);
        p3.writeString(this.saleTips);
        p3.writeString(this.discounts);
        p3.writeString(this.salesGuarantee);
        p3.writeLong(this.createTime);
        return;
    }
}
