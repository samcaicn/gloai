package com.yunke.enterprisep.service;
 class IBackupCallback$Stub$Proxy implements com.yunke.enterprisep.service.IBackupCallback {
    private android.os.IBinder mRemote;

    IBackupCallback$Stub$Proxy(android.os.IBinder p1)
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
        return "com.yunke.enterprisep.service.IBackupCallback";
    }

    public void onEnd(String p4, int p5, int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IBackupCallback");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            this.mRemote.transact(2, v0, v1, 0);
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

    public void onError(String p4, int p5, int p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IBackupCallback");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            this.mRemote.transact(4, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
    }

    public void onProgress(String p4, int p5, long p6, long p8, int p10)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IBackupCallback");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeLong(p6);
            v0.writeLong(p8);
            v0.writeInt(p10);
            this.mRemote.transact(3, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
    }

    public void onStart(String p4, int p5, int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IBackupCallback");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            this.mRemote.transact(1, v0, v1, 0);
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
}
