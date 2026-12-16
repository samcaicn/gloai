package android.media.permission;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
class CompositeSafeCloseable implements SafeCloseable {
    private final SafeCloseable[] mChildren;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CompositeSafeCloseable(SafeCloseable... children) {
        this.mChildren = children;
    }

    @Override // android.media.permission.SafeCloseable, java.lang.AutoCloseable
    public void close() {
        for (int i = this.mChildren.length - 1; i >= 0; i--) {
            this.mChildren[i].close();
        }
    }
}
