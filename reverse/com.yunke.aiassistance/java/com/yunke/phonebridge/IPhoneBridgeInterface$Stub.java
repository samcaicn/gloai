package com.yunke.phonebridge;
public abstract class IPhoneBridgeInterface$Stub extends android.os.Binder implements com.yunke.phonebridge.IPhoneBridgeInterface {
    static final int TRANSACTION_flushAudioTrack = 11;
    static final int TRANSACTION_isSupportDevice = 10;
    static final int TRANSACTION_registerCallback = 2;
    static final int TRANSACTION_restartAudioInjection = 9;
    static final int TRANSACTION_sendAudioData = 1;
    static final int TRANSACTION_setAiAmbientPaused = 8;
    static final int TRANSACTION_setModelChannelConfig = 12;
    static final int TRANSACTION_setNotSupportAmbientModel = 13;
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
                    String v1_7 = p12.readInt();
                    int v2_2 = p12.readInt();
                    int v3_3 = p12.readInt();
                    int v4_2 = p12.readInt();
                    int v5_1 = p12.readInt();
                    int v7 = 0;
                    int v6_1 = p12.readInt();
                    if (p12.readInt() != 0) {
                        v7 = 1;
                    }
                    this.startPhoneBridgeCustomV2(v1_7, v2_2, v3_3, v4_2, v5_1, v6_1, v7);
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
                    String v1_5 = this.restartAudioInjection();
                    p13.writeNoException();
                    p13.writeInt(v1_5);
                    break;
                case 10:
                    String v1_4 = this.isSupportDevice();
                    p13.writeNoException();
                    p13.writeInt(v1_4);
                    break;
                case 11:
                    this.flushAudioTrack();
                    p13.writeNoException();
                    break;
                case 12:
                    String v1_3 = p12.readString();
                    int v4_0 = p12.readInt();
                    if (p12.readInt() != 0) {
                        v2_1 = 1;
                    }
                    this.setModelChannelConfig(v1_3, v4_0, v2_1);
                    p13.writeNoException();
                    break;
                case 13:
                    String v1_2 = p12.readString();
                    if (p12.readInt() != 0) {
                        v2_1 = 1;
                    }
                    this.setNotSupportAmbientModel(v1_2, v2_1);
                    p13.writeNoException();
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
