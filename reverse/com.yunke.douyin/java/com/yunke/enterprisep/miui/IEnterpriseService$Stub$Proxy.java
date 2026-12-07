package com.yunke.enterprisep.miui;
 class IEnterpriseService$Stub$Proxy implements com.yunke.enterprisep.miui.IEnterpriseService {
    private android.os.IBinder mRemote;

    IEnterpriseService$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public void activeSim(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(30, v0, v1, 0);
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

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public void backupData(String p4, String p5, String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeString(p5);
            v0.writeString(p6);
            v0.writeInt(p7);
            this.mRemote.transact(18, v0, v1, 0);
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

    public void bugReport()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(56, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v2_0) {
            v1.recycle();
            v0.recycle();
            throw v2_0;
        }
    }

    public void clearApplicationUserData(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(19, v0, v1, 0);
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

    public void controlCellular(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(65, v0, v1, 0);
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

    public void deletePackage(String p4, int p5, android.content.pm.IPackageDeleteObserver p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeStrongInterface(p6);
            v0.writeInt(p7);
            this.mRemote.transact(16, v0, v1, 0);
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

    public void deletePackage1(String p4, int p5, int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            this.mRemote.transact(59, v0, v1, 0);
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

    public void deviceReboot()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(53, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v2_0) {
            v1.recycle();
            v0.recycle();
            throw v2_0;
        }
    }

    public void deviceShutDown()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(52, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v2_0) {
            v1.recycle();
            v0.recycle();
            throw v2_0;
        }
    }

    public void disableCallLog(boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(37, v0, v1, 0);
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

    public void disablePhoneNumberHide()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(33, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v2_0) {
            v1.recycle();
            v0.recycle();
            throw v2_0;
        }
    }

    public void enableAccessibilityService(android.content.ComponentName p4, boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            com.yunke.enterprisep.miui.IEnterpriseService$_Parcel.access$100(v0, p4, 0);
            v0.writeInt(p5);
            this.mRemote.transact(17, v0, v1, 0);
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

    public void enableManageExternalStorage(String p4, boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(67, v0, v1, 0);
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

    public void enableNotifications(String p4, boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(20, v0, v1, 0);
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

    public void endCall()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(44, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v2_0) {
            v1.recycle();
            v0.recycle();
            throw v2_0;
        }
    }

    public String getAPIVersion()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(50, v0, v1, 0);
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

    public java.util.List getApplicationBlackList(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(11, v0, v1, 0);
            v1.readException();
            Throwable v5_1 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v5_1;
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
    }

    public int getApplicationRestriction()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(8, v0, v1, 0);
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

    public int getApplicationSettings(String p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(6, v0, v1, 0);
            v1.readException();
            Throwable v4_1 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v4_1;
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
    }

    public java.util.List getApplicationWhiteList(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(12, v0, v1, 0);
            v1.readException();
            Throwable v5_1 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v5_1;
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
    }

    public String getAreaCode(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(31, v0, v1, 0);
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

    public java.util.List getCallBlackList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(40, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public int getCallContactRestriction()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(62, v0, v1, 0);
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

    public java.util.List getCallWhiteList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(42, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public int getCellularStatus()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(64, v0, v1, 0);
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

    public int getControlStatus(String p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(61, v0, v1, 0);
            v1.readException();
            Throwable v4_1 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v4_1;
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
    }

    public String getDecodeNumber(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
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

    public java.util.List getDisallowedRunningAppList(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(14, v0, v1, 0);
            v1.readException();
            Throwable v5_1 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v5_1;
        } catch (Throwable v5_2) {
            v1.recycle();
            v0.recycle();
            throw v5_2;
        }
    }

    public String getIMEI(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(3, v0, v1, 0);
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
        return "com.yunke.enterprisep.miui.IEnterpriseService";
    }

    public String getMEID(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(4, v0, v1, 0);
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

    public String getOrigineNumber(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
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

    public String getPhoneNumber(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(29, v0, v1, 0);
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

    public java.util.List getSMSBlackList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(46, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public int getSMSContactRestriction()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(63, v0, v1, 0);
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

    public java.util.List getSMSWhiteList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(48, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public java.util.List getXSpaceBlack()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            this.mRemote.transact(23, v0, v1, 0);
            v1.readException();
            Throwable v2_0 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_0;
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
    }

    public void grantRuntimePermission(String p4, String p5, int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeString(p5);
            v0.writeInt(p6);
            this.mRemote.transact(27, v0, v1, 0);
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

    public void installPackage(String p4, int p5, android.content.pm.IPackageInstallObserver2 p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeStrongInterface(p6);
            this.mRemote.transact(15, v0, v1, 0);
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

    public void installPackage1(String p4, int p5, int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            this.mRemote.transact(60, v0, v1, 0);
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

    public boolean isAppInXSpace(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            int v3 = 0;
            this.mRemote.transact(24, v0, v1, 0);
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

    public boolean isAutoRecordPhoneCall()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            int v4 = 0;
            this.mRemote.transact(35, v0, v1, 0);
            v1.readException();
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
        if (v1.readInt() != 0) {
            v4 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v4;
    }

    public boolean isDeviceRoot()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            int v4 = 0;
            this.mRemote.transact(51, v0, v1, 0);
            v1.readException();
        } catch (Throwable v2_1) {
            v1.recycle();
            v0.recycle();
            throw v2_1;
        }
        if (v1.readInt() != 0) {
            v4 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v4;
    }

    public boolean isPackageAlive(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            int v3 = 0;
            this.mRemote.transact(28, v0, v1, 0);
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

    public void killProcess(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(26, v0, v1, 0);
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

    public void recoveryFactory(boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(54, v0, v1, 0);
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

    public void setApplicationBlackList(java.util.List p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p4);
            v0.writeInt(p5);
            this.mRemote.transact(9, v0, v1, 0);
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

    public void setApplicationEnabled(String p4, boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(25, v0, v1, 0);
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

    public void setApplicationRestriction(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(7, v0, v1, 0);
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

    public void setApplicationSettings(String p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(5, v0, v1, 0);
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

    public void setApplicationWhiteList(java.util.List p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p4);
            v0.writeInt(p5);
            this.mRemote.transact(10, v0, v1, 0);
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

    public void setBlackXSpace(java.util.List p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p5);
            this.mRemote.transact(22, v0, v1, 0);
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

    public void setBootAnimation(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(55, v0, v1, 0);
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

    public void setCallBlackList(java.util.List p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p5);
            this.mRemote.transact(39, v0, v1, 0);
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

    public void setCallContactRestriction(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(43, v0, v1, 0);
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

    public void setCallWhiteList(java.util.List p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p5);
            this.mRemote.transact(41, v0, v1, 0);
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

    public void setControlStatus(String p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(58, v0, v1, 0);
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

    public void setDefaultSMS(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(38, v0, v1, 0);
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

    public void setDisallowedRunningAppList(java.util.List p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p4);
            v0.writeInt(p5);
            this.mRemote.transact(13, v0, v1, 0);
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

    public void setNotificaitonFilter(String p4, String p5, String p6, boolean p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeString(p5);
            v0.writeString(p6);
            v0.writeInt(p7);
            this.mRemote.transact(21, v0, v1, 0);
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

    public void setNotificationBlackList(java.util.List p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p5);
            this.mRemote.transact(66, v0, v1, 0);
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

    public void setPhoneCallAutoRecord(boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(34, v0, v1, 0);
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

    public void setPhoneCallAutoRecordDir(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(36, v0, v1, 0);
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

    public void setPhoneNumberHide(java.util.Map p4, String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeMap(p4);
            v0.writeString(p5);
            this.mRemote.transact(32, v0, v1, 0);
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

    public void setRestriction(String p4, boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(57, v0, v1, 0);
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

    public void setSMSBlackList(java.util.List p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p5);
            this.mRemote.transact(45, v0, v1, 0);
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

    public void setSMSContactRestriction(int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p5);
            this.mRemote.transact(49, v0, v1, 0);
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

    public void setSMSWhiteList(java.util.List p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p5);
            this.mRemote.transact(47, v0, v1, 0);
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

    public void startApp(String p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p5);
            this.mRemote.transact(68, v0, v1, 0);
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
