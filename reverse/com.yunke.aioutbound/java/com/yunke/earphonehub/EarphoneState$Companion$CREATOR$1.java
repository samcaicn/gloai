package com.yunke.earphonehub;
public final class EarphoneState$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public EarphoneState$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.EarphoneState createFromParcel(android.os.Parcel p19)
    {
        p19.getClass();
        int v1_1 = p19.readInt();
        int v3_1 = (p19.dataPosition() + p19.readInt());
        com.yunke.earphonehub.ParcelReader v2_0 = new com.yunke.earphonehub.ParcelReader(p19, v1_1, v3_1);
        int v1_0 = 0;
        int v5 = v2_0.int(0);
        String v8_0 = com.yunke.earphonehub.ParcelReader.bool$default(v2_0, 0, 1, 0);
        String v7_1 = com.yunke.earphonehub.ParcelReader.string$default(v2_0, 0, 1, 0);
        int v9_0 = v8_0;
        String v8_1 = v2_0.stringOrNull();
        int v11_0 = v9_0;
        int v9_1 = v2_0.int(-1);
        int v12_0 = v2_0.int(-1);
        int v13_0 = v11_0;
        int v11_1 = v2_0.int(-1);
        boolean v14_0 = v12_0;
        int v12_1 = v2_0.int(-1);
        int v15_0 = v13_0;
        int v13_1 = v2_0.int(-1);
        int v10_1 = v14_0;
        boolean v14_1 = com.yunke.earphonehub.ParcelReader.bool$default(v2_0, 0, 1, 0);
        if (v14_1) {
            v1_0 = -1;
        }
        com.yunke.earphonehub.EarphoneState v4_2 = new com.yunke.earphonehub.EarphoneState(v5, v15_0, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v2_0.int(v1_0), com.yunke.earphonehub.ParcelReader.long$default(v2_0, 0, 1, 0));
        p19.setDataPosition(v3_1);
        return v4_2;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.EarphoneState[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.EarphoneState[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
