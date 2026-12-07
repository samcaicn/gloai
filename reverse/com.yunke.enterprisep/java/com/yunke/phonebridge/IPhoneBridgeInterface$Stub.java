package com.yunke.phonebridge;
public abstract class IPhoneBridgeInterface$Stub extends android.os.Binder implements com.yunke.phonebridge.IPhoneBridgeInterface {
    private static final String DESCRIPTOR = "com.yunke.phonebridge.IPhoneBridgeInterface";
    static final int TRANSACTION_registerCallback = 2;
    static final int TRANSACTION_sendAudioData = 1;
    static final int TRANSACTION_startPhoneBridge = 4;
    static final int TRANSACTION_startPhoneBridgeCustom = 5;
    static final int TRANSACTION_stopPhoneBridge = 6;
    static final int TRANSACTION_unregisterCallback = 3;

    public IPhoneBridgeInterface$Stub()
    {
        this.attachInterface(this, "com.yunke.phonebridge.IPhoneBridgeInterface");
        return;
    }

    public static com.yunke.phonebridge.IPhoneBridgeInterface asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.phonebridge.IPhoneBridgeInterface v0_2 = p2.queryLocalInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.phonebridge.IPhoneBridgeInterface))) {
                return new com.yunke.phonebridge.IPhoneBridgeInterface$Stub$Proxy(p2);
            } else {
                return ((com.yunke.phonebridge.IPhoneBridgeInterface) v0_2);
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.phonebridge.IPhoneBridgeInterface getDefaultImpl()
    {
        return com.yunke.phonebridge.IPhoneBridgeInterface$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(com.yunke.phonebridge.IPhoneBridgeInterface p1)
    {
        if (com.yunke.phonebridge.IPhoneBridgeInterface$Stub$Proxy.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        } else {
            if (p1 == 0) {
                return 0;
            } else {
                com.yunke.phonebridge.IPhoneBridgeInterface$Stub$Proxy.sDefaultImpl = p1;
                return 1;
            }
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p10, android.os.Parcel p11, android.os.Parcel p12, int p13)
    {
        if (p10 == 1598968902) {
            p12.writeString("com.yunke.phonebridge.IPhoneBridgeInterface");
            return 1;
        } else {
            switch (p10) {
                case 1:
                    p11.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
                    this.sendAudioData(p11.createByteArray());
                    p12.writeNoException();
                    return 1;
                case 2:
                    p11.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
                    this.registerCallback(com.yunke.phonebridge.IAudioDataCallback$Stub.asInterface(p11.readStrongBinder()));
                    p12.writeNoException();
                    return 1;
                case 3:
                    p11.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
                    this.unregisterCallback(com.yunke.phonebridge.IAudioDataCallback$Stub.asInterface(p11.readStrongBinder()));
                    p12.writeNoException();
                    return 1;
                case 4:
                    p11.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
                    this.startPhoneBridge(p11.readInt(), p11.readInt());
                    p12.writeNoException();
                    return 1;
                case 5:
                    p11.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
                    this.startPhoneBridgeCustom(p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt(), p11.readInt());
                    p12.writeNoException();
                    return 1;
                case 6:
                    p11.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
                    this.stopPhoneBridge();
                    p12.writeNoException();
                    return 1;
                default:
                    return super.onTransact(p10, p11, p12, p13);
            }
        }
    }
}
