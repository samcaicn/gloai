package com.yunke.home.model.request;
public final class GoodsInsertRequest {
    private final java.util.List detailPicPaths;
    private final String discounts;
    private final String firstCategory;
    private final Long id;
    private final java.util.List mainPicPaths;
    private final String name;
    private final int originPrice;
    private final int price;
    private final String saleTips;
    private final String salesGuarantee;
    private final String secondCategory;

    public GoodsInsertRequest(Long p2, String p3, int p4, int p5, java.util.List p6, java.util.List p7, String p8, String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.price = p4;
        this.originPrice = p5;
        this.mainPicPaths = p6;
        this.detailPicPaths = p7;
        this.firstCategory = p8;
        this.secondCategory = p9;
        this.saleTips = p10;
        this.discounts = p11;
        this.salesGuarantee = p12;
        return;
    }

    public synthetic GoodsInsertRequest(Long p2, String p3, int p4, int p5, java.util.List p6, java.util.List p7, String p8, String p9, String p10, String p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = 0;
        }
        if ((p13 & 8) != 0) {
            p5 = 0;
        }
        if ((p13 & 16) != 0) {
            p6 = 0;
        }
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 0;
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.home.model.request.GoodsInsertRequest copy$default(com.yunke.home.model.request.GoodsInsertRequest p0, Long p1, String p2, int p3, int p4, java.util.List p5, java.util.List p6, String p7, String p8, String p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.price;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.originPrice;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.mainPicPaths;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.detailPicPaths;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.firstCategory;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.secondCategory;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.saleTips;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.discounts;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.salesGuarantee;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final Long component1()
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

    public final com.yunke.home.model.request.GoodsInsertRequest copy(Long p13, String p14, int p15, int p16, java.util.List p17, java.util.List p18, String p19, String p20, String p21, String p22, String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        return new com.yunke.home.model.request.GoodsInsertRequest(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.GoodsInsertRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.request.GoodsInsertRequest) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.request.GoodsInsertRequest) p5).name)) {
                        if (this.price == ((com.yunke.home.model.request.GoodsInsertRequest) p5).price) {
                            if (this.originPrice == ((com.yunke.home.model.request.GoodsInsertRequest) p5).originPrice) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.mainPicPaths, ((com.yunke.home.model.request.GoodsInsertRequest) p5).mainPicPaths)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.detailPicPaths, ((com.yunke.home.model.request.GoodsInsertRequest) p5).detailPicPaths)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.firstCategory, ((com.yunke.home.model.request.GoodsInsertRequest) p5).firstCategory)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.secondCategory, ((com.yunke.home.model.request.GoodsInsertRequest) p5).secondCategory)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.saleTips, ((com.yunke.home.model.request.GoodsInsertRequest) p5).saleTips)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.discounts, ((com.yunke.home.model.request.GoodsInsertRequest) p5).discounts)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.salesGuarantee, ((com.yunke.home.model.request.GoodsInsertRequest) p5).salesGuarantee)) {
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
            return 1;
        }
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

    public final Long getId()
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
        int v0_11;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_11 = v0_0.hashCode();
        } else {
            v0_11 = 0;
        }
        int v2_5;
        int v0_6 = (((((((v0_11 * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.price)) * 31) + Integer.hashCode(this.originPrice)) * 31);
        int v2_4 = this.mainPicPaths;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.detailPicPaths;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        int v2_8 = this.firstCategory;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_13 = ((v0_10 + v2_9) * 31);
        int v2_10 = this.secondCategory;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_13;
        int v0_15 = ((v0_13 + v2_11) * 31);
        int v2_12 = this.saleTips;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_17 = ((v0_15 + v2_13) * 31);
        int v2_14 = this.discounts;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v0_20 = ((v0_17 + v2_15) * 31);
        String v3_1 = this.salesGuarantee;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_20 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        int v2 = this.price;
        int v3 = this.originPrice;
        java.util.List v4 = this.mainPicPaths;
        java.util.List v5 = this.detailPicPaths;
        String v6 = this.firstCategory;
        String v7 = this.secondCategory;
        String v8 = this.saleTips;
        String v9 = this.discounts;
        String v12_1 = this.salesGuarantee;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("GoodsInsertRequest(id=");
        v10_1.append(v0_0);
        v10_1.append(", name=");
        v10_1.append(v1);
        v10_1.append(", price=");
        v10_1.append(v2);
        v10_1.append(", originPrice=");
        v10_1.append(v3);
        v10_1.append(", mainPicPaths=");
        v10_1.append(v4);
        v10_1.append(", detailPicPaths=");
        v10_1.append(v5);
        v10_1.append(", firstCategory=");
        v10_1.append(v6);
        v10_1.append(", secondCategory=");
        v10_1.append(v7);
        v10_1.append(", saleTips=");
        v10_1.append(v8);
        v10_1.append(", discounts=");
        v10_1.append(v9);
        v10_1.append(", salesGuarantee=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }
}
