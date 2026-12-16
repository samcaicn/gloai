package android.os.customize;

import android.app.PropertyInvalidatedCache;
import android.content.Context;
import android.os.Bundle;
import android.os.customize.IOplusCustomizeCommonManagerService;
import android.util.Slog;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCustomizeCacheManager {
    private static final String SERVICE_NAME = "OplusCustomizeCommonManagerService";
    private static final String TAG = "OplusCustomizeCacheManager";
    private static volatile OplusCustomizeCacheManager sInstance;
    private Context mContext;
    private IOplusCustomizeCommonManagerService mOplusCustomizeCommonManagerService;
    private static final Object mLock = new Object();
    private static final HashMap<String, PropertyInvalidatedCache<CmdBundle, Bundle>> mCacheMap = new HashMap<>();
    private static final Object mServiceLock = new Object();

    public static final OplusCustomizeCacheManager getInstance(Context context) {
        OplusCustomizeCacheManager oplusCustomizeCacheManager;
        if (sInstance == null) {
            synchronized (mLock) {
                if (sInstance == null) {
                    sInstance = new OplusCustomizeCacheManager(context);
                }
                oplusCustomizeCacheManager = sInstance;
            }
            return oplusCustomizeCacheManager;
        }
        return sInstance;
    }

    private OplusCustomizeCacheManager(Context context) {
        this.mContext = context;
    }

    public void invalidateConnectivityCache() {
        Slog.d(TAG, "invalidateConnectivityCache");
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(11001));
    }

    public void invalidatePhoneCache() {
        Slog.d(TAG, "invalidatePhoneCache");
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(OplusCustomizeUtil.SLOT_DISABLED));
    }

    public void invalidateRestrictionCache() {
        Slog.d(TAG, "invalidateRestrictionCache");
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(OplusCustomizeUtil.SLOT1_DATA_CONNECTIVITY_DISABLE));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(OplusCustomizeUtil.SLOT2_DATA_CONNECTIVITY_DISABLE));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(18006));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(18008));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(OplusCustomizeUtil.MOBILE_DATA_MODE));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(OplusCustomizeUtil.MMS_SEND_RECEIVE_DISABLE));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(18000));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(18002));
        invalidateCache(OplusCustomizeUtil.cmdToCacheName(18002));
    }

    public void invalidateSecurityCache() {
        Slog.d(TAG, "invalidateSecurityCache");
        PropertyInvalidatedCache.invalidateCache(OplusCustomizeUtil.cmdToCacheName(OplusCustomizeUtil.MOBILE_COMMON_SETTINGS));
    }

    public void invalidateCache(String cacheName) {
        Slog.v(TAG, "invalidateCache: " + cacheName);
        PropertyInvalidatedCache.invalidateCache(cacheName);
    }

    public Bundle queryCache(int cmd, Bundle param) {
        String cacheName = OplusCustomizeUtil.cmdToCacheName(cmd);
        Slog.v(TAG, "queryCache name: " + cacheName + " param: " + param);
        if (!mCacheMap.containsKey(cacheName)) {
            Slog.d(TAG, "add cachename to map: " + cacheName);
            mCacheMap.put(cacheName, new PropertyInvalidatedCache<CmdBundle, Bundle>(4, cacheName) { // from class: android.os.customize.OplusCustomizeCacheManager.1
                public Bundle recompute(CmdBundle cmdBundle) {
                    try {
                        Slog.v(OplusCustomizeCacheManager.TAG, "start recompute");
                        return OplusCustomizeCacheManager.this.getOplusCustomizeCommonManagerService().getPolicy(cmdBundle.cmd, cmdBundle.bundle);
                    } catch (Exception e) {
                        Slog.e(OplusCustomizeCacheManager.TAG, "property cache recompute error", e);
                        return new Bundle();
                    }
                }
            });
        }
        return (Bundle) mCacheMap.get(cacheName).query(new CmdBundle(cmd, param));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IOplusCustomizeCommonManagerService getOplusCustomizeCommonManagerService() {
        IOplusCustomizeCommonManagerService iOplusCustomizeCommonManagerService;
        synchronized (mServiceLock) {
            if (this.mOplusCustomizeCommonManagerService == null) {
                this.mOplusCustomizeCommonManagerService = IOplusCustomizeCommonManagerService.Stub.asInterface(OplusCustomizeManager.getInstance().getDeviceManagerServiceByName(SERVICE_NAME));
            }
            iOplusCustomizeCommonManagerService = this.mOplusCustomizeCommonManagerService;
        }
        return iOplusCustomizeCommonManagerService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class CmdBundle {
        private Bundle bundle;
        private int cmd;

        public CmdBundle(int cmd, Bundle bundle) {
            this.cmd = cmd;
            this.bundle = bundle;
        }

        public String toString() {
            return "CmdBundle { cmd = " + this.cmd + " bundle = " + this.bundle + " }";
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CmdBundle cmdBundle = (CmdBundle) o;
            return Objects.equals(Integer.valueOf(this.cmd), Integer.valueOf(cmdBundle.cmd));
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.cmd));
        }
    }
}
