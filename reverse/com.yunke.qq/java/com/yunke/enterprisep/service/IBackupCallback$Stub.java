package com.yunke.enterprisep.service;
public abstract class IBackupCallback$Stub extends android.os.Binder implements com.yunke.enterprisep.service.IBackupCallback {
    static final int TRANSACTION_onEnd = 2;
    static final int TRANSACTION_onError = 4;
    static final int TRANSACTION_onProgress = 3;
    static final int TRANSACTION_onStart = 1;

    public IBackupCallback$Stub()
    {
        this.attachInterface(this, "com.yunke.enterprisep.service.IBackupCallback");
        return;
    }

    public static com.yunke.enterprisep.service.IBackupCallback asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.enterprisep.service.IBackupCallback v0_2 = p2.queryLocalInterface("com.yunke.enterprisep.service.IBackupCallback");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.enterprisep.service.IBackupCallback))) {
                return new com.yunke.enterprisep.service.IBackupCallback$Stub$Proxy(p2);
            } else {
                return ((com.yunke.enterprisep.service.IBackupCallback) v0_2);
            }
        } else {
            return 0;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p11, android.os.Parcel p12, android.os.Parcel p13, int p14)
    {
        if ((p11 >= 1) && (p11 <= 16777215)) {
            p12.enforceInterface("com.yunke.enterprisep.service.IBackupCallback");
        }
        if (p11 == 1598968902) {
            p13.writeString("com.yunke.enterprisep.service.IBackupCallback");
            return 1;
        } else {
            if (p11 == 1) {
                this.onStart(p12.readString(), p12.readInt(), p12.readInt());
                p13.writeNoException();
            } else {
                if (p11 == 2) {
                    this.onEnd(p12.readString(), p12.readInt(), p12.readInt());
                    p13.writeNoException();
                } else {
                    if (p11 == 3) {
                        this.onProgress(p12.readString(), p12.readInt(), p12.readLong(), p12.readLong(), p12.readInt());
                        p13.writeNoException();
                    } else {
                        if (p11 == 4) {
                            this.onError(p12.readString(), p12.readInt(), p12.readInt(), p12.readInt());
                            p13.writeNoException();
                        } else {
                            return super.onTransact(p11, p12, p13, p14);
                        }
                    }
                }
            }
            return 1;
        }
    }
}
