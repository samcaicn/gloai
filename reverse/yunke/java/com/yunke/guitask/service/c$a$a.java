package com.yunke.guitask.service;
public class c$a$a implements com.yunke.guitask.service.c {
    public android.os.IBinder a;

    public c$a$a(android.os.IBinder p1)
    {
        this.a = p1;
        return;
    }

    public android.os.IBinder asBinder()
    {
        return this.a;
    }

    public void p(com.yunke.guitask.service.TaskResult p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.guitask.service.ITaskResultCallback");
            com.yunke.guitask.service.c$b.b(v0, p4, 0);
            this.a.transact(1, v0, v1, 0);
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
