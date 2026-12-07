package com.yunke.api.home.model;
public final class HBXData implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final com.yunke.api.home.model.HBXContent content;
    private final String event;

    static HBXData()
    {
        com.yunke.api.home.model.HBXData.CREATOR = new com.yunke.api.home.model.HBXData$Creator();
        return;
    }

    public HBXData(com.yunke.api.home.model.HBXContent p1, String p2)
    {
        this.content = p1;
        this.event = p2;
        return;
    }

    public static synthetic com.yunke.api.home.model.HBXData copy$default(com.yunke.api.home.model.HBXData p0, com.yunke.api.home.model.HBXContent p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.content;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.event;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.api.home.model.HBXContent component1()
    {
        return this.content;
    }

    public final String component2()
    {
        return this.event;
    }

    public final com.yunke.api.home.model.HBXData copy(com.yunke.api.home.model.HBXContent p1, String p2)
    {
        this = new com.yunke.api.home.model.HBXData;
        this(p1, p2);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.HBXData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.api.home.model.HBXData) p5).content)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.event, ((com.yunke.api.home.model.HBXData) p5).event)) {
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

    public final com.yunke.api.home.model.HBXContent getContent()
    {
        return this.content;
    }

    public final String getEvent()
    {
        return this.event;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.content;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.event;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.content;
        String v3_1 = this.event;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("HBXData(content=");
        v1_1.append(v0_0);
        v1_1.append(", event=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        com.yunke.api.home.model.HBXContent v0_1 = this.content;
        if (v0_1 != null) {
            p3.writeInt(1);
            v0_1.writeToParcel(p3, p4);
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.event);
        return;
    }
}
