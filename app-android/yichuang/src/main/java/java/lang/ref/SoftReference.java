package java.lang.ref;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SoftReference<T> extends Reference<T> {
    private static long clock;
    private long timestamp;

    public SoftReference(T referent) {
        super(referent);
        this.timestamp = clock;
    }

    public SoftReference(T referent, ReferenceQueue<? super T> q) {
        super(referent, q);
        this.timestamp = clock;
    }

    @Override // java.lang.ref.Reference
    public T get() {
        T t = (T) super.get();
        if (t != null && this.timestamp != clock) {
            this.timestamp = clock;
        }
        return t;
    }
}
