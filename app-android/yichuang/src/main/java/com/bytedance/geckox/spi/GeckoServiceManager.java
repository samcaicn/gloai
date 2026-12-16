package com.bytedance.geckox.spi;

import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.statistic.UploadStatistic;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoServiceManager implements IServiceManager {
    final ConcurrentHashMap<Class<?>, Set<?>> classServiceProviderConcurrentHashMap;

    private GeckoServiceManager() {
        this.classServiceProviderConcurrentHashMap = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.geckox.spi.IServiceManager
    public <T> T getService(Class<T> cls) {
        try {
            Set<?> set = (Set) ZeusTransformUtils.preCheckCast(this.classServiceProviderConcurrentHashMap.get(cls), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (set == null) {
                set = new HashSet<>();
                Iterator it = ServiceLoader.load(cls, Looper.getMainLooper().getThread().getContextClassLoader()).iterator();
                while (it.hasNext()) {
                    set.add(it.next());
                }
                this.classServiceProviderConcurrentHashMap.put(cls, set);
            }
            if (set.iterator().hasNext()) {
                return (T) set.iterator().next();
            }
            return null;
        } catch (Throwable th) {
            UploadStatistic.uploadEvent(1, 12, th.getMessage(), "", 0L);
            GeckoLogger.d(GeckoClient.TAG, "gecko service manager get services failed:" + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.geckox.spi.IServiceManager
    public <T> Set<T> getServices(Class<T> cls) {
        Set set = null;
        try {
            Set set2 = (Set) ZeusTransformUtils.preCheckCast(this.classServiceProviderConcurrentHashMap.get(cls), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (set2 == null) {
                try {
                    set = new HashSet();
                } catch (Throwable th) {
                    th = th;
                    set = set2;
                    UploadStatistic.uploadEvent(1, 12, th.getMessage(), "", 0L);
                    GeckoLogger.d(GeckoClient.TAG, "gecko service manager get services failed:" + th.getMessage());
                    return set;
                }
            } else {
                set = set2;
            }
            Iterator it = ServiceLoader.load(cls, Looper.getMainLooper().getThread().getContextClassLoader()).iterator();
            while (it.hasNext()) {
                set.add(it.next());
            }
            this.classServiceProviderConcurrentHashMap.put(cls, set);
            return set;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.geckox.spi.IServiceManager
    public <T> void bindService(Class<T> cls, T t) {
        Set<?> set = (Set) ZeusTransformUtils.preCheckCast(this.classServiceProviderConcurrentHashMap.get(cls), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (set == null) {
            set = new HashSet<>();
        }
        set.add(t);
        this.classServiceProviderConcurrentHashMap.put(cls, set);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class ServiceManagerHolder {
        private static GeckoServiceManager INSTANCE = new GeckoServiceManager();

        private ServiceManagerHolder() {
        }
    }

    public static GeckoServiceManager inst() {
        return ServiceManagerHolder.INSTANCE;
    }
}
