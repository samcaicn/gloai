package com.yunke.earphonehub;
 class IEarphoneHubCallback$Stub$Proxy implements com.yunke.earphonehub.IEarphoneHubCallback {
    private android.os.IBinder mRemote;

    public IEarphoneHubCallback$Stub$Proxy(android.os.IBinder p1)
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
        return "com.yunke.earphonehub.IEarphoneHubCallback";
    }

    public void onAvailabilityChanged(com.yunke.earphonehub.HubAvailability p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHubCallback");
            com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.b(v0, p4);
            this.mRemote.transact(2, v0, 0, 1);
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v0.recycle();
            throw v3_1;
        }
    }

    public void onButtonEvent(com.yunke.earphonehub.ButtonEvent p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHubCallback");
            com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.b(v0, p4);
            this.mRemote.transact(4, v0, 0, 1);
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v0.recycle();
            throw v3_1;
        }
    }

    public void onButtonFocusChanged(boolean p3, int p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHubCallback");
            v0.writeInt(p3);
            v0.writeInt(p4);
            this.mRemote.transact(5, v0, 0, 1);
            v0.recycle();
            return;
        } catch (Throwable v2_1) {
            v0.recycle();
            throw v2_1;
        }
    }

    public void onRecordingChanged(com.yunke.earphonehub.RecordingInfo p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHubCallback");
            com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.b(v0, p4);
            this.mRemote.transact(3, v0, 0, 1);
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v0.recycle();
            throw v3_1;
        }
    }

    public void onSessionRevoked(int p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHubCallback");
            v0.writeInt(p4);
            this.mRemote.transact(6, v0, 0, 1);
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v0.recycle();
            throw v3_1;
        }
    }

    public void onStateChanged(com.yunke.earphonehub.EarphoneState p3)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHubCallback");
            com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.b(v0, p3);
            this.mRemote.transact(1, v0, 0, 1);
            v0.recycle();
            return;
        } catch (Throwable v2_1) {
            v0.recycle();
            throw v2_1;
        }
    }
}
