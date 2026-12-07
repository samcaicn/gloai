package com.yunke.earphonehub;
public final class VersionedParcelKt {

    public static final Object readVersioned(android.os.Parcel p3, kotlin.jvm.functions.Function1 p4)
    {
        p3.getClass();
        p4.getClass();
        int v0 = p3.readInt();
        int v2_1 = (p3.dataPosition() + p3.readInt());
        Object v4_1 = p4.invoke(new com.yunke.earphonehub.ParcelReader(p3, v0, v2_1));
        p3.setDataPosition(v2_1);
        return v4_1;
    }

    public static final void writeBool(android.os.Parcel p0, boolean p1)
    {
        p0.getClass();
        p0.writeInt(p1);
        return;
    }

    public static final void writeVersioned(android.os.Parcel p1, int p2, kotlin.jvm.functions.Function1 p3)
    {
        p1.getClass();
        p3.getClass();
        p1.writeInt(p2);
        int v2_2 = p1.dataPosition();
        p1.writeInt(0);
        int v0_1 = p1.dataPosition();
        p3.invoke(p1);
        int v3_1 = p1.dataPosition();
        p1.setDataPosition(v2_2);
        p1.writeInt((v3_1 - v0_1));
        p1.setDataPosition(v3_1);
        return;
    }
}
