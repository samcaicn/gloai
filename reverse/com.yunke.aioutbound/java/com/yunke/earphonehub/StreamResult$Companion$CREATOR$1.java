package com.yunke.earphonehub;
public final class StreamResult$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public StreamResult$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.StreamResult createFromParcel(android.os.Parcel p5)
    {
        int v0_0;
        p5.getClass();
        com.yunke.earphonehub.StreamResult v4_1 = p5.readInt();
        int v1_1 = (p5.dataPosition() + p5.readInt());
        int v0_5 = new com.yunke.earphonehub.ParcelReader(p5, v4_1, v1_1);
        com.yunke.earphonehub.StreamResult v4_0 = new com.yunke.earphonehub.StreamResult;
        com.yunke.earphonehub.RequestResult v2_1 = com.yunke.earphonehub.RequestResult.CREATOR.createFromParcel(v0_5.getParcel());
        v2_1.getClass();
        if (!v0_5.hasMore()) {
            v0_0 = 0;
        } else {
            v0_0 = ((android.os.ParcelFileDescriptor) v0_5.getParcel().readTypedObject(android.os.ParcelFileDescriptor.CREATOR));
        }
        v4_0(((com.yunke.earphonehub.RequestResult) v2_1), v0_0);
        p5.setDataPosition(v1_1);
        return v4_0;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.StreamResult[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.StreamResult[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
