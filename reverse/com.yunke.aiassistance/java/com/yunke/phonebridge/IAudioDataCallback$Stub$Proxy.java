package com.yunke.phonebridge;
 class IAudioDataCallback$Stub$Proxy implements com.yunke.phonebridge.IAudioDataCallback {
    private android.os.IBinder mRemote;

    IAudioDataCallback$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public String getCallbackId()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IAudioDataCallback");
            this.mRemote.transact(4, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public String getInterfaceDescriptor()
    {
        return "com.yunke.phonebridge.IAudioDataCallback";
    }

    public int getReceivedSampleRate()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IAudioDataCallback");
            this.mRemote.transact(3, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public int getReceivedSource()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IAudioDataCallback");
            this.mRemote.transact(2, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public void onAudioDataReceived(byte[] p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IAudioDataCallback");
            v0.writeByteArray(p5);
            this.mRemote.transact(1, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v5_1) {
            v1.recycle();
            v0.recycle();
            throw v5_1;
        }
    }
}
