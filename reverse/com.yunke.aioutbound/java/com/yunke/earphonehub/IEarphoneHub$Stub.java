package com.yunke.earphonehub;
public abstract class IEarphoneHub$Stub extends android.os.Binder implements com.yunke.earphonehub.IEarphoneHub {
    static final int TRANSACTION_abandonButtonFocus = 12;
    static final int TRANSACTION_closeAudioStream = 10;
    static final int TRANSACTION_closeSession = 4;
    static final int TRANSACTION_getApiVersion = 1;
    static final int TRANSACTION_getAvailability = 6;
    static final int TRANSACTION_getCapabilities = 2;
    static final int TRANSACTION_getState = 5;
    static final int TRANSACTION_openAudioStream = 9;
    static final int TRANSACTION_openSession = 3;
    static final int TRANSACTION_releaseRecording = 8;
    static final int TRANSACTION_requestButtonFocus = 11;
    static final int TRANSACTION_requestRecording = 7;

    public IEarphoneHub$Stub()
    {
        this.attachInterface(this, "com.yunke.earphonehub.IEarphoneHub");
        return;
    }

    public static com.yunke.earphonehub.IEarphoneHub asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.earphonehub.IEarphoneHub v0_2 = p2.queryLocalInterface("com.yunke.earphonehub.IEarphoneHub");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.earphonehub.IEarphoneHub))) {
                return new com.yunke.earphonehub.IEarphoneHub$Stub$Proxy(p2);
            } else {
                return ((com.yunke.earphonehub.IEarphoneHub) v0_2);
            }
        } else {
            return 0;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if ((p4 >= 1) && (p4 <= 16777215)) {
            p5.enforceInterface("com.yunke.earphonehub.IEarphoneHub");
        }
        if (p4 != 1598968902) {
            switch (p4) {
                case 1:
                    com.yunke.earphonehub.RequestResult v3_9 = this.getApiVersion();
                    p6.writeNoException();
                    p6.writeInt(v3_9);
                    return 1;
                case 2:
                    com.yunke.earphonehub.RequestResult v3_8 = this.getCapabilities();
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_8, 1);
                    return 1;
                case 3:
                    com.yunke.earphonehub.RequestResult v3_7 = this.openSession(p5.readString(), p5.readInt(), p5.createStringArray(), com.yunke.earphonehub.IEarphoneHubCallback$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_7, 1);
                    return 1;
                case 4:
                    this.closeSession(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 5:
                    com.yunke.earphonehub.RequestResult v3_6 = this.getState(p5.readString());
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_6, 1);
                    return 1;
                case 6:
                    com.yunke.earphonehub.RequestResult v3_5 = this.getAvailability(p5.readString());
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_5, 1);
                    return 1;
                case 7:
                    com.yunke.earphonehub.RequestResult v3_4 = this.requestRecording(p5.readString(), ((com.yunke.earphonehub.RecordOptions) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(p5, com.yunke.earphonehub.RecordOptions.CREATOR)));
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_4, 1);
                    return 1;
                case 8:
                    this.releaseRecording(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 9:
                    com.yunke.earphonehub.RequestResult v3_3 = this.openAudioStream(p5.readString(), ((com.yunke.earphonehub.StreamSpec) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(p5, com.yunke.earphonehub.StreamSpec.CREATOR)));
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_3, 1);
                    return 1;
                case 10:
                    this.closeAudioStream(p5.readString(), p5.readInt());
                    p6.writeNoException();
                    return 1;
                case 11:
                    com.yunke.earphonehub.RequestResult v3_2 = this.requestButtonFocus(p5.readString());
                    p6.writeNoException();
                    com.yunke.earphonehub.IEarphoneHub$_Parcel.b(p6, v3_2, 1);
                    return 1;
                case 12:
                    this.abandonButtonFocus(p5.readString());
                    p6.writeNoException();
                    return 1;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
        } else {
            p6.writeString("com.yunke.earphonehub.IEarphoneHub");
            return 1;
        }
    }
}
