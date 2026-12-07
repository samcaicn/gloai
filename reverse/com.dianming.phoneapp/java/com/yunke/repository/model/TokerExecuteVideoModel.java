package com.yunke.repository.model;
public final class TokerExecuteVideoModel {
    private String author;
    private final java.util.List customers;
    private int lookCommentNumber;
    private String publicationTime;
    private String shopDiscountActivities;
    private String shopDistance;
    private String shopName;
    private String shopPosition;
    private String shopType;
    private String title;
    private String url;

    public TokerExecuteVideoModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public TokerExecuteVideoModel(String p2, String p3, String p4, String p5, java.util.List p6, String p7, String p8, String p9, String p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "author");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "customers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "shopType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "shopName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "shopPosition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "shopDistance");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "shopDiscountActivities");
        this.author = p2;
        this.title = p3;
        this.url = p4;
        this.publicationTime = p5;
        this.customers = p6;
        this.shopType = p7;
        this.shopName = p8;
        this.shopPosition = p9;
        this.shopDistance = p10;
        this.shopDiscountActivities = p11;
        this.lookCommentNumber = p12;
        return;
    }

    public synthetic TokerExecuteVideoModel(String p2, String p3, String p4, String p5, java.util.List p6, String p7, String p8, String p9, String p10, String p11, int p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        if ((p13 & 1) != 0) {
            p2 = "";
        }
        if ((p13 & 2) != 0) {
            p3 = "";
        }
        if ((p13 & 4) != 0) {
            p4 = "";
        }
        if ((p13 & 8) != 0) {
            p5 = "";
        }
        if ((p13 & 16) != 0) {
            p6 = new java.util.ArrayList();
        }
        if ((p13 & 32) != 0) {
            p7 = "";
        }
        if ((p13 & 64) != 0) {
            p8 = "";
        }
        if ((p13 & 128) != 0) {
            p9 = "";
        }
        if ((p13 & 256) != 0) {
            p10 = "";
        }
        if ((p13 & 512) != 0) {
            p11 = "";
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerExecuteVideoModel copy$default(com.yunke.repository.model.TokerExecuteVideoModel p0, String p1, String p2, String p3, String p4, java.util.List p5, String p6, String p7, String p8, String p9, String p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.author;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.title;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.url;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.publicationTime;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.customers;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.shopType;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.shopName;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.shopPosition;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.shopDistance;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.shopDiscountActivities;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.lookCommentNumber;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.author;
    }

    public final String component10()
    {
        return this.shopDiscountActivities;
    }

    public final int component11()
    {
        return this.lookCommentNumber;
    }

    public final String component2()
    {
        return this.title;
    }

    public final String component3()
    {
        return this.url;
    }

    public final String component4()
    {
        return this.publicationTime;
    }

    public final java.util.List component5()
    {
        return this.customers;
    }

    public final String component6()
    {
        return this.shopType;
    }

    public final String component7()
    {
        return this.shopName;
    }

    public final String component8()
    {
        return this.shopPosition;
    }

    public final String component9()
    {
        return this.shopDistance;
    }

    public final com.yunke.repository.model.TokerExecuteVideoModel copy(String p14, String p15, String p16, String p17, java.util.List p18, String p19, String p20, String p21, String p22, String p23, int p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "author");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "publicationTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "customers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "shopType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "shopName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "shopPosition");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "shopDistance");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "shopDiscountActivities");
        return new com.yunke.repository.model.TokerExecuteVideoModel(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerExecuteVideoModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.author, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).author)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).url)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.publicationTime, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).publicationTime)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customers, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).customers)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopType, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).shopType)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopName, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).shopName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopPosition, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).shopPosition)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopDistance, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).shopDistance)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopDiscountActivities, ((com.yunke.repository.model.TokerExecuteVideoModel) p5).shopDiscountActivities)) {
                                                        if (this.lookCommentNumber == ((com.yunke.repository.model.TokerExecuteVideoModel) p5).lookCommentNumber) {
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

    public final String getAuthor()
    {
        return this.author;
    }

    public final java.util.List getCustomers()
    {
        return this.customers;
    }

    public final int getLookCommentNumber()
    {
        return this.lookCommentNumber;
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
        return ((((((((((((((((((((this.author.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.publicationTime.hashCode()) * 31) + this.customers.hashCode()) * 31) + this.shopType.hashCode()) * 31) + this.shopName.hashCode()) * 31) + this.shopPosition.hashCode()) * 31) + this.shopDistance.hashCode()) * 31) + this.shopDiscountActivities.hashCode()) * 31) + Integer.hashCode(this.lookCommentNumber));
    }

    public final void setAuthor(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.author = p2;
        return;
    }

    public final void setLookCommentNumber(int p1)
    {
        this.lookCommentNumber = p1;
        return;
    }

    public final void setPublicationTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.publicationTime = p2;
        return;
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

    public final void setTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.title = p2;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.author;
        String v1 = this.title;
        String v2 = this.url;
        String v3 = this.publicationTime;
        java.util.List v4 = this.customers;
        String v5 = this.shopType;
        String v6 = this.shopName;
        String v7 = this.shopPosition;
        String v8 = this.shopDistance;
        String v9 = this.shopDiscountActivities;
        int v10 = this.lookCommentNumber;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("TokerExecuteVideoModel(author=");
        v11_1.append(v0_0);
        v11_1.append(", title=");
        v11_1.append(v1);
        v11_1.append(", url=");
        v11_1.append(v2);
        v11_1.append(", publicationTime=");
        v11_1.append(v3);
        v11_1.append(", customers=");
        v11_1.append(v4);
        v11_1.append(", shopType=");
        v11_1.append(v5);
        v11_1.append(", shopName=");
        v11_1.append(v6);
        v11_1.append(", shopPosition=");
        v11_1.append(v7);
        v11_1.append(", shopDistance=");
        v11_1.append(v8);
        v11_1.append(", shopDiscountActivities=");
        v11_1.append(v9);
        v11_1.append(", lookCommentNumber=");
        v11_1.append(v10);
        v11_1.append(")");
        return v11_1.toString();
    }
}
