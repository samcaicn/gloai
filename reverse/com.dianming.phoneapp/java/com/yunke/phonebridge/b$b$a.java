package com.yunke.phonebridge;
 class b$b$a implements com.yunke.phonebridge.b {
    private android.os.IBinder a;

    b$b$a(android.os.IBinder p1)
    {
        this.a = p1;
        return;
    }

    public void A0(byte[] p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeByteArray(p5);
            this.a.transact(1, v0, v1, 0);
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

    public boolean F()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            int v4 = 0;
            this.a.transact(9, v0, v1, 0);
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

    public String M()
    {
        return "com.yunke.phonebridge.IPhoneBridgeInterface";
    }

    public void N(int p4, int p5, int p6, int p7, int p8, int p9)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
            v0.writeInt(p9);
            this.a.transact(5, v0, v1, 0);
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

    public void Y(com.yunke.phonebridge.a p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeStrongInterface(p5);
            this.a.transact(3, v0, v1, 0);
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

    public void Z(String p4, int p5, boolean p6)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            this.a.transact(12, v0, v1, 0);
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

    public void a0()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            this.a.transact(7, v0, v1, 0);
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

    public android.os.IBinder asBinder()
    {
        return this.a;
    }

    public void b0(int p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            v0.writeInt(p5);
            this.a.transact(4, v0, v1, 0);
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

    public void d0(String p4, boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.a.transact(13, v0, v1, 0);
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

    public boolean j0()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            int v4 = 0;
            this.a.transact(10, v0, v1, 0);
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

    public void l0()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            this.a.transact(11, v0, v1, 0);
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

    public void n0(com.yunke.phonebridge.a p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeStrongInterface(p5);
            this.a.transact(2, v0, v1, 0);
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

    public void o0(int p4, int p5, int p6, int p7, int p8, int p9, boolean p10)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p4);
            v0.writeInt(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            v0.writeInt(p8);
            v0.writeInt(p9);
            v0.writeInt(p10);
            this.a.transact(6, v0, v1, 0);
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

    public void v0(boolean p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.phonebridge.IPhoneBridgeInterface");
            v0.writeInt(p5);
            this.a.transact(8, v0, v1, 0);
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
