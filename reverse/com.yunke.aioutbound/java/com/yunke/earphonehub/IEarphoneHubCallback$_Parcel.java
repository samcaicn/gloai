package com.yunke.earphonehub;
public class IEarphoneHubCallback$_Parcel {

    public IEarphoneHubCallback$_Parcel()
    {
        return;
    }

    public static bridge synthetic Object a(android.os.Parcel p0, android.os.Parcelable$Creator p1)
    {
        return com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.readTypedObject(p0, p1);
    }

    public static bridge synthetic void b(android.os.Parcel p1, android.os.Parcelable p2)
    {
        com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.writeTypedObject(p1, p2, 0);
        return;
    }

    private static Object readTypedObject(android.os.Parcel p1, android.os.Parcelable$Creator p2)
    {
        if (p1.readInt() == 0) {
            return 0;
        } else {
            return p2.createFromParcel(p1);
        }
    }

    private static void writeTypedObject(android.os.Parcel p1, android.os.Parcelable p2, int p3)
    {
        if (p2 == 0) {
            p1.writeInt(0);
            return;
        } else {
            p1.writeInt(1);
            p2.writeToParcel(p1, p3);
            return;
        }
    }
}
