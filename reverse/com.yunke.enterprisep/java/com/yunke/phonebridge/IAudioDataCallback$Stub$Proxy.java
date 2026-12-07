package com.yunke.phonebridge;
 class IAudioDataCallback$Stub$Proxy implements com.yunke.phonebridge.IAudioDataCallback {
    public static com.yunke.phonebridge.IAudioDataCallback sDefaultImpl;
    private android.os.IBinder mRemote;

    public IAudioDataCallback$Stub$Proxy(android.os.IBinder p1)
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
        return "com.yunke.phonebridge.IAudioDataCallback";
    }

    public void onAudioDataReceived(byte[] p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IAudioDataCallback");
            v0.writeByteArray(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(1, v0, v1, 0)) || (com.yunke.phonebridge.IAudioDataCallback$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.phonebridge.IAudioDataCallback$Stub.getDefaultImpl().onAudioDataReceived(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }
}
