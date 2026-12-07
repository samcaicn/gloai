package com.yunke.guitask.service;
public class b$a$a implements com.yunke.guitask.service.b {
    public android.os.IBinder a;

    public b$a$a(android.os.IBinder p1)
    {
        this.a = p1;
        return;
    }

    public com.yunke.guitask.service.TaskStatus B()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.IGuiTaskService");
            this.a.transact(1, v0, v1, 0);
            v1.readException();
            Throwable v4_3 = ((com.yunke.guitask.service.TaskStatus) com.yunke.guitask.service.b$b.a(v1, com.yunke.guitask.service.TaskStatus.CREATOR));
            v1.recycle();
            v0.recycle();
            return v4_3;
        } catch (Throwable v4_4) {
            v1.recycle();
            v0.recycle();
            throw v4_4;
        }
    }

    public void C(com.yunke.guitask.service.c p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.IGuiTaskService");
            v0.writeStrongInterface(p4);
            this.a.transact(5, v0, v1, 0);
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

    public com.yunke.guitask.service.TaskResult K()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.IGuiTaskService");
            this.a.transact(4, v0, v1, 0);
            v1.readException();
            Throwable v4_3 = ((com.yunke.guitask.service.TaskResult) com.yunke.guitask.service.b$b.a(v1, com.yunke.guitask.service.TaskResult.CREATOR));
            v1.recycle();
            v0.recycle();
            return v4_3;
        } catch (Throwable v4_4) {
            v1.recycle();
            v0.recycle();
            throw v4_4;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this.a;
    }

    public boolean f()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.IGuiTaskService");
            int v3 = 0;
            this.a.transact(3, v0, v1, 0);
            v1.readException();
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
        if (v1.readInt() != 0) {
            v3 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v3;
    }

    public void j(com.yunke.guitask.service.c p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.IGuiTaskService");
            v0.writeStrongInterface(p4);
            this.a.transact(6, v0, v1, 0);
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

    public boolean x(String p4, String p5, boolean p6, int p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.IGuiTaskService");
            v0.writeString(p4);
            v0.writeString(p5);
            v0.writeInt(p6);
            v0.writeInt(p7);
            int v5_1 = 0;
            this.a.transact(2, v0, v1, 0);
            v1.readException();
        } catch (Throwable v3_3) {
            v1.recycle();
            v0.recycle();
            throw v3_3;
        }
        if (v1.readInt() != 0) {
            v5_1 = 1;
        }
        v1.recycle();
        v0.recycle();
        return v5_1;
    }
}
