package com.yunke.guitask.service;
public abstract class b$a extends android.os.Binder implements com.yunke.guitask.service.b {

    public b$a()
    {
        this.attachInterface(this, "com.yunke.guitask.service.IGuiTaskService");
        return;
    }

    public static com.yunke.guitask.service.b M(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.guitask.service.b v0_2 = p2.queryLocalInterface("com.yunke.guitask.service.IGuiTaskService");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.guitask.service.b))) {
                return new com.yunke.guitask.service.b$a$a(p2);
            } else {
                return ((com.yunke.guitask.service.b) v0_2);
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
            p5.enforceInterface("com.yunke.guitask.service.IGuiTaskService");
        }
        if (p4 != 1598968902) {
            switch (p4) {
                case 1:
                    boolean v3_4 = this.B();
                    p6.writeNoException();
                    com.yunke.guitask.service.b$b.b(p6, v3_4, 1);
                    break;
                case 2:
                    int v0_2;
                    com.yunke.guitask.service.c v4_5 = p5.readString();
                    String v7_1 = p5.readString();
                    if (p5.readInt() == 0) {
                        v0_2 = 0;
                    } else {
                        v0_2 = 1;
                    }
                    boolean v3_3 = this.x(v4_5, v7_1, v0_2, p5.readInt());
                    p6.writeNoException();
                    p6.writeInt(v3_3);
                    break;
                case 3:
                    boolean v3_2 = this.f();
                    p6.writeNoException();
                    p6.writeInt(v3_2);
                    break;
                case 4:
                    boolean v3_1 = this.K();
                    p6.writeNoException();
                    com.yunke.guitask.service.b$b.b(p6, v3_1, 1);
                    break;
                case 5:
                    this.C(com.yunke.guitask.service.c$a.M(p5.readStrongBinder()));
                    p6.writeNoException();
                    break;
                case 6:
                    this.j(com.yunke.guitask.service.c$a.M(p5.readStrongBinder()));
                    p6.writeNoException();
                    break;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
            return 1;
        } else {
            p6.writeString("com.yunke.guitask.service.IGuiTaskService");
            return 1;
        }
    }
}
