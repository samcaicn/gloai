package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.UnownedUserData;
import android.net.connectivity.org.chromium.base.UnownedUserDataHost;
import android.net.connectivity.org.chromium.base.UnownedUserDataKey;
import android.net.connectivity.org.chromium.base.lifetime.DestroyChecker;
import android.net.connectivity.org.chromium.base.lifetime.Destroyable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public abstract class UnownedUserDataSupplier<E> extends ObservableSupplierImpl<E> implements Destroyable, UnownedUserData {
    private final DestroyChecker mDestroyChecker = new DestroyChecker();
    private final UnownedUserDataKey<UnownedUserDataSupplier<E>> mUudKey;

    /* JADX WARN: Multi-variable type inference failed */
    protected UnownedUserDataSupplier(UnownedUserDataKey<? extends UnownedUserDataSupplier<E>> unownedUserDataKey) {
        this.mUudKey = unownedUserDataKey;
    }

    public void attach(UnownedUserDataHost host) {
        this.mDestroyChecker.checkNotDestroyed();
        this.mUudKey.attachToHost(host, this);
    }

    @Override // android.net.connectivity.org.chromium.base.lifetime.Destroyable
    public void destroy() {
        this.mDestroyChecker.destroy();
        this.mUudKey.detachFromAllHosts(this);
    }
}
