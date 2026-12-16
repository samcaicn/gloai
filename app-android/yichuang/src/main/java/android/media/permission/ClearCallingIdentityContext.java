package android.media.permission;

import android.os.Binder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class ClearCallingIdentityContext implements SafeCloseable {
    private final long mRestoreKey = Binder.clearCallingIdentity();

    public static SafeCloseable create() {
        return new ClearCallingIdentityContext();
    }

    private ClearCallingIdentityContext() {
    }

    @Override // android.media.permission.SafeCloseable, java.lang.AutoCloseable
    public void close() {
        Binder.restoreCallingIdentity(this.mRestoreKey);
    }
}
