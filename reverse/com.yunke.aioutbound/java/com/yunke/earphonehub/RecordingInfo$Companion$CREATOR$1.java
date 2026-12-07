package com.yunke.earphonehub;
public final class RecordingInfo$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public RecordingInfo$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.RecordingInfo createFromParcel(android.os.Parcel p9)
    {
        p9.getClass();
        com.yunke.earphonehub.RecordingInfo v8_1 = p9.readInt();
        int v1_1 = (p9.dataPosition() + p9.readInt());
        int v0_3 = new com.yunke.earphonehub.ParcelReader(p9, v8_1, v1_1);
        com.yunke.earphonehub.RecordingInfo v8_0 = new com.yunke.earphonehub.RecordingInfo;
        v8_0(com.yunke.earphonehub.ParcelReader.int$default(v0_3, 0, 1, 0), v0_3.int(0), com.yunke.earphonehub.ParcelReader.bool$default(v0_3, 0, 1, 0), com.yunke.earphonehub.ParcelReader.int$default(v0_3, 0, 1, 0));
        p9.setDataPosition(v1_1);
        return v8_0;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.RecordingInfo[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.RecordingInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
