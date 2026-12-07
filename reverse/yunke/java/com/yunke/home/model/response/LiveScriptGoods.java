package com.yunke.home.model.response;
public final class LiveScriptGoods implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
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

    static LiveScriptGoods()
    {
        com.yunke.home.model.response.LiveScriptGoods.CREATOR = new com.yunke.home.model.response.LiveScriptGoods$Creator();
        return;
    }

    public LiveScriptGoods(long p2, String p4, int p5, int p6, java.util.List p7, java.util.List p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.id = p2;
        this.name = p4;
        this.price = p5;
        this.originPrice = p6;
        this.mainPicPaths = p7;
        this.detailPicPaths = p8;
        this.firstCategory = p9;
        this.secondCategory = p10;
        this.saleTips = p11;
        this.discounts = p12;
        this.salesGuarantee = p13;
        this.createTime = p14;
        this.updateTime = p15;
        return;
    }

    public synthetic LiveScriptGoods(long p18, String p20, int p21, int p22, java.util.List p23, java.util.List p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, kotlin.jvm.internal.DefaultConstructorMarker p33)
    {
        int v7;
        if ((p32 & 8) == 0) {
            v7 = p22;
        } else {
            v7 = 0;
        }
        java.util.List v8;
        if ((p32 & 16) == 0) {
            v8 = p23;
        } else {
            v8 = 0;
        }
        java.util.List v9;
        if ((p32 & 32) == 0) {
            v9 = p24;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p32 & 64) == 0) {
            v10 = p25;
        } else {
            v10 = 0;
        }
        String v11;
        if ((p32 & 128) == 0) {
            v11 = p26;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p32 & 256) == 0) {
            v12 = p27;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p32 & 512) == 0) {
            v13 = p28;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p32 & 1024) == 0) {
            v14 = p29;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p32 & 2048) == 0) {
            v15 = p30;
        } else {
            v15 = 0;
        }
        com.yunke.home.model.response.LiveScriptGoods v2_0;
        long v3;
        String v16;
        String v5;
        int v6;
        if ((p32 & 4096) == 0) {
            v16 = p31;
            v2_0 = this;
            v3 = p18;
            v5 = p20;
            v6 = p21;
        } else {
            v16 = 0;
            v3 = p18;
            v5 = p20;
            v6 = p21;
            v2_0 = this;
        }
        v2_0(v3, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16);
        return;
    }

    public static synthetic com.yunke.home.model.response.LiveScriptGoods copy$default(com.yunke.home.model.response.LiveScriptGoods p14, long p15, String p17, int p18, int p19, java.util.List p20, java.util.List p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, int p29, Object p30)
    {
        long v1_1;
        if ((p29 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.id;
        }
        String v3_1;
        if ((p29 & 2) == 0) {
            v3_1 = p17;
        } else {
            v3_1 = p14.name;
        }
        int v4_0;
        if ((p29 & 4) == 0) {
            v4_0 = p18;
        } else {
            v4_0 = p14.price;
        }
        int v5_1;
        if ((p29 & 8) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.originPrice;
        }
        java.util.List v6_1;
        if ((p29 & 16) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.mainPicPaths;
        }
        java.util.List v7_1;
        if ((p29 & 32) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.detailPicPaths;
        }
        String v8_1;
        if ((p29 & 64) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.firstCategory;
        }
        String v9_1;
        if ((p29 & 128) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.secondCategory;
        }
        String v10_1;
        if ((p29 & 256) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.saleTips;
        }
        String v11_1;
        if ((p29 & 512) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = p14.discounts;
        }
        String v12_1;
        if ((p29 & 1024) == 0) {
            v12_1 = p26;
        } else {
            v12_1 = p14.salesGuarantee;
        }
        String v13_1;
        if ((p29 & 2048) == 0) {
            v13_1 = p27;
        } else {
            v13_1 = p14.createTime;
        }
        String v29_1;
        if ((p29 & 4096) == 0) {
            v29_1 = p28;
        } else {
            v29_1 = p14.updateTime;
        }
        return p14.copy(v1_1, v3_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v29_1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.discounts;
    }

    public final String component11()
    {
        return this.salesGuarantee;
    }

    public final String component12()
    {
        return this.createTime;
    }

    public final String component13()
    {
        return this.updateTime;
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
        return this.firstCategory;
    }

    public final String component8()
    {
        return this.secondCategory;
    }

    public final String component9()
    {
        return this.saleTips;
    }

    public final com.yunke.home.model.response.LiveScriptGoods copy(long p17, String p19, int p20, int p21, java.util.List p22, java.util.List p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "name");
        return new com.yunke.home.model.response.LiveScriptGoods(p17, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.LiveScriptGoods)) {
                if (this.id == ((com.yunke.home.model.response.LiveScriptGoods) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.LiveScriptGoods) p8).name)) {
                        if (this.price == ((com.yunke.home.model.response.LiveScriptGoods) p8).price) {
                            if (this.originPrice == ((com.yunke.home.model.response.LiveScriptGoods) p8).originPrice) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.mainPicPaths, ((com.yunke.home.model.response.LiveScriptGoods) p8).mainPicPaths)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.detailPicPaths, ((com.yunke.home.model.response.LiveScriptGoods) p8).detailPicPaths)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstCategory, ((com.yunke.home.model.response.LiveScriptGoods) p8).firstCategory)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.secondCategory, ((com.yunke.home.model.response.LiveScriptGoods) p8).secondCategory)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.saleTips, ((com.yunke.home.model.response.LiveScriptGoods) p8).saleTips)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.discounts, ((com.yunke.home.model.response.LiveScriptGoods) p8).discounts)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesGuarantee, ((com.yunke.home.model.response.LiveScriptGoods) p8).salesGuarantee)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.LiveScriptGoods) p8).createTime)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.response.LiveScriptGoods) p8).updateTime)) {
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
        int v1_4;
        int v0_4 = (((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.price)) * 31) + Integer.hashCode(this.originPrice)) * 31);
        int v1_3 = this.mainPicPaths;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_4 + v1_4) * 31);
        int v1_5 = this.detailPicPaths;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.firstCategory;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.secondCategory;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.saleTips;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_15;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.discounts;
        if (v1_14 != 0) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        int v1_18;
        int v0_18 = ((v0_16 + v1_15) * 31);
        int v1_17 = this.salesGuarantee;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_20;
        int v0_20 = ((v0_18 + v1_18) * 31);
        int v1_19 = this.createTime;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v0_23 = ((v0_20 + v1_20) * 31);
        String v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_23 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v2 = this.name;
        int v3 = this.price;
        int v4 = this.originPrice;
        java.util.List v5 = this.mainPicPaths;
        java.util.List v6 = this.detailPicPaths;
        String v7 = this.firstCategory;
        String v8 = this.secondCategory;
        String v9 = this.saleTips;
        String v10 = this.discounts;
        String v11 = this.salesGuarantee;
        String v12 = this.createTime;
        String v15_1 = this.updateTime;
        StringBuilder v13_1 = new StringBuilder();
        v13_1.append("LiveScriptGoods(id=");
        v13_1.append(v0_0);
        v13_1.append(", name=");
        v13_1.append(v2);
        v13_1.append(", price=");
        v13_1.append(v3);
        v13_1.append(", originPrice=");
        v13_1.append(v4);
        v13_1.append(", mainPicPaths=");
        v13_1.append(v5);
        v13_1.append(", detailPicPaths=");
        v13_1.append(v6);
        v13_1.append(", firstCategory=");
        v13_1.append(v7);
        v13_1.append(", secondCategory=");
        v13_1.append(v8);
        v13_1.append(", saleTips=");
        v13_1.append(v9);
        v13_1.append(", discounts=");
        v13_1.append(v10);
        v13_1.append(", salesGuarantee=");
        v13_1.append(v11);
        v13_1.append(", createTime=");
        v13_1.append(v12);
        v13_1.append(", updateTime=");
        v13_1.append(v15_1);
        v13_1.append(")");
        return v13_1.toString();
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
