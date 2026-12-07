package com.yunke.earphonehub;
public final class StreamResult implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.StreamResult$Companion Companion = None;
    private static final int VERSION = 1;
    private final com.yunke.earphonehub.RequestResult result;
    private final android.os.ParcelFileDescriptor stream;

    static StreamResult()
    {
        com.yunke.earphonehub.StreamResult.Companion = new com.yunke.earphonehub.StreamResult$Companion(0);
        com.yunke.earphonehub.StreamResult.CREATOR = new com.yunke.earphonehub.StreamResult$Companion$CREATOR$1();
        return;
    }

    public StreamResult(com.yunke.earphonehub.RequestResult p1, android.os.ParcelFileDescriptor p2)
    {
        p1.getClass();
        this.result = p1;
        this.stream = p2;
        return;
    }

    public static synthetic com.yunke.earphonehub.StreamResult copy$default(com.yunke.earphonehub.StreamResult p0, com.yunke.earphonehub.RequestResult p1, android.os.ParcelFileDescriptor p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.result;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.stream;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.earphonehub.RequestResult component1()
    {
        return this.result;
    }

    public final android.os.ParcelFileDescriptor component2()
    {
        return this.stream;
    }

    public final com.yunke.earphonehub.StreamResult copy(com.yunke.earphonehub.RequestResult p1, android.os.ParcelFileDescriptor p2)
    {
        p1.getClass();
        this = new com.yunke.earphonehub.StreamResult;
        this(p1, p2);
        return this;
    }

    public int describeContents()
    {
        if (this.stream == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.earphonehub.StreamResult)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.result, ((com.yunke.earphonehub.StreamResult) p5).result)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.stream, ((com.yunke.earphonehub.StreamResult) p5).stream)) {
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

    public final com.yunke.earphonehub.RequestResult getResult()
    {
        return this.result;
    }

    public final android.os.ParcelFileDescriptor getStream()
    {
        return this.stream;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.result.hashCode() * 31);
        int v1_1 = this.stream;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.result;
        String v3_1 = this.stream;
        StringBuilder v1_1 = new StringBuilder("StreamResult(result=");
        v1_1.append(v0_0);
        v1_1.append(", stream=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        p4.getClass();
        p4.writeInt(1);
        int v0_1 = p4.dataPosition();
        p4.writeInt(0);
        int v1_1 = p4.dataPosition();
        this.result.writeToParcel(p4, p5);
        p4.writeTypedObject(this.stream, p5);
        int v3_2 = p4.dataPosition();
        p4.setDataPosition(v0_1);
        p4.writeInt((v3_2 - v1_1));
        p4.setDataPosition(v3_2);
        return;
    }
}
