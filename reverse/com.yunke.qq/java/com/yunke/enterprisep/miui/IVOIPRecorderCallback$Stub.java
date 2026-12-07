package com.yunke.enterprisep.miui;
public abstract class IVOIPRecorderCallback$Stub extends android.os.Binder implements com.yunke.enterprisep.miui.IVOIPRecorderCallback {
    static final int TRANSACTION_recordReadCB = 2;
    static final int TRANSACTION_recordStopCB = 3;
    static final int TRANSACTION_recorderReleaseCB = 4;
    static final int TRANSACTION_startRecordingCB = 1;

    public IVOIPRecorderCallback$Stub()
    {
        this.attachInterface(this, "com.yunke.enterprisep.miui.IVOIPRecorderCallback");
        return;
    }

    public static com.yunke.enterprisep.miui.IVOIPRecorderCallback asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.enterprisep.miui.IVOIPRecorderCallback v0_2 = p2.queryLocalInterface("com.yunke.enterprisep.miui.IVOIPRecorderCallback");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.enterprisep.miui.IVOIPRecorderCallback))) {
                return new com.yunke.enterprisep.miui.IVOIPRecorderCallback$Stub$Proxy(p2);
            } else {
                return ((com.yunke.enterprisep.miui.IVOIPRecorderCallback) v0_2);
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
            p5.enforceInterface("com.yunke.enterprisep.miui.IVOIPRecorderCallback");
        }
        if (p4 == 1598968902) {
            p6.writeString("com.yunke.enterprisep.miui.IVOIPRecorderCallback");
            return 1;
        } else {
            if (p4 == 1) {
                this.startRecordingCB();
                p6.writeNoException();
            } else {
                if (p4 == 2) {
                    this.recordReadCB(p5.createByteArray(), p5.readInt(), p5.readInt());
                    p6.writeNoException();
                } else {
                    if (p4 == 3) {
                        this.recordStopCB();
                        p6.writeNoException();
                    } else {
                        if (p4 == 4) {
                            this.recorderReleaseCB();
                            p6.writeNoException();
                        } else {
                            return super.onTransact(p4, p5, p6, p7);
                        }
                    }
                }
            }
            return 1;
        }
    }
}
