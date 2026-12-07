package com.yunke.enterprisep.miui;
 class IPhoneNumber$Stub$Proxy implements com.yunke.enterprisep.miui.IPhoneNumber {
    public static com.yunke.enterprisep.miui.IPhoneNumber sDefaultImpl;
    private android.os.IBinder mRemote;

    IPhoneNumber$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public java.util.Map getCallLog(java.util.Map p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeMap(p6);
        } catch (java.util.Map v6_4) {
            v1.recycle();
            v0.recycle();
            throw v6_4;
        }
        if ((this.mRemote.transact(3, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            java.util.Map v6_3 = v1.readHashMap(this.getClass().getClassLoader());
            v1.recycle();
            v0.recycle();
            return v6_3;
        } else {
            java.util.Map v6_5 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().getCallLog(p6);
            v1.recycle();
            v0.recycle();
            return v6_5;
        }
    }

    public String getDecodeNumber(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeString(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(1, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().getDecodeNumber(p6);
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
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeInt(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(4, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().getIMEI(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public String getInterfaceDescriptor()
    {
        return "com.yunke.enterprisep.miui.IPhoneNumber";
    }

    public String getMEID(int p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeInt(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(5, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().getMEID(p6);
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
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeString(p6);
        } catch (String v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(2, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            String v6_1 = v1.readString();
            v1.recycle();
            v0.recycle();
            return v6_1;
        } else {
            String v6_3 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().getOrigineNumber(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public boolean isBipCrm()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            int v4 = 0;
        } catch (boolean v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(9, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v2_5 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().isBipCrm();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public boolean isPhoneServiceAlive()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            int v4 = 0;
        } catch (boolean v2_3) {
            v1.recycle();
            v0.recycle();
            throw v2_3;
        }
        if ((this.mRemote.transact(10, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v2_5 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().isPhoneServiceAlive();
            v1.recycle();
            v0.recycle();
            return v2_5;
        }
    }

    public void killProcess(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeString(p6);
        } catch (Throwable v6_1) {
            v1.recycle();
            v0.recycle();
            throw v6_1;
        }
        if ((this.mRemote.transact(8, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } else {
            com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().killProcess(p6);
            v1.recycle();
            v0.recycle();
            return;
        }
    }

    public boolean removeDeviceOwner(String p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            v0.writeString(p6);
            int v4 = 0;
        } catch (boolean v6_2) {
            v1.recycle();
            v0.recycle();
            throw v6_2;
        }
        if ((this.mRemote.transact(7, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() != 0) {
                v4 = 1;
            }
            v1.recycle();
            v0.recycle();
            return v4;
        } else {
            boolean v6_3 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().removeDeviceOwner(p6);
            v1.recycle();
            v0.recycle();
            return v6_3;
        }
    }

    public boolean setDeviceOwner(android.content.ComponentName p7, String p8)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.enterprisep.miui.IPhoneNumber");
            int v2_0 = 1;
        } catch (boolean v7_2) {
            v1.recycle();
            v0.recycle();
            throw v7_2;
        }
        if (!p7) {
            v0.writeInt(0);
        } else {
            v0.writeInt(1);
            p7.writeToParcel(v0, 0);
        }
        v0.writeString(p8);
        if ((this.mRemote.transact(6, v0, v1, 0)) || (com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl() == null)) {
            v1.readException();
            if (v1.readInt() == 0) {
                v2_0 = 0;
            }
            v1.recycle();
            v0.recycle();
            return v2_0;
        } else {
            boolean v7_3 = com.yunke.enterprisep.miui.IPhoneNumber$Stub.getDefaultImpl().setDeviceOwner(p7, p8);
            v1.recycle();
            v0.recycle();
            return v7_3;
        }
    }
}
