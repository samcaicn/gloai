package com.yunke.audio.hook;
public abstract class IHookAudioListener$Stub extends android.os.Binder implements com.yunke.audio.hook.IHookAudioListener {
    static final int TRANSACTION_hookProcessRecordBuffer = 1;
    static final int TRANSACTION_hookStartRecord = 2;
    static final int TRANSACTION_hookStopRecord = 3;

    public IHookAudioListener$Stub()
    {
        this.attachInterface(this, "com.yunke.audio.hook.IHookAudioListener");
        return;
    }

    public static com.yunke.audio.hook.IHookAudioListener asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.audio.hook.IHookAudioListener v0_2 = p2.queryLocalInterface("com.yunke.audio.hook.IHookAudioListener");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.audio.hook.IHookAudioListener))) {
                return new com.yunke.audio.hook.IHookAudioListener$Stub$Proxy(p2);
            } else {
                return ((com.yunke.audio.hook.IHookAudioListener) v0_2);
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
            p5.enforceInterface("com.yunke.audio.hook.IHookAudioListener");
        }
        if (p4 != 1598968902) {
            if (p4 == 1) {
                int v4_1 = p5.readInt();
                int v7_1 = p5.createByteArray();
                this.hookProcessRecordBuffer(v4_1, v7_1, p5.readInt());
                p6.writeNoException();
                p6.writeByteArray(v7_1);
            } else {
                if (p4 == 2) {
                    this.hookStartRecord(p5.readInt(), p5.readInt(), p5.readInt(), p5.readInt());
                    p6.writeNoException();
                } else {
                    if (p4 == 3) {
                        this.hookStopRecord(p5.readInt());
                        p6.writeNoException();
                    } else {
                        return super.onTransact(p4, p5, p6, p7);
                    }
                }
            }
            return 1;
        } else {
            p6.writeString("com.yunke.audio.hook.IHookAudioListener");
            return 1;
        }
    }
}
