package com.yunke.guitask.service;
public abstract class c$a extends android.os.Binder implements com.yunke.guitask.service.c {

    public c$a()
    {
        this.attachInterface(this, "com.yunke.guitask.service.ITaskResultCallback");
        return;
    }

    public static com.yunke.guitask.service.c M(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.guitask.service.c v0_2 = p2.queryLocalInterface("com.yunke.guitask.service.ITaskResultCallback");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.guitask.service.c))) {
                return new com.yunke.guitask.service.c$a$a(p2);
            } else {
                return ((com.yunke.guitask.service.c) v0_2);
            }
        } else {
            return 0;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if ((p4 >= 1) && (p4 <= 16777215)) {
            p5.enforceInterface("com.yunke.guitask.service.ITaskResultCallback");
        }
        if (p4 != 1598968902) {
            if (p4 == 1) {
                this.p(((com.yunke.guitask.service.TaskResult) com.yunke.guitask.service.c$b.a(p5, com.yunke.guitask.service.TaskResult.CREATOR)));
                p6.writeNoException();
                return 1;
            } else {
                return super.onTransact(p4, p5, p6, p7);
            }
        } else {
            p6.writeString("com.yunke.guitask.service.ITaskResultCallback");
            return 1;
        }
    }
}
