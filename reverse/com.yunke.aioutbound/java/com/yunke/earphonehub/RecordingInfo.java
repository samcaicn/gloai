package com.yunke.earphonehub;
public final class RecordingInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.RecordingInfo$Companion Companion = None;
    private static final int VERSION = 1;
    private final boolean ownedByMe;
    private final int reason;
    private final int state;
    private final int type;

    static RecordingInfo()
    {
        com.yunke.earphonehub.RecordingInfo.Companion = new com.yunke.earphonehub.RecordingInfo$Companion(0);
        com.yunke.earphonehub.RecordingInfo.CREATOR = new com.yunke.earphonehub.RecordingInfo$Companion$CREATOR$1();
        return;
    }

    public RecordingInfo(int p1, int p2, boolean p3, int p4)
    {
        this.type = p1;
        this.state = p2;
        this.ownedByMe = p3;
        this.reason = p4;
        return;
    }

    public static synthetic com.yunke.earphonehub.RecordingInfo copy$default(com.yunke.earphonehub.RecordingInfo p0, int p1, int p2, boolean p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.state;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.ownedByMe;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.reason;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.type;
    }

    public final int component2()
    {
        return this.state;
    }

    public final boolean component3()
    {
        return this.ownedByMe;
    }

    public final int component4()
    {
        return this.reason;
    }

    public final com.yunke.earphonehub.RecordingInfo copy(int p1, int p2, boolean p3, int p4)
    {
        this = new com.yunke.earphonehub.RecordingInfo;
        this(p1, p2, p3, p4);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.earphonehub.RecordingInfo)) {
                if (this.type == ((com.yunke.earphonehub.RecordingInfo) p5).type) {
                    if (this.state == ((com.yunke.earphonehub.RecordingInfo) p5).state) {
                        if (this.ownedByMe == ((com.yunke.earphonehub.RecordingInfo) p5).ownedByMe) {
                            if (this.reason == ((com.yunke.earphonehub.RecordingInfo) p5).reason) {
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

    public final boolean getOwnedByMe()
    {
        return this.ownedByMe;
    }

    public final int getReason()
    {
        return this.reason;
    }

    public final int getState()
    {
        return this.state;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.reason) + qq0.c(s12.c(this.state, (Integer.hashCode(this.type) * 31), 31), 31, this.ownedByMe));
    }

    public String toString()
    {
        boolean v2 = this.ownedByMe;
        String v6_3 = this.reason;
        StringBuilder v0_1 = ee.o("RecordingInfo(type=", this.type, this.state, ", state=", ", ownedByMe=");
        v0_1.append(v2);
        v0_1.append(", reason=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        p3.getClass();
        p3.writeInt(1);
        int v4_2 = p3.dataPosition();
        p3.writeInt(0);
        int v0_1 = p3.dataPosition();
        p3.writeInt(this.type);
        p3.writeInt(this.state);
        com.yunke.earphonehub.VersionedParcelKt.writeBool(p3, this.ownedByMe);
        p3.writeInt(this.reason);
        int v2_2 = p3.dataPosition();
        p3.setDataPosition(v4_2);
        p3.writeInt((v2_2 - v0_1));
        p3.setDataPosition(v2_2);
        return;
    }
}
