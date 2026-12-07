package com.yunke.earphonehub;
public final class ParcelReader {
    private final int end;
    private final android.os.Parcel parcel;
    private final int version;

    public ParcelReader(android.os.Parcel p1, int p2, int p3)
    {
        p1.getClass();
        this.parcel = p1;
        this.version = p2;
        this.end = p3;
        return;
    }

    public static synthetic boolean bool$default(com.yunke.earphonehub.ParcelReader p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.bool(p1);
    }

    public static synthetic int int$default(com.yunke.earphonehub.ParcelReader p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.int(p1);
    }

    public static synthetic long long$default(com.yunke.earphonehub.ParcelReader p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.long(p1);
    }

    public static synthetic String string$default(com.yunke.earphonehub.ParcelReader p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        return p0.string(p1);
    }

    public final boolean bool(boolean p2)
    {
        if (!this.hasMore()) {
            return p2;
        } else {
            if (this.parcel.readInt() == 0) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final android.os.Parcel getParcel()
    {
        return this.parcel;
    }

    public final int getVersion()
    {
        return this.version;
    }

    public final boolean hasMore()
    {
        if (this.parcel.dataPosition() >= this.end) {
            return 0;
        } else {
            return 1;
        }
    }

    public final int int(int p2)
    {
        if (!this.hasMore()) {
            return p2;
        } else {
            return this.parcel.readInt();
        }
    }

    public final long long(long p2)
    {
        if (!this.hasMore()) {
            return p2;
        } else {
            return this.parcel.readLong();
        }
    }

    public final String string(String p2)
    {
        p2.getClass();
        if (this.hasMore()) {
            String v1_2 = this.parcel.readString();
            if (v1_2 != null) {
                return v1_2;
            }
        }
        return p2;
    }

    public final java.util.List stringList()
    {
        if (!this.hasMore()) {
            return kotlin.collections.CollectionsKt.emptyList();
        } else {
            java.util.List v1_1 = this.parcel.createStringArrayList();
            if (v1_1 == null) {
                v1_1 = kotlin.collections.CollectionsKt.emptyList();
            }
            return v1_1;
        }
    }

    public final String stringOrNull()
    {
        if (!this.hasMore()) {
            return 0;
        } else {
            return this.parcel.readString();
        }
    }
}
