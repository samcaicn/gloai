package com.yunke.enterprisep.miui;
 class IVOIPTrackCallback$Stub$Proxy implements com.yunke.enterprisep.miui.IVOIPTrackCallback {
    public static com.yunke.enterprisep.miui.IVOIPTrackCallback sDefaultImpl;
    private android.os.IBinder mRemote;

    IVOIPTrackCallback$Stub$Proxy(android.os.IBinder p1)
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
        return "com.yunke.enterprisep.miui.IVOIPTrackCallback";
    }

    public void startPlayCB()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IVOIPTrackCallback");
        } catch (com.yunke.enterprisep.miui.IVOIPTrackCallback v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(1, v0, v1, 0)) || (com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl().startPlayCB();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void trackReleaseCB()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IVOIPTrackCallback");
        } catch (com.yunke.enterprisep.miui.IVOIPTrackCallback v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(4, v0, v1, 0)) || (com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl().trackReleaseCB();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void trackStopCB()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IVOIPTrackCallback");
        } catch (com.yunke.enterprisep.miui.IVOIPTrackCallback v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(3, v0, v1, 0)) || (com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl().trackStopCB();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void trackWriteCB(byte[] p6, int p7, int p8)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IVOIPTrackCallback");
            v0.writeByteArray(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(2, v0, v1, 0)) || (com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub.getDefaultImpl().trackWriteCB(p6, p7, p8);
            v1.recycle();
            v0.recycle();
            return;
        }
    }
}
