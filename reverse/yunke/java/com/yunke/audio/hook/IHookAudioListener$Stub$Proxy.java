package com.yunke.audio.hook;
 class IHookAudioListener$Stub$Proxy implements com.yunke.audio.hook.IHookAudioListener {
    private android.os.IBinder mRemote;

    public IHookAudioListener$Stub$Proxy(android.os.IBinder p1)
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
        return "com.yunke.audio.hook.IHookAudioListener";
    }

    public void hookProcessRecordBuffer(int p4, byte[] p5, int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.audio.hook.IHookAudioListener");
            v0.writeInt(p4);
            v0.writeByteArray(p5);
            v0.writeInt(p6);
            this.mRemote.transact(1, v0, v1, 0);
            v1.readException();
            v1.readByteArray(p5);
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public void hookStartRecord(int p4, int p5, int p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.audio.hook.IHookAudioListener");
            v0.writeInt(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            this.mRemote.transact(2, v0, v1, 0);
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

    public void hookStopRecord(int p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.audio.hook.IHookAudioListener");
            v0.writeInt(p4);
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
