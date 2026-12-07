package com.yunke.phonebridge;
public abstract class IAudioDataCallback$Stub extends android.os.Binder implements com.yunke.phonebridge.IAudioDataCallback {
    private static final String DESCRIPTOR = "com.yunke.phonebridge.IAudioDataCallback";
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

    public static com.yunke.phonebridge.IAudioDataCallback getDefaultImpl()
    {
        return com.yunke.phonebridge.IAudioDataCallback$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(com.yunke.phonebridge.IAudioDataCallback p1)
    {
        if (com.yunke.phonebridge.IAudioDataCallback$Stub$Proxy.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        } else {
            if (p1 == 0) {
                return 0;
            } else {
                com.yunke.phonebridge.IAudioDataCallback$Stub$Proxy.sDefaultImpl = p1;
                return 1;
            }
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if (p4 == 1) {
            p5.enforceInterface("com.yunke.phonebridge.IAudioDataCallback");
            this.onAudioDataReceived(p5.createByteArray());
            p6.writeNoException();
            return 1;
        } else {
            if (p4 == 1598968902) {
                p6.writeString("com.yunke.phonebridge.IAudioDataCallback");
                return 1;
            } else {
                return super.onTransact(p4, p5, p6, p7);
            }
        }
    }
}
