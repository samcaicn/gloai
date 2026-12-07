package com.yunke.api.rpa.model;
public final class ShopCarByTime implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int currentIndex;
    private final long endTime;
    private final java.util.List productIndexList;
    private final long startTime;

    static ShopCarByTime()
    {
        com.yunke.api.rpa.model.ShopCarByTime.CREATOR = new com.yunke.api.rpa.model.ShopCarByTime$Creator();
        return;
    }

    public ShopCarByTime(long p2, long p4, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "productIndexList");
        this.startTime = p2;
        this.endTime = p4;
        this.productIndexList = p6;
        this.currentIndex = -1;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.ShopCarByTime copy$default(com.yunke.api.rpa.model.ShopCarByTime p6, long p7, long p9, java.util.List p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.startTime;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.endTime;
        }
        if ((p12 & 4) != 0) {
            p11 = p6.productIndexList;
        }
        return p6.copy(p7, p9, p11);
    }

    private static synthetic void getCurrentIndex$annotations()
    {
        return;
    }

    public final long component1()
    {
        return this.startTime;
    }

    public final long component2()
    {
        return this.endTime;
    }

    public final java.util.List component3()
    {
        return this.productIndexList;
    }

    public final com.yunke.api.rpa.model.ShopCarByTime copy(long p7, long p9, java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "productIndexList");
        return new com.yunke.api.rpa.model.ShopCarByTime(p7, p9, p11);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.rpa.model.ShopCarByTime)) {
                if (this.startTime == ((com.yunke.api.rpa.model.ShopCarByTime) p8).startTime) {
                    if (this.endTime == ((com.yunke.api.rpa.model.ShopCarByTime) p8).endTime) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.productIndexList, ((com.yunke.api.rpa.model.ShopCarByTime) p8).productIndexList)) {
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
            return 1;
        }
    }

    public final int getCurrentIndex()
    {
        if (this.currentIndex >= this.productIndexList.size()) {
            return 0;
        } else {
            return ((Number) this.productIndexList.get(this.currentIndex)).intValue();
        }
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final java.util.List getProductIndexList()
    {
        return this.productIndexList;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public int hashCode()
    {
        return ((((Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime)) * 31) + this.productIndexList.hashCode());
    }

    public final void increaseIndex()
    {
        this.currentIndex = ((this.currentIndex + 1) % this.productIndexList.size());
        return;
    }

    public String toString()
    {
        String v0_0 = this.startTime;
        long v2 = this.endTime;
        String v6_3 = this.productIndexList;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ShopCarByTime(startTime=");
        v4_1.append(v0_0);
        v4_1.append(", endTime=");
        v4_1.append(v2);
        v4_1.append(", productIndexList=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.startTime);
        p3.writeLong(this.endTime);
        java.util.Iterator v2_2 = this.productIndexList;
        p3.writeInt(v2_2.size());
        java.util.Iterator v2_1 = v2_2.iterator();
        while (v2_1.hasNext()) {
            p3.writeInt(((Number) v2_1.next()).intValue());
        }
        return;
    }
}
