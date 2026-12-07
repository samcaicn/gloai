package com.yunke.enterprisep.miui;
public abstract class IPhoneNumber$Stub extends android.os.Binder implements com.yunke.enterprisep.miui.IPhoneNumber {
    private static final String DESCRIPTOR = "com.yunke.enterprisep.miui.IPhoneNumber";
    static final int TRANSACTION_getCallLog = 3;
    static final int TRANSACTION_getDecodeNumber = 1;
    static final int TRANSACTION_getIMEI = 4;
    static final int TRANSACTION_getMEID = 5;
    static final int TRANSACTION_getOrigineNumber = 2;
    static final int TRANSACTION_isBipCrm = 9;
    static final int TRANSACTION_isPhoneServiceAlive = 10;
    static final int TRANSACTION_killProcess = 8;
    static final int TRANSACTION_removeDeviceOwner = 7;
    static final int TRANSACTION_setDeviceOwner = 6;

    public IPhoneNumber$Stub()
    {
        this.attachInterface(this, "com.yunke.enterprisep.miui.IPhoneNumber");
        return;
    }

    public static com.yunke.enterprisep.miui.IPhoneNumber asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.enterprisep.miui.IPhoneNumber v0_2 = p2.queryLocalInterface("com.yunke.enterprisep.miui.IPhoneNumber");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.enterprisep.miui.IPhoneNumber))) {
                return new com.yunke.enterprisep.miui.IPhoneNumber$Stub$Proxy(p2);
            } else {
                return ((com.yunke.enterprisep.miui.IPhoneNumber) v0_2);
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.enterprisep.miui.IPhoneNumber getDefaultImpl()
    {
        return com.yunke.enterprisep.miui.IPhoneNumber$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(com.yunke.enterprisep.miui.IPhoneNumber p1)
    {
        if (com.yunke.enterprisep.miui.IPhoneNumber$Stub$Proxy.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        } else {
            if (p1 == 0) {
                return 0;
            } else {
                com.yunke.enterprisep.miui.IPhoneNumber$Stub$Proxy.sDefaultImpl = p1;
                return 1;
            }
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if (p4 == 1598968902) {
            p6.writeString("com.yunke.enterprisep.miui.IPhoneNumber");
            return 1;
        } else {
            switch (p4) {
                case 1:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_21 = this.getDecodeNumber(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_21);
                    return 1;
                case 2:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_19 = this.getOrigineNumber(p5.readString());
                    p6.writeNoException();
                    p6.writeString(v4_19);
                    return 1;
                case 3:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_17 = this.getCallLog(p5.readHashMap(this.getClass().getClassLoader()));
                    p6.writeNoException();
                    p6.writeMap(v4_17);
                    return 1;
                case 4:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_13 = this.getIMEI(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_13);
                    return 1;
                case 5:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_11 = this.getMEID(p5.readInt());
                    p6.writeNoException();
                    p6.writeString(v4_11);
                    return 1;
                case 6:
                    boolean v4_6;
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    if (p5.readInt() == 0) {
                        v4_6 = 0;
                    } else {
                        v4_6 = ((android.content.ComponentName) android.content.ComponentName.CREATOR.createFromParcel(p5));
                    }
                    boolean v4_9 = this.setDeviceOwner(v4_6, p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_9);
                    return 1;
                case 7:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_4 = this.removeDeviceOwner(p5.readString());
                    p6.writeNoException();
                    p6.writeInt(v4_4);
                    return 1;
                case 8:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    this.killProcess(p5.readString());
                    p6.writeNoException();
                    return 1;
                case 9:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_1 = this.isBipCrm();
                    p6.writeNoException();
                    p6.writeInt(v4_1);
                    return 1;
                case 10:
                    p5.enforceInterface("com.yunke.enterprisep.miui.IPhoneNumber");
                    boolean v4_22 = this.isPhoneServiceAlive();
                    p6.writeNoException();
                    p6.writeInt(v4_22);
                    return 1;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
        }
    }
}
