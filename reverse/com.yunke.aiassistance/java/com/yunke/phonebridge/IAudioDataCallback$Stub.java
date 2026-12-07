package com.yunke.phonebridge;
public abstract class IAudioDataCallback$Stub extends android.os.Binder implements com.yunke.phonebridge.IAudioDataCallback {
    static final int TRANSACTION_getCallbackId = 4;
    static final int TRANSACTION_getReceivedSampleRate = 3;
    static final int TRANSACTION_getReceivedSource = 2;
    static final int TRANSACTION_onAudioDataReceived = 1;

    public IAudioDataCallback$Stub()
    {
        this.attachInterface(this, "com.yunke.phonebridge.IAudioDataCallback");
        return;
    }

    public static com.yunke.phonebridge.IAudioDataCallback asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.phonebridge.IAudioDataCallback v0_2 = p2.queryLocalInterface("com.yunke.phonebridge.IAudioDataCallback");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.phonebridge.IAudioDataCallback))) {
                return new com.yunke.phonebridge.IAudioDataCallback$Stub$Proxy(p2);
            } else {
                return ((com.yunke.phonebridge.IAudioDataCallback) v0_2);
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
            p5.enforceInterface("com.yunke.phonebridge.IAudioDataCallback");
        }
        if (p4 != 1598968902) {
            if (p4 == 1) {
                this.onAudioDataReceived(p5.createByteArray());
                p6.writeNoException();
            } else {
                if (p4 == 2) {
                    String v4_2 = this.getReceivedSource();
                    p6.writeNoException();
                    p6.writeInt(v4_2);
                } else {
                    if (p4 == 3) {
                        String v4_3 = this.getReceivedSampleRate();
                        p6.writeNoException();
                        p6.writeInt(v4_3);
                    } else {
                        if (p4 == 4) {
                            String v4_4 = this.getCallbackId();
                            p6.writeNoException();
                            p6.writeString(v4_4);
                        } else {
                            return super.onTransact(p4, p5, p6, p7);
                        }
                    }
                }
            }
            return 1;
        } else {
            p6.writeString("com.yunke.phonebridge.IAudioDataCallback");
            return 1;
        }
    }
}
