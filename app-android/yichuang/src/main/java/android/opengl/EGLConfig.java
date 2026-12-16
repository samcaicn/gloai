package android.opengl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class EGLConfig extends EGLObjectHandle {
    private EGLConfig(long handle) {
        super(handle);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EGLConfig)) {
            return false;
        }
        EGLConfig that = (EGLConfig) o;
        return getNativeHandle() == that.getNativeHandle();
    }
}
