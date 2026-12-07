package com.yunke.stream;
public abstract class IPhoneStreamService$Stub extends android.os.Binder implements com.yunke.stream.IPhoneStreamService {
    static final int TRANSACTION_onAudioData = 3;
    static final int TRANSACTION_onAudioDataWithDirection = 4;
    static final int TRANSACTION_onCallEnd = 2;
    static final int TRANSACTION_onCallStart = 1;

    public IPhoneStreamService$Stub()
    {
        this.attachInterface(this, "com.yunke.stream.IPhoneStreamService");
        return;
    }

    public static com.yunke.stream.IPhoneStreamService asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.stream.IPhoneStreamService v0_2 = p2.queryLocalInterface("com.yunke.stream.IPhoneStreamService");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.stream.IPhoneStreamService))) {
                return new com.yunke.stream.IPhoneStreamService$Stub$Proxy(p2);
            } else {
                return ((com.yunke.stream.IPhoneStreamService) v0_2);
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
            p5.enforceInterface("com.yunke.stream.IPhoneStreamService");
        }
        if (p4 != 1598968902) {
            if (p4 == 1) {
                this.onCallStart(p5.readString(), p5.readString(), p5.readString());
                p6.writeNoException();
            } else {
                if (p4 == 2) {
                    this.onCallEnd(p5.readString(), p5.readString());
                    p6.writeNoException();
                } else {
                    if (p4 == 3) {
                        this.onAudioData(p5.createByteArray(), p5.readInt(), p5.readInt());
                        p6.writeNoException();
                    } else {
                        if (p4 == 4) {
                            this.onAudioDataWithDirection(p5.createByteArray(), p5.readInt(), p5.readInt(), p5.readString());
                            p6.writeNoException();
                        } else {
                            return super.onTransact(p4, p5, p6, p7);
                        }
                    }
                }
            }
            return 1;
        } else {
            p6.writeString("com.yunke.stream.IPhoneStreamService");
            return 1;
        }
    }
}
