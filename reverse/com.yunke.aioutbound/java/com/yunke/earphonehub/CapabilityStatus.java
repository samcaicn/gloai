package com.yunke.earphonehub;
public final class CapabilityStatus implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.CapabilityStatus$Companion Companion = None;
    private static final int VERSION = 1;
    private final int level;
    private final String message;
    private final int reason;
    private final long sinceMs;

    static CapabilityStatus()
    {
        com.yunke.earphonehub.CapabilityStatus.Companion = new com.yunke.earphonehub.CapabilityStatus$Companion(0);
        com.yunke.earphonehub.CapabilityStatus.CREATOR = new com.yunke.earphonehub.CapabilityStatus$Companion$CREATOR$1();
        return;
    }

    public CapabilityStatus(int p1, int p2, String p3, long p4)
    {
        p3.getClass();
        this.level = p1;
        this.reason = p2;
        this.message = p3;
        this.sinceMs = p4;
        return;
    }

    public synthetic CapabilityStatus(int p7, int p8, String p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = com.yunke.earphonehub.HubReason.INSTANCE.defaultMessage(p8);
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        this(p7, p8, p9, p10);
        return;
    }

    public static synthetic com.yunke.earphonehub.CapabilityStatus copy$default(com.yunke.earphonehub.CapabilityStatus p0, int p1, int p2, String p3, long p4, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.level;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.reason;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.sinceMs;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.level;
    }

    public final int component2()
    {
        return this.reason;
    }

    public final String component3()
    {
        return this.message;
    }

    public final long component4()
    {
        return this.sinceMs;
    }

    public final com.yunke.earphonehub.CapabilityStatus copy(int p1, int p2, String p3, long p4)
    {
        p3.getClass();
        return new com.yunke.earphonehub.CapabilityStatus(p1, p2, p3, p4);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.earphonehub.CapabilityStatus)) {
                if (this.level == ((com.yunke.earphonehub.CapabilityStatus) p6).level) {
                    if (this.reason == ((com.yunke.earphonehub.CapabilityStatus) p6).reason) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.earphonehub.CapabilityStatus) p6).message)) {
                            if (this.sinceMs == ((com.yunke.earphonehub.CapabilityStatus) p6).sinceMs) {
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

    public final int getLevel()
    {
        return this.level;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final int getReason()
    {
        return this.reason;
    }

    public final long getSinceMs()
    {
        return this.sinceMs;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.sinceMs) + ax3.b(s12.c(this.reason, (Integer.hashCode(this.level) * 31), 31), 31, this.message));
    }

    public final boolean isAvailable()
    {
        if (this.level != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v2 = this.message;
        long v3 = this.sinceMs;
        String v7_3 = ee.o("CapabilityStatus(level=", this.level, this.reason, ", reason=", ", message=");
        v7_3.append(v2);
        v7_3.append(", sinceMs=");
        v7_3.append(v3);
        v7_3.append(")");
        return v7_3.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        p4.getClass();
        p4.writeInt(1);
        int v5_2 = p4.dataPosition();
        p4.writeInt(0);
        int v0_1 = p4.dataPosition();
        p4.writeInt(this.level);
        p4.writeInt(this.reason);
        p4.writeString(this.message);
        p4.writeLong(this.sinceMs);
        int v3_1 = p4.dataPosition();
        p4.setDataPosition(v5_2);
        p4.writeInt((v3_1 - v0_1));
        p4.setDataPosition(v3_1);
        return;
    }
}
