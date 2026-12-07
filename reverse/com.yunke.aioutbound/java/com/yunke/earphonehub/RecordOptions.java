package com.yunke.earphonehub;
public final class RecordOptions implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.RecordOptions$Companion Companion = None;
    private static final int VERSION = 1;
    private final int type;

    static RecordOptions()
    {
        com.yunke.earphonehub.RecordOptions.Companion = new com.yunke.earphonehub.RecordOptions$Companion(0);
        com.yunke.earphonehub.RecordOptions.CREATOR = new com.yunke.earphonehub.RecordOptions$Companion$CREATOR$1();
        return;
    }

    public RecordOptions(int p1)
    {
        this.type = p1;
        return;
    }

    public static synthetic com.yunke.earphonehub.RecordOptions copy$default(com.yunke.earphonehub.RecordOptions p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.type;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.type;
    }

    public final com.yunke.earphonehub.RecordOptions copy(int p1)
    {
        this = new com.yunke.earphonehub.RecordOptions;
        this(p1);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.earphonehub.RecordOptions)) {
                if (this.type == ((com.yunke.earphonehub.RecordOptions) p4).type) {
                    return 1;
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

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.type);
    }

    public String toString()
    {
        return qq0.f(this.type, "RecordOptions(type=", ")");
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        p2.getClass();
        p2.writeInt(1);
        int v3_2 = p2.dataPosition();
        p2.writeInt(0);
        int v0_1 = p2.dataPosition();
        p2.writeInt(this.type);
        int v1_1 = p2.dataPosition();
        p2.setDataPosition(v3_2);
        p2.writeInt((v1_1 - v0_1));
        p2.setDataPosition(v1_1);
        return;
    }
}
