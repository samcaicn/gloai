package android.provider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class OneTimeUseBuilder<T> {
    private boolean used = false;

    public abstract T build();

    protected void markUsed() {
        checkNotUsed();
        this.used = true;
    }

    protected void checkNotUsed() {
        if (this.used) {
            throw new IllegalStateException("This Builder should not be reused. Use a new Builder instance instead");
        }
    }
}
