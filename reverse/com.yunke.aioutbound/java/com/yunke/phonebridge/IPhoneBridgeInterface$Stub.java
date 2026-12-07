package com.yunke.phonebridge;
public abstract class IPhoneBridgeInterface$Stub extends android.os.Binder implements com.yunke.phonebridge.IPhoneBridgeInterface {
    static final int TRANSACTION_registerCallback = 2;
    static final int TRANSACTION_restartAudioInjection = 9;
    static final int TRANSACTION_sendAudioData = 1;
    static final int TRANSACTION_setAiAmbientPaused = 8;
    static final int TRANSACTION_startPhoneBridge = 4;
    static final int TRANSACTION_startPhoneBridgeCustom = 5;
    static final int TRANSACTION_startPhoneBridgeCustomV2 = 6;
    static final int TRANSACTION_stopPhoneBridge = 7;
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

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p11, android.os.Parcel p12, android.os.Parcel p13, int p14)
    {
        if ((p11 >= 1) && (p11 <= 16777215)) {
            p12.enforceInterface("com.yunke.phonebridge.IPhoneBridgeInterface");
        }
        if (p11 != 1598968902) {
            int v2_1 = 0;
            switch (p11) {
                case 1:
                    this.sendAudioData(p12.createByteArray());
                    p13.writeNoException();
                    break;
                case 2:
                    this.registerCallback(com.yunke.phonebridge.IAudioDataCallback$Stub.asInterface(p12.readStrongBinder()));
                    p13.writeNoException();
                    break;
                case 3:
                    this.unregisterCallback(com.yunke.phonebridge.IAudioDataCallback$Stub.asInterface(p12.readStrongBinder()));
                    p13.writeNoException();
                    break;
                case 4:
                    this.startPhoneBridge(p12.readInt(), p12.readInt());
                    p13.writeNoException();
                    break;
                case 5:
                    this.startPhoneBridgeCustom(p12.readInt(), p12.readInt(), p12.readInt(), p12.readInt(), p12.readInt(), p12.readInt());
                    p13.writeNoException();
                    break;
                case 6:
                    int v1_1 = p12.readInt();
                    int v2_2 = p12.readInt();
                    int v3_0 = p12.readInt();
                    int v4_1 = p12.readInt();
                    int v5_1 = p12.readInt();
                    int v7 = 0;
                    int v6_1 = p12.readInt();
                    if (p12.readInt() != 0) {
                        v7 = 1;
                    }
                    this.startPhoneBridgeCustomV2(v1_1, v2_2, v3_0, v4_1, v5_1, v6_1, v7);
                    p13.writeNoException();
                    break;
                case 7:
                    this.stopPhoneBridge();
                    p13.writeNoException();
                    break;
                case 8:
                    if (p12.readInt() != 0) {
                        v2_1 = 1;
                    }
                    this.setAiAmbientPaused(v2_1);
                    p13.writeNoException();
                    break;
                case 9:
                    com.yunke.phonebridge.IPhoneBridgeInterface$Stub v0_0 = this.restartAudioInjection();
                    p13.writeNoException();
                    p13.writeInt(v0_0);
                    break;
                default:
                    return super.onTransact(p11, p12, p13, p14);
            }
            return 1;
        } else {
            p13.writeString("com.yunke.phonebridge.IPhoneBridgeInterface");
            return 1;
        }
    }
}
