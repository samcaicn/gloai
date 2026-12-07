package com.yunke.enterprisep.miui;
 class IEnterpriseService$Stub$Proxy implements com.yunke.enterprisep.miui.IEnterpriseService {
    public static com.yunke.enterprisep.miui.IEnterpriseService sDefaultImpl;
    private android.os.IBinder mRemote;

    IEnterpriseService$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public void activeSim(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(30, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().activeSim(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public void backupData(String p6, String p7, String p8, int p9)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeString(p7);
            v0.writeString(p8);
            v0.writeInt(p9);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(18, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().backupData(p6, p7, p8, p9);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void bugReport()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (com.yunke.enterprisep.miui.IEnterpriseService v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(56, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().bugReport();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void clearApplicationUserData(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(19, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().clearApplicationUserData(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void controlCellular(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(68, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().controlCellular(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void deletePackage(String p6, int p7, android.content.pm.IPackageDeleteObserver p8, int p9)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            com.yunke.enterprisep.miui.IEnterpriseService v2_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p8 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p8.asBinder();
        }
        v0.writeStrongBinder(v2_0);
        v0.writeInt(p9);
        if ((this.mRemote.transact(16, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().deletePackage(p6, p7, p8, p9);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void deletePackage1(String p6, int p7, int p8)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(62, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().deletePackage1(p6, p7, p8);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void deviceReboot()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (com.yunke.enterprisep.miui.IEnterpriseService v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(53, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().deviceReboot();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void deviceShutDown()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (com.yunke.enterprisep.miui.IEnterpriseService v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(52, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().deviceShutDown();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void disableCallLog(boolean p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_1;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        v0.writeInt(v3_1);
        if ((this.mRemote.transact(37, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().disableCallLog(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void disablePhoneNumberHide()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (com.yunke.enterprisep.miui.IEnterpriseService v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(33, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().disablePhoneNumberHide();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void enableAccessibilityService(android.content.ComponentName p6, boolean p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            com.yunke.enterprisep.miui.IEnterpriseService v2_0 = 1;
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v0.writeInt(0);
        } else {
            v0.writeInt(1);
            p6.writeToParcel(v0, 0);
        }
        if (!p7) {
            v2_0 = 0;
        } else {
        }
        v0.writeInt(v2_0);
        if ((this.mRemote.transact(17, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().enableAccessibilityService(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void enableManageExternalStorage(String p6, boolean p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (!p7) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        v0.writeInt(v3_0);
        if ((this.mRemote.transact(70, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().enableManageExternalStorage(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void enableNotifications(String p6, boolean p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (!p7) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        v0.writeInt(v3_0);
        if ((this.mRemote.transact(20, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().enableNotifications(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void endCall()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (com.yunke.enterprisep.miui.IEnterpriseService v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(44, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().endCall();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public String getAPIVersion()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (String v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(50, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v2_2 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            String v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getAPIVersion();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public java.util.List getApplicationBlackList(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (java.util.List v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(11, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v6_1 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            java.util.List v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getApplicationBlackList(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public int getApplicationRestriction()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (int v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(8, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            int v2_2 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            int v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getApplicationRestriction();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public int getApplicationSettings(String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
        } catch (int v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(6, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            int v6_1 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            int v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getApplicationSettings(p6, p7);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public java.util.List getApplicationWhiteList(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (java.util.List v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(12, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v6_1 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            java.util.List v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getApplicationWhiteList(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getAreaCode(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(31, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getAreaCode(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public java.util.List getCallBlackList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (java.util.List v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(40, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v2_2 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            java.util.List v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getCallBlackList();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public int getCallContactRestriction()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (int v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(65, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            int v2_2 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            int v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getCallContactRestriction();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public java.util.List getCallWhiteList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (java.util.List v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(42, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v2_2 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            java.util.List v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getCallWhiteList();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public int getCellularStatus()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (int v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(67, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            int v2_2 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            int v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getCellularStatus();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public int getControlStatus(String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
        } catch (int v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(64, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            int v6_1 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            int v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getControlStatus(p6, p7);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getDecodeNumber(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(1, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getDecodeNumber(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public java.util.List getDisallowedRunningAppList(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (java.util.List v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(14, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v6_1 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            java.util.List v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getDisallowedRunningAppList(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getIMEI(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(3, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getIMEI(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getInterfaceDescriptor()
    {
        return "com.yunke.enterprisep.miui.IEnterpriseService";
    }

    public String getMEID(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(4, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getMEID(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getOrigineNumber(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(2, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getOrigineNumber(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getPhoneNumber(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(29, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getPhoneNumber(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public java.util.List getSMSBlackList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (java.util.List v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(46, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v2_2 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            java.util.List v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getSMSBlackList();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public int getSMSContactRestriction()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (int v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(66, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            int v2_2 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            int v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getSMSContactRestriction();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public java.util.List getSMSWhiteList()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (java.util.List v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(48, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v2_2 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            java.util.List v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getSMSWhiteList();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public java.util.List getXSpaceBlack()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (java.util.List v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(23, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.List v2_2 = v1.createStringArrayList();
            v1.recycle();
            v0.recycle();
            return v2_2;
        } else {
            java.util.List v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().getXSpaceBlack();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public void grantRuntimePermission(String p6, String p7, int p8)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeString(p7);
            v0.writeInt(p8);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(27, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().grantRuntimePermission(p6, p7, p8);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void initVOIP()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (com.yunke.enterprisep.miui.IEnterpriseService v2_2) {
            v1.recycle();
            v0.recycle();
            throw v2_2;
        }
        if ((this.mRemote.transact(61, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().initVOIP();
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void installPackage(String p6, int p7, android.content.pm.IPackageInstallObserver2 p8)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            com.yunke.enterprisep.miui.IEnterpriseService v2_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p8 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p8.asBinder();
        }
        v0.writeStrongBinder(v2_0);
        if ((this.mRemote.transact(15, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().installPackage(p6, p7, p8);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void installPackage1(String p6, int p7, int p8)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(63, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().installPackage1(p6, p7, p8);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public boolean isAppInXSpace(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            int v4 = 0;
        } catch (boolean v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(24, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().isAppInXSpace(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public boolean isAutoRecordPhoneCall()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            int v4 = 0;
        } catch (boolean v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(35, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().isAutoRecordPhoneCall();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public boolean isDeviceRoot()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            int v4 = 0;
        } catch (boolean v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(51, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v2_5 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().isDeviceRoot();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public boolean isPackageAlive(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            int v4 = 0;
        } catch (boolean v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(28, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v6_3 = com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().isPackageAlive(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public void killProcess(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(26, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().killProcess(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void recoveryFactory(boolean p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_1;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        v0.writeInt(v3_1);
        if ((this.mRemote.transact(54, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().recoveryFactory(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void registerAudioRecorderListener(com.yunke.enterprisep.miui.IVOIPRecorderCallback p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            com.yunke.enterprisep.miui.IEnterpriseService v2_5;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v2_5 = 0;
        } else {
            v2_5 = p6.asBinder();
        }
        v0.writeStrongBinder(v2_5);
        if ((this.mRemote.transact(59, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().registerAudioRecorderListener(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void registerAudioTrackListener(com.yunke.enterprisep.miui.IVOIPTrackCallback p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            com.yunke.enterprisep.miui.IEnterpriseService v2_5;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v2_5 = 0;
        } else {
            v2_5 = p6.asBinder();
        }
        v0.writeStrongBinder(v2_5);
        if ((this.mRemote.transact(60, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().registerAudioTrackListener(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setApplicationBlackList(java.util.List p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(9, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setApplicationBlackList(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setApplicationEnabled(String p6, boolean p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (!p7) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        v0.writeInt(v3_0);
        if ((this.mRemote.transact(25, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setApplicationEnabled(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setApplicationRestriction(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(7, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setApplicationRestriction(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setApplicationSettings(String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(5, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setApplicationSettings(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setApplicationWhiteList(java.util.List p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(10, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setApplicationWhiteList(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setBlackXSpace(java.util.List p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(22, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setBlackXSpace(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setBootAnimation(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(55, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setBootAnimation(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setCallBlackList(java.util.List p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(39, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setCallBlackList(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setCallContactRestriction(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(43, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setCallContactRestriction(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setCallWhiteList(java.util.List p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(41, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setCallWhiteList(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setControlStatus(String p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(58, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setControlStatus(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setDefaultSMS(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(38, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setDefaultSMS(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setDisallowedRunningAppList(java.util.List p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
            v0.writeInt(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(13, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setDisallowedRunningAppList(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setNotificaitonFilter(String p6, String p7, String p8, boolean p9)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
            v0.writeString(p7);
            v0.writeString(p8);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (!p9) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        v0.writeInt(v3_0);
        if ((this.mRemote.transact(21, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setNotificaitonFilter(p6, p7, p8, p9);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setNotificationBlackList(java.util.List p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(69, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setNotificationBlackList(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setPhoneCallAutoRecord(boolean p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_1;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (p6 == null) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        v0.writeInt(v3_1);
        if ((this.mRemote.transact(34, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setPhoneCallAutoRecord(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setPhoneCallAutoRecordDir(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(36, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setPhoneCallAutoRecordDir(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setPhoneNumberHide(java.util.Map p6, String p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeMap(p6);
            v0.writeString(p7);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(32, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setPhoneNumberHide(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setRestriction(String p6, boolean p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            android.os.IBinder v3_0;
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if (!p7) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        v0.writeInt(v3_0);
        if ((this.mRemote.transact(57, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setRestriction(p6, p7);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setSMSBlackList(java.util.List p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(45, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setSMSBlackList(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setSMSContactRestriction(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeInt(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(49, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setSMSContactRestriction(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void setSMSWhiteList(java.util.List p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeStringList(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(47, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().setSMSWhiteList(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public void startApp(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IEnterpriseService");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(71, v0, v1, 0)) || (com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IEnterpriseService$Stub.getDefaultImpl().startApp(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }
}
