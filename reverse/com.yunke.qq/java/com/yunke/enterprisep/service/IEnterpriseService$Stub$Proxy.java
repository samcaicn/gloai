package com.yunke.enterprisep.service;
 class IEnterpriseService$Stub$Proxy implements com.yunke.enterprisep.service.IEnterpriseService {
    private android.os.IBinder mRemote;

    IEnterpriseService$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public void backAppExternalDataVivo(String[] p4, String p5, String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeStringArray(p4);
            v0.writeString(p5);
            v0.writeString(p6);
            v0.writeInt(p7);
            this.mRemote.transact(7, v0, v1, 0);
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

    public boolean backupAppFilesVivo(String p4, String p5, String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeString(p4);
            v0.writeString(p5);
            v0.writeString(p6);
            v0.writeInt(p7);
            int v6_1 = 0;
            this.mRemote.transact(8, v0, v1, 0);
            v1.readException();
        } catch (Throwable v4_3) {
            v1.recycle();
            v0.recycle();
            throw v4_3;
        }
        if (v1.readInt() != 0) {
            v6_1 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v6_1;
    }

    public void backupData(String p4, String p5, String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeString(p4);
            v0.writeString(p5);
            v0.writeString(p6);
            v0.writeInt(p7);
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

    public void backupDataVivo(String[] p4, String p5, String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeStringArray(p4);
            v0.writeString(p5);
            v0.writeString(p6);
            v0.writeInt(p7);
            this.mRemote.transact(6, v0, v1, 0);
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

    public void enableAccessibilityService(android.content.ComponentName p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            com.yunke.enterprisep.service.IEnterpriseService$_Parcel.access$100(v0, p5, 0);
            this.mRemote.transact(10, v0, v1, 0);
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

    public long getBackupAppFileAttrVivo(String p4, String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeString(p4);
            v0.writeString(p5);
            this.mRemote.transact(9, v0, v1, 0);
            v1.readException();
            Throwable v4_1 = v1.readLong();
            v1.recycle();
            v0.recycle();
            return v4_1;
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
    }

    public String getIMEI(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(1, v0, v1, 0);
            v1.readException();
            Throwable v5_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v5_1;
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
    }

    public String getInterfaceDescriptor()
    {
        return "com.yunke.enterprisep.service.IEnterpriseService";
    }

    public String getMEID(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(2, v0, v1, 0);
            v1.readException();
            Throwable v5_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v5_1;
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
    }

    public long getMachineTime()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            this.mRemote.transact(11, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.readLong();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public void killProcess(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(15, v0, v1, 0);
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

    public void registerBackupCallback(com.yunke.enterprisep.service.IBackupCallback p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeStrongInterface(p5);
            this.mRemote.transact(4, v0, v1, 0);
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

    public boolean removeDeviceAdmin(android.content.ComponentName p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            int v2_0 = 0;
            com.yunke.enterprisep.service.IEnterpriseService$_Parcel.access$100(v0, p5, 0);
            this.mRemote.transact(16, v0, v1, 0);
            v1.readException();
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
        if (v1.readInt() != 0) {
            v2_0 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v2_0;
    }

    public boolean removeDeviceOwner(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeString(p5);
            int v3 = 0;
            this.mRemote.transact(14, v0, v1, 0);
            v1.readException();
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
        if (v1.readInt() != 0) {
            v3 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v3;
    }

    public boolean setDeviceOwner(android.content.ComponentName p4, String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            int v2_0 = 0;
            com.yunke.enterprisep.service.IEnterpriseService$_Parcel.access$100(v0, p4, 0);
            v0.writeString(p5);
            this.mRemote.transact(13, v0, v1, 0);
            v1.readException();
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
        if (v1.readInt() != 0) {
            v2_0 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v2_0;
    }

    public void setFullScreenGesturesRestriction(boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v5_3;
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
        } catch (android.os.IBinder v5_1) {
            v1.recycle();
            v0.recycle();
            throw v5_1;
        }
        if (p5 == null) {
            v5_3 = 0;
        } else {
            v5_3 = 1;
        }
        v0.writeInt(v5_3);
        this.mRemote.transact(12, v0, v1, 0);
        v1.readException();
        v1.recycle();
        v0.recycle();
        return;
    }

    public void unregisterBackupCallback(com.yunke.enterprisep.service.IBackupCallback p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.service.IEnterpriseService");
            v0.writeStrongInterface(p5);
            this.mRemote.transact(5, v0, v1, 0);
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
