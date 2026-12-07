package com.yunke.api.rpa.model;
public final class ShopCarByKeyword implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int currentIndex;
    private final java.util.List keywords;
    private final java.util.List productIndexList;

    static ShopCarByKeyword()
    {
        com.yunke.api.rpa.model.ShopCarByKeyword.CREATOR = new com.yunke.api.rpa.model.ShopCarByKeyword$Creator();
        return;
    }

    public ShopCarByKeyword(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "productIndexList");
        this.keywords = p2;
        this.productIndexList = p3;
        this.currentIndex = -1;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.ShopCarByKeyword copy$default(com.yunke.api.rpa.model.ShopCarByKeyword p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.keywords;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.productIndexList;
        }
        return p0.copy(p1, p2);
    }

    private static synthetic void getCurrentIndex$annotations()
    {
        return;
    }

    public final java.util.List component1()
    {
        return this.keywords;
    }

    public final java.util.List component2()
    {
        return this.productIndexList;
    }

    public final com.yunke.api.rpa.model.ShopCarByKeyword copy(java.util.List p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "productIndexList");
        com.yunke.api.rpa.model.ShopCarByKeyword v0_2 = new com.yunke.api.rpa.model.ShopCarByKeyword;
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
            if ((p5 instanceof com.yunke.api.rpa.model.ShopCarByKeyword)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.api.rpa.model.ShopCarByKeyword) p5).keywords)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.productIndexList, ((com.yunke.api.rpa.model.ShopCarByKeyword) p5).productIndexList)) {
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

    public final int getCurrentIndex()
    {
        return this.currentIndex;
    }

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final java.util.List getProductIndexList()
    {
        return this.productIndexList;
    }

    public int hashCode()
    {
        return ((this.keywords.hashCode() * 31) + this.productIndexList.hashCode());
    }

    public final void increaseIndex()
    {
        this.currentIndex = ((this.currentIndex + 1) % this.productIndexList.size());
        return;
    }

    public String toString()
    {
        String v0_0 = this.keywords;
        String v3_1 = this.productIndexList;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ShopCarByKeyword(keywords=");
        v1_1.append(v0_0);
        v1_1.append(", productIndexList=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeStringList(this.keywords);
        java.util.Iterator v0_1 = this.productIndexList;
        p1.writeInt(v0_1.size());
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            p1.writeInt(((Number) v0_2.next()).intValue());
        }
        return;
    }
}
