package android.content.pm;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.RegisteredServicesCache;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IRegisteredServicesCacheExt {
    default boolean enableLoadingReduction() {
        return false;
    }

    default <V> ServiceMapBuilder<V> getBuilder(RegisteredServicesCache<V> base) {
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface ServiceMapBuilder<T> {
        default Map<ComponentName, RegisteredServicesCache.ServiceInfo<T>> buildServicesMapLocked(int userId, int[] changedUids, Intent intent) {
            return null;
        }
    }
}
