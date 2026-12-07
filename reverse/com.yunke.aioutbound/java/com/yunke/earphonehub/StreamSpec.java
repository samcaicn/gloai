package com.yunke.earphonehub;
public final class StreamSpec implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.StreamSpec$Companion Companion = None;
    private static final int VERSION = 1;
    private final int channels;
    private final int format;
    private final int recordType;

    static StreamSpec()
    {
        com.yunke.earphonehub.StreamSpec.Companion = new com.yunke.earphonehub.StreamSpec$Companion(0);
        com.yunke.earphonehub.StreamSpec.CREATOR = new com.yunke.earphonehub.StreamSpec$Companion$CREATOR$1();
        return;
    }

    public StreamSpec(int p1, int p2, int p3)
    {
        this.recordType = p1;
        this.channels = p2;
        this.format = p3;
        return;
    }

    public synthetic StreamSpec(int p1, int p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.earphonehub.StreamSpec copy$default(com.yunke.earphonehub.StreamSpec p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.recordType;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.channels;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.format;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.recordType;
    }

    public final int component2()
    {
        return this.channels;
    }

    public final int component3()
    {
        return this.format;
    }

    public final com.yunke.earphonehub.StreamSpec copy(int p1, int p2, int p3)
    {
        this = new com.yunke.earphonehub.StreamSpec;
        this(p1, p2, p3);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.earphonehub.StreamSpec)) {
                if (this.recordType == ((com.yunke.earphonehub.StreamSpec) p5).recordType) {
                    if (this.channels == ((com.yunke.earphonehub.StreamSpec) p5).channels) {
                        if (this.format == ((com.yunke.earphonehub.StreamSpec) p5).format) {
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

    public final int getChannels()
    {
        return this.channels;
    }

    public final int getFormat()
    {
        return this.format;
    }

    public final int getRecordType()
    {
        return this.recordType;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.format) + s12.c(this.channels, (Integer.hashCode(this.recordType) * 31), 31));
    }

    public String toString()
    {
        return ee.j(ee.o("StreamSpec(recordType=", this.recordType, this.channels, ", channels=", ", format="), this.format, ")");
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        p3.getClass();
        p3.writeInt(1);
        int v4_2 = p3.dataPosition();
        p3.writeInt(0);
        int v0_1 = p3.dataPosition();
        p3.writeInt(this.recordType);
        p3.writeInt(this.channels);
        p3.writeInt(this.format);
        int v2_2 = p3.dataPosition();
        p3.setDataPosition(v4_2);
        p3.writeInt((v2_2 - v0_1));
        p3.setDataPosition(v2_2);
        return;
    }
}
