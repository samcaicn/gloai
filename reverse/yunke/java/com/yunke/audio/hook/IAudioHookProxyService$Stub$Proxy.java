package com.yunke.audio.hook;
 class IAudioHookProxyService$Stub$Proxy implements com.yunke.audio.hook.IAudioHookProxyService {
    private android.os.IBinder mRemote;

    public IAudioHookProxyService$Stub$Proxy(android.os.IBinder p1)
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
        return "com.yunke.audio.hook.IAudioHookProxyService";
    }

    public void registerHookListener(com.yunke.audio.hook.IHookAudioListener p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.audio.hook.IAudioHookProxyService");
            v0.writeStrongInterface(p4);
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

    public void unRegisterHookListener(com.yunke.audio.hook.IHookAudioListener p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.audio.hook.IAudioHookProxyService");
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
}
