package android.net.connectivity.android.net;

import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.BpfMap;
import android.net.connectivity.com.android.net.module.util.IBpfMap;
import android.net.connectivity.com.android.net.module.util.Struct;
import android.system.ErrnoException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class NetworkStackBpfNetMaps {
    private static final String TAG = NetworkStackBpfNetMaps.class.getSimpleName();
    private final IBpfMap<Struct.S32, Struct.U32> mConfigurationMap;
    private final IBpfMap<Struct.S32, Struct.U8> mDataSaverEnabledMap;
    private final Dependencies mDeps;
    private final IBpfMap<Struct.S32, UidOwnerValue> mUidOwnerMap;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class SingletonHolder {
        static final NetworkStackBpfNetMaps sInstance = new NetworkStackBpfNetMaps();

        private SingletonHolder() {
        }
    }

    public static NetworkStackBpfNetMaps getInstance() {
        return SingletonHolder.sInstance;
    }

    private NetworkStackBpfNetMaps() {
        this(new Dependencies());
    }

    public NetworkStackBpfNetMaps(Dependencies deps) {
        if (!SdkLevel.isAtLeastT()) {
            throw new UnsupportedOperationException(NetworkStackBpfNetMaps.class.getSimpleName() + " is not supported below Android T");
        }
        this.mDeps = deps;
        this.mConfigurationMap = this.mDeps.getConfigurationMap();
        this.mUidOwnerMap = this.mDeps.getUidOwnerMap();
        this.mDataSaverEnabledMap = this.mDeps.getDataSaverEnabledMap();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Dependencies {
        public IBpfMap<Struct.S32, Struct.U32> getConfigurationMap() {
            try {
                return new BpfMap(BpfNetMapsConstants.CONFIGURATION_MAP_PATH, 8, Struct.S32.class, Struct.U32.class);
            } catch (ErrnoException e) {
                throw new IllegalStateException("Cannot open configuration map", e);
            }
        }

        public IBpfMap<Struct.S32, UidOwnerValue> getUidOwnerMap() {
            try {
                return new BpfMap(BpfNetMapsConstants.UID_OWNER_MAP_PATH, 8, Struct.S32.class, UidOwnerValue.class);
            } catch (ErrnoException e) {
                throw new IllegalStateException("Cannot open uid owner map", e);
            }
        }

        public IBpfMap<Struct.S32, Struct.U8> getDataSaverEnabledMap() {
            try {
                return new BpfMap(BpfNetMapsConstants.DATA_SAVER_ENABLED_MAP_PATH, 8, Struct.S32.class, Struct.U8.class);
            } catch (ErrnoException e) {
                throw new IllegalStateException("Cannot open data saver enabled map", e);
            }
        }
    }

    public boolean isChainEnabled(int chain) {
        return BpfNetMapsUtils.isChainEnabled(this.mConfigurationMap, chain);
    }

    public int getUidRule(int chain, int uid) {
        return BpfNetMapsUtils.getUidRule(this.mUidOwnerMap, chain, uid);
    }

    public boolean isUidNetworkingBlocked(int uid, boolean isNetworkMetered) {
        return BpfNetMapsUtils.isUidNetworkingBlocked(uid, isNetworkMetered, this.mConfigurationMap, this.mUidOwnerMap, this.mDataSaverEnabledMap);
    }

    public boolean getDataSaverEnabled() {
        return BpfNetMapsUtils.getDataSaverEnabled(this.mDataSaverEnabledMap);
    }
}
