package android.net.connectivity.org.chromium.base;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class DiscardableReferencePool {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Set<DiscardableReference<?>> mPool;

    public DiscardableReferencePool() {
        WeakHashMap<DiscardableReference<?>, Boolean> map = new WeakHashMap<>();
        this.mPool = Collections.newSetFromMap(map);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class DiscardableReference<T> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private T mPayload;

        private DiscardableReference(T payload) {
            this.mPayload = payload;
        }

        public T get() {
            return this.mPayload;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void discard() {
            this.mPayload = null;
        }
    }

    public <T> DiscardableReference<T> put(T payload) {
        DiscardableReference<T> reference = new DiscardableReference<>(payload);
        this.mPool.add(reference);
        return reference;
    }

    public void remove(DiscardableReference<?> ref) {
        if (this.mPool.contains(ref)) {
            ref.discard();
            this.mPool.remove(ref);
        }
    }

    public void drain() {
        for (DiscardableReference<?> ref : this.mPool) {
            ref.discard();
        }
        this.mPool.clear();
    }
}
