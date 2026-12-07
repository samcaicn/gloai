package com.yunke.api.studio.model;
public final class ShopCarTimeVO implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private long endTime;
    private String showIndex;
    private long startTime;

    static ShopCarTimeVO()
    {
        com.yunke.api.studio.model.ShopCarTimeVO.CREATOR = new com.yunke.api.studio.model.ShopCarTimeVO$Creator();
        return;
    }

    public ShopCarTimeVO(String p1, long p2, long p4)
    {
        this.showIndex = p1;
        this.startTime = p2;
        this.endTime = p4;
        return;
    }

    public static synthetic com.yunke.api.studio.model.ShopCarTimeVO copy$default(com.yunke.api.studio.model.ShopCarTimeVO p0, String p1, long p2, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.showIndex;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.startTime;
        }
        if ((p6 & 4) != 0) {
            p4 = p0.endTime;
        }
        return p0.copy(p1, p2, p4);
    }

    public final String component1()
    {
        return this.showIndex;
    }

    public final long component2()
    {
        return this.startTime;
    }

    public final long component3()
    {
        return this.endTime;
    }

    public final com.yunke.api.studio.model.ShopCarTimeVO copy(String p1, long p2, long p4)
    {
        return new com.yunke.api.studio.model.ShopCarTimeVO(p1, p2, p4);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.studio.model.ShopCarTimeVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.showIndex, ((com.yunke.api.studio.model.ShopCarTimeVO) p8).showIndex)) {
                    if (this.startTime == ((com.yunke.api.studio.model.ShopCarTimeVO) p8).startTime) {
                        if (this.endTime == ((com.yunke.api.studio.model.ShopCarTimeVO) p8).endTime) {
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

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final String getShowIndex()
    {
        return this.showIndex;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.showIndex;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        return ((((v0_3 * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime));
    }

    public final java.util.List index2List()
    {
        int v0_0 = this.showIndex;
        if ((v0_0 != 0) && (v0_0.length() != 0)) {
            String v2 = this.showIndex;
            if (v2 != null) {
                return kotlin.text.StringsKt__StringsKt.z0(v2, new String[] {"，"}), 0, 0, 6, 0);
            }
        }
        return 0;
    }

    public final void setEndTime(long p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setShowIndex(String p1)
    {
        this.showIndex = p1;
        return;
    }

    public final void setStartTime(long p1)
    {
        this.startTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.showIndex;
        long v1 = this.startTime;
        long v3 = this.endTime;
        String v6_2 = new StringBuilder;
        v6_2();
        v6_2.append("ShopCarTimeVO(showIndex=");
        v6_2.append(v0_0);
        v6_2.append(", startTime=");
        v6_2.append(v1);
        v6_2.append(", endTime=");
        v6_2.append(v3);
        v6_2.append(")");
        return v6_2.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.showIndex);
        p3.writeLong(this.startTime);
        p3.writeLong(this.endTime);
        return;
    }
}
