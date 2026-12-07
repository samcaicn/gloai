package com.yunke.audio.hook;
public abstract class IAudioHookProxyService$Stub extends android.os.Binder implements com.yunke.audio.hook.IAudioHookProxyService {
    static final int TRANSACTION_registerHookListener = 1;
    static final int TRANSACTION_unRegisterHookListener = 2;

    public IAudioHookProxyService$Stub()
    {
        this.attachInterface(this, "com.yunke.audio.hook.IAudioHookProxyService");
        return;
    }

    public static com.yunke.audio.hook.IAudioHookProxyService asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.audio.hook.IAudioHookProxyService v0_2 = p2.queryLocalInterface("com.yunke.audio.hook.IAudioHookProxyService");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.audio.hook.IAudioHookProxyService))) {
                return new com.yunke.audio.hook.IAudioHookProxyService$Stub$Proxy(p2);
            } else {
                return ((com.yunke.audio.hook.IAudioHookProxyService) v0_2);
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
            p5.enforceInterface("com.yunke.audio.hook.IAudioHookProxyService");
        }
        if (p4 != 1598968902) {
            if (p4 == 1) {
                this.registerHookListener(com.yunke.audio.hook.IHookAudioListener$Stub.asInterface(p5.readStrongBinder()));
                p6.writeNoException();
            } else {
                if (p4 == 2) {
                    this.unRegisterHookListener(com.yunke.audio.hook.IHookAudioListener$Stub.asInterface(p5.readStrongBinder()));
                    p6.writeNoException();
                } else {
                    return super.onTransact(p4, p5, p6, p7);
                }
            }
            return 1;
        } else {
            p6.writeString("com.yunke.audio.hook.IAudioHookProxyService");
            return 1;
        }
    }
}
