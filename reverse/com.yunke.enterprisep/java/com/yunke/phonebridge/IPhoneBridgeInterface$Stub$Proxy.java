package com.yunke.phonebridge;
 class IPhoneBridgeInterface$Stub$Proxy implements com.yunke.phonebridge.IPhoneBridgeInterface {
    public static com.yunke.phonebridge.IPhoneBridgeInterface sDefaultImpl;
    private android.os.IBinder mRemote;

    public IPhoneBridgeInterface$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public String getInterfaceDescriptor()
    {
        return "com.yunke.phonebridge.IPhoneBridgeInterface";
    }

    public void registerCallback(com.yunke.phonebridge.IAudioDataCallback p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            com.yunke.phonebridge.IPhoneBridgeInterface v2_5;
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v2_5 = 0;
        } else {
            v2_5 = p6.asBinder();
        }
        v0.writeStrongBinder(v2_5);
        if ((this.mRemote.transact(2, v0, v1, 0)) || (com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl().registerCallback(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void sendAudioData(byte[] p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeByteArray(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(1, v0, v1, 0)) || (com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl().sendAudioData(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void startPhoneBridge(int p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(4, v0, v1, 0)) || (com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl().startPhoneBridge(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void startPhoneBridgeCustom(int p13, int p14, int p15, int p16, int p17, int p18)
    {
        android.os.Parcel v1 = android.os.Parcel.obtain();
        android.os.Parcel v2 = android.os.Parcel.obtain();
        try {
            v1.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v1.writeInt(p13);
            v1.writeInt(p14);
            v1.writeInt(p15);
            v1.writeInt(p16);
            v1.writeInt(p17);
            v1.writeInt(p18);
            try {
                if ((this.mRemote.transact(5, v1, v2, 0)) || (com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl() == null)) {
                    v2.readException();
                    v2.recycle();
                    v1.recycle();
                    return;
                } else {
                    com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl().startPhoneBridgeCustom(p13, p14, p15, p16, p17, p18);
                    v2.recycle();
                    v1.recycle();
                    return;
                }
            } catch (Throwable v0_0) {
                v2.recycle();
                v1.recycle();
                throw v0_0;
            }
        } catch (Throwable v0_0) {
        }
    }

    public void stopPhoneBridge()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
        } catch (com.yunke.phonebridge.IPhoneBridgeInterface v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(6, v0, v1, 0)) || (com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl().stopPhoneBridge();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void unregisterCallback(com.yunke.phonebridge.IAudioDataCallback p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            com.yunke.phonebridge.IPhoneBridgeInterface v2_5;
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v2_5 = 0;
        } else {
            v2_5 = p6.asBinder();
        }
        v0.writeStrongBinder(v2_5);
        if ((this.mRemote.transact(3, v0, v1, 0)) || (com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.phonebridge.IPhoneBridgeInterface$Stub.getDefaultImpl().unregisterCallback(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }
}
