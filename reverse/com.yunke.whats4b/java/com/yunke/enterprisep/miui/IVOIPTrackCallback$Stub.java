package com.yunke.enterprisep.miui;
public abstract class IVOIPTrackCallback$Stub extends android.os.Binder implements com.yunke.enterprisep.miui.IVOIPTrackCallback {
    private static final String DESCRIPTOR = "com.yunke.enterprisep.miui.IVOIPTrackCallback";
    static final int TRANSACTION_startPlayCB = 1;
    static final int TRANSACTION_trackReleaseCB = 4;
    static final int TRANSACTION_trackStopCB = 3;
    static final int TRANSACTION_trackWriteCB = 2;

    public IVOIPTrackCallback$Stub()
    {
        this.attachInterface(this, "com.yunke.enterprisep.miui.IVOIPTrackCallback");
        return;
    }

    public static com.yunke.enterprisep.miui.IVOIPTrackCallback asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.enterprisep.miui.IVOIPTrackCallback v0_2 = p2.queryLocalInterface("com.yunke.enterprisep.miui.IVOIPTrackCallback");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.enterprisep.miui.IVOIPTrackCallback))) {
                return new com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub$Proxy(p2);
            } else {
                return ((com.yunke.enterprisep.miui.IVOIPTrackCallback) v0_2);
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.enterprisep.miui.IVOIPTrackCallback getDefaultImpl()
    {
        return com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(com.yunke.enterprisep.miui.IVOIPTrackCallback p1)
    {
        if (com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub$Proxy.sDefaultImpl != null) {
            throw new IllegalStateException("setDefaultImpl() called twice");
        } else {
            if (p1 == 0) {
                return 0;
            } else {
                com.yunke.enterprisep.miui.IVOIPTrackCallback$Stub$Proxy.sDefaultImpl = p1;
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
        if (p4 == 1) {
            p5.enforceInterface("com.yunke.enterprisep.miui.IVOIPTrackCallback");
            this.startPlayCB();
            p6.writeNoException();
            return 1;
        } else {
            if (p4 == 2) {
                p5.enforceInterface("com.yunke.enterprisep.miui.IVOIPTrackCallback");
                this.trackWriteCB(p5.createByteArray(), p5.readInt(), p5.readInt());
                p6.writeNoException();
                return 1;
            } else {
                if (p4 == 3) {
                    p5.enforceInterface("com.yunke.enterprisep.miui.IVOIPTrackCallback");
                    this.trackStopCB();
                    p6.writeNoException();
                    return 1;
                } else {
                    if (p4 == 4) {
                        p5.enforceInterface("com.yunke.enterprisep.miui.IVOIPTrackCallback");
                        this.trackReleaseCB();
                        p6.writeNoException();
                        return 1;
                    } else {
                        if (p4 == 1598968902) {
                            p6.writeString("com.yunke.enterprisep.miui.IVOIPTrackCallback");
                            return 1;
                        } else {
                            return super.onTransact(p4, p5, p6, p7);
                        }
                    }
                }
            }
        }
    }
}
