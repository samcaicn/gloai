package com.yunke.repository.model;
public final class TokerRecordVideoModel {
    private final String createTime;
    private final String publicationTime;
    private String shopDiscountActivities;
    private String shopDistance;
    private String shopName;
    private String shopPosition;
    private String shopType;
    private final String title;
    private final String url;

    public TokerRecordVideoModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public TokerRecordVideoModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "shopType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "shopName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "shopPosition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "shopDistance");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "shopDiscountActivities");
        this.title = p2;
        this.url = p3;
        this.publicationTime = p4;
        this.createTime = p5;
        this.shopType = p6;
        this.shopName = p7;
        this.shopPosition = p8;
        this.shopDistance = p9;
        this.shopDiscountActivities = p10;
        return;
    }

    public synthetic TokerRecordVideoModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p2 = "";
        }
        if ((p11 & 2) != 0) {
            p3 = "";
        }
        if ((p11 & 4) != 0) {
            p4 = "";
        }
        if ((p11 & 8) != 0) {
            p5 = "";
        }
        if ((p11 & 16) != 0) {
            p6 = "";
        }
        if ((p11 & 32) != 0) {
            p7 = "";
        }
        if ((p11 & 64) != 0) {
            p8 = "";
        }
        if ((p11 & 128) != 0) {
            p9 = "";
        }
        String v11_2;
        if ((p11 & 256) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerRecordVideoModel copy$default(com.yunke.repository.model.TokerRecordVideoModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.url;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.publicationTime;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.createTime;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.shopType;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.shopName;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.shopPosition;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.shopDistance;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.shopDiscountActivities;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.url;
    }

    public final String component3()
    {
        return this.publicationTime;
    }

    public final String component4()
    {
        return this.createTime;
    }

    public final String component5()
    {
        return this.shopType;
    }

    public final String component6()
    {
        return this.shopName;
    }

    public final String component7()
    {
        return this.shopPosition;
    }

    public final String component8()
    {
        return this.shopDistance;
    }

    public final String component9()
    {
        return this.shopDiscountActivities;
    }

    public final com.yunke.repository.model.TokerRecordVideoModel copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "shopType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "shopName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "shopPosition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "shopDistance");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "shopDiscountActivities");
        return new com.yunke.repository.model.TokerRecordVideoModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerRecordVideoModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.TokerRecordVideoModel) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.TokerRecordVideoModel) p5).url)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.publicationTime, ((com.yunke.repository.model.TokerRecordVideoModel) p5).publicationTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.repository.model.TokerRecordVideoModel) p5).createTime)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopType, ((com.yunke.repository.model.TokerRecordVideoModel) p5).shopType)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopName, ((com.yunke.repository.model.TokerRecordVideoModel) p5).shopName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopPosition, ((com.yunke.repository.model.TokerRecordVideoModel) p5).shopPosition)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopDistance, ((com.yunke.repository.model.TokerRecordVideoModel) p5).shopDistance)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopDiscountActivities, ((com.yunke.repository.model.TokerRecordVideoModel) p5).shopDiscountActivities)) {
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
            return 1;
        }
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getPublicationTime()
    {
        return this.publicationTime;
    }

    public final String getShopDiscountActivities()
    {
        return this.shopDiscountActivities;
    }

    public final String getShopDistance()
    {
        return this.shopDistance;
    }

    public final String getShopName()
    {
        return this.shopName;
    }

    public final String getShopPosition()
    {
        return this.shopPosition;
    }

    public final String getShopType()
    {
        return this.shopType;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return ((((((((((((((((this.title.hashCode() * 31) + this.url.hashCode()) * 31) + this.publicationTime.hashCode()) * 31) + this.createTime.hashCode()) * 31) + this.shopType.hashCode()) * 31) + this.shopName.hashCode()) * 31) + this.shopPosition.hashCode()) * 31) + this.shopDistance.hashCode()) * 31) + this.shopDiscountActivities.hashCode());
    }

    public final void setShopDiscountActivities(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.shopDiscountActivities = p2;
        return;
    }

    public final void setShopDistance(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.shopDistance = p2;
        return;
    }

    public final void setShopName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.shopName = p2;
        return;
    }

    public final void setShopPosition(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.shopPosition = p2;
        return;
    }

    public final void setShopType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.shopType = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.title;
        String v1 = this.url;
        String v2 = this.publicationTime;
        String v3 = this.createTime;
        String v4 = this.shopType;
        String v5 = this.shopName;
        String v6 = this.shopPosition;
        String v7 = this.shopDistance;
        String v8 = this.shopDiscountActivities;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("TokerRecordVideoModel(title=");
        v9_0.append(v0_0);
        v9_0.append(", url=");
        v9_0.append(v1);
        v9_0.append(", publicationTime=");
        v9_0.append(v2);
        v9_0.append(", createTime=");
        v9_0.append(v3);
        v9_0.append(", shopType=");
        v9_0.append(v4);
        v9_0.append(", shopName=");
        v9_0.append(v5);
        v9_0.append(", shopPosition=");
        v9_0.append(v6);
        v9_0.append(", shopDistance=");
        v9_0.append(v7);
        v9_0.append(", shopDiscountActivities=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
