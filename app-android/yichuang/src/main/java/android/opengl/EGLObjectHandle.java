package android.opengl;

import android.security.keymaster.KeymasterArguments;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class EGLObjectHandle {
    private final long mHandle;

    @Deprecated
    protected EGLObjectHandle(int handle) {
        this.mHandle = handle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EGLObjectHandle(long handle) {
        this.mHandle = handle;
    }

    @Deprecated
    public int getHandle() {
        if ((this.mHandle & KeymasterArguments.UINT32_MAX_VALUE) != this.mHandle) {
            throw new UnsupportedOperationException();
        }
        return (int) this.mHandle;
    }

    public long getNativeHandle() {
        return this.mHandle;
    }

    public int hashCode() {
        int result = (17 * 31) + ((int) (this.mHandle ^ (this.mHandle >>> 32)));
        return result;
    }
}
