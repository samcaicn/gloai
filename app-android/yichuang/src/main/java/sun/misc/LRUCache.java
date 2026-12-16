package sun.misc;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class LRUCache<N, V> {
    private V[] oa = null;
    private final int size;

    protected abstract V create(N n);

    protected abstract boolean hasName(V v, N n);

    public LRUCache(int size) {
        this.size = size;
    }

    public static void moveToFront(Object[] oa, int i) {
        Object ob = oa[i];
        for (int j = i; j > 0; j--) {
            oa[j] = oa[j - 1];
        }
        oa[0] = ob;
    }

    public V forName(N n) {
        if (this.oa == null) {
            this.oa = (V[]) new Object[this.size];
        } else {
            for (int i = 0; i < this.oa.length; i++) {
                V v = this.oa[i];
                if (v != null && hasName(v, n)) {
                    if (i > 0) {
                        moveToFront(this.oa, i);
                    }
                    return v;
                }
            }
        }
        V create = create(n);
        this.oa[this.oa.length - 1] = create;
        moveToFront(this.oa, this.oa.length - 1);
        return create;
    }
}
