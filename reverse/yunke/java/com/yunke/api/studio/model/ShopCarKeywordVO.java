package com.yunke.api.studio.model;
public final class ShopCarKeywordVO implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List keywords;
    private String showProductIndex;

    static ShopCarKeywordVO()
    {
        com.yunke.api.studio.model.ShopCarKeywordVO.CREATOR = new com.yunke.api.studio.model.ShopCarKeywordVO$Creator();
        return;
    }

    public ShopCarKeywordVO(String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "showProductIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "keywords");
        this.showProductIndex = p2;
        this.keywords = p3;
        return;
    }

    public static synthetic com.yunke.api.studio.model.ShopCarKeywordVO copy$default(com.yunke.api.studio.model.ShopCarKeywordVO p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.showProductIndex;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.keywords;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.showProductIndex;
    }

    public final java.util.List component2()
    {
        return this.keywords;
    }

    public final com.yunke.api.studio.model.ShopCarKeywordVO copy(String p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "showProductIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keywords");
        com.yunke.api.studio.model.ShopCarKeywordVO v0_2 = new com.yunke.api.studio.model.ShopCarKeywordVO;
        v0_2(p1, p2);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.studio.model.ShopCarKeywordVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.showProductIndex, ((com.yunke.api.studio.model.ShopCarKeywordVO) p5).showProductIndex)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.api.studio.model.ShopCarKeywordVO) p5).keywords)) {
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
            return 1;
        }
    }

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final String getShowProductIndex()
    {
        return this.showProductIndex;
    }

    public int hashCode()
    {
        return ((this.showProductIndex.hashCode() * 31) + this.keywords.hashCode());
    }

    public final java.util.List index2List()
    {
        if (this.showProductIndex.length() != 0) {
            return kotlin.text.StringsKt__StringsKt.z0(this.showProductIndex, new String[] {"，"}), 0, 0, 6, 0);
        } else {
            return 0;
        }
    }

    public final void setKeywords(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public final void setShowProductIndex(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.showProductIndex = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.showProductIndex;
        String v3_1 = this.keywords;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ShopCarKeywordVO(showProductIndex=");
        v1_1.append(v0_0);
        v1_1.append(", keywords=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.showProductIndex);
        p1.writeStringList(this.keywords);
        return;
    }
}
