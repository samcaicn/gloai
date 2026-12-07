package com.yunke.api.live.model;
public final class PasterPlayMode implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.api.live.model.PasterPlayMode$Companion Companion = None;
    public static final int MODE_MANUAL_INTERVAL = 1;
    public static final int MODE_WITH_MEDIA;
    private int intervalMinute;
    private final int mode;

    static PasterPlayMode()
    {
        com.yunke.api.live.model.PasterPlayMode.Companion = new com.yunke.api.live.model.PasterPlayMode$Companion(0);
        com.yunke.api.live.model.PasterPlayMode.CREATOR = new com.yunke.api.live.model.PasterPlayMode$Creator();
        return;
    }

    public PasterPlayMode()
    {
        this(0, 0, 3, 0);
        return;
    }

    public PasterPlayMode(int p1, int p2)
    {
        this.mode = p1;
        this.intervalMinute = p2;
        return;
    }

    public synthetic PasterPlayMode(int p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = 5;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.api.live.model.PasterPlayMode copy$default(com.yunke.api.live.model.PasterPlayMode p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.mode;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.intervalMinute;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.mode;
    }

    public final int component2()
    {
        return this.intervalMinute;
    }

    public final com.yunke.api.live.model.PasterPlayMode copy(int p1, int p2)
    {
        this = new com.yunke.api.live.model.PasterPlayMode;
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
            if ((p5 instanceof com.yunke.api.live.model.PasterPlayMode)) {
                if (this.mode == ((com.yunke.api.live.model.PasterPlayMode) p5).mode) {
                    if (this.intervalMinute == ((com.yunke.api.live.model.PasterPlayMode) p5).intervalMinute) {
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

    public final int getIntervalMinute()
    {
        return this.intervalMinute;
    }

    public final int getMode()
    {
        return this.mode;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.mode) * 31) + Integer.hashCode(this.intervalMinute));
    }

    public final void setIntervalMinute(int p1)
    {
        this.intervalMinute = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.mode;
        String v3_1 = this.intervalMinute;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PasterPlayMode(mode=");
        v1_1.append(v0_0);
        v1_1.append(", intervalMinute=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.mode);
        p1.writeInt(this.intervalMinute);
        return;
    }
}
