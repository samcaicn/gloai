package com.yunke.api.home.model;
public final class HBXDevInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String ak;
    private long loadTime;
    private final String name;
    private final String sk;

    static HBXDevInfo()
    {
        com.yunke.api.home.model.HBXDevInfo.CREATOR = new com.yunke.api.home.model.HBXDevInfo$Creator();
        return;
    }

    public HBXDevInfo(String p2, String p3, String p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ak");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sk");
        this.ak = p2;
        this.sk = p3;
        this.name = p4;
        this.loadTime = p5;
        return;
    }

    public synthetic HBXDevInfo(String p7, String p8, String p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p10 = System.currentTimeMillis();
        }
        this(p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.api.home.model.HBXDevInfo copy$default(com.yunke.api.home.model.HBXDevInfo p0, String p1, String p2, String p3, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.ak;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.sk;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.loadTime;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.ak;
    }

    public final String component2()
    {
        return this.sk;
    }

    public final String component3()
    {
        return this.name;
    }

    public final long component4()
    {
        return this.loadTime;
    }

    public final com.yunke.api.home.model.HBXDevInfo copy(String p7, String p8, String p9, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "ak");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "sk");
        return new com.yunke.api.home.model.HBXDevInfo(p7, p8, p9, p10);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.api.home.model.HBXDevInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ak, ((com.yunke.api.home.model.HBXDevInfo) p6).ak)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sk, ((com.yunke.api.home.model.HBXDevInfo) p6).sk)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.home.model.HBXDevInfo) p6).name)) {
                            if (this.loadTime == ((com.yunke.api.home.model.HBXDevInfo) p6).loadTime) {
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
            return 1;
        }
    }

    public final String getAk()
    {
        return this.ak;
    }

    public final long getLoadTime()
    {
        return this.loadTime;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSk()
    {
        return this.sk;
    }

    public int hashCode()
    {
        long v1_0;
        int v0_7 = (((this.ak.hashCode() * 31) + this.sk.hashCode()) * 31);
        long v1_4 = this.name;
        if (v1_4 != 0) {
            v1_0 = v1_4.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((v0_7 + v1_0) * 31) + Long.hashCode(this.loadTime));
    }

    public final boolean isValid()
    {
        int v0_0 = this.ak;
        if ((v0_0 != 0) && (v0_0.length() != 0)) {
            int v1_3 = this.sk;
            if ((v1_3 != 0) && (v1_3.length() != 0)) {
                return 1;
            }
        }
        return 0;
    }

    public final void setLoadTime(long p1)
    {
        this.loadTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.ak;
        String v1 = this.sk;
        String v2 = this.name;
        long v3 = this.loadTime;
        String v6_2 = new StringBuilder;
        v6_2();
        v6_2.append("HBXDevInfo(ak=");
        v6_2.append(v0_0);
        v6_2.append(", sk=");
        v6_2.append(v1);
        v6_2.append(", name=");
        v6_2.append(v2);
        v6_2.append(", loadTime=");
        v6_2.append(v3);
        v6_2.append(")");
        return v6_2.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.ak);
        p3.writeString(this.sk);
        p3.writeString(this.name);
        p3.writeLong(this.loadTime);
        return;
    }
}
