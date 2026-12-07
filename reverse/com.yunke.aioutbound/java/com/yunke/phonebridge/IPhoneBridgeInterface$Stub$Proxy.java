package com.yunke.phonebridge;
 class IPhoneBridgeInterface$Stub$Proxy implements com.yunke.phonebridge.IPhoneBridgeInterface {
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

    public void registerCallback(com.yunke.phonebridge.IAudioDataCallback p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeStrongInterface(p4);
            this.mRemote.transact(2, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public boolean restartAudioInjection()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            int v3 = 0;
            this.mRemote.transact(9, v0, v1, 0);
            v1.readException();
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
        if (v1.readInt() != 0) {
            v3 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v3;
    }

    public void sendAudioData(byte[] p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeByteArray(p4);
            this.mRemote.transact(1, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public void setAiAmbientPaused(boolean p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            this.mRemote.transact(8, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public void startPhoneBridge(int p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            v0.writeInt(p5);
            this.mRemote.transact(4, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public void startPhoneBridgeCustom(int p4, int p5, int p6, int p7, int p8, int p9)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
            v0.writeInt(p9);
            this.mRemote.transact(5, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_2) {
            v1.recycle();
            v0.recycle();
            throw v3_2;
        }
    }

    public void startPhoneBridgeCustomV2(int p4, int p5, int p6, int p7, int p8, int p9, boolean p10)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
            v0.writeInt(p9);
            v0.writeInt(p10);
            this.mRemote.transact(6, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_2) {
            v1.recycle();
            v0.recycle();
            throw v3_2;
        }
    }

    public void stopPhoneBridge()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            this.mRemote.transact(7, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v4_1) {
            v1.recycle();
            v0.recycle();
            throw v4_1;
        }
    }

    public void unregisterCallback(com.yunke.phonebridge.IAudioDataCallback p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeStrongInterface(p4);
            this.mRemote.transact(3, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }
}
