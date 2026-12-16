package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BlendModeColorFilter extends ColorFilter {
    private IBlendModeColorFilterWrapper mBlendModeColorFilterWrapper = new BlendModeColorFilterWrapper();
    int mColor;
    private final BlendMode mMode;

    private static native long native_CreateBlendModeFilter(int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void native_SetBlendFilterColor(long j, int i);

    public BlendModeColorFilter(int color, BlendMode mode) {
        this.mColor = color;
        this.mMode = mode;
    }

    public int getColor() {
        return this.mColor;
    }

    public BlendMode getMode() {
        return this.mMode;
    }

    @Override // android.graphics.ColorFilter
    long createNativeInstance() {
        return native_CreateBlendModeFilter(this.mColor, this.mMode.getXfermode().porterDuffMode);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        BlendModeColorFilter other = (BlendModeColorFilter) object;
        if (other.mMode == this.mMode) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.mMode.hashCode() * 31) + this.mColor;
    }

    public IBlendModeColorFilterWrapper getWrapper() {
        return this.mBlendModeColorFilterWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private class BlendModeColorFilterWrapper implements IBlendModeColorFilterWrapper {
        private BlendModeColorFilterWrapper() {
        }

        @Override // android.graphics.IBlendModeColorFilterWrapper
        public void setColor(int color) {
            if (BlendModeColorFilter.this.mColor != color) {
                BlendModeColorFilter.this.mColor = color;
                BlendModeColorFilter.native_SetBlendFilterColor(BlendModeColorFilter.this.getNativeInstance(), BlendModeColorFilter.this.mColor);
            }
        }
    }
}
